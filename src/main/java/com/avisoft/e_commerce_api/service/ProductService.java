package com.avisoft.e_commerce_api.service;

import com.avisoft.e_commerce_api.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    public Product addProduct(Product product);

    public List<Product> getAllProducts();

    public Optional<Product> getProductById(Long id);

    public Product updateProduct(Long id, Product updateProduct);

    public void deleteProduct(Long id);
}
