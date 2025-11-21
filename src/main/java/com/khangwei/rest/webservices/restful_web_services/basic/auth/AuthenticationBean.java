package com.khangwei.rest.webservices.restful_web_services.basic.auth;

public class AuthenticationBean {
    public String message;

    public AuthenticationBean(String message) {
        this.message = message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return String.format("AuthenticationBean [message=%s]", message);
    }
}
