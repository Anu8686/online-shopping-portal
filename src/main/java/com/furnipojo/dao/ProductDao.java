package com.furnipojo.dao;

import java.util.List;
import com.furni.pojo.Product;

public interface ProductDao {
    boolean addProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(int pid);
    Product getProductById(int pid);
    List<Product> getAllProducts();
}