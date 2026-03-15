package io.github.jsantanadsx.football_api.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Time {
    private Long id_time;
    private String nome_time;
    private String cidade_time;
    private String estadio_time;
    private Long id_api_time;
}
