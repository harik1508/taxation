package com.erp.taxation.mapper; // <-- FIX: Ensure this package is correct

import com.erp.taxation.entity.Jurisdiction;
import com.erp.taxation.model.JurisdictionDto;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

// FIX: Ensure this class name is correct
@Component
public class JurisdictionMapper {

    public Jurisdiction toEntity(JurisdictionDto dto) {
        if (dto == null) {
            return null;
        }
        Jurisdiction entity = new Jurisdiction();
        entity.setCountry(dto.getCountry());
        entity.setState(dto.getState());
        entity.setCity(dto.getCity());
        entity.setEffectiveFrom(dto.getEffectiveFrom());
        entity.setEffectiveTo(dto.getEffectiveTo());
        
        // Convert List<String> to a single comma-separated String
        if (dto.getPostalCodes() != null) {
            entity.setPostalCodes(String.join(",", dto.getPostalCodes()));
        }
        return entity;
    }

    public JurisdictionDto toDto(Jurisdiction entity) {
        if (entity == null) {
            return null;
        }
        JurisdictionDto dto = new JurisdictionDto();
        dto.setId(entity.getId());
        dto.setCountry(entity.getCountry());
        dto.setState(entity.getState());
        dto.setCity(entity.getCity());
        dto.setEffectiveFrom(entity.getEffectiveFrom());
        dto.setEffectiveTo(entity.getEffectiveTo());

        // Convert comma-separated String back to List<String>
        if (entity.getPostalCodes() != null && !entity.getPostalCodes().isEmpty()) {
            dto.setPostalCodes(java.util.Arrays.asList(entity.getPostalCodes().split(",")));
        }
        return dto;
    }
}

