package com.example.controller;

import com.example.dto.AadharDto;
import com.example.service.AadharService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/aadhar")
public class AadharController {

    private AadharService aadharService;

    public AadharController(AadharService aadharService){
        this.aadharService = aadharService;
    }

  // get Aadhardetails by Name

    @GetMapping("/name/{name}")
    public ResponseEntity<AadharDto> getAadhardeatailsByName(@Valid @PathVariable String name){
        return ResponseEntity.ok(aadharService.getAadharByName(name));
    }


}
