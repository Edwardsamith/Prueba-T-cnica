package edwardramirez.application.usecase.client;

import edwardramirez.application.result.Result;
import edwardramirez.application.result.Unit;
import edwardramirez.domain.entities.Client;
import edwardramirez.domain.repositories.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ClientUseCase {

    private final ClientRepository clientRepository;

    public Result<Unit> saveClient(ClientCreateDTO clientDTO) {
        try{
            var verify = clientRepository.getClientByIdentification(clientDTO.getIdentification());

            if (verify != null) {
                return Result.Failure("Cliente de identificacion: ya se encuentra registrado.");
            }

            var client = new Client();

            client.setTypeCLient(clientDTO.getTypeCLient());
            client.calculateDiscount();
            client.setIdentification(clientDTO.getIdentification());
            client.setName(clientDTO.getName());
            client.setLastName(clientDTO.getLastName());
            client.setEmail(clientDTO.getEmail());
            client.setPhone(clientDTO.getPhone());

            clientRepository.saveClient(client);
            return Result.Success();
        }
        catch (Exception e){
            return Result.Failure(e.getMessage());
        }
    }


    public Result<List<Client>> findAll(){
        try{
            var finds = clientRepository.findAll();
            if (finds.isEmpty()) {
                return Result.Failure("No hay clientes registrados");
            }

            return Result.Success(finds);
        }
        catch (Exception e){
            return Result.Failure(e.getMessage());
        }
    }

}
