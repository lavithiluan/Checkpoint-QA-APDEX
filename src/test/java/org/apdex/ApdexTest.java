package org.apdex;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Thiago Henry Dias
// 554522

public class ApdexTest {

    private int amostras;
    private Apdex apdex;

    @BeforeEach
    void setUp() {
        amostras = 554522;
        apdex = new Apdex();
    }

    @Test
    void testCalculaApdex() {
        float resultado = apdex.calculaApdex(490000, 60000, amostras);
        assertEquals((490000 + (60000 / 2f)) / amostras, resultado, 0.01f);
    }

    @Test
    void testCalculaApdexNull() {
        assertThrows(NullPointerException.class, () -> {
            apdex.calculaApdex(null, null, null);
        });
    }

    @Test
    void testAvaliaApdexExcelente() {
        String resultado = apdex.avaliaApdex(0.95f);
        assertEquals("Excelente", resultado);
    }

    @Test
    void testAvaliaApdexBom() {
        String resultado = apdex.avaliaApdex(0.90f);
        assertEquals("Bom", resultado);
    }

    @Test
    void testAvaliaApdexRazoavel() {
        String resultado = apdex.avaliaApdex(0.75f);
        assertEquals("Razoável", resultado);
    }

    @Test
    void testAvaliaApdexRuim() {
        String resultado = apdex.avaliaApdex(0.60f);
        assertEquals("Ruim", resultado);
    }

    @Test
    void testAvaliaApdexInaceitavel() {
        String resultado = apdex.avaliaApdex(0.40f);
        assertEquals("Inaceitável", resultado);
    }

    @Test
    void testAvaliaApdexNull() {
        assertThrows(NullPointerException.class, () -> {
            apdex.avaliaApdex(null);
        });
    }
}