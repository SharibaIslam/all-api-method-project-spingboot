package com.example.npSpringNew.service;

import com.example.npSpringNew.entity.Offer;

import java.util.List;

public interface OfferService {
    public Offer offerAdd(Offer offer);
     List<Offer> getOfferByLocation(String location);

    List<Offer> getOfferByRestaurant(String name);

    List<Offer> getAllOffer();

    List<Offer> getOfferByLocationList(String location);

    List<Offer> getOfferById(int id);

    public Offer offerUpdate(Offer offer);

    public List<Offer> offerItems(String items);
}
