package com.wtn.agriculture.order.api;import jakarta.validation.constraints.Pattern;public record CheckoutRequest(@Pattern(regexp="SUCCESS|FAILURE")String sandboxOutcome){}
