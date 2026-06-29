package edwardramirez.application.usecase.product;

import edwardramirez.application.result.Result;
import edwardramirez.application.result.Unit;
import edwardramirez.domain.entities.Product;
import edwardramirez.domain.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductUseCase {

    private final ProductRepository productRepository;

    public Result<Unit> saveProduct(ProductCreateDTO productDTO){
        try{

            var product = new Product();

            product.setTypeProduct(productDTO.getTypeProduct());
            product.setProductName(productDTO.getProductName());
            product.setPrice(productDTO.getPrice());
            product.setStock(productDTO.getStock());
            product.setContainIVA(productDTO.isContainIVA());
            product.calculateIVA();

            productRepository.saveProduct(product);

            return Result.Success();
        }
        catch(Exception e){
            return Result.Failure(e.getMessage());
        }
    }

    public Result<Product> getProductById(UUID idProduct){
        try{
            var productFind = productRepository.getProductById(idProduct);
            if (productFind == null){
                return Result.Failure("Producto de id " + idProduct + " no encontrado.");
            }
            return Result.Success(productFind);
        }
        catch(Exception e){
            return Result.Failure(e.getMessage());
        }
    }

    public Result<List<Product>> getAllProducts(){
        try {
            var  products = productRepository.getAllProducts();
            if (products.isEmpty()){
                return Result.Failure("No hay productos registrados.");
            }
            return Result.Success(products);
        }
        catch(Exception e){
            return Result.Failure(e.getMessage());
        }
    }

    public Result<Product> updateProduct(UUID idProduct, ProductCreateDTO productDTO){
        try{
            var productUpdate = productRepository.getProductById(idProduct);

            if (productUpdate == null){
                return Result.Failure("Producto de id " + idProduct + " no encontrado.");
            }

            productUpdate.setTypeProduct(productDTO.getTypeProduct());
            productUpdate.setProductName(productDTO.getProductName());
            productUpdate.setPrice(productDTO.getPrice());
            productUpdate.setStock(productDTO.getStock());
            productUpdate.setContainIVA(productDTO.isContainIVA());
            productUpdate.calculateIVA();

            productRepository.updateProduct(productUpdate);

            return Result.Success(productUpdate);
        }
        catch(Exception e){
            return Result.Failure(e.getMessage());
        }
    }

    public Result<Unit> deleteProduct(UUID idProduct){
        try{
            var productDelete = productRepository.getProductById(idProduct);
            if (productDelete == null){
                return Result.Failure("Producto de id " + idProduct + " no encontrado.");
            }
            productRepository.deleteProduct(idProduct);

            return Result.Success();
        }
        catch(Exception e){
            return Result.Failure(e.getMessage());
        }
    }


}
