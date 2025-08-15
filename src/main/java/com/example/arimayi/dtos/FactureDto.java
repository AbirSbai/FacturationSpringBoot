package com.example.arimayi.dtos;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class FactureDto {
    private Long clientId;
    private LocalDate date;
    private List<LigneFactureDto> ligneFactures ;

}
