package com.oneshort.business.njoftimet;

import com.oneshort.business.perbashket.NdalohetException;
import com.oneshort.business.perbashket.NukUGjetException;
import com.oneshort.data.njoftimet.Njoftimi;
import com.oneshort.data.njoftimet.NjoftimiRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NjoftimiService {

    private final NjoftimiRepository njoftimiRepository;

    public NjoftimiService(NjoftimiRepository njoftimiRepository) {
        this.njoftimiRepository = njoftimiRepository;
    }

    public List<NjoftimiDto> njoftimetEMia(Long perdoruesiId) {
        return njoftimiRepository.findTop50ByMarresiIdOrderByKrijuarMeDesc(perdoruesiId)
                .stream().map(NjoftimiDto::nga).toList();
    }

    public long numriIPalexuarave(Long perdoruesiId) {
        return njoftimiRepository.countByMarresiIdAndLexuarFalse(perdoruesiId);
    }

    @Transactional
    public void lexo(Long id, Long perdoruesiId) {
        Njoftimi njoftimi = njoftimiRepository.findById(id)
                .orElseThrow(() -> new NukUGjetException("Njoftimi nuk u gjet."));
        if (!njoftimi.getMarresiId().equals(perdoruesiId)) {
            throw new NdalohetException("Ky njoftim nuk është i yti.");
        }
        njoftimi.lexo();
        njoftimiRepository.save(njoftimi);
    }

    @Transactional
    public void lexoTeGjitha(Long perdoruesiId) {
        for (Njoftimi njoftimi : njoftimiRepository.findByMarresiIdAndLexuarFalse(perdoruesiId)) {
            njoftimi.lexo();
            njoftimiRepository.save(njoftimi);
        }
    }
}
