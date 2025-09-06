package com.example.npSpringNew.service.impl;
import com.example.npSpringNew.repositories.ReadOTPRepository;
import com.example.npSpringNew.service.ReadOTPService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReadOTPServiceImpl implements ReadOTPService {

    @Autowired
    
    private ReadOTPRepository readOTPRepository;


    @Override
    public String findBy_mobile(String wallet) {
        return readOTPRepository.findBy_mobile(wallet);
    }


}
