package com.projekt1.betting_api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import java.math.BigDecimal;


@Entity
@Table(name = "kvota")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Kvota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Naziv ne smije biti prazan!")
    @Column(nullable = false)
    private String naziv;

    @NotNull(message = "Vrijednost kvote je obavezna!")
    @Positive(message = "Vrijednost kvote mora biti pozitivan broj!")
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal vrijednost;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dogadaj_id", nullable = false)
    private SportskiDogadaj dogadaj;

}
