package com.coopetrania.coopetrania.DTOs;

import java.io.Serializable;

public class BusDTO {
    public record BusCreateRequest(String plate, String capacity, String amenities) implements Serializable{}
    public record BusResponse(Long id, String plate, String capacity, String amenities) implements Serializable{}
}
