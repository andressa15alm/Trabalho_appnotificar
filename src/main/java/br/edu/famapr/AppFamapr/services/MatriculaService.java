package br.edu.famapr.AppFamapr.services;

import br.edu.famapr.AppFamapr.dto.RetPadrao;
import br.edu.famapr.AppFamapr.model.Aluno;
import br.edu.famapr.AppFamapr.model.Disciplina;
import br.edu.famapr.AppFamapr.model.Matricula;
import br.edu.famapr.AppFamapr.repository.AlunoRepository;
import br.edu.famapr.AppFamapr.repository.DisciplinaRepository;
import br.edu.famapr.AppFamapr.repository.MatriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaService {

    @Autowired
    MatriculaRepository matriculaRepository;
    @Autowired
    AlunoRepository alunoRepository;
    @Autowired
    DisciplinaRepository disciplinaRepository;


    public ResponseEntity<Object> criarMatricula(Matricula matricula){
        Aluno aluno = matricula.getAluno();
        Disciplina disciplina = matricula.getDisciplina();
        boolean okaluno = false;
        if(alunoRepository.existsById(aluno.getId())){
            okaluno=true;
        }
        boolean okdisc = false;
        if(disciplinaRepository.existsById(disciplina.getId())){
            okdisc=true;
        }
        boolean estamatriculado = false;
        List<Matricula> tdasmatriculas = matriculaRepository.findAll();
        for(Matricula m : tdasmatriculas){
            if(m.getAluno().getId()==aluno.getId() && m.getDisciplina().getId()==disciplina.getId()){
                estamatriculado = true;
                break;
            }
        }
        if(okaluno && okdisc && !estamatriculado){
            return ResponseEntity.ok(matriculaRepository.save(matricula));
        }else{
            if(!okaluno){
                RetPadrao retPadrao = new RetPadrao();
                retPadrao.setError(true);
                retPadrao.setMessage("Aluno não Encontrado");
                return ResponseEntity.badRequest().body(retPadrao);

            }
            if(!okdisc){
                RetPadrao retPadrao = new RetPadrao();
                retPadrao.setError(true);
                retPadrao.setMessage("Disciplina não Encontrado");
                return ResponseEntity.badRequest().body(retPadrao);

            }
            if (estamatriculado) {
                RetPadrao retPadrao = new RetPadrao();
                retPadrao.setError(true);
                retPadrao.setMessage("Aliuno ja Matriculado nessa Disciplina");
                return ResponseEntity.badRequest().body(retPadrao);

            }
            RetPadrao retPadrao = new RetPadrao();
            retPadrao.setError(true);
            retPadrao.setMessage("Erro");
            return ResponseEntity.badRequest().body(retPadrao);

        }

    }


}
