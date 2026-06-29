package edwardramirez.domain.entities;

import lombok.AccessLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Setter;

@EqualsAndHashCode(callSuper = true)
@Data
public class Product extends Entitie{

    private String typeProduct;
    private String productName;
    private float price;
    private int stock;
    public static final double IVA = 0.19;
    private boolean containIVA;
    @Setter(AccessLevel.NONE)
    private float priceIVA;

    public void calculateIVA() {
        if (containIVA == true) {
            priceIVA  = (float) (price * IVA);
        }
        else {
            priceIVA = 0;
        }
    }

}
