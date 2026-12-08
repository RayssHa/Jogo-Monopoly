package models;

import java.math.BigDecimal;

public class Venda extends Transacao{

    public Venda(BigDecimal valor) {
        super(valor, "Venda de propriedade ao banco");
    }
    @Override
    public String getTipo() {
        return "Venda";
    }
}
