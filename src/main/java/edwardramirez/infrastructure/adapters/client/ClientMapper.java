package edwardramirez.infrastructure.adapters.client;

import edwardramirez.domain.entities.Client;

public class ClientMapper {

    public static Client toDomain(ClientEntity jpaClientEntity) {
        Client domain = new Client();
        domain.setTypeCLient(jpaClientEntity.getTypeCLient());
        domain.calculateDiscount();
        domain.setId(jpaClientEntity.getId());
        domain.setIdentification(jpaClientEntity.getIdentification());
        domain.setName(jpaClientEntity.getName());
        domain.setLastName(jpaClientEntity.getLastName());
        domain.setEmail(jpaClientEntity.getEmail());
        domain.setPhone(jpaClientEntity.getPhone());


        return domain;
    }

    public static ClientEntity toEntityJPA(Client domain) {
        ClientEntity domainEntity = new ClientEntity();

        domainEntity.setTypeCLient(domain.getTypeCLient());
        domainEntity.setDiscount(domain.getDiscount());
        domainEntity.setId(domain.getId());
        domainEntity.setIdentification(domain.getIdentification());
        domainEntity.setName(domain.getName());
        domainEntity.setLastName(domain.getLastName());
        domainEntity.setEmail(domain.getEmail());
        domainEntity.setPhone(domain.getPhone());

        return domainEntity;
    }
}
