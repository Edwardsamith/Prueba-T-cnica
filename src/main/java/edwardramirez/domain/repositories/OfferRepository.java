package edwardramirez.domain.repositories;

import edwardramirez.domain.entities.Offer;

import java.util.UUID;

public interface OfferRepository {

    Offer registerOffer(Offer offer);
    Offer getOfferById(UUID offerId);
    void deleteOffer(UUID offerId);
}
