package com.aktie.feira.domain.dtos.order;

import com.aktie.feira.domain.dtos.product.ProductDTO;

import java.math.BigDecimal;

/**
 * @author WSpagnol
 */
public class OrderItemDTO {

    private String id;

    private BigDecimal quantity;
    
    private BigDecimal salePrice;

    private String productId;

    private ProductDTO product;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(BigDecimal price) {
        this.salePrice = price;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String idProduct) {
        this.productId = idProduct;
    }

    public ProductDTO getProduct() {
        return product;
    }

    public void setProduct(ProductDTO product) {
        this.product = product;
    }

}
