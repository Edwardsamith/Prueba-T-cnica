package edwardramirez.domain.entities;

import lombok.AccessLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Setter;

@EqualsAndHashCode(callSuper = true)
@Data
public class Client extends Entitie {

    private String identification;
    private String name;
    private String lastName;
    private String email;
    private String phone;
    @Setter(AccessLevel.NONE)
    private double discount;
    private typeCLient typeCLient;

    public enum typeCLient{
        REGULAR,
        PREMIUM,
        BUSINESS
    }

    public void calculateDiscount(){
        switch (typeCLient){
            case REGULAR:
                discount = 0.0;  break;
            case PREMIUM:
                discount = 0.10; break;
            case BUSINESS:
                discount = 0.15; break;

        }

    }

}
