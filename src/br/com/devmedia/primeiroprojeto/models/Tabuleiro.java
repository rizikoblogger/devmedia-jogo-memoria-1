package br.com.devmedia.primeiroprojeto.models;
import java.util.Map;

public class Tabuleiro {

    public static void exibir(Carta[] cartas, Map<Integer, Carta> pares, int erros, long limiteErros) {



        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();

        System.out.println("#########################################");
        System.out.println("# JOGO DA MEMORIA:                      #");
        System.out.println("# Pares Encontrados: " + String.format("%1$" + 16 + "s", pares.size()) + "/"+cartas.length/2+" #");
        System.out.println("# Erros consecutivos: " + String.format("%1$" + 15 + "s", erros) + "/"+limiteErros+" #");
        System.out.println("#########################################");
        System.out.println(" ");
        int index = 1;
        int contador = 1;
        for (Carta carta : cartas) {
            if (!carta.isVirada()) {
                System.out.print("[ " + carta.getEMogi() + " ] ");
            } else {
                System.out.print("[ "+String.format("%1$" + 2 + "s", index)+" ] ");
            }
            if (contador == 4) {
                contador = 1;
                System.out.println("\n");
            } else {
                contador++;
            }
            index++;
        }
    }


}
