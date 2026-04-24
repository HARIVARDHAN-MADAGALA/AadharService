package com.example.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AadharDto {


    private Long id;

    @NotBlank
    private String name;

    @NotNull
    private Long AadharNumber;

    public AadharDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAadharNumber() {
        return AadharNumber;
    }

    public void setAadharNumber(Long aadharNumber) {
        AadharNumber = aadharNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private AadharDto(Builder builder){

        this.id = builder.id;
        this.name = builder.name;
        this.AadharNumber = builder.AadharNumber;
    }

    public static class Builder{

        private Long id;

        @NotBlank
        private String name;

        @NotNull
        private Long AadharNumber;

        public Builder(){
        }

        public Builder setId(Long id) {
            this.id = id;
            return this;
        }

        public Builder setAadharNumber(Long aadharNumber) {
            AadharNumber = aadharNumber;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public AadharDto Build(){
            return new AadharDto(this);
        }
    }
}
