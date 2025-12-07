package com.Api_Example_1.exceptions;

public class resourceNotFound extends RuntimeException{
    public resourceNotFound(String msg){
        super (msg);
    }
}
