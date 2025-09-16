package com.example.E_Commerce.Mapper;

import com.example.E_Commerce.DTO.ProductDTO;
import com.example.E_Commerce.Entity.Product;

public class ProductMapper {

    public ProductMapper(){}

    public static Product toEntity(ProductDTO productDTO){
        Product product = new Product();
        product.setDescription(productDTO.getDescription());
        product.setName(productDTO.getName());
        product.setStockQuantity(productDTO.getStockQuantity());
        product.setId(productDTO.getId());
        product.setPrice(productDTO.getPrice());
        product.setDiscount(productDTO.getDiscount());
        product.setDeliveryDays(productDTO.getDeliveryDays());
        product.setProductPic(productDTO.getProductPic());
        return product;
    }

    public static ProductDTO toDTO(Product product){
        ProductDTO productDTO = new ProductDTO();
        productDTO.setDescription(product.getDescription());
        productDTO.setDiscount(product.getDiscount());
        productDTO.setId(product.getId());
        productDTO.setName(product.getName());
        productDTO.setPrice(product.getPrice());
        productDTO.setStockQuantity(product.getStockQuantity());
        productDTO.setDeliveryDays(product.getDeliveryDays());
        productDTO.setProductPic(product.getProductPic());
        return productDTO;
    }
}
