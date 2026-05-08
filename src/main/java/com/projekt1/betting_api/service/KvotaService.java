package com.projekt1.betting_api.service;

import com.projekt1.betting_api.exception.ResourceNotFoundException;
import com.projekt1.betting_api.model.Kvota;
import com.projekt1.betting_api.repository.KvotaRepository;
import com.projekt1.betting_api.repository.SportskiDogadajRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KvotaService {

    private final KvotaRepository kvotaRepository;
    private final SportskiDogadajRepository dogadajRepository;

    public List<Kvota> dajKvoteZaDogadaj(Long dogadajId) {
        if (!dogadajRepository.existsById(dogadajId)) {
            throw new ResourceNotFoundException(
                    "Događaj s id-em " + dogadajId + " ne postoji");
        }
        return kvotaRepository.findByDogadajId(dogadajId);
    }

    public Kvota dodajKvotu(Long dogadajId, Kvota kvota) {
        dogadajRepository.findById(dogadajId)
                .map(dogadaj -> {
                    kvota.setDogadaj(dogadaj);
                    return kvotaRepository.save(kvota);
                })
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Događaj s id-em " + dogadajId + " ne postoji"));
        return kvotaRepository.save(kvota);
    }

    public void obrisiKvotu(Long id) {
        if (!kvotaRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Kvota s id-em " + id + " ne postoji");
        }
        kvotaRepository.deleteById(id);
    }
}
