package com.abbys.ows.service;

import com.abbys.ows.data.product.Product;
import com.abbys.ows.data.product.ProductRepository;
import com.abbys.ows.data.product.dto.CreateProductRequest;
import com.abbys.ows.data.product.dto.ProductResponse;
import com.abbys.ows.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponse createProduct(CreateProductRequest req) {
        Product p = Product.builder()
                .name(req.getName())
                .price(req.getPrice())
                .stock(req.getStock())
                .build();
        Product savedProduct = productRepository.save(p);
        log.info("Product created with id:{} and name:{}", savedProduct.getId(), savedProduct.getName());
        return mapToResponseDto(savedProduct);
    }

    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        return mapToResponseDto(findProductById(id));
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    public ProductResponse updateProductById(Long id, CreateProductRequest req) {
        Product p = findProductById(id);

        p.setName(req.getName());
        p.setPrice(req.getPrice());
        p.setStock(req.getStock());

        Product savedProduct = productRepository.save(p);
        log.info("Product updated with id:{} and name:{}", savedProduct.getId(), savedProduct.getName());
        return mapToResponseDto(savedProduct);
    }

    public void deleteProduct(Long id) {
        Product p = findProductById(id);

        productRepository.delete(p);
        log.info("Product deleted with id:{} and name:{}", p.getId(), p.getName());
    }

    private Product findProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with id: " + id));
    }

    private ProductResponse mapToResponseDto(Product savedProduct) {
        return ProductResponse.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .price(savedProduct.getPrice())
                .stock(savedProduct.getStock())
                .build();
    }
}
