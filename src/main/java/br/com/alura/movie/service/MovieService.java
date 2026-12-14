
package br.com.alura.movie.service;

import br.com.alura.movie.dto.MovieDTO;
import br.com.alura.movie.dto.FraseDTO;
import br.com.alura.movie.model.Movie;
import br.com.alura.movie.repository.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository repositorio;

    public MovieService(MovieRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<MovieDTO> obterTodosOsFilmes() {
        return converterDados(repositorio.findAll());
    }

    private List<MovieDTO> converterDados(List<Movie> filmes) {
        return filmes.stream()
                .map(m -> new MovieDTO(
                        m.getId(),
                        m.getTitulo(),
                        m.getSinopse(),
                        m.getGenero(),
                        m.getAvaliacao(),
                        m.getAnoLancamento(),
                        m.getPoster(),
                        m.getDuracao()
                )).toList();
    }

    // Novo método para sortear frases
    public FraseDTO obterFraseAleatoria() {

        Movie filme = repositorio.buscarFraseAleatoria()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Nenhuma frase encontrada!"
                ));

        return new FraseDTO(
                filme.getTitulo(),
                filme.getPoster(),
                filme.getFrase(),
                filme.getPersonagem()
        );
    }
}
