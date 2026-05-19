package padroescomportamentais.memento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VooTest {

    @Test
    void deveArmazenarEstados() {
        Voo voo = new Voo();
        voo.setEstado(VooEstadoAgendado.getInstance());
        voo.setEstado(VooEstadoEmbarcando.getInstance());
        assertEquals(2, voo.getEstados().size());
    }

    @Test
    void deveRetornarEstadoInicial() {
        Voo voo = new Voo();
        voo.setEstado(VooEstadoAgendado.getInstance());
        voo.setEstado(VooEstadoEmbarcando.getInstance());
        voo.restauraEstado(0);
        assertEquals(VooEstadoAgendado.getInstance(), voo.getEstado());
    }

    @Test
    void deveRetornarEstadoAnterior() {
        Voo voo = new Voo();
        voo.setEstado(VooEstadoAgendado.getInstance());
        voo.setEstado(VooEstadoAtrasado.getInstance());
        voo.setEstado(VooEstadoAgendado.getInstance());
        voo.setEstado(VooEstadoEmbarcando.getInstance());
        voo.restauraEstado(2);
        assertEquals(VooEstadoAgendado.getInstance(), voo.getEstado());
    }

    @Test
    void deveRetornarExcecaoIndiceInvalido() {
        try {
            Voo voo = new Voo();
            voo.restauraEstado(0);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Índice inválido", e.getMessage());
        }
    }

}
