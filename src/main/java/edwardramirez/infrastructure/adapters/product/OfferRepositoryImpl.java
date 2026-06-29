package edwardramirez.infrastructure.adapters.product;

import edwardramirez.domain.entities.Offer;
import edwardramirez.domain.repositories.OfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class OfferRepositoryImpl implements OfferRepository {

    private final JPAOfferRepository offerRepository;
    private final JPAProductRepository productRepository;

    @Override
    public Offer registerOffer(Offer offer) {
        var productEntity = productRepository.getReferenceById(offer.getProductId());

        var offerJPA = OfferMapper.toEntityJPA(offer);
        offerJPA.setProduct(productEntity);

        var result = offerRepository.save(offerJPA);
        return OfferMapper.toDomain(result);
    }

    @Override
    public Offer getOfferById(UUID offerId) {
        Offer offerJPA = offerRepository.findById(offerId).map(OfferMapper::toDomain).orElse(null);
        return offerJPA;
    }

    @Override
    public void deleteOffer(UUID offerId) {
        offerRepository.deleteById(offerId);
    }
}
