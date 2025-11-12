package com.nimbleways.springboilerplate.web.exceptions;

import java.time.LocalDateTime;

public record RestError(
        int status,
        String message,
        LocalDateTime timestamp
) {}
