package com.erp.taxation.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

/**
 * Entity representing the tax_jurisdictions table.
 * This is the complete version with all fields.
 */
@Data
@Table("tax_jurisdictions")
public class Jurisdiction {

    @Id
    private Long id;

    private String country;
    
    private String state;
    
    private String city;
    
    // FIX: Added this field
    private String postalCodes; // Stored as comma-separated string

    // FIX: Added this field
    private LocalDate effectiveFrom;

    // FIX: Added this field
    private LocalDate effectiveTo;
}

