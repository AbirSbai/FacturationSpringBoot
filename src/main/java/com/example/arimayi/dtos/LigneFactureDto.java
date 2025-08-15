package com.example.arimayi.dtos;

import com.example.arimayi.enums.TauxTVA;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class LigneFactureDto {

    private String description;
    private Integer quantite;
    private BigDecimal prixUnitaireHT;
    private TauxTVA tauxTVA;


}
