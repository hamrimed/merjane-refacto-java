package com.nimbleways.springboilerplate.infrastructure.webservies.exceptions;

import java.time.LocalDateTime;

public record RestError(
        int status,
        String message,
        LocalDateTime timestamp
) {}
