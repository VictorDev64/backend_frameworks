package br.edu.nassau.backend_frameworks.service;

import org.springframework.stereotype.Service;

@Service
public class CursoService {
    public String procurarCurso() {
        return "Ciência da Computação";
    }

    public String procurarDisciplina() {
        return "Back-end Frameworks";
    }
}
