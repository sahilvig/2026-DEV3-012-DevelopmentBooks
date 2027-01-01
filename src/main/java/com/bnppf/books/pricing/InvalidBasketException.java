package com.bnppf.books.pricing;

public class InvalidBasketException extends IllegalArgumentException {

    public InvalidBasketException(String message) {
        super(message);
    }
}
