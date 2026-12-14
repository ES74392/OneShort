package com.oneshort.data.njoftimet;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NjoftimiRepository extends JpaRepository<Njoftimi, Long> {

    List<Njoftimi> findTop50ByMarresiIdOrderByKrijuarMeDesc(Long marresiId);

    List<Njoftimi> findByMarresiIdAndLexuarFalse(Long marresiId);

    long countByMarresiIdAndLexuarFalse(Long marresiId);

    boolean existsByTerminiIdAndLloji(Long terminiId, LlojiNgjarjes lloji);
}
