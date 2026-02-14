package com.Practice.App.Exception;

public class StateCodeNotFoundException extends RuntimeException{

    public StateCodeNotFoundException() {
        super();
    }

    public StateCodeNotFoundException(String message) {
        super(message);
    }

}
