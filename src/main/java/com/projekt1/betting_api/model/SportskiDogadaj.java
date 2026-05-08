package com.projekt1.betting_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sportski_dogadaj")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SportskiDogadaj {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Naziv ne smije biti prazan!")
    @Column(nullable = false)
    private String naziv;

    @NotNull(message = "Datum je obavezan!")
    @Column(nullable = false)
    private LocalDateTime datum;

    @NotNull(message = "Sport je obavezan!")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Sport sport;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Status status = Status.UPCOMING;


}
