package edwardramirez.domain.entities;

import lombok.Data;

import java.util.Date;

@Data
public class Purchase extends Entitie {

    private Date purchaseDate;
    Client client;


}
