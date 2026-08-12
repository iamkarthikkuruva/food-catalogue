package com.karthik.food.catalogue.exception;

public class RestaurantServiceNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public RestaurantServiceNotFoundException(String message) {
        super(message);
    }
}
