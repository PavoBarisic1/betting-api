package com.projekt1.betting_api.repository;

import com.projekt1.betting_api.model.Sport;
import com.projekt1.betting_api.model.SportskiDogadaj;
import com.projekt1.betting_api.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SportskiDogadajRepository extends JpaRepository<SportskiDogadaj, Long> {

    List<SportskiDogadaj> findBySport(Sport sport);
    List<SportskiDogadaj> findByStatus(Status status);
    List<SportskiDogadaj> findBySportAndStatus(Sport sport, Status status);


}
