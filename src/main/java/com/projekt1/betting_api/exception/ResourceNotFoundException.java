package com.projekt1.betting_api.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String poruka){
        super(poruka);
    }
}
