package com.oneshort.data.terminet;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TerminiRepository extends JpaRepository<Termini, Long> {

    List<Termini> findByGjendjaAndFillimiAfterOrderByFillimiAsc(GjendjaTerminit gjendja, LocalDateTime koha);

    List<Termini> findByOrganizatoriIdOrderByFillimiDesc(Long organizatoriId);

    List<Termini> findAllByOrderByFillimiDesc();

    List<Termini> findByFushaIdAndFillimiBetweenAndGjendjaNot(Long fushaId, LocalDateTime nga,
                                                              LocalDateTime deri, GjendjaTerminit gjendja);

    boolean existsByFushaIdAndFillimiAndGjendjaNot(Long fushaId, LocalDateTime fillimi, GjendjaTerminit gjendja);

    List<Termini> findByFillimiBeforeAndGjendjaIn(LocalDateTime koha, List<GjendjaTerminit> gjendjet);

    List<Termini> findByFillimiBetweenAndGjendjaIn(LocalDateTime nga, LocalDateTime deri,
                                                   List<GjendjaTerminit> gjendjet);
}
