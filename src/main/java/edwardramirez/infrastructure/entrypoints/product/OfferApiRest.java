package edwardramirez.infrastructure.entrypoints.product;

import edwardramirez.application.usecase.product.OfferCreateDTO;
import edwardramirez.application.usecase.product.OfferUseCase;
import edwardramirez.domain.entities.Offer;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/offers")
public class OfferApiRest {
    private final OfferUseCase offerUseCase;

    @Operation(
            summary = "Registrar oferta",
            description = "Registremos una nueva oferta en el sistema"
    )
    @PostMapping
    public ResponseEntity<String> registerOffer(@RequestBody OfferCreateDTO offer) {
        offerUseCase.registerOffer(offer);
        return ResponseEntity.ok("Oferta registrada");
    }

    @Operation(
            summary = "Consultar oferta por id",
            description = "Obtenemos una oferta específica a partir de su identificador"
    )
    @GetMapping("/{id}")
    public ResponseEntity<Offer> getOfferById(@PathVariable UUID id) {
        var response = offerUseCase.getOfferById(id);

        if (!response.isSuccess()) {
            // HTTP 404 Not Found si no existe
            return ResponseEntity.notFound().build();
        }

        // HTTP 200 OK con la oferta encontrada
        return ResponseEntity.ok(response.getValue());
    }

    @Operation(
            summary = "Eliminar oferta",
            description = "Anulamos una oferta existente del sistema"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOffer(@PathVariable UUID id) {
        var response = offerUseCase.deleteOffer(id);

        if (!response.isSuccess()) {
            // HTTP 404 Not Found si no existe
            return ResponseEntity.notFound().build();
        }

        // HTTP 204 No Content si se eliminó correctamente
        return ResponseEntity.noContent().build();
    }



}
