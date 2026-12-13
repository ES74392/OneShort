package com.oneshort.data.pjesemarrja;

import com.oneshort.data.terminet.GjendjaTerminit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PjesemarrjaRepository extends JpaRepository<Pjesemarrja, Long> {

    Optional<Pjesemarrja> findByTerminiIdAndLojtariId(Long terminiId, Long lojtariId);

    List<Pjesemarrja> findByTerminiIdAndGjendjaInOrderByDerguarMeAsc(Long terminiId,
                                                                    List<GjendjaPjesemarrjes> gjendjet);

    List<Pjesemarrja> findByLojtariIdOrderByDerguarMeDesc(Long lojtariId);

    long countByLojtariIdAndGjendjaAndTerminiGjendja(Long lojtariId, GjendjaPjesemarrjes gjendja,
                                                     GjendjaTerminit gjendjaTerminit);

    long countByLojtariIdAndMungoiTrue(Long lojtariId);
}
