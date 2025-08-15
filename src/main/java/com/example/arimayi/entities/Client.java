package com.example.arimayi.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @NotEmpty
    private String nom;
    @Email(message = "L'email doit etre valide")
    @NotBlank
    private String email;
    @NotEmpty
    @Pattern(regexp = "\\d{14}", message = "Le numero de siret doit etre composé de 14 chiffres")
    private String siret;
    @NotNull
    private LocalDateTime dateDeCreation;
    @OneToMany(mappedBy = "client",fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Facture> factures;
}
