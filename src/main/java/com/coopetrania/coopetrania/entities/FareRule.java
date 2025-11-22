package com.coopetrania.coopetrania.entities;

import com.coopetrania.coopetrania.utilities.DynamicPricing;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "fare_rules")
public class FareRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "route_id")
    private Route route;

    @ManyToOne
    @JoinColumn(name = "from_stop_id")
    private Stop fromStop;

    @ManyToOne
    @JoinColumn(name = "to_stop_id")
    private Stop toStop;

    @Column(name = "base_price")
    private Double basePrice;

//    @Column(name = "discounts", columnDefinition = "JSON")
//    private String discounts;

    @Enumerated(EnumType.STRING)
    @Column(name = "dynamic_pricing")
    private DynamicPricing dynamicPricing;
}