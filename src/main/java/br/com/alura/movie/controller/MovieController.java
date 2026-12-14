package br.com.alura.movie.controller;

import br.com.alura.movie.dto.MovieDTO;
import br.com.alura.movie.dto.FraseDTO;
import br.com.alura.movie.service.MovieService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MovieController {

    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @GetMapping("/movies")
    public List<MovieDTO> obterTodosOsFilmes() {
        return service.obterTodosOsFilmes();
    }

    @GetMapping("/series/frases")
    public FraseDTO obterFraseAleatoria() {
        return service.obterFraseAleatoria();
    }
}
