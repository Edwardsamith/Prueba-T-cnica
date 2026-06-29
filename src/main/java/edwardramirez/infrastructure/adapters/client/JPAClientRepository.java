package edwardramirez.infrastructure.adapters.client;

import edwardramirez.domain.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JPAClientRepository extends JpaRepository<ClientEntity, UUID> {

    Optional<ClientEntity> findByTypeCLient(Client.typeCLient type);

    Optional<ClientEntity> findClientByIdentification(String clientId);


}
