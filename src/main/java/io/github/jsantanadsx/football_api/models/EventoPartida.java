package io.github.jsantanadsx.football_api.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventoPartida {
    private Long id_evento;
    private Long id_api_evento;
    private Long id_partida;
    private Long id_jogador;
    private Integer minuto_evento;
    private String tipo_evento;
    private String descricao_evento;
}
