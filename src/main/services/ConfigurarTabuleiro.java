package services;

import models.*;

import java.math.BigDecimal;

public class ConfigurarTabuleiro {

    public static Tabuleiro criarTabuleiro() {

        Tabuleiro tabuleiro = new Tabuleiro();

        // Posição 0 - Início
        tabuleiro.adicionarCasa(
                new CasaInicial(0, new BigDecimal("500.00")
                )
        );

        // Posição 1 - Propriedade A
        Propriedade propriedadeA = new Propriedade(
                "Avenida Brasil",
                new BigDecimal("1000.00"),
                new BigDecimal("100.00")
        );

        tabuleiro.adicionarCasa(
                new CasaPropriedade(
                        "Avenida Brasil", 1, propriedadeA
                )
        );

        // Posição 2 - Descanso
        tabuleiro.adicionarCasa(
                new CasaDescanso(2)
        );

        // Posição 3 - Imposto
        tabuleiro.adicionarCasa(
                new CasaImposto(
                        "Imposto", 3,
                        new BigDecimal("200.00")
                )
        );

        // Posição 4 - Propriedade B
        Propriedade propriedadeB = new Propriedade(
                "Rua das Flores",
                new BigDecimal("1500.00"),
                new BigDecimal("150.00")
        );

        tabuleiro.adicionarCasa(
                new CasaPropriedade(
                        "Rua das Flores", 4, propriedadeB
                )
        );

        // Posição 5 - Sorte ou Revés
        tabuleiro.adicionarCasa(
                new CasaSorteReves(5)
        );

        // Posição 6 - Propriedade C
        Propriedade propriedadeC = new Propriedade(
                "Praça Central",
                new BigDecimal("2000.00"),
                new BigDecimal("200.00")
        );

        tabuleiro.adicionarCasa(
                new CasaPropriedade(
                        "Praça Central", 6, propriedadeC
                )
        );

        // Posição 7 - Descanso
        tabuleiro.adicionarCasa(
                new CasaDescanso(7)
        );

        // Posição 8 - Imposto
        tabuleiro.adicionarCasa(
                new CasaImposto(
                        "Imposto Especial", 8,
                        new BigDecimal("300.00")
                )
        );

        // Posição 9 - Propriedade D
        Propriedade propriedadeD = new Propriedade(
                "Rua do Comércio",
                new BigDecimal("2500.00"),
                new BigDecimal("250.00")
        );

        tabuleiro.adicionarCasa(
                new CasaPropriedade(
                        "Rua do Comércio", 9, propriedadeD
                )
        );

        // Posição 10 - Sorte ou Revés
        tabuleiro.adicionarCasa(
                new CasaSorteReves(10)
        );

        // Posição 11 - Propriedade E
        Propriedade propriedadeE = new Propriedade(
                "Avenida Principal",
                new BigDecimal("3000.00"),
                new BigDecimal("300.00")
        );

        tabuleiro.adicionarCasa(
                new CasaPropriedade(
                        "Avenida Principal", 11, propriedadeE
                )
        );

        return tabuleiro;
    }
}
