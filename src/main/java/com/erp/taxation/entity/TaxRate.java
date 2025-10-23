package com.erp.taxation.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

/**
 * Entity for Tax Rates.
 * This file now has all the correct fields.
 */
@Data // <-- This gives us getters, setters, toString, etc.
@Table("tax_rates")
public class TaxRate {

    @Id
    private Long id;

    private String name;
    private String description;
    
    // Use BigDecimal for currency/rates
    private BigDecimal rate; 
    
    // This maps to the 'type' enum in the DTO
    private String type; 
}

