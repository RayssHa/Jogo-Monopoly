package services;

import models.*;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ContextoCasaTerminal implements ContextoCasa{

    private final Banco banco;
    private final PropriedadeService propriedadeService;
    private final Baralho baralho;
    private final Scanner scanner;
    private final FalenciaService falenciaService;

    public ContextoCasaTerminal(
            Banco banco,
            PropriedadeService propriedadeService,
            Baralho baralho,
            Scanner scanner) {

        if (banco == null || propriedadeService == null
                || scanner == null) {
            throw new IllegalArgumentException(
                    "Banco, serviço e scanner são obrigatórios."
            );
        }

        this.banco = banco;
        this.propriedadeService = propriedadeService;
        this.baralho = baralho;
        this.scanner = scanner;
        this.falenciaService = new FalenciaService(banco);
    }

    @Override
    public void receberRecompensa(Jogador jogador, BigDecimal valor) {
        banco.pagarJogador(jogador, valor);

        System.out.println(
                jogador.getNome() + " recebeu R$ " + valor
        );
    }

    @Override
    public void cobrar(Jogador jogador, BigDecimal valor) {
        if (jogador == null || valor == null ||
                valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Jogador e valor da cobrança são obrigatórios."
            );
        }

        System.out.println(
                "\n" + jogador.getNome() +
                        " precisa pagar R$ " + valor + "."
        );

        Divida divida = new Divida(jogador, null, valor);

        List<Propriedade> propriedadesEscolhidas =
                new ArrayList<>();

        if (jogador.getSaldo().compareTo(valor) < 0) {
            propriedadesEscolhidas =
                    solicitarPropriedadesParaVenda(jogador, valor);
        }

        boolean conseguiuPagar =
                falenciaService.resolver(divida, propriedadesEscolhidas);

        if (conseguiuPagar) {
            System.out.println(
                    jogador.getNome() +
                            " conseguiu pagar a cobrança de R$ " + valor
            );
        } else {
            System.out.println(
                    jogador.getNome() +
                            " não conseguiu pagar e foi declarado falido."
            );
        }
    }

    @Override
    public void oferecerCompra(
            Jogador jogador, Propriedade propriedade) {

        System.out.println("\nPropriedade disponível: "
                + propriedade.getNome());

        System.out.println("Preço: R$ "
                + propriedade.getValorCompra());

        System.out.println("Seu saldo: R$ "
                + jogador.getSaldo());

        System.out.print("Deseja comprar? (S/N): ");

        String resposta = scanner.nextLine().trim();

        if (resposta.equalsIgnoreCase("S")) {
            try {
                propriedadeService.comprar(jogador, propriedade);
            } catch (IllegalStateException e) {
                System.out.println("Não foi possível comprar: " + e.getMessage());
            }
        } else {
            System.out.println("Compra não realizada.");
        }
    }

    @Override
    public void comprarCarta(Jogador jogador) {

        if (baralho == null) {
            System.out.println(
                    "O baralho ainda não foi configurado."
            );
            return;
        }

        Carta carta = baralho.comprarCarta();

        System.out.println("\nCarta: " + carta.getDescricao());

        carta.executar(jogador,this);
    }

    @Override
    public void enviarParaPrisao(Jogador jogador) {

        jogador.alterarEstado(new EstadoPreso());

        System.out.println(
                jogador.getNome() + " foi enviado para a prisão!"
        );
    }

    @Override
    public void cobrarAluguel(Jogador visitante,Propriedade propriedade) {
        if (visitante == null || propriedade == null) {
            throw new IllegalArgumentException(
                    "Visitante e propriedade são obrigatórios."
            );
        }

        Jogador proprietario = propriedade.getProprietario();

        // Não cobra aluguel se a propriedade não tiver dono
        // ou se o visitante for o próprio proprietário.
        if (proprietario == null || proprietario == visitante) {
            return;
        }

        BigDecimal valorAluguel = propriedade.calcularAluguel();

        System.out.println("\n" + visitante.getNome()
                + " precisa pagar R$ " + valorAluguel
                + " de aluguel para " + proprietario.getNome() + ".");

        Divida divida = new Divida(
                visitante,
                proprietario,
                valorAluguel
        );

        List<Propriedade> propriedadesEscolhidas = new ArrayList<>();

        if (visitante.getSaldo().compareTo(valorAluguel) < 0) {
            propriedadesEscolhidas =
                    solicitarPropriedadesParaVenda(visitante, valorAluguel);
        }

        boolean conseguiuPagar =
                falenciaService.resolver(divida, propriedadesEscolhidas);

        if (conseguiuPagar) {
            System.out.println(visitante.getNome()
                    + " pagou R$ " + valorAluguel
                    + " de aluguel para " + proprietario.getNome() + ".");
        } else {
            System.out.println(visitante.getNome()
                    + " não conseguiu pagar o aluguel e foi declarado falido.");
        }
    }



    private List<Propriedade> solicitarPropriedadesParaVenda(
            Jogador jogador,
            BigDecimal valorDivida
    ) {

        List<Propriedade> propriedadesDisponiveis =
                new ArrayList<>(jogador.getPropriedades());

        List<Propriedade> propriedadesEscolhidas =
                new ArrayList<>();

        BigDecimal saldoEstimado = jogador.getSaldo();

        System.out.println("\nSaldo insuficiente!");
        System.out.println("Você precisa levantar dinheiro para pagar a dívida.");

        while (saldoEstimado.compareTo(valorDivida) < 0
                && !propriedadesDisponiveis.isEmpty()) {

            System.out.println("\nSuas propriedades:");

            for (int i = 0; i < propriedadesDisponiveis.size(); i++) {

                Propriedade propriedade = propriedadesDisponiveis.get(i);

                System.out.println(
                        (i + 1) + " - " + propriedade.getNome()
                                + " | Valor de venda: R$ "
                                + propriedade.calcularValorVenda()
                );
            }

            System.out.println("0 - Parar de vender propriedades");

            System.out.println("Saldo atual: R$ " + jogador.getSaldo());
            System.out.println("Saldo estimado: R$ " + saldoEstimado);
            System.out.println("Dívida: R$ " + valorDivida);

            System.out.print("Escolha uma propriedade para vender: ");

            String resposta = scanner.nextLine().trim();

            int escolha;

            try {
                escolha = Integer.parseInt(resposta);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
                continue;
            }

            if (escolha == 0) {
                break;
            }

            if (escolha < 1 || escolha > propriedadesDisponiveis.size()) {
                System.out.println("Opção inválida.");
                continue;
            }

            Propriedade escolhida =
                    propriedadesDisponiveis.remove(escolha - 1);

            propriedadesEscolhidas.add(escolhida);

            saldoEstimado = saldoEstimado.add(
                    escolhida.calcularValorVenda()
            );

            System.out.println(
                    "Propriedade selecionada: " + escolhida.getNome()
            );
        }

        return propriedadesEscolhidas;
    }


}
