package com.javatech.exception;

import java.time.Instant;
import java.util.Map;

public record ErrorApi(
        Instant timestamp,
        int status,
        String error,
        String mensaje,
        String ruta,
        Map<String, String> detalles) {
}
