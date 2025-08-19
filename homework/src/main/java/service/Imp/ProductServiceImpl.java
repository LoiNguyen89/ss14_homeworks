package service.Imp;

import lombok.RequiredArgsConstructor;
import model.Product;
import org.springframework.stereotype.Service;
import repo.ProductRepository;
import service.ProductService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm có id: " + id));
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        Product existing = getProductById(id);
        existing.setProductName(product.getProductName());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());
        existing.setCategory(product.getCategory());
        return productRepository.save(existing);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> searchProducts(String keyword, Long categoryId) {
        if ((keyword == null || keyword.isEmpty()) && categoryId == null) {
            return productRepository.findAll();
        }
        if (keyword != null && !keyword.isEmpty() && categoryId != null) {
            return productRepository.findByProductNameContainingIgnoreCaseAndCategory_Id(keyword, categoryId);
        }
        if (keyword != null && !keyword.isEmpty()) {
            return productRepository.findByProductNameContainingIgnoreCase(keyword);
        }
        return productRepository.findByCategory_Id(categoryId);
    }
}