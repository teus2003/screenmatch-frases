
package br.com.alura.movie.repository;

import br.com.alura.movie.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query(value = """
            SELECT * FROM movies
            WHERE frase IS NOT NULL
            AND personagem IS NOT NULL
            ORDER BY RANDOM()
            LIMIT 1
            """, nativeQuery = true)
    Optional<Movie> buscarFraseAleatoria();

}
