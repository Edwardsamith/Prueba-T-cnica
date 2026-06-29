package edwardramirez.infrastructure.adapters.client;

import edwardramirez.domain.entities.Client;
import edwardramirez.domain.repositories.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class ClientRepositoryImpl implements ClientRepository {


    private final JPAClientRepository clientRepository;

    @Override
    public Client saveClient(Client client) {

        var clientJPA = ClientMapper.toEntityJPA(client);
        var result = clientRepository.save(clientJPA);
       return ClientMapper.toDomain(result);
    }

    @Override
    public Client getClientByIdentification(String identification) {
        Client client = clientRepository.findClientByIdentification(identification).map(ClientMapper::toDomain).orElse(null);
        return client;
    }

    @Override
    public List<Client> findAll() {
        var entities = clientRepository.findAll();
        var streamEntities = entities.stream();
        var streamDomain =  streamEntities.map(ClientMapper::toDomain);
        var result = streamDomain.collect(Collectors.toList());

        return result;
    }

    @Override
    public Client getClientById(UUID id) {
        Client clientJPA = clientRepository.findById(id).map(ClientMapper::toDomain).orElse(null);
        return clientJPA;
    }

    @Override
    public List<Client> getClientByType(Client.typeCLient type) {

        var entities = clientRepository.findByTypeCLient(type);
        var streamEntities = entities.stream();
        var streamDomain =  streamEntities.map(ClientMapper::toDomain);
        var result = streamDomain.collect(Collectors.toList());
        return result;

    }

    @Override
    public Client updateClient(Client client) {
        return ClientMapper.toDomain(clientRepository.save(ClientMapper.toEntityJPA(client)));
    }

    @Override
    public void deleteClientById(UUID id) {
        clientRepository.deleteById(id);
    }
}
