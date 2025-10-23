package com.erp.taxation.repository;

import com.erp.taxation.entity.Jurisdiction;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface JurisdictionRepository extends R2dbcRepository<Jurisdiction, Long> {
    // R2dbcRepository gives us save(), findById(), findAll(), etc. for free
    // We can add custom queries here later, e.g.:
    // Mono<Jurisdiction> findByCountryAndStateAndCity(String country, String state, String city);
}
