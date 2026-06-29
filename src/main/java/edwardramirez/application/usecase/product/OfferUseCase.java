package edwardramirez.application.usecase.product;

import edwardramirez.application.result.Result;
import edwardramirez.application.result.Unit;
import edwardramirez.domain.entities.Offer;
import edwardramirez.domain.repositories.OfferRepository;
import edwardramirez.domain.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OfferUseCase {

    private final OfferRepository offerRepository;
    private final ProductRepository productRepository;

    public Result<Unit> registerOffer(OfferCreateDTO offerDTO) {
        try{
            var product = productRepository.getProductById(offerDTO.getIdProduct());
            if (product == null) {
                return Result.Failure("Producto de id " + offerDTO.getIdProduct() + " no encontrado.");
            }

            var offer = new Offer();

            offer.setProductId(product.getId());
            offer.setQuantity(offerDTO.getQuantity());
            offer.calculateDiscount();

            offerRepository.registerOffer(offer);
            return Result.Success();
        }
        catch(Exception e){
            return Result.Failure(e.getMessage());
        }
    }

    public Result<Offer> getOfferById(UUID id) {
        try{
            var offerFind = offerRepository.getOfferById(id);
            if (offerFind == null) {
                return Result.Failure("La oferta consultada no se encontró");
            }
            return Result.Success(offerFind);
        }
        catch(Exception e){
            return Result.Failure(e.getMessage());
        }
    }

    public Result<Unit> deleteOffer(UUID idOffer) {
        try{
            var offerDelete = offerRepository.getOfferById(idOffer);
            if (offerDelete == null) {
                return Result.Failure("La oferta consultada no existe");
            }
            offerRepository.deleteOffer(idOffer);
            return Result.Success();
        }
        catch (Exception e){
            return Result.Failure(e.getMessage());
        }
    }
}
