package edwardramirez.infrastructure.entrypoints.product;

import edwardramirez.application.result.Result;
import edwardramirez.application.result.Unit;
import edwardramirez.application.usecase.product.ProductCreateDTO;
import edwardramirez.application.usecase.product.ProductUseCase;
import edwardramirez.domain.entities.Product;
import edwardramirez.domain.repositories.ProductRepository;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/products")
public class ProductApiRest {

    private final ProductUseCase productUseCase;

    @Operation(
            summary = "Crear producto",
            description = "Registremos un nuevo producto en el sistema"
    )
    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody ProductCreateDTO product) {
        var response = productUseCase.saveProduct(product);

        if (!response.isSuccess()) {
            return ResponseEntity.badRequest().body(response.getErrors());
        }

        return ResponseEntity.created(URI.create("/client/id")).body("Producto creado correctamente");
    }

    @Operation(
            summary = "Buscar producto por ID",
            description = "Retorna/Llama un producto usando su UUID"
    )
    @GetMapping("/{id}")
    public Result<Product> getProductById(@PathVariable UUID id) {
        return productUseCase.getProductById(id);
    }

    @Operation(
            summary = "Consultar todos los producto registrados",
            description = "Retorna/Mira todos los productos del sistema"
    )
    @GetMapping
    public Result<List<Product>> getAllProducts() {
        return productUseCase.getAllProducts();
    }



    @Operation(
            summary = "Anular producto por ID",
            description = "Suprime un producto del sistema usando su UUID"
    )
    @DeleteMapping("/{id}")
    public Result<Unit> deleteProductById(@PathVariable UUID id) {
        return productUseCase.deleteProduct(id);
    }
}
