package com.example.npSpringNew.ResponseDAO;

import com.example.npSpringNew.entity.Offer;

import java.util.List;

public class OfferGetByLocationDao {

    public OfferGetByLocationDao(List<Offer> offers) {
        this.offers = offers;
    }

    public List<Offer> getOffers() {
        return offers;
    }

    public void setOffers(List<Offer> offers) {
        this.offers = offers;
    }

    private List<Offer> offers;
}
