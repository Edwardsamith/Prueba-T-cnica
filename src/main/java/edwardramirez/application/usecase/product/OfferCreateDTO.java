package edwardramirez.application.usecase.product;

import lombok.Data;

import java.util.UUID;

@Data
public class OfferCreateDTO {

    private UUID idProduct;
    private int quantity;

}
