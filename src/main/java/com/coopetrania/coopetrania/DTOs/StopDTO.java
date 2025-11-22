package com.coopetrania.coopetrania.DTOs;

import java.io.Serializable;

public class StopDTO {
    public record StopCreateRequest(String name, Integer order, String lat, String lng) implements Serializable {}
    public record StopResponse(Long id, String name, Integer order, String lat, String lng) implements Serializable{}
}
