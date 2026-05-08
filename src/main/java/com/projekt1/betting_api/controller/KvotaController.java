package com.projekt1.betting_api.controller;

import com.projekt1.betting_api.model.Kvota;
import com.projekt1.betting_api.service.KvotaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dogadaji")
@RequiredArgsConstructor
public class KvotaController {
    private final KvotaService service;

    @GetMapping("/{dogadajId}/kvote")
    public List<Kvota> dajKvote(@PathVariable Long dogadajId) {
        return service.dajKvoteZaDogadaj(dogadajId);
    }

    @PostMapping("/{dogadajId}/kvote")
    public ResponseEntity<Kvota> dodajKvotu(@PathVariable Long dogadajId,
                                            @Valid @RequestBody Kvota kvota) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.dodajKvotu(dogadajId, kvota));
    }

    @DeleteMapping("/kvote/{id}")
    public ResponseEntity<Void> obrisiKvotu(@PathVariable Long id) {
        service.obrisiKvotu(id);
        return ResponseEntity.noContent().build();
    }
}
