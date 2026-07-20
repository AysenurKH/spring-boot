package com.example.demo.rest.exceptions.book;

public class AllFieldsOfRequestBodyEmptyException extends RuntimeException {

    public AllFieldsOfRequestBodyEmptyException (){
        super("At least one field in the request body must have a value.");
    }

}
