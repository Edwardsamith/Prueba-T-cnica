package edwardramirez.domain.repositories;

import edwardramirez.domain.entities.Product;

import java.util.List;
import java.util.UUID;

public interface ProductRepository {

    Product saveProduct(Product product);
    Product getProductById(UUID id);
    List<Product> getAllProducts();
    Product updateProduct(Product product);
    void deleteProduct(UUID id);

}
