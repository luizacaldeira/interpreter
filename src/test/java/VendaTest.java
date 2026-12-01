import org.example.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VendaTest {

    @Test
    void deveCalcularComissaoComFormula() {
        Venda venda = new Venda();
        venda.setValor(1000.0);
        venda.setBonus(50.0);

        assertEquals(100.0, venda.calcularComissao());
    }

}