package co.gov.sdp.nhspdd.common.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;

import org.junit.Before;
import org.junit.Test;

/**
 * Clase que contiene los metodos para NHS Plan de desarollo mensajes
 *
 * @author Bryan Muños
 * @version 1.0 06/05/2020
 */
public class NHSPDDMensajesTest {

    private String constante, constanteFunciona, lenguaje;
    private PaqueteMensajeEnum tipo;

    /**
     * Metodo que contiene un setUp para los mensajes del plande de desarrollo
     */
    @Before
    public void setUp() {
        constante = "";
        constanteFunciona = NHSPDDConstantes.MENSAJE_ARCHIVO_PROCESADO_NO_ENCONTRADO;
        lenguaje = "es";
        tipo = PaqueteMensajeEnum.MENSAJES;
    }

    /**
     * Metodo para crear un constructor privado
     *
     * @throws NoSuchMethodException     Se lanza cuando no se puede encontrar un método en particular
     * @throws IllegalAccessException    Se activa cuando el metodo que se esta ejecutando actualmente
     *                                   no tiene acceso a la definicion de la clase
     * @throws InvocationTargetException envuelve una excepción lanzada por un método o constructor invocado.
     * @throws InstantiationException    cuando se intenta crear una instancia pero el objeto de la clase no
     *                                   esta especificado
     */
    @Test
    public void testConstructorIsPrivate() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        Constructor<NHSPDDMensajes> constructor = NHSPDDMensajes.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()));
        constructor.setAccessible(true);
        constructor.newInstance();
    }

    /**
     * Metodo para obtner los mensajes como string
     */
    @Test
    public void testObtenerMensajeStringString() {
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constante, lenguaje));
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constanteFunciona, lenguaje));
        assertEquals("No se encontro el mensaje seleccionado: ", NHSPDDMensajes.obtenerMensaje(constante, lenguaje));
    }

    /**
     * Metodo para obtner los mensajes como string
     */
    @Test
    public void testObtenerMensajeStringNull() {
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constante, (String) null));
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constanteFunciona, (String) null));
        assertEquals("No se encontro el mensaje seleccionado: ", NHSPDDMensajes.obtenerMensaje(constante, (String) null));
    }

    /**
     * Metodo para obtener un paquete de mensajes en string
     */
    @Test
    public void testObtenerMensajeStringPaqueteMensajeEnum() {
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constante, tipo));
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constanteFunciona, tipo));
        assertEquals("No se encontro el mensaje seleccionado: ", NHSPDDMensajes.obtenerMensaje(constante, tipo));
    }

    /**
     * Metodo para obtener un paquete de mensajes en string
     */
    @Test
    public void testObtenerMensajeStringPaqueteNull() {
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constante, (PaqueteMensajeEnum) null));
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constanteFunciona, (PaqueteMensajeEnum) null));
        assertEquals("No se encontro el mensaje seleccionado: ", NHSPDDMensajes.obtenerMensaje(constante, (PaqueteMensajeEnum) null));
    }

    /**
     * Metodo para obtener un paquete de mensajes en string  enum
     */
    @Test
    public void testObtenerMensajeStringPaqueteMensajeEnumString() {
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constante, tipo, lenguaje));
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constanteFunciona, tipo, lenguaje));
        assertEquals("No se encontro el mensaje seleccionado: ", NHSPDDMensajes.obtenerMensaje(constante, tipo, lenguaje));
    }

    /**
     * Metodo para obtener un paquete de mensajes en string
     */
    @Test
    public void testObtenerMensajeStringNullString() {
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constante, null, lenguaje));
        assertNotNull(NHSPDDMensajes.obtenerMensaje(constanteFunciona, null, lenguaje));
        assertEquals("No se encontro el mensaje seleccionado: ", NHSPDDMensajes.obtenerMensaje(constante, null, lenguaje));
    }

}
