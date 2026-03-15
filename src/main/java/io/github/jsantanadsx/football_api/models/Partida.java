package io.github.jsantanadsx.football_api.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Partida {
    private Long id_partida;
    private Long id_campeonato;
    private Long id_time_casa;
    private Long id_time_fora;
    private Integer gols_casa;
    private Integer gols_fora;
    private Integer rodada;
    private LocalDate data_partida;
    private String status_partida;
    private Long id_api_partida;
}
