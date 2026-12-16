package com.oneshort.presentation.njoftimet;

import com.oneshort.business.njoftimet.NjoftimiDto;
import com.oneshort.business.njoftimet.NjoftimiService;
import com.oneshort.presentation.perbashket.Sesioni;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import java.util.List;

@RestController
@RequestMapping("/api/njoftimet")
public class NjoftimiController {

    private final NjoftimiService njoftimiService;

    public NjoftimiController(NjoftimiService njoftimiService) {
        this.njoftimiService = njoftimiService;
    }

    @GetMapping
    public List<NjoftimiDto> njoftimet(@SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        return njoftimiService.njoftimetEMia(perdoruesiId);
    }

    @GetMapping("/palexuara")
    public long numriIPalexuarave(@SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        return njoftimiService.numriIPalexuarave(perdoruesiId);
    }

    @PutMapping("/{id}/lexo")
    public void lexo(@PathVariable("id") Long id,
                     @SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        njoftimiService.lexo(id, perdoruesiId);
    }

    @PutMapping("/lexo-te-gjitha")
    public void lexoTeGjitha(@SessionAttribute(Sesioni.PERDORUESI_ID) Long perdoruesiId) {
        njoftimiService.lexoTeGjitha(perdoruesiId);
    }
}
