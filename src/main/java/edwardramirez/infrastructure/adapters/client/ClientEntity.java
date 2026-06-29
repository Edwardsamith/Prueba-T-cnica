package edwardramirez.infrastructure.adapters.client;

import edwardramirez.domain.entities.Client;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "clients")
@Data
public class ClientEntity {
    @Id
    @UuidGenerator
    private UUID id;
    private String identification;
    private String name;
    private String lastName;
    private String email;
    private String phone;
    private double discount;
    @Enumerated(EnumType.STRING)
    private Client.typeCLient typeCLient;

}
