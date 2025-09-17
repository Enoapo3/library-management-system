package com.turkcell.intro.web.core.exception.detail;

import java.time.LocalDateTime;


public class ExceptionDetails
{

    private String message;

    private LocalDateTime timestamp;

    public ExceptionDetails(String message) {
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}