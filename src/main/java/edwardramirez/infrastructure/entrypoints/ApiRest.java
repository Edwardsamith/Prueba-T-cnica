package edwardramirez.infrastructure.entrypoints;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/apirest")

public class ApiRest {

    @GetMapping(path = "hello/{name}")
    public String hello(@PathVariable String name){
        return "Hello " + name;
    }
}
