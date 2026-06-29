package edwardramirez.infrastructure.adapters.product;

import edwardramirez.domain.entities.Offer;

public class OfferMapper {

    public static Offer toDomain(OfferEntity offer) {
        Offer offerDomain = new Offer();

        offerDomain.setId(offer.getId());
        offerDomain.setProductId(offer.getProduct().getId());
        offerDomain.setQuantity(offer.getQuantity());
        offerDomain.calculateDiscount();

        return offerDomain;
    }

    public static OfferEntity toEntityJPA(Offer offerDomain) {
        OfferEntity offerEntity = new OfferEntity();

        offerEntity.setId(offerDomain.getId());
        offerEntity.setQuantity(offerDomain.getQuantity());
        offerEntity.setDiscount(offerDomain.getDiscount());

        return offerEntity;
    }
}
