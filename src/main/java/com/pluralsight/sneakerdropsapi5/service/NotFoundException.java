package com.pluralsight.sneakerdropsapi5.service;


public class NotFoundException extends RuntimeException{
    public NotFoundException(String message){
        super(message);
    }
}