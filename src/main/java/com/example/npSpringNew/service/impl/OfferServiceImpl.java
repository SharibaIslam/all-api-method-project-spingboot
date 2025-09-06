package com.example.npSpringNew.service.impl;

import com.example.npSpringNew.entity.Offer;
import com.example.npSpringNew.repositories.GetOfferRepo;
import com.example.npSpringNew.service.OfferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OfferServiceImpl implements OfferService {

    @Autowired
    private GetOfferRepo getOfferRepo;


    @Override
    public Offer offerAdd(Offer offer) {
        return getOfferRepo.save(offer);
    }

    @Override
    public List<Offer> getOfferByLocation(String location) {
        return getOfferRepo.findBy_location(location);
    }

    @Override
    public List<Offer> getOfferByRestaurant(String name) {
        return getOfferRepo.findBy_res(name);
    }

    @Override
    public List<Offer> getAllOffer() {
        return getOfferRepo.findBy_allOffer();
    }

    @Override
    public List<Offer> getOfferByLocationList(String location) {
        return null;
    }

    @Override
    public List<Offer> getOfferById(int id) {
        return getOfferRepo.findBy_id(id);
    }

    @Override
    public Offer offerUpdate(Offer offer) {
        return getOfferRepo.save(offer);
    }

    @Override
    public List<Offer> offerItems(String items) {
        return getOfferRepo.findBy_items(items);
    }
}
