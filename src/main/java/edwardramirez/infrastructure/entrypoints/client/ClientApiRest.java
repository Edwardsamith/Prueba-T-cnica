package edwardramirez.infrastructure.entrypoints.client;


import edwardramirez.application.result.Result;
import edwardramirez.application.result.Unit;
import edwardramirez.application.usecase.client.ClientCreateDTO;
import edwardramirez.application.usecase.client.ClientUseCase;
import edwardramirez.domain.entities.Client;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/clients")
public class ClientApiRest {

    private final ClientUseCase clientUseCase;

    @PostMapping
    public Result<Unit> createClient(@RequestBody ClientCreateDTO client) {
        return clientUseCase.saveClient(client);
    }

    @GetMapping
    public Result<List<Client>> getClients() {
        return clientUseCase.findAll();
    }
}
