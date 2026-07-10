package com.shopez.service;

import com.shopez.dto.ProductDTO;
import com.shopez.model.Product;
import com.shopez.repository.ProductRepository;
import com.shopez.repository.CategoryRepository;
import com.shopez.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    public ProductDTO createProduct(ProductDTO productDTO, Long sellerId) {
        Product product = modelMapper.map(productDTO, Product.class);
        product.setCategory(categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found")));
        product.setSeller(userRepository.findById(sellerId)
                .orElseThrow(() -> new RuntimeException("Seller not found")));
        
        Product saved = productRepository.save(product);
        return modelMapper.map(saved, ProductDTO.class);
    }

    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return modelMapper.map(product, ProductDTO.class);
    }

    public Page<ProductDTO> getAllProducts(Pageable pageable) {
        return productRepository.findByActiveTrue(pageable)
                .map(product -> modelMapper.map(product, ProductDTO.class));
    }

    public Page<ProductDTO> getProductsByCategory(Long categoryId, Pageable pageable) {
        return productRepository.findByCategory_Id(categoryId, pageable)
                .map(product -> modelMapper.map(product, ProductDTO.class));
    }

    public Page<ProductDTO> getProductsBySeller(Long sellerId, Pageable pageable) {
        return productRepository.findBySeller_Id(sellerId, pageable)
                .map(product -> modelMapper.map(product, ProductDTO.class));
    }

    public Page<ProductDTO> searchProducts(String keyword, Pageable pageable) {
        return productRepository.searchProducts(keyword, pageable)
                .map(product -> modelMapper.map(product, ProductDTO.class));
    }

    public List<ProductDTO> getTrendingProducts() {
        return productRepository.findTop10ByOrderByRatingDesc().stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    public List<ProductDTO> getNewArrivals() {
        return productRepository.findTop10ByOrderByCreatedAtDesc().stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        if (productDTO.getName() != null) product.setName(productDTO.getName());
        if (productDTO.getDescription() != null) product.setDescription(productDTO.getDescription());
        if (productDTO.getPrice() != null) product.setPrice(productDTO.getPrice());
        if (productDTO.getStock() != null) product.setStock(productDTO.getStock());

        Product updated = productRepository.save(product);
        return modelMapper.map(updated, ProductDTO.class);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
