package br.edu.nassau.backend_frameworks.controller;

import br.edu.nassau.backend_frameworks.service.CursoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CursoController {
    private final CursoService cursoService;
    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping("/curso")
    public String curso() {
        return cursoService.procurarCurso();
    }

    @GetMapping("/disciplina")
    public String disciplina() {
        return cursoService.procurarDisciplina();
    }
}
