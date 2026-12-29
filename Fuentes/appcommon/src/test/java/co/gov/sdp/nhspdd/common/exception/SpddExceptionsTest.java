/**
 *
 */
package co.gov.sdp.nhspdd.common.exception;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Clase que contiene los metodos para las excepciones de el plan de desarolllo
 *
 * @author Bryan Muños
 * @version 1.0 06/05/2020
 */

public class SpddExceptionsTest {

    /**
     * Metodo constructor
     */
    @Test
    public void testConstructor() {
        assertNotNull(new SpddExceptions());
        assertNotNull(new SpddExceptions("Prueba excepcion"));
        assertNotNull(new SpddExceptions(new Exception("Prueba excepcion")));
        assertNotNull(new SpddExceptions("Prueba excepcion", new Exception("Prueba excepcion")));
    }

}
