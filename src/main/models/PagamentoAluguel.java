package models;

import java.math.BigDecimal;

public class PagamentoAluguel extends Transacao {
    public PagamentoAluguel(BigDecimal valor) {
        super(valor, "Pagamento de aluguel");
    }

    @Override
    public String getTipo() {
        return "Aluguel";
    }
}
