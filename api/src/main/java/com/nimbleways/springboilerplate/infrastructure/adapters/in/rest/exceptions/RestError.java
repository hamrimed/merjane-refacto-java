package com.nimbleways.springboilerplate.infrastructure.adapters.in.rest.exceptions;

import java.time.LocalDateTime;

public record RestError(
        int status,
        String message,
        LocalDateTime timestamp
) {}
