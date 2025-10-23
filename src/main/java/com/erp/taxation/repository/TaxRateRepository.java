package com.erp.taxation.repository;

import com.erp.taxation.entity.TaxRate;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaxRateRepository extends R2dbcRepository<TaxRate, Long> {
    // We'll add custom finders here as needed
}