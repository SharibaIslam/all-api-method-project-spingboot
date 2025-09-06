package com.example.npSpringNew.entity;


import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name="otp")
public class OTPEntity {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private long id;




    @Column(name = "mobile",nullable = false, length = 11)
    private String _mobile;



    @Column(name = "otp",nullable = false, length = 8)
    private String _otp;


    public String get_mobile() {
        return _mobile;
    }

    public void set_mobile(String _mobile) {
        this._mobile = _mobile;
    }

    public String get_otp() {
        return _otp;
    }

    public void set_otp(String _otp) {
        this._otp = _otp;
    }



}
