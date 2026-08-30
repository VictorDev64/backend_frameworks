package br.edu.nassau.backend_frameworks.controller;

import br.edu.nassau.backend_frameworks.service.AlunoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AlunoController {
    private final AlunoService alunoService;
    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping("/aluno")
    public String aluno() {
        return alunoService.procurarAluno();
    }
}