package com.example.npSpringNew.controller;

import com.example.npSpringNew.service.ReadOTPService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static jdk.nashorn.internal.runtime.regexp.joni.Config.log;

@SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
@RestController
public class RestEndpointsController {

    @Autowired
    private ReadOTPService readOTPService;
    private Object List;


    @RequestMapping(method = RequestMethod.GET,value = "/get/otp",produces = "application/json")
    public ResponseEntity<String> getMobileWiseOTP(@RequestParam(value = "wallet",required = true)String wallet){
        String otp =readOTPService.findBy_mobile(wallet);
        return otp !=null ? ResponseEntity.ok(otp) : ResponseEntity.noContent().build();
    }

}
