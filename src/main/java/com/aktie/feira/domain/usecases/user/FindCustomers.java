package com.aktie.feira.domain.usecases.user;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.entities.UserBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumRole;
import com.aktie.feira.domain.mappers.UserMapper;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class FindCustomers {

    private final IUserRepository repository;

    public FindCustomers(IUserRepository repository) {
        this.repository = repository;
    }

    public List<UserDTO> execute(String name, String document, boolean handleException) {
        var queryFields = buildQueryFields(name, document);

        List<UserBO> users = repository.findAllBy(queryFields);

        if (users.isEmpty() && handleException) {
            handleNotFoundException(name, document);
        }

        return users.stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    private List<QueryFieldInfoVO> buildQueryFields(String name, String document) {

        var queryFields = new ArrayList<QueryFieldInfoVO>();

        if (name != null && !name.isBlank()) {
            queryFields.add(new QueryFieldInfoVO("name", name));
        }

        if (document != null && !document.isBlank()) {
            queryFields.add(new QueryFieldInfoVO("document", document));
        }

        queryFields.add(new QueryFieldInfoVO("role", EnumRole.CUSTOMER));

        return queryFields;
    }

    private void handleNotFoundException(String name, String document) {
        if (name != null && !name.isBlank()) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO_FILTROS, "Usuário", "Nome: " + name);
        }
        if (document != null && !document.isBlank()) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO_FILTROS, "Usuário", "Documento: " + document);
        }

        throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "Nome ou Documento");
    }
}