package models;

import java.math.BigDecimal;

public class Compra extends Transacao{
    public Compra(BigDecimal valor) {
        super(valor, "Compra de propriedade");
    }

    @Override
    public String getTipo() {
        return "Compra";
    }
}
