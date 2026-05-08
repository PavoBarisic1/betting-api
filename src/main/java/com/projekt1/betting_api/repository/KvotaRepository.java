package com.projekt1.betting_api.repository;

import com.projekt1.betting_api.model.Kvota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KvotaRepository extends JpaRepository<Kvota, Long> {

    List<Kvota> findByDogadajId(Long dogadajId);

}
