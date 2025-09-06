package com.example.npSpringNew.entity;


import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name="offer")
public class Offer {


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String get_name() {
        return _name;
    }

    public void set_name(String _name) {
        this._name = _name;
    }

    public String get_genre() {
        return _genre;
    }

    public void set_genre(String _genre) {
        this._genre = _genre;
    }

    public String get_location() {
        return _location;
    }

    public void set_location(String _location) {
        this._location = _location;
    }


    public String get_promoCode() {
        return _promoCode;
    }

    public void set_promoCode(String _promoCode) {
        this._promoCode = _promoCode;
    }

    public String get_minPurchaseAmount() {
        return _minPurchaseAmount;
    }

    public void set_minPurchaseAmount(String _minPurchaseAmount) {
        this._minPurchaseAmount = _minPurchaseAmount;
    }

    public String get_duration() {
        return _duration;
    }

    public void set_duration(String _duration) {
        this._duration = _duration;
    }

    public String get_mediaLink() {
        return _mediaLink;
    }

    public void set_mediaLink(String _mediaLink) {
        this._mediaLink = _mediaLink;
    }

    public String get_image() {
        return _image;
    }

    public void set_image(String _image) {
        this._image = _image;
    }

    public String get_allImage() {
        return _allImage;
    }

    public void set_allImage(String _allImage) {
        this._allImage = _allImage;
    }


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private long id;




    @Column(name = "name",nullable = false)
    private String _name;



    @Column(name = "genre",nullable = true)
    private String _genre;

    @Column(name = "location",nullable = true)
    private String _location;

    @Column(name = "offer_item_1",nullable = false)
    private String _offerItem1;

    @Column(name = "offer_item_2",nullable = true)
    private String _offerItem2;

    @Column(name = "offer_item_3",nullable = true)
    private String _offerItem3;

    @Column(name = "offer_item_4",nullable = true)
    private String _offerItem4;

    @Column(name = "offer_item_5",nullable = true)
    private String _offerItem5;

    @Column(name = "offer_percentage_1",nullable = false)
    private String _offerPercentage1;

    @Column(name = "offer_percentage_2",nullable = true)
    private String _offerPercentage2;

    @Column(name = "offer_percentage_3",nullable = true)
    private String _offerPercentage3;

    public String get_offerItem1() {
        return _offerItem1;
    }

    public void set_offerItem1(String _offerItem1) {
        this._offerItem1 = _offerItem1;
    }

    public String get_offerItem2() {
        return _offerItem2;
    }

    public void set_offerItem2(String _offerItem2) {
        this._offerItem2 = _offerItem2;
    }

    public String get_offerItem3() {
        return _offerItem3;
    }

    public void set_offerItem3(String _offerItem3) {
        this._offerItem3 = _offerItem3;
    }

    public String get_offerItem4() {
        return _offerItem4;
    }

    public void set_offerItem4(String _offerItem4) {
        this._offerItem4 = _offerItem4;
    }

    public String get_offerItem5() {
        return _offerItem5;
    }

    public void set_offerItem5(String _offerItem5) {
        this._offerItem5 = _offerItem5;
    }

    public String get_offerPercentage1() {
        return _offerPercentage1;
    }

    public void set_offerPercentage1(String _offerPercentage1) {
        this._offerPercentage1 = _offerPercentage1;
    }

    public String get_offerPercentage2() {
        return _offerPercentage2;
    }

    public void set_offerPercentage2(String _offerPercentage2) {
        this._offerPercentage2 = _offerPercentage2;
    }

    public String get_offerPercentage3() {
        return _offerPercentage3;
    }

    public void set_offerPercentage3(String _offerPercentage3) {
        this._offerPercentage3 = _offerPercentage3;
    }

    public String get_offerPercentage4() {
        return _offerPercentage4;
    }

    public void set_offerPercentage4(String _offerPercentage4) {
        this._offerPercentage4 = _offerPercentage4;
    }

    public String get_offerPercentage5() {
        return _offerPercentage5;
    }

    public void set_offerPercentage5(String _offerPercentage5) {
        this._offerPercentage5 = _offerPercentage5;
    }

    @Column(name = "offer_percentage_4",nullable = true)
    private String _offerPercentage4;

    @Column(name = "offer_percentage_5",nullable = true)
    private String _offerPercentage5;

    @Column(name = "promo_code",nullable = true)
    private String _promoCode;

    @Column(name = "min_purchase_amount",nullable = true)
    private String _minPurchaseAmount;

    @Column(name = "duration",nullable = true)
    private String _duration;

    @Column(name = "media_link",nullable = false)
    private String _mediaLink;

    @Column(name = "image",nullable = false)
    private String _image;

    @Column(name = "all_image",nullable = true)
    private String _allImage;

    public String get_delivery() {
        return _delivery;
    }

    public void set_delivery(String _delivery) {
        this._delivery = _delivery;
    }

    @Column(name = "delivery",nullable = true)
    private String _delivery;


    public String get_description() {
        return _description;
    }

    public void set_description(String _description) {
        this._description = _description;
    }

    @Column(name = "description",nullable = true)
    private String _description;


    public int get_ranking() {
        return _ranking;
    }

    public void set_ranking(int _ranking) {
        this._ranking = _ranking;
    }

    @Column(name = "ranking",nullable = true)
    private int _ranking;


    public String get_map() {
        return _map;
    }

    public void set_map(String _map) {
        this._map = _map;
    }

    @Column(name = "map",nullable = true, length = 900)

    private String _map;






}
