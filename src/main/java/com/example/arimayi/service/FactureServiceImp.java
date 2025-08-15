package com.example.arimayi.service;

import com.example.arimayi.dtos.FactureDto;
import com.example.arimayi.entities.Client;
import com.example.arimayi.entities.Facture;
import com.example.arimayi.entities.LigneFacture;
import com.example.arimayi.exception.InvalidFactureException;
import com.example.arimayi.exception.ClientNotFoundException;
import com.example.arimayi.repositories.ClientRepository;
import com.example.arimayi.repositories.FactureRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class FactureServiceImp implements FactureService {

    private  FactureRepository factureRepository;
    private ClientRepository clientRepository;

    @Override
    public Facture creerFacture(FactureDto factureDto) {
        Client client = clientRepository.findById(factureDto.getClientId())
                .orElseThrow(() -> new ClientNotFoundException());

        if (factureDto.getLigneFactures() == null || factureDto.getLigneFactures().isEmpty()) {
            throw new InvalidFactureException("La facture doit contenir  une ligne");
        }
        Facture facture = new Facture();
        facture.setClient(client);
        facture.setDate(factureDto.getDate());

        // 4. Transformer les DTO en entités LigneFacture
        List<LigneFacture> lignes = factureDto.getLigneFactures().stream().map(ligneDto -> {
            LigneFacture ligne = new LigneFacture();
            ligne.setDescription(ligneDto.getDescription());
            ligne.setQuantite(ligneDto.getQuantite());
            ligne.setPrixUnitaireHT(ligneDto.getPrixUnitaireHT());
            ligne.setTauxTVA(ligneDto.getTauxTVA());
            ligne.setFacture(facture);
            return ligne;
        }).toList();

        BigDecimal totalHT = lignes.stream()
                .map(l -> l.getPrixUnitaireHT().multiply(BigDecimal.valueOf(l.getQuantite())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalTVA = lignes.stream()
                .map(l -> l.getPrixUnitaireHT()
                        .multiply(BigDecimal.valueOf(l.getQuantite()))
                        .multiply(BigDecimal.valueOf(l.getTauxTVA().getValeur()).divide(BigDecimal.valueOf(100))))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        facture.setLignes(lignes);
        facture.setTotalHT(totalHT);
        facture.setTotalTVA(totalTVA);
        facture.setTotalTTC(totalHT.add(totalTVA));

        return factureRepository.save(facture);
    }


    @Override
    public List<Facture> rechercherFactures(String clientNom, LocalDate date) {
        if ((clientNom == null || clientNom.isEmpty()) && date == null) {
            return factureRepository.findAll();
        } else if (clientNom != null && !clientNom.isEmpty() && date != null) {
            return factureRepository.findByClientNomContainsIgnoreCaseAndDate(clientNom, date);
        } else if (clientNom != null && !clientNom.isEmpty()) {
            return factureRepository.findByClientNomContainsIgnoreCase(clientNom);
        } else {
            return factureRepository.findByDate(date);
        }
    }
}
