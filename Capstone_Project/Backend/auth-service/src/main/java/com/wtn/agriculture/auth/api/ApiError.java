package com.wtn.agriculture.auth.api;

import java.time.Instant;

public record ApiError(Instant timestamp, int status, String error, String message, String path) {
}
