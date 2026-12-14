package br.com.alura.movie.dto;

public record MovieDTO(
        Long id,
        String titulo,
        String sinopse,
        String genero,
        Double avaliacao,
        Integer anoLancamento,
        String poster,
        Integer duracao
) {
}
