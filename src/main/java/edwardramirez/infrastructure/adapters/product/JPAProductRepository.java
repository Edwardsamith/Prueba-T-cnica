package edwardramirez.infrastructure.adapters.product;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JPAProductRepository extends JpaRepository<ProductEntity, UUID> {

}
