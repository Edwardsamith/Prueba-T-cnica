package edwardramirez.infrastructure.adapters.product;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "products")
@Data
public class ProductEntity {
    @Id
    @UuidGenerator
    private UUID id;
    private String typeProduct;
    private String productName;
    private float price;
    private int stock;
    private boolean containIVA;
    private float priceIVA;
}
