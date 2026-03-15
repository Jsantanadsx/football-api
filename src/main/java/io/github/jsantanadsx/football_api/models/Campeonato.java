package io.github.jsantanadsx.football_api.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Campeonato {

    private Long id_campeonato;
    String nome_campeonato;
    private Integer ano_campeonato;
}
