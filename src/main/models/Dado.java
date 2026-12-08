package models;

import java.util.Random;

public class Dado {
    //deixei final por que acredito que esse dado é fixo...revisar depois
    private final int quantidadeLados;
    private final Random random;

    public Dado() {
        this(6);
    }

    public Dado(int quantidadeLados) {
        if (quantidadeLados < 2) {
            throw new IllegalArgumentException(
                    "Um dado precisa ter pelo menos dois lados."
            );
        }
        this.quantidadeLados = quantidadeLados;
        this.random = new Random();
    }
    public int lancar() {
        return random.nextInt(quantidadeLados) + 1;
    }

    public int getQuantidadeLados() {
        return quantidadeLados;
    }
}
