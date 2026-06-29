package edwardramirez.application.usecase.product;

import lombok.Data;

@Data
public class ProductCreateDTO {

    private String typeProduct;
    private String productName;
    private float price;
    private int stock;
    private boolean containIVA;

}
