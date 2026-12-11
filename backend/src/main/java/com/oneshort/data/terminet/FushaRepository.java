package com.oneshort.data.terminet;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FushaRepository extends JpaRepository<Fusha, Long> {

    List<Fusha> findAllByOrderByQytetiAscEmriAsc();

    List<Fusha> findByAktiveTrueOrderByQytetiAscEmriAsc();
}
