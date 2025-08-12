package dev.dubin;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AdminDiasTest {

    private AdminDias gestor;

    @BeforeEach
    public void setUp() {
        gestor = new AdminDias();
        gestor.crearListaDeDias();
    }

    @Test
    void testCrearListaDeDias() {
        assertEquals(7, gestor.getLargoDeLaLista());
    }

    @Test
    void testGetDiasDeLaSemana() {
        List<String> dias = gestor.getDiasDeLaSemana();
        assertNotNull(dias);
        assertEquals(7, dias.size());
        assertTrue(dias.contains("Lunes"));
    }

    @Test
    void testEliminarDia() {
        assertTrue(gestor.eliminarDia("Lunes"));
        assertEquals(6, gestor.getLargoDeLaLista());
        assertFalse(gestor.eliminarDia("Lunes"));
    }

    @Test
    void testGetDiaPorIndice() {
        assertEquals("Lunes", gestor.getDiaPorIndice(0));
        assertEquals("Domingo", gestor.getDiaPorIndice(6));
        assertNull(gestor.getDiaPorIndice(10));
    }

    @Test
    void testExisteDia() {
        assertTrue(gestor.existeDia("Martes"));
        assertFalse(gestor.existeDia("Día Inventado"));
    }

    @Test
    void testOrdenarListaAlfabeticamente() {
        gestor.ordenarListaAlfabeticamente();
        assertEquals("Domingo", gestor.getDiaPorIndice(0));
        assertEquals("Jueves", gestor.getDiaPorIndice(1));
    }

    @Test
    void testVaciarLista() {
        gestor.vaciarLista();
        assertTrue(gestor.getDiasDeLaSemana().isEmpty());
        assertEquals(0, gestor.getLargoDeLaLista());
    }
}
