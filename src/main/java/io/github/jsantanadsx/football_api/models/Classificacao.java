package io.github.jsantanadsx.football_api.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Classificacao {
    private Long id_classificacao;
    private Long id_campeonato;
    private Long id_time;
    private Integer pontos;
    private Integer vitorias;
    private Integer empates;
    private Integer derrotas;
    private Integer gols_pro;
    private Integer gols_contra;
}
