package com.example.arimayi.entities;

import com.example.arimayi.enums.TauxTVA;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LigneFacture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String description;
    @NotNull
    @Positive
    private Integer quantite;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal prixUnitaireHT;
    @NotNull
    @Enumerated(EnumType.STRING)
    private TauxTVA tauxTVA;
    @ManyToOne
    @JsonIgnore
    private Facture facture;

}
