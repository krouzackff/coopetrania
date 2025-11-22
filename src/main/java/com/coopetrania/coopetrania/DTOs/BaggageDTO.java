package com.coopetrania.coopetrania.DTOs;

import java.io.Serializable;

public class BaggageDTO {
    public record BaggageRequest(Long ticketId, Double weightKg, Double fee, String tagCode) implements Serializable{}
    public record BaggageResponse(Long id, Double weightKg, Double fee, String tagCode) implements Serializable{}
}
