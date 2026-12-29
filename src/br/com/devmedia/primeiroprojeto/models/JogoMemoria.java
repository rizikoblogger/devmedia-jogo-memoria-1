package br.com.devmedia.primeiroprojeto.models;

import br.com.devmedia.primeiroprojeto.helper.BaralhoHelper;
import br.com.devmedia.primeiroprojeto.helper.TimerHelper;

import java.util.HashMap;
import java.util.Map;

public class JogoMemoria {

    private static final int LIMITE_ERROS = 5;

    public void iniciar(){
        // Inicia a contagem de erros
        int erros = 0;
        // Inicia o armazenamento de acertos
        Map<Integer, Carta> pares = new HashMap<>();
        // Instancia da classe que cria e embaralha o baralho
        BaralhoHelper baralhoHelper = new BaralhoHelper();
        Baralho baralho = baralhoHelper.obterBaralho();
        baralho.embaralhar();

        // Exibe tabuleiro com todas as cartas expostas
        baralho.desvirarTodas();
        Tabuleiro.exibir(baralho.getCartas(), pares, erros, LIMITE_ERROS);
        System.out.println("Você tem 10 segundos para memorizar!!");
        TimerHelper.aguardar(10);
        baralho.virarTodas();

        // Intancia a classe que faz a leitura do teclado (abre/fecha o terminal)
        Entrada entrada = new Entrada();
        // Abre o terminal para digitacao
        entrada.iniciar();

        do {

            // Exibe o tabuleiro com todas as cartas viradas
            Tabuleiro.exibir(baralho.getCartas(), pares, erros, LIMITE_ERROS);

            // recebe a entrada de terminal e aloca na variavel primeira, se estiver na faixa 1-16
            int primeira = escolherCarta(entrada, baralho, "Escolha a primeira carta (1 a 16): ");
            // modifica/vira a carta selecionada
            baralho.getCartas()[primeira - 1].setVirada(false);
            // Exibe o tabuleiro com todas uma carta virada
            Tabuleiro.exibir(baralho.getCartas(), pares, erros, LIMITE_ERROS);

            int segunda = 0;
            while (true) {
                segunda = escolherCarta(entrada, baralho, "Escolha a segunda carta (1 a 16): ");
                //testa se a carta é a mesma
                if (primeira != segunda) {
                    break;
                }
                System.out.println("Escolha um numero diferente da primeira carta");
            }

            // Modifica/vira a carta selecionada
            baralho.getCartas()[segunda - 1].setVirada(false);
            // Exibe o tabulerio com duas cartas viradas
            Tabuleiro.exibir(baralho.getCartas(), pares, erros, LIMITE_ERROS);

            if (baralho.getCartas()[primeira - 1].getIdentificador() == baralho.getCartas()[segunda - 1].getIdentificador()) {
                System.out.println("Você encontrou um par!\n");
                pares.put(baralho.getCartas()[segunda - 1].getIdentificador(), baralho.getCartas()[segunda - 1]);
            } else {
                System.out.println("Carta errada! Tente Novamente.\n");
                TimerHelper.aguardar(5);
                baralho.getCartas()[primeira - 1].setVirada(true);
                baralho.getCartas()[segunda - 1].setVirada(true);
                erros++;
            }


        } while (erros < 5 && pares.size() < 8);

        if (erros == 5) {
            System.out.println("Limite de erros atingido!!!");
            TimerHelper.aguardar(10);
            iniciar();
        } else {
            System.out.println("Parabéns! Você encontrou todos os pares!");
            TimerHelper.aguardar(10);

        }

        entrada.fechar();
    }

    private static int escolherCarta(Entrada entrada, Baralho baralho, String mensagem) {
        while (true) {
            int numero = entrada.lerNumero(mensagem);
            if (numero >= 1 && numero <= baralho.getCartas().length) {
                return numero;
            }
            System.out.println("Escolha um número entre 1 e 16.");
        }
    }


}
