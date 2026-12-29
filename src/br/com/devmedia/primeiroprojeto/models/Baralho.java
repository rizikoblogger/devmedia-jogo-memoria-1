package br.com.devmedia.primeiroprojeto.models;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter@Setter
public class Baralho {
    private Carta[] cartas;

    public void embaralhar() {
        List<Carta> list = new ArrayList<>(List.of(this.cartas));
        Collections.shuffle(list);
        cartas = list.toArray(new Carta[0]);
    }

    public void desvirarTodas() {
        for (Carta carta : cartas) {
            carta.setVirada(false);
        }
    }

    public void virarTodas() {
        for (Carta carta : cartas) {
            carta.setVirada(true);
        }
    }
}
