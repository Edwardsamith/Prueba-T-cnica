package edwardramirez.application.usecase.client;

import edwardramirez.domain.entities.Client;
import lombok.Data;

@Data
public class ClientCreateDTO {

    private String identification;
    private String name;
    private String lastName;
    private String email;
    private String phone;
    private Client.typeCLient typeCLient;

}
