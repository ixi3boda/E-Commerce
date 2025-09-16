package com.example.E_Commerce.Service;

import com.example.E_Commerce.DTO.ProductDTO;
import com.example.E_Commerce.Entity.Product;
import com.example.E_Commerce.Mapper.ProductMapper;
import com.example.E_Commerce.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductDTO createProduct(ProductDTO dto) {
        Product product = ProductMapper.toEntity(dto);
        Product saved = productRepository.save(product);
        return ProductMapper.toDTO(saved);
    }

    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(p -> ProductMapper.toDTO(p))
                .toList();
    }

    public ProductDTO getProductById(Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return ProductMapper.toDTO(p);
    }

    public ProductDTO updateProduct(Long id, ProductDTO dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());
        product.setProductPic(dto.getProductPic());
        product.setDiscount(dto.getDiscount());
        product.setDeliveryDays(dto.getDeliveryDays());
        return ProductMapper.toDTO(productRepository.save(product));
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found");
        }
        productRepository.deleteById(id);
    }

    public List<ProductDTO> searchProductsByName(String name) {
        List <Product> products = productRepository.findByNameContainingIgnoreCase(name);
        List <ProductDTO> productDTOS = new ArrayList<>();
        for(Product product:products){
            productDTOS.add(ProductMapper.toDTO(product));
        }
        return productDTOS;
    }

    public List<ProductDTO> searchProductsByPriceRange(double min, double max) {
        List <Product> products = productRepository.findByPriceBetween(min, max);
        List <ProductDTO> productDTOS = new ArrayList<>();
        for(Product product:products){
            productDTOS.add(ProductMapper.toDTO(product));
        }
        return productDTOS;
    }
}

