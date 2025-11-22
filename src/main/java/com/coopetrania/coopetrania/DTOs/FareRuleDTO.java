package com.coopetrania.coopetrania.DTOs;

import java.io.Serializable;

public class FareRuleDTO {
    public record FareRuleResponse(Long id, String fromStopName, String toStopName, Double basePrice) implements Serializable {}
    public record FareRuleUpdate(Long id, Double basePrice) implements Serializable{}
}
