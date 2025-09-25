package br.edu.famapr.AppFamapr.services;

import br.edu.famapr.AppFamapr.model.Periodo;
import br.edu.famapr.AppFamapr.repository.PeriodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class PeriodoService {

    @Autowired
    PeriodoRepository periodoRepository;

    public ResponseEntity<Object> save(Periodo periodo){
        Periodo pe = periodoRepository.save(periodo);
        return ResponseEntity.ok(pe);
    }

}
