package com.example.service;

import com.example.dto.AadharDto;
import com.example.entity.AadharEntity;
import com.example.repository.AadharRepository;
import org.springframework.stereotype.Service;

@Service
public class AadharService {

    private final AadharRepository aadharRepository;

    public AadharService(AadharRepository aadharRepository){
        this.aadharRepository = aadharRepository;
    }

    // get Aadhardetails by Name

    public AadharDto getAadharByName(String name){

       AadharEntity aadharEntity =  aadharRepository.findByName(name)
               .orElseThrow(() -> new RuntimeException(" Student Not Found"));

       return  new AadharDto.Builder()
               .setId(aadharEntity.getId())
               .setName(aadharEntity.getName())
               .setAadharNumber(aadharEntity.getAadharNumber())
               .Build();
    }
}
