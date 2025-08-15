package com.example.arimayi.restController;

import com.example.arimayi.dtos.FactureDto;
import com.example.arimayi.entities.Client;
import com.example.arimayi.entities.Facture;
import com.example.arimayi.service.FactureService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/facture")
public class RestControllerFacture {
    private FactureService factureService;

    @PostMapping("/add")
    public Facture ajoutFacture(@RequestBody FactureDto factureDto){
        return factureService.creerFacture(factureDto);
    }

    @GetMapping("/find")
    public List<Facture> rechercherFacture(
            @RequestParam(required = false) String client,
            @RequestParam(required = false) String date // format "yyyy-MM-dd"
    ) {
        LocalDate localDate = null;
        if (date != null && !date.isEmpty()) {
            localDate = LocalDate.parse(date);
        }
        return factureService.rechercherFactures(client, localDate);
    }
}

