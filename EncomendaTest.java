package padroescomportamentais.interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EncomendaTest {

    @Test
    void deveCalcularExpressaoComFormula() {
        Encomenda encomenda = new Encomenda();
        encomenda.setPeso(2.0);
        encomenda.setDistancia(5.0);

        assertEquals(9.0, encomenda.calcularFrete());
    }

}
