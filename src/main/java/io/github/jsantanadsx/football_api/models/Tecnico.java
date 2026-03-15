package io.github.jsantanadsx.football_api.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tecnico {
    private Long id_tecnico;
    private String nome_tecnico;
    private String nacionalidade_tecnico;
    private LocalDateTime data_nascimento_tecnico;
    private Long id_api_time;
}
