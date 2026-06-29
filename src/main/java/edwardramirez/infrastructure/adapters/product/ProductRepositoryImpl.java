package edwardramirez.infrastructure.adapters.product;

import edwardramirez.domain.entities.Product;
import edwardramirez.domain.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {

    private final JPAProductRepository productRepository;

    @Override
    public Product saveProduct(Product product) {

        var productJPA = ProductMapper.toEntityJPA(product);
        var result = productRepository.save(productJPA);
        return ProductMapper.toDomain(result);
    }

    @Override
    public Product getProductById(UUID id) {
        Product productJPA = productRepository.findById(id).map(ProductMapper::toDomain).orElse(null);
        return productJPA;
    }

    @Override
    public List<Product> getAllProducts() {
        var entities = productRepository.findAll();
        var streamEntities =  entities.stream();
        var streamDomain = streamEntities.map(ProductMapper::toDomain);
        return streamDomain.collect(Collectors.toList());
    }

    @Override
    public Product updateProduct(Product product) {
        return ProductMapper.toDomain(productRepository.save(ProductMapper.toEntityJPA(product)));
    }

    @Override
    public void deleteProduct(UUID id) {
        productRepository.deleteById(id);
    }
}
