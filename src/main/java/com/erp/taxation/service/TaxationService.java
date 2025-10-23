package com.erp.taxation.service;

import com.erp.taxation.model.*;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

import java.time.LocalDate; // <-- Import Date type

/**
 * Service interface for handling all taxation business logic.
 * Its methods will closely match the API contract.
 */
public interface TaxationService {

    // FIX: Return type is now PagedTaxRateResponse
    Mono<PagedTaxRateResponse> getAllTaxRates(Integer page, Integer size);
    
    Mono<TaxRateDto> createTaxRate(Mono<TaxRateDto> taxRateDtoMono);
    
    Mono<TaxRateDto> getTaxRateById(Long id);
    
    Mono<TaxRateDto> updateTaxRate(Long id, Mono<TaxRateDto> taxRateDtoMono);
    
    Mono<Void> deleteTaxRate(Long id);
    
    Flux<JurisdictionDto> listJurisdictions();
    
    Mono<JurisdictionDto> createJurisdiction(Mono<JurisdictionDto> jurisdictionDtoMono);
    
    Mono<JurisdictionDto> getJurisdictionById(Long id);
    
    Mono<TaxCalculationResponseDto> calculateTax(Mono<TaxCalculationRequestDto> requestDtoMono);
    
    Mono<TaxReturnDto> generateReturn(Mono<TaxReturnRequest> requestDtoMono);
    
    // FIX: Parameter type changed from String to Long
    Mono<TaxReturnDto> getReturnById(Long returnId);
    
    // FIX: Parameter type changed from String to Long
    Mono<SubmitResponse> submitReturn(Long returnId, Mono<SubmitReturnRequest> requestDtoMono);
    
    // FIX: Parameters changed from (String period)
    Mono<ItcSummary> getItcSummary(LocalDate periodStart, LocalDate periodEnd);
}

