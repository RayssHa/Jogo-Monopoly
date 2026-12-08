import models.*;
import services.ConfigurarTabuleiro;
import services.ContextoCasaTerminal;
import services.PartidaService;
import services.PropriedadeService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    private static Baralho criarBaralho(int totalCasas) {

        List<Carta> cartas = new ArrayList<>();

        // Cartas de recompensa
        cartas.add(new Carta(
                "Você recebeu um bônus. Receba R$ 500,00.",
                new EfeitoReceberDinheiro(
                        new BigDecimal("500.00")
                )
        ));

        cartas.add(new Carta(
                "Você ganhou um prêmio. Receba R$ 300,00.",
                new EfeitoReceberDinheiro(
                        new BigDecimal("300.00")
                )
        ));

        // Cartas de penalidade
        cartas.add(new Carta(
                "Você pagou uma taxa inesperada de R$ 200,00.",
                new EfeitoPagarDinheiro(
                        new BigDecimal("200.00")
                )
        ));

        cartas.add(new Carta(
                "Você teve uma despesa de R$ 400,00.",
                new EfeitoPagarDinheiro(
                        new BigDecimal("400.00")
                )
        ));

        // Carta de movimentação
        cartas.add(new Carta(
                "Avance até a posição 9 do tabuleiro.",
                new EfeitoMoverJogador(9, totalCasas)
        ));

        return new Baralho(cartas);
    }
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Criar o tabuleiro
        Tabuleiro tabuleiro = ConfigurarTabuleiro.criarTabuleiro();

        // 2. Criar a partida
        Partida partida = new Partida(tabuleiro);

        // 3. Cadastrar os jogadores
        System.out.println("=== MONOPOLY ===");

        System.out.print("Nome do primeiro jogador: ");
        String nome1 = scanner.nextLine();

        System.out.print("Personagem do primeiro jogador: ");
        String personagem1 = scanner.nextLine();

        Jogador jogador1 = new Jogador(
                nome1,
                personagem1,
                new BigDecimal("5000.00")
        );

        System.out.print("\nNome do segundo jogador: ");
        String nome2 = scanner.nextLine();

        System.out.print("Personagem do segundo jogador: ");
        String personagem2 = scanner.nextLine();

        Jogador jogador2 = new Jogador(
                nome2,
                personagem2,
                new BigDecimal("5000.00")
        );

        partida.adicionarJogador(jogador1);
        partida.adicionarJogador(jogador2);

        // 4. Criar os serviços
        Banco banco = new Banco();

        PropriedadeService propriedadeService =
                new PropriedadeService();

        Baralho baralho = criarBaralho(tabuleiro.quantidadeCasas());
        ContextoCasaTerminal contexto =
                new ContextoCasaTerminal(
                        banco,
                        propriedadeService,
                        baralho,
                        scanner
                );

        PartidaService partidaService =
                new PartidaService(contexto);

        // 5. Iniciar a partida
        partida.iniciar();

        System.out.println("\nPartida iniciada!");
        System.out.println("Cada jogador começa com R$ 5.000,00.");

        // Executar turno
        int rodada = 1;

        while (!(partida.getEstado() instanceof PartidaEncerrada)) {
            System.out.println("\nRodada " + rodada);
            partidaService.executarTurno(partida);
            if (!(partida.getEstado() instanceof PartidaEncerrada)) {
                System.out.println("\nPressione ENTER para continuar...");
                scanner.nextLine();
            }

            rodada++;
        }

        // 7. Exibir resultado parcial
        System.out.println("\n=== RESULTADO DA PARTIDA ===");

        for (Jogador jogador : partida.getJogadores()) {

            System.out.println("\nJogador: " + jogador.getNome());
            System.out.println("Personagem: " + jogador.getPersonagem());
            System.out.println("Saldo: R$ " + jogador.getSaldo());
            System.out.println("Posição: " + jogador.getPosicao());
            System.out.println(
                    "Propriedades: " +
                            jogador.getPropriedades().size()
            );
        }

        scanner.close();
    }

}
