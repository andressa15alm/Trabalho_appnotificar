package br.edu.famapr.AppFamapr.services;

import br.edu.famapr.AppFamapr.dto.CursoDtoAdd;
import br.edu.famapr.AppFamapr.dto.CursoDto;
import br.edu.famapr.AppFamapr.dto.RetPadrao;
import br.edu.famapr.AppFamapr.model.Curso;
import br.edu.famapr.AppFamapr.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    RetPadrao retPadrao;

    @Autowired
    CursoRepository cursoRepository;

    public ResponseEntity<Object> add(CursoDtoAdd dto){
        try {
            Curso curso = new Curso();
            curso.setNome(dto.getNome());
            curso.setAbreviacao(dto.getAbreviacao());
            return  ResponseEntity.ok(cursoRepository.save(curso));
        }catch (Exception e) {
            retPadrao =  new RetPadrao();
            retPadrao.setError(true);
            retPadrao.setMessage("Erro ao Incluir Curso");
            return ResponseEntity.badRequest().body(retPadrao);
        }
    }


    public ResponseEntity<Object> update(Integer id, CursoDto dto){
        try {
            if(id == dto.getId()) {
                Optional<Curso> cursoOp = cursoRepository.findById(id);
                if (cursoOp.isPresent()) {
                    Curso curso = cursoOp.get();
                    curso.setNome(dto.getNome());
                    curso.setAbreviacao(dto.getAbreviacao());
                    return ResponseEntity.ok(cursoRepository.save(curso));
                } else {
                    retPadrao = new RetPadrao();
                    retPadrao.setError(true);
                    retPadrao.setMessage("Curso não Encontrado");
                    return ResponseEntity.badRequest().body(retPadrao);
                }
            }else{
                retPadrao = new RetPadrao();
                retPadrao.setError(true);
                retPadrao.setMessage("Objeto Curso incosistente id's diferentes");
                return ResponseEntity.badRequest().body(retPadrao);
            }
        }catch (Exception e) {
            retPadrao = new RetPadrao();
            retPadrao.setError(true);
            retPadrao.setMessage("Erro ao Alterar Curso");
            return ResponseEntity.badRequest().body(retPadrao);
        }
    }


    public ResponseEntity<Object> delete(Integer id){
        try {
                Optional<Curso> cursoOp = cursoRepository.findById(id);
                if (cursoOp.isPresent()) {
                    Curso curso = cursoOp.get();
                    cursoRepository.delete(curso);
                    retPadrao = new RetPadrao();
                    retPadrao.setError(false);
                    retPadrao.setMessage("Curso Excluido");
                    return ResponseEntity.ok(retPadrao);
                } else {
                    retPadrao = new RetPadrao();
                    retPadrao.setError(true);
                    retPadrao.setMessage("Curso não Encontrado");
                    return ResponseEntity.badRequest().body(retPadrao);
                }
        }catch (Exception e) {
            retPadrao = new RetPadrao();
            retPadrao.setError(true);
            retPadrao.setMessage("Erro ao Excluir Curso");
            return ResponseEntity.badRequest().body(retPadrao);
        }
    }


    public ResponseEntity<Object> findById(Integer id) {
        Optional<Curso> curso = cursoRepository.findById(id);
        if(curso.isPresent()){
            return ResponseEntity.ok(curso);
        }else{
            retPadrao = new RetPadrao();
            retPadrao.setError(true);
            retPadrao.setMessage("Curso não Localizado");
            return ResponseEntity.badRequest().body(retPadrao);
        }

    }

    public ResponseEntity<Object> findAll() {
        List<Curso> todos = cursoRepository.findAll();
        if(todos.size()>0){
            return ResponseEntity.ok(todos);
        }else{
            retPadrao = new RetPadrao();
            retPadrao.setError(true);
            retPadrao.setMessage("Cursos não Localizado");
            return ResponseEntity.badRequest().body(retPadrao);
        }

    }
}
