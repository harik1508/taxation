package com.erp.taxation.service;

// FIX: Import the ENTITY, not a 'domain' class
import com.erp.taxation.entity.TaxRate; 
import com.erp.taxation.mapper.TaxRateMapper;
import com.erp.taxation.model.TaxRateDto;
import com.erp.taxation.repository.TaxRateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaxRateService {

    private final TaxRateRepository taxRateRepository;
    private final TaxRateMapper taxRateMapper; // Assumes you have the TaxRateMapper.java file

    /**
     * This is a sample implementation for createTaxRate.
     * We will use this to implement the method in TaxationServiceImpl.
     * @param taxRateDto
     * @return
     */
    public Mono<TaxRateDto> createTaxRate(TaxRateDto taxRateDto) {
        log.info("Creating a new tax rate with name: {}", taxRateDto.getName());
        
        // FIX: Call the correct mapper method, 'toEntity'
        // FIX: The variable 'taxRate' is now the correct 'entity' type
        TaxRate taxRate = taxRateMapper.toEntity(taxRateDto);

        // This will now work, because taxRate is the correct 'entity' type
        return taxRateRepository.save(taxRate)
                .map(taxRateMapper::toDto)
                .doOnSuccess(dto -> log.info("Successfully created tax rate with ID: {}", dto.getId()))
                .doOnError(error -> log.error("Error creating tax rate: {}", error.getMessage()));
    }
}

