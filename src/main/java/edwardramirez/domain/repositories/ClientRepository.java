package edwardramirez.domain.repositories;

import edwardramirez.domain.entities.Client;

import java.util.List;
import java.util.UUID;

public interface ClientRepository {

    Client saveClient(Client client);
    Client getClientByIdentification(String identification);
    List<Client> findAll();
    Client getClientById(UUID id);
    List<Client> getClientByType(Client.typeCLient type);
    Client updateClient(Client client);
    void deleteClientById(UUID id);

}
