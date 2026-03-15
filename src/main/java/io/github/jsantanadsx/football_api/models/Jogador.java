package io.github.jsantanadsx.football_api.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Jogador {
    private Long id_jogador;
    private String nome_jogador;
    private String posicao;
    private Integer numero_camisa;
    private String nacionalidade_jogador;
    private LocalDateTime data_nascimento_jogador;
    private String pe;
    private Double altura_jogador;
    private Integer peso_jogador;
    private Long id_api_jogador;
    private Long id_time;
}
