package br.com.devmedia.primeiroprojeto.helper;

import java.time.Duration;

public final class TimerHelper {

    public static void aguardar(long segundos) {
        try {
            Thread.sleep(Duration.ofSeconds(segundos));
        } catch (InterruptedException e) {
            // Restaura o status de interrupção da thread (boa prática)
            Thread.currentThread().interrupt();
            System.err.println("A pausa foi interrompida: " + e.getMessage());
        }
    }

}
