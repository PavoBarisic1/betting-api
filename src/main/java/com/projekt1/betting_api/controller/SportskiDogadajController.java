package com.projekt1.betting_api.controller;

import com.projekt1.betting_api.model.Sport;
import com.projekt1.betting_api.model.SportskiDogadaj;
import com.projekt1.betting_api.model.Status;
import com.projekt1.betting_api.service.SportskiDogadajService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;

@RestController
@RequestMapping("/api/dogadaji")
@RequiredArgsConstructor
@Tag(name = "Sportski događaji", description = "Upravljanje sportskim događajima")
public class SportskiDogadajController {

    private final SportskiDogadajService service;

    @GetMapping
    public List<SportskiDogadaj> dajSve(
            @RequestParam(required = false) Sport sport,
            @RequestParam(required = false) Status status) {
        if (sport != null && status != null) {
            return service.dajBySportIStatus(sport, status);
        } else if (sport != null){
            return service.dajBySport(sport);
        } else if (status != null) {
            return service.dajByStatus(status);
        }
        return service.dajSve();
    }

    @GetMapping("/id")
    public SportskiDogadaj dajById(@PathVariable Long id) {
        return service.dajById(id);
    }

    @PostMapping
    public ResponseEntity<SportskiDogadaj> dodaj(@Valid @RequestBody SportskiDogadaj dogadaj) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.spremi(dogadaj));
    }

    @PutMapping("/{id}")
    public SportskiDogadaj azuriraj(@PathVariable Long id,
                                    @Valid @RequestBody SportskiDogadaj dogadaj) {
        return service.azuriraj(id, dogadaj);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> obrisi(@PathVariable Long id) {
        service.obrisi(id);
        return ResponseEntity.noContent().build();
    }
}
