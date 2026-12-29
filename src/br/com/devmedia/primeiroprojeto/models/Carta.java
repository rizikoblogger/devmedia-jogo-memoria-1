package br.com.devmedia.primeiroprojeto.models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter@Setter@Builder
public class Carta {
    private int identificador;
    private String eMogi;
    private boolean virada;
}
