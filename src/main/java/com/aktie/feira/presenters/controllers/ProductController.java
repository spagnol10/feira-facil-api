package com.aktie.feira.presenters.controllers;

import com.aktie.feira.domain.dtos.utils.FilterProductDTO;
import com.aktie.feira.domain.dtos.product.ProductDTO;
import com.aktie.feira.presenters.dtos.response.ProductResDTO;
import com.aktie.feira.service.ProductService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

/**
 * @author WSpagnol
 */
@Path("api/v1/product")
@RolesAllowed({ "ADMIN", "SELLER" })
public class ProductController {

    @Inject
    ProductService service;

    @POST
    public ProductDTO create(@HeaderParam("companyId") String companyId, ProductDTO productDTO) {

        return service.createProduct(companyId, productDTO);

    }

    @GET
    public Response listAllProducts(@HeaderParam("companyId") String companyId, @QueryParam("name") String name,
            @QueryParam("category") String category, @QueryParam("inStock") boolean inStock,
            @QueryParam("page") Integer page) {
        var filter = new FilterProductDTO();

        filter.setCategory(category);
        filter.setCompanyId(companyId);
        filter.setName(name);
        filter.setPage(page);
        filter.setInStock(inStock);

        var result = service.listAllProducts(filter);

        return Response.ok(result).build();
    }

    @DELETE
    public Response disable(@HeaderParam("productId") String productId) {

        service.disableProduct(productId);

        return Response.noContent().build();

    }

    @PATCH
    @Path("/{productId}")
    public ProductResDTO update(@HeaderParam("companyId") String companyId, @PathParam("productId") String productId,
            ProductDTO productDTO) {

        return service.updateProduct(companyId, productId, productDTO);

    }

}
