package br.com.devmedia.primeiroprojeto.helper;

import br.com.devmedia.primeiroprojeto.models.Baralho;
import br.com.devmedia.primeiroprojeto.models.Carta;

public class BaralhoHelper {

    public Baralho obterBaralho() {
        Baralho baralho = new Baralho();
        baralho.setCartas(getCartas());
        return baralho;
    }


    private static Carta[] getCartas() {
        return new Carta[]{
                Carta.builder().virada(true).identificador(1).eMogi("🐱").build(),
                Carta.builder().virada(true).identificador(1).eMogi("🐱").build(),
                Carta.builder().virada(true).identificador(2).eMogi("🐶").build(),
                Carta.builder().virada(true).identificador(2).eMogi("🐶").build(),
                Carta.builder().virada(true).identificador(3).eMogi("🍎").build(),
                Carta.builder().virada(true).identificador(3).eMogi("🍎").build(),
                Carta.builder().virada(true).identificador(4).eMogi("🍌").build(),
                Carta.builder().virada(true).identificador(4).eMogi("🍌").build(),
                Carta.builder().virada(true).identificador(5).eMogi("⚽").build(),
                Carta.builder().virada(true).identificador(5).eMogi("⚽").build(),
                Carta.builder().virada(true).identificador(6).eMogi("🏀").build(),
                Carta.builder().virada(true).identificador(6).eMogi("🏀").build(),
                Carta.builder().virada(true).identificador(7).eMogi("🌟").build(),
                Carta.builder().virada(true).identificador(7).eMogi("🌟").build(),
                Carta.builder().virada(true).identificador(8).eMogi("✨").build(),
                Carta.builder().virada(true).identificador(8).eMogi("✨").build(),

        };
    }

}
