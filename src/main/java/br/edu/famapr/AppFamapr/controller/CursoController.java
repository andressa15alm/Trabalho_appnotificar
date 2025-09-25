package br.edu.famapr.AppFamapr.controller;

import br.edu.famapr.AppFamapr.dto.CursoDto;
import br.edu.famapr.AppFamapr.dto.CursoDtoAdd;
import br.edu.famapr.AppFamapr.model.Curso;
import br.edu.famapr.AppFamapr.repository.CursoRepository;
import br.edu.famapr.AppFamapr.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import  org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "*")
public class CursoController {


    @Autowired
    private  CursoService cursoService;



    @GetMapping
    public ResponseEntity<Object> listarTodos() {
        return cursoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> buscarPorId(@PathVariable Integer id) {
        return cursoService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Object> criar(@RequestBody CursoDtoAdd dto) {
        return cursoService.add(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> atualizar(@PathVariable Integer id, @RequestBody CursoDto dto) {
        return cursoService.update(id,dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletar(@PathVariable Integer id) {
        return cursoService.delete(id);
    }
}
