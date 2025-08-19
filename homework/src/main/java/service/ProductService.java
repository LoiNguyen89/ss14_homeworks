package service;

import model.Product;
import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product addProduct(Product product);
    Product getProductById(Long id);
    Product updateProduct(Long id, Product product);
    void deleteProduct(Long id);

    // thêm mới
    List<Product> searchProducts(String keyword, Long categoryId);
}
