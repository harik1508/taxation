package com.erp.taxation.controller;

import com.erp.taxation.api.V1Api;
// FIX: The package is com.erp.taxation.model, NOT com.erp.taxation.api.model
import com.erp.taxation.model.*;
import com.erp.taxation.service.TaxationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux; // <-- FIX: Added the missing import
import reactor.core.publisher.Mono;

import java.time.LocalDate; // Import this for our fixed getItcSummary

/**
 * This is our main controller. It IMPLEMENTS the auto-generated V1Api.
 * Its only job is to delegate all requests to the TaxationService.
 */
@RestController
@RequiredArgsConstructor
public class TaxApiController implements V1Api {

    private final TaxationService taxationService;

    @Override
    public Mono<ResponseEntity<TaxCalculationResponseDto>> calculateTax(
            Mono<TaxCalculationRequestDto> taxCalculationRequestDto, ServerWebExchange exchange) {
        return taxationService.calculateTax(taxCalculationRequestDto)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<TaxRateDto>> createTaxRate(
            Mono<TaxRateDto> taxRateDto, ServerWebExchange exchange) {
        return taxationService.createTaxRate(taxRateDto)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<JurisdictionDto>> createJurisdiction(
            Mono<JurisdictionDto> jurisdictionDto, ServerWebExchange exchange) {
        return taxationService.createJurisdiction(jurisdictionDto)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<Void>> deleteTaxRate(
            Long id, ServerWebExchange exchange) { // param name 'id' from openapi
        return taxationService.deleteTaxRate(id)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<TaxReturnDto>> generateReturn(
            Mono<TaxReturnRequest> taxReturnRequest, ServerWebExchange exchange) {
        return taxationService.generateReturn(taxReturnRequest)
                .map(ResponseEntity::ok);
    }

    // FIX: Return type is PagedTaxRateResponse
    @Override
    public Mono<ResponseEntity<PagedTaxRateResponse>> getAllTaxRates(
            Integer page, Integer size, ServerWebExchange exchange) {
        return taxationService.getAllTaxRates(page, size)
                .map(ResponseEntity::ok);
    }

    // FIX: Params are LocalDate, not String
    @Override
    public Mono<ResponseEntity<ItcSummary>> getItcSummary(
            LocalDate periodStart, LocalDate periodEnd, ServerWebExchange exchange) {
        return taxationService.getItcSummary(periodStart, periodEnd)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<JurisdictionDto>> getJurisdictionById(
            Long id, ServerWebExchange exchange) { // param name 'id' from openapi
        return taxationService.getJurisdictionById(id)
                .map(ResponseEntity::ok);
    }

    // FIX: Param type is Long, not String
    @Override
    public Mono<ResponseEntity<TaxReturnDto>> getReturnById(
            Long returnId, ServerWebExchange exchange) {
        return taxationService.getReturnById(returnId)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<TaxRateDto>> getTaxRateById(
            Long id, ServerWebExchange exchange) { // param name 'id' from openapi
        return taxationService.getTaxRateById(id)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<Flux<JurisdictionDto>>> listJurisdictions(
            ServerWebExchange exchange) {
        // Note: Your openapi.yaml returns a raw Flux, which is fine.
        // We can just return the Flux from the service directly.
        return Mono.just(ResponseEntity.ok(taxationService.listJurisdictions()));
    }

    // FIX: Param type is Long, not String
    @Override
    public Mono<ResponseEntity<SubmitResponse>> submitReturn(
            Long returnId, Mono<SubmitReturnRequest> submitReturnRequest, ServerWebExchange exchange) {
        return taxationService.submitReturn(returnId, submitReturnRequest)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<TaxRateDto>> updateTaxRate(
            Long id, Mono<TaxRateDto> taxRateDto, ServerWebExchange exchange) { // param name 'id' from openapi
        return taxationService.updateTaxRate(id, taxRateDto)
                .map(ResponseEntity::ok);
    }
}

