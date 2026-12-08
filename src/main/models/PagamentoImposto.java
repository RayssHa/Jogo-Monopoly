package models;

import java.math.BigDecimal;

public class PagamentoImposto  extends Transacao {

public PagamentoImposto(BigDecimal valor) {
    super(valor, "Pagamento de imposto");
}

@Override
public String getTipo() {
    return "Imposto";
}
}
