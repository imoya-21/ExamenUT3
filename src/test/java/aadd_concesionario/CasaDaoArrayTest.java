package aadd_concesionario;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import eedd.ra3.hogwarts.dao.impl.CasaDaoArray;
import eedd.ra3.hogwarts.vo.Casa;

public class CasaDaoArrayTest {

    private CasaDaoArray dao;

    @BeforeEach
    void setUp() {
        dao = new CasaDaoArray();
    }

    @Test
    void testCasaExiste() {
        List<Casa> resultado = dao.obtenerCasaPorNombre("Gryffindor");

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Gryffindor", resultado.get(0).getNombre());
    }

    @Test
    void testCaseInsensitive() {
        List<Casa> resultado = dao.obtenerCasaPorNombre("gryffindor");

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Gryffindor", resultado.get(0).getNombre());
    }

    @Test
    void testNoExiste() {
        List<Casa> resultado = dao.obtenerCasaPorNombre("CasaInventada");

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
    }
}