package com.hung.smart_fruit_inventory.exception.custom;

public class DuplicateResourceException extends RuntimeException{
    public DuplicateResourceException(String message){
        super(message);
    }
}
