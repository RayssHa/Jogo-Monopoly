package models;

import java.math.BigDecimal;

public class Recompensa extends Transacao{

    public Recompensa(BigDecimal valor) {
        super(valor, "Recebimento de recompensa");
    }

    @Override
    public String getTipo() {
        return "Recompensa";
    }
}
