package edwardramirez.domain.entities;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;

import java.util.UUID;

@Data
public class Offer extends Entitie{

    private UUID productId;
    private int quantity;
    @Setter(AccessLevel.NONE)
    private double discount;

    public void calculateDiscount(){
        if(quantity > 5){
            discount = 0.5;
        }
        else{
            discount = 0.0;
        }

    }
}
