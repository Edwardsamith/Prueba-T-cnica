package edwardramirez.infrastructure.adapters.product;

import edwardramirez.domain.entities.Product;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "offers")
@Data
public class OfferEntity {
    @Id
    @UuidGenerator
    private UUID id;
    @ManyToOne
    @JoinColumn(name = "idProduct", nullable = false) // FK en la tabla Offer
    private ProductEntity product;
    private int quantity;
    private double discount;
}
