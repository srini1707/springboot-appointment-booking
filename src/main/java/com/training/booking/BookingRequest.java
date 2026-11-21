package com.training.booking;
import jakarta.validation.constraints.*;import java.time.*;
public record BookingRequest(@NotNull @Positive Long providerId,@NotNull @Positive Long customerId,@NotNull Instant startAt,@NotNull Instant endAt){}
