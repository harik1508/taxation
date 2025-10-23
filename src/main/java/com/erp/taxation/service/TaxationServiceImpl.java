package com.erp.taxation.service;

import com.erp.taxation.entity.TaxRate; // Import the entity
import com.erp.taxation.mapper.JurisdictionMapper; // Import the mapper
import com.erp.taxation.mapper.TaxRateMapper; // Import the mapper
import com.erp.taxation.model.*;
import com.erp.taxation.repository.JurisdictionRepository;
import com.erp.taxation.repository.TaxRateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.Collections;

/**
 * Implementation of the TaxationService.
 * This is where all the real work happens.
 */
@Service
@RequiredArgsConstructor // <-- This automatically injects all final fields
@Slf4j
public class TaxationServiceImpl implements TaxationService {

    // These are now injected by @RequiredArgsConstructor
    private final TaxRateRepository taxRateRepository;
    private final JurisdictionRepository jurisdictionRepository;
    private final TaxRateMapper taxRateMapper;
    private final JurisdictionMapper jurisdictionMapper;

    // --- Helper for stubbing ---
    private <T> Mono<T> notImplemented() {
        return Mono.error(new UnsupportedOperationException("This feature is not yet implemented."));
    }
    
    // --- Implement all methods from the interface ---

    @Override
    public Mono<PagedTaxRateResponse> getAllTaxRates(Integer page, Integer size) {
        log.info("Fetching all tax rates. Page: {}, Size: {}", page, size);
        // We will add real logic here. For now, return an empty page.
        PagedTaxRateResponse emptyPage = new PagedTaxRateResponse();
        emptyPage.setContent(Collections.emptyList());
        emptyPage.setPage(page);
        emptyPage.setSize(size);
        emptyPage.setTotalElements(0); // FIX: Was 0L, now 0 (int)
        emptyPage.setTotalPages(0);
        return Mono.just(emptyPage);
    }

    // --- THIS IS OUR NEWLY IMPLEMENTED METHOD ---
    @Override
    public Mono<TaxRateDto> createTaxRate(Mono<TaxRateDto> taxRateDtoMono) {
        log.info("Creating new tax rate");
        // This reactive chain does the following:
        // 1. Takes the incoming Mono<TaxRateDto>
        // 2. Maps the DTO to an Entity using our mapper
        // 3. Saves the Entity to the database using our repository
        // 4. Maps the saved Entity (which now has an ID) back to a DTO
        return taxRateDtoMono
                .map(taxRateMapper::toEntity) // Convert DTO -> Entity
                .flatMap(taxRateRepository::save) // Save Entity -> returns Mono<Entity>
                .map(taxRateMapper::toDto) // Convert Entity -> DTO
                .doOnSuccess(dto -> log.info("Successfully created tax rate with ID: {}", dto.getId()))
                .doOnError(error -> log.error("Error creating tax rate: {}", error.getMessage()));
    }

    @Override
    public Mono<TaxRateDto> getTaxRateById(Long id) {
        log.info("Getting tax rate by id: {}", id);
        return notImplemented();
    }

    @Override
    public Mono<TaxRateDto> updateTaxRate(Long id, Mono<TaxRateDto> taxRateDtoMono) {
        log.info("Updating tax rate by id: {}", id);
        return notImplemented();
    }

    @Override
    public Mono<Void> deleteTaxRate(Long id) {
        log.info("Deleting tax rate by id: {}", id);
        return notImplemented();
    }

    @Override
    public Flux<JurisdictionDto> listJurisdictions() {
        log.info("Listing all jurisdictions");
        // Let's implement this one too!
        return jurisdictionRepository.findAll() // Fetch all from DB
                .map(jurisdictionMapper::toDto); // Convert each Entity to a DTO
    }

    @Override
    public Mono<JurisdictionDto> createJurisdiction(Mono<JurisdictionDto> jurisdictionDtoMono) {
        log.info("Creating new jurisdiction");
        // And this one!
        return jurisdictionDtoMono
                .map(jurisdictionMapper::toEntity)
                .flatMap(jurisdictionRepository::save)
                .map(jurisdictionMapper::toDto)
                .doOnSuccess(dto -> log.info("Successfully created jurisdiction with ID: {}", dto.getId()));
    }

    @Override
    public Mono<JurisdictionDto> getJurisdictionById(Long id) {
        log.info("Getting jurisdiction by id: {}", id);
        return notImplemented();
    }

    @Override
    public Mono<TaxCalculationResponseDto> calculateTax(Mono<TaxCalculationRequestDto> requestDtoMono) {
        log.info("Calculating tax");
        return notImplemented();
    }

    @Override
    public Mono<TaxReturnDto> generateReturn(Mono<TaxReturnRequest> requestDtoMono) {
        log.info("Generating tax return");
        return notImplemented();
    }

    @Override
    public Mono<TaxReturnDto> getReturnById(Long returnId) {
        log.info("Getting return by id: {}", returnId);
        return notImplemented();
    }

    @Override
    public Mono<SubmitResponse> submitReturn(Long returnId, Mono<SubmitReturnRequest> requestDtoMono) {
        log.info("Submitting return for id: {}", returnId);
        return notImplemented();
    }

    @Override
    public Mono<ItcSummary> getItcSummary(LocalDate periodStart, LocalDate periodEnd) {
        log.info("Getting ITC summary for period: {} to {}", periodStart, periodEnd);
        return notImplemented();
    }
}

