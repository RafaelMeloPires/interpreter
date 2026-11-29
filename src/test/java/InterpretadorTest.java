import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InterpretadorTest {

    @Test
    void deveLigarLampada() {
        Lampada lampada = new Lampada();
        Interpretador interpretador = new Interpretador();

        interpretador.interpretar("ligar", lampada);

        assertTrue(lampada.isLigada());
    }

    @Test
    void deveDesligarLampada() {
        Lampada lampada = new Lampada();
        lampada.setLigada(true);

        Interpretador interpretador = new Interpretador();
        interpretador.interpretar("desligar", lampada);

        assertFalse(lampada.isLigada());
    }

    @Test
    void deveRejeitarComandoInvalido() {
        Lampada lampada = new Lampada();
        Interpretador interpretador = new Interpretador();

        assertThrows(IllegalArgumentException.class, () ->
                interpretador.interpretar("acender", lampada));
    }

    @Test
    void deveRejeitarComandoVazio() {
        Lampada lampada = new Lampada();
        Interpretador interpretador = new Interpretador();

        assertThrows(IllegalArgumentException.class, () ->
                interpretador.interpretar("", lampada));
    }

    @Test
    void deveRejeitarComandoNulo() {
        Lampada lampada = new Lampada();
        Interpretador interpretador = new Interpretador();

        assertThrows(IllegalArgumentException.class, () ->
                interpretador.interpretar(null, lampada));
    }
}