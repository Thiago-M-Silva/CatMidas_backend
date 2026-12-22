package com.example.catalogo.media.livro;

import java.sql.Date;

public record LivroRequestDTO(Long id, String nome, String descricao, String autor,
                              String statusVisto, int paginas, Date mesAno, Boolean favorito,
                              String imagem) {
}
