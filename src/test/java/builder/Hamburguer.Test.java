package builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HamburguerBuilderTest {

    @Test
    void deveRetornarExcecaoParaHamburguerSemPao() {
        try {
            HamburguerBuilder builder = new HamburguerBuilder();
            Hamburguer hamburguer = builder
                    .setCarne(1)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Pão inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaHamburguerSemCarne() {
        try {
            HamburguerBuilder builder = new HamburguerBuilder();
            Hamburguer hamburguer = builder
                    .setPao("Brioche")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Quantidade de carne inválida", e.getMessage());
        }
    }

    @Test
    void deveRetornarHamburguerValido() {
        HamburguerBuilder builder = new HamburguerBuilder();
        Hamburguer hamburguer = builder
                .setPao("Australiano")
                .setCarne(2)
                .setQueijo("Cheddar")
                .setBacon(true)
                .build();

        assertNotNull(hamburguer);
        assertEquals("Australiano", hamburguer.getPao());
        assertEquals(2, hamburguer.getCarne());
        assertTrue(hamburguer.isBacon());
    }
}