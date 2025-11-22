package com.coopetrania.coopetrania.DTOs;

import java.io.Serializable;

public class SeatHoldDTO {
    public record SeatHoldResponse(Long id, String number, String type, Integer price, Long idOrigen, Long idDestination) implements Serializable{}
}
