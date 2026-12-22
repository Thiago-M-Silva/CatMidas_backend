package com.example.catalogo.media.jogos;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.sql.Date;
import java.util.Base64;

@Table(name = "jogos")
@Entity
@Getter
@Setter
@ToString
public class Jogos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "jogos_id")
    private Long id;
    private Long duracaoMedia;
    private String nome;
    private String descricao;
    private String autor;
    private String estudio; //estudio proprietÃ¡rio ou editora
    private String disponibilidade; //onde a midia pode ser econtrada
    @Column(name = "dt_lanc")
    private Date mesAno; //data lancamento
    private Boolean favorito;
    @Column(name = "statusvisto")
    private String statusVisto; //se o usuario esta assistindo ou Ã± ou se pretende ver
    @Lob
    @Column(name = "imagem")
    private String imagem;

    public Jogos(){}

    public Jogos(JogosRequestDTO data) {
        this.nome = data.nome();
        this.descricao = data.descricao();
        this.autor = data.autor();
        this.estudio = data.estudio();
        this.disponibilidade = data.disponibilidade();
        this.statusVisto = data.StatusVisto();
        this.mesAno = data.mesAno();
        this.imagem = data.imagem();
    }

}
