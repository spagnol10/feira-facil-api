package com.aktie.feira.domain.usecases.order;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.dtos.order.OrderItemDTO;
import com.aktie.feira.domain.dtos.product.ProductDTO;
import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.entities.OrderBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumOrderStatus;
import com.aktie.feira.domain.enums.EnumPaymentType;
import com.aktie.feira.domain.mappers.OrderMapper;
import com.aktie.feira.domain.mappers.StockMovementMapper;
import com.aktie.feira.domain.mappers.UserMapper;
import com.aktie.feira.domain.repositories.IOrderRepository;
import com.aktie.feira.domain.repositories.ISalePeriodRepository;
import com.aktie.feira.domain.repositories.IStockMovementRepository;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.repositories.external.IAcquirerTrxClient;
import com.aktie.feira.domain.utils.EnumUtil;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.NumericUtil;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class CreateOrder {

    private final IOrderRepository orderRepo;
    private final ISalePeriodRepository salePeriodRepo;
    private final IUserRepository userRepo;
    private final IStockMovementRepository stockMovRepo;
    private final IAcquirerTrxClient acquirerTrxRepo;

    public CreateOrder(IOrderRepository orderRepo, ISalePeriodRepository salePeriodRepo,
            IStockMovementRepository stockMovRepo, IUserRepository userRepo,
            IAcquirerTrxClient acquirerTrxRepo) {
        this.orderRepo = orderRepo;
        this.salePeriodRepo = salePeriodRepo;
        this.userRepo = userRepo;
        this.stockMovRepo = stockMovRepo;
        this.acquirerTrxRepo = acquirerTrxRepo;
    }

    public OrderDTO execute(OrderDTO dto) {

        validate(dto);

        var customer = findCustomer(dto.getCustomerId());

        var itensWithProducts = addProductsInItems(dto);

        dto.setCustomer(customer);
        dto.setItems(itensWithProducts);
        dto.setCompany(ListUtil.first(itensWithProducts).getProduct().getCompany());
        dto.setStatus(EnumOrderStatus.WAITING_PAYMENT);
        dto.setId(new UuidVO(null).getValue().toString());
        // // SalePeriodDTO salePeriod = findSalePeriod(dto.getIdSalePeriod());
        // // dto.setSalePeriod(salePeriod);

        validateOrderAmount(dto);

        var acquirerOrder = acquirerTrxRepo.create(dto);

        OrderBO bo = OrderMapper.toBO(acquirerOrder);

        bo.getCustomer().encryptSensitiveData();

        bo = orderRepo.create(bo);

        return OrderMapper.toDTO(bo);
    }

    private UserDTO findCustomer(String customerId) {
        var query = Utils.toQueryField("id", Utils.getUUIDfromStr(customerId));

        var user = userRepo.findFirstBy(query);

        if (user == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Usuário");
        }

        user.decryptSensitiveData();

        return UserMapper.toDTO(user);
    }

    private Map<String, ProductDTO> getItensProductMap(List<OrderItemDTO> items) {

        var productIds = items.stream()
                .map(OrderItemDTO::getProductId)
                .map(Utils::getUUIDfromStr)
                .toList();

        var movs = stockMovRepo.findLastMovBy(Utils.toQueryField("product.id", productIds));

        if (ListUtil.isNullOrEmpty(movs)) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Produto");
        }

        movs.stream()
                .filter(item -> NumericUtil.isLessOrEqualsZero(item.getBalance()))
                .findAny()
                .ifPresent(item -> {
                    throw new AktieException(EnumErrorCode.PRODUTO_SEM_ESTOQUE, item.getProduct().getName());
                });

        if (movs.size() != productIds.size()) {
            throw new AktieException(EnumErrorCode.ITENS_SEM_ESTOQUE);
        }

        return movs.stream()
                .map(StockMovementMapper::toDTO)
                .collect(Collectors.toMap(item -> item.getProduct().getId(), StockMovementDTO::getProduct));
    }

    private List<OrderItemDTO> addProductsInItems(OrderDTO dto) {
        var itemProductsMap = getItensProductMap(dto.getItems());

        return dto.getItems().stream()
                .map(item -> {
                    item.setProduct(itemProductsMap.get(item.getProductId()));
                    item.setSalePrice(item.getProduct().getSellingPrice());

                    return item;
                })
                .toList();
    }

    private void validate(OrderDTO dto) {
        // TODO Validar sale period

        if (Objects.isNull(dto)) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "os dados do pedido");
        }

        if (StringUtil.isNullOrEmpty(dto.getCompanyId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "id da empresa");
        }

        if (StringUtil.isNullOrEmpty(dto.getCustomerId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "id do cliente");
        }

        if (dto.getItems() == null || dto.getItems().isEmpty()) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "lista de itens");
        }

        var payment = dto.getPayment();

        if (Objects.isNull(payment)) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "os dados do pagamento");
        }

        if (Objects.isNull(payment.getPaymentType())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "forma de pagamento");
        }

        if (EnumUtil.isEquals(payment.getPaymentType(), EnumPaymentType.CREDIT_CARD)
                && NumericUtil.isLessOrEqualsZero(payment.getInstalments())) {
            throw new AktieException(EnumErrorCode.VALOR_SUPERIOR_ZERO, "parcelamento");
        }

        boolean isCreditCard = EnumUtil.isEquals(payment.getPaymentType(), EnumPaymentType.DEBIT_CARD)
                || EnumUtil.isEquals(payment.getPaymentType(), EnumPaymentType.CREDIT_CARD);

        if (isCreditCard) {

            if (Objects.isNull(payment.getPoiPayment())) {
                throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "dados da máquininha");
            }

            if (StringUtil.isNullOrEmpty(payment.getPoiPayment().getDeviceSerialNumber())) {
                throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "número da POS");
            }

        }

        if (!Objects.isNull(dto.getDiscount())
                && NumericUtil.isLessThanZero(dto.getDiscount())) {
            throw new AktieException(EnumErrorCode.VALOR_SUPERIOR_ZERO, "desconto");
        }

        if (!Objects.isNull(dto.getIncrease())
                && NumericUtil.isLessThanZero(dto.getIncrease())) {
            throw new AktieException(EnumErrorCode.VALOR_SUPERIOR_ZERO, "acrésimo");
        }

        for (var orderItem : dto.getItems()) {
            if (StringUtil.isNullOrEmpty(orderItem.getProductId())) {
                throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "id produto no item");
            }

            if (NumericUtil.isLessOrEqualsZero(orderItem.getQuantity())) {
                throw new AktieException(EnumErrorCode.VALOR_SUPERIOR_ZERO, "quantidade no produto");
            }
        }

    }

    private void validateOrderAmount(OrderDTO dto) {
        var totalAmount = dto.getItems().stream()
                .map(item -> {
                    return item.getSalePrice().multiply(item.getQuantity());
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .add(dto.getIncrease()).subtract(dto.getDiscount());

        if (NumericUtil.isLessOrEqualsZero(totalAmount)) {
            throw new AktieException(EnumErrorCode.VALOR_PEDIDO_INVALIDO);
        }
    }

}