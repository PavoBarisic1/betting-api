package com.projekt1.betting_api.service;

import com.projekt1.betting_api.exception.ResourceNotFoundException;
import com.projekt1.betting_api.model.Sport;
import com.projekt1.betting_api.model.SportskiDogadaj;
import com.projekt1.betting_api.model.Status;
import com.projekt1.betting_api.repository.SportskiDogadajRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SportskiDogadajService {
    private final SportskiDogadajRepository repository;

    public List<SportskiDogadaj> dajSve(){
        return repository.findAll();
    }

    public List<SportskiDogadaj> dajBySport(Sport sport){
        return repository.findBySport(sport);
    }

    public List<SportskiDogadaj> dajByStatus(Status status){
        return repository.findByStatus(status);
    }

    public List<SportskiDogadaj> dajBySportIStatus(Sport sport, Status status){
        return repository.findBySportAndStatus(sport,status);
    }

    public SportskiDogadaj dajById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Dogadaj s id-em " + id + " ne postoji!"));
    }

    public SportskiDogadaj spremi(SportskiDogadaj dogadaj){
        return repository.save(dogadaj);
    }

    public SportskiDogadaj azuriraj(Long id, SportskiDogadaj noviPodaci){
        SportskiDogadaj postojeci = dajById(id);
        postojeci.setNaziv(noviPodaci.getNaziv());
        postojeci.setDatum(noviPodaci.getDatum());
        postojeci.setSport(noviPodaci.getSport());
        postojeci.setStatus(noviPodaci.getStatus());
        return repository.save(postojeci);
    }

    public void obrisi(Long id){
        dajById(id);
        repository.deleteById(id);
    }
}
