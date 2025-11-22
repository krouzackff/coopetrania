package com.coopetrania.coopetrania.DTOs;

import java.io.Serializable;

public class SeatDTO {
    public record SeatCreateRequest(Long bus, String number, String type) implements Serializable{}
    public record SeatResponse(Long id, Long bus, String busPlate, String number, String type) implements Serializable{}

}
