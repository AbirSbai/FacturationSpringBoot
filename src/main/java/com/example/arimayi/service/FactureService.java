package com.example.arimayi.service;

import com.example.arimayi.dtos.FactureDto;
import com.example.arimayi.entities.Facture;

import java.time.LocalDate;
import java.util.List;

public interface FactureService {

    Facture creerFacture(FactureDto factureDto);

    List<Facture> rechercherFactures(String clientNom, LocalDate date);


}
