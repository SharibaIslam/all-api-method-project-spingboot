package com.example.npSpringNew.controller;


import com.example.npSpringNew.ResponseDAO.OfferGetByLocationDao;
import com.example.npSpringNew.entity.Contact;
import com.example.npSpringNew.entity.Offer;
import com.example.npSpringNew.service.ContactService;
import com.example.npSpringNew.service.OfferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.NoSuchAlgorithmException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3030") // Allow CORS for this controller
public class OfferController {

    @Autowired
    private OfferService offerService;

    @Autowired
    ContactService contactService;


    @RequestMapping(method = RequestMethod.POST, value = "/api/v1/offer/add", produces = "application/json", consumes = "application/json")
    public Offer saveUserLoginInfo(@RequestBody Offer saveAddOfferInfoDTO) throws NoSuchAlgorithmException {
        return offerService.offerAdd(saveAddOfferInfoDTO);
    }

    @RequestMapping(method = RequestMethod.GET,value = "/get/by/location",produces = "application/json")
    public ResponseEntity<OfferGetByLocationDao> getByLocation(@RequestParam(value = "loc",required = true)String location){
        List<Offer> offers=offerService.getOfferByLocation(location);
        OfferGetByLocationDao offerGetByLocationDao=new OfferGetByLocationDao(offers);
        return ResponseEntity.ok(offerGetByLocationDao);
    }

    @RequestMapping(method = RequestMethod.GET,value = "/get/by/restaurant",produces = "application/json")
    public ResponseEntity<OfferGetByLocationDao> getByRestaurant(@RequestParam(value = "name",required = true)String name){
        List<Offer> offers=offerService.getOfferByRestaurant(name);
        OfferGetByLocationDao offerGetByLocationDao=new OfferGetByLocationDao(offers);
        return ResponseEntity.ok(offerGetByLocationDao);
    }

    @RequestMapping(method = RequestMethod.GET,value = "/get/all/offer",produces = "application/json")
    public List<Offer> getByAllOffer(){
        return offerService.getAllOffer();
    }

    @RequestMapping(method = RequestMethod.GET,value = "/get/by/id",produces = "application/json")
    public ResponseEntity<OfferGetByLocationDao> getByAllOfferById(@RequestParam(value = "id",required = true)int id){
        List<Offer> offers=offerService.getOfferById(id);
        OfferGetByLocationDao offerGetByLocationDao=new OfferGetByLocationDao(offers);
        return ResponseEntity.ok(offerGetByLocationDao);
    }

    @RequestMapping(method = RequestMethod.PUT, value = "/api/v1/offer/update", produces = "application/json", consumes = "application/json")
    public Offer updateUserLoginInfo(@RequestBody Offer saveAddOfferInfoDTO) throws NoSuchAlgorithmException {
        return offerService.offerUpdate(saveAddOfferInfoDTO);
    }

    @RequestMapping(method = RequestMethod.GET,value = "/get/by/items",produces = "application/json")
    public ResponseEntity<OfferGetByLocationDao> getByItem(@RequestParam(value = "items",required = true)String items){
        List<Offer> offers=offerService.offerItems(items);
        OfferGetByLocationDao offerGetByLocationDao=new OfferGetByLocationDao(offers);
        return ResponseEntity.ok(offerGetByLocationDao);
    }

    @RequestMapping(method = RequestMethod.POST, value = "/api/v1/contact/us/comment", produces = "application/json", consumes = "application/json")
    public Contact saveUserComment(@RequestBody Contact contact) throws NoSuchAlgorithmException {
        return contactService.saveComment(contact);
    }

}
