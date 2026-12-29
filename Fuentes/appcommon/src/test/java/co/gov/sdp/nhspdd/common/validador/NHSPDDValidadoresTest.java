package co.gov.sdp.nhspdd.common.validador;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Date;

import org.junit.Before;
import org.junit.Test;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;

/**
 * Clase que contiene los metodos validadores de NHSPDD
 *
 * @author Bryan Muños
 * @version 1.0 06/05/2020
 */
public class NHSPDDValidadoresTest {

    private String prueba;
    private String pruebaEspacio;
    private String pruebaEspecial;
    private String doubleEnTexto;
    private Date fecha;
    private String horaAProbar;
    private String horaLargaAProbar;
    private String fechaAProbar;
    private String fechaLargaAProbar;
    private Double latitud;
    private String conversion;
    private String correo;

    /**
     * Metodo constructor
     */
    @Before
    public void setUp() {
        prueba = "sumset";
        pruebaEspacio = "sumset sumset";
        pruebaEspecial = "sumset&";
        fecha = new Date();
        latitud = 0D;
        doubleEnTexto = "1";
        conversion = "";
        horaAProbar = "20:20";
        horaLargaAProbar = "20:20:20";
        fechaAProbar = "2020/01/01";
        fechaLargaAProbar = "2020-01-01 20:20:20";
        correo = "sumset@sumset.com";
    }

    /**
     * Construcor de la clase privada
     *
     * @throws NoSuchMethodException     Se lanza cuando no se puede encontrar un método en particular
     * @throws IllegalAccessException    Se activa cuando el metodo que se esta ejecutando actualmente
     *                                   no tiene acceso a la definicion de la clase
     * @throws InvocationTargetException envuelve una excepción lanzada por un método o constructor invocado.
     * @throws InstantiationException    cuando se intenta crear una instancia pero el objeto de la clase no
     *                                   esta especificado
     */
    @Test
    public void testConstructorIsPrivate()
            throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        Constructor<NHSPDDValidadores> constructor = NHSPDDValidadores.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()));
        constructor.setAccessible(true);
        constructor.newInstance();
    }

    /**
     * Metodo test para validar si es Double
     */
    @Test
    public void testEsValidoDouble() {
        assertFalse(NHSPDDValidadores.esValidoDouble(prueba));
        assertTrue(NHSPDDValidadores.esValidoDouble(doubleEnTexto));
    }

    /**
     * Test para validar formato de fechas
     */
    @Test
    public void testEsValidoDate() {
        assertFalse(NHSPDDValidadores.esValidoDate(prueba));
        assertTrue(NHSPDDValidadores.esValidoDate(fechaAProbar));
    }

    /**
     * Metodo test para validar si es DateTime
     */
    @Test
    public void testEsValidoDateTime() {
        assertFalse(NHSPDDValidadores.esValidoDateTime(prueba));
        assertTrue(NHSPDDValidadores.esValidoDateTime(fechaLargaAProbar));
    }

    /**
     * Metodo test para validar si es ShortTime
     */
    @Test
    public void testEsValidoShortTime() {
        assertFalse(NHSPDDValidadores.esValidoShortTime(prueba));
        assertTrue(NHSPDDValidadores.esValidoShortTime(horaAProbar));
    }

    /**
     * Metodo test para validar si es Time
     */
    @Test
    public void testEsValidoTime() {
        assertFalse(NHSPDDValidadores.esValidoTime(prueba));
        assertTrue(NHSPDDValidadores.esValidoTime(horaLargaAProbar));
    }

    /**
     * Metodo test para validar si es Email
     */
    @Test
    public void testEsValidoEmail() {
        assertFalse(NHSPDDValidadores.esValidoEmail(prueba));
        assertTrue(NHSPDDValidadores.esValidoEmail(correo));
    }

    /**
     * Metodo test para validar si es NumeroEntero
     */
    @Test
    public void testEsNumeroEntero() {
        assertFalse(NHSPDDValidadores.esNumeroEntero(prueba));
        assertTrue(NHSPDDValidadores.esNumeroEntero(doubleEnTexto));
    }

    /**
     * Metodo test para validar si es TextoVacio
     */
    @Test
    public void testEsTextoVacio() {
        assertFalse(NHSPDDValidadores.esTextoVacio(prueba));
        assertTrue(NHSPDDValidadores.esTextoVacio(""));
    }

    /**
     * Metodo test para validar si es AlphaNumerico
     */
    @Test
    public void testEsAlphaNumerico() {
        assertTrue(NHSPDDValidadores.esAlphaNumerico(prueba, false));
        assertTrue(NHSPDDValidadores.esAlphaNumerico(pruebaEspacio, true));
        assertFalse(NHSPDDValidadores.esAlphaNumerico(pruebaEspecial, false));
        assertFalse(NHSPDDValidadores.esAlphaNumerico(pruebaEspecial, true));
    }

    /**
     * Metodo test para validar si es Alfabetico
     */
    @Test
    public void testEsAlfabetico() {
        assertTrue(NHSPDDValidadores.esAlfabetico(prueba, false));
        assertTrue(NHSPDDValidadores.esAlfabetico(pruebaEspacio, true));
        assertFalse(NHSPDDValidadores.esAlfabetico(pruebaEspecial, false));
        assertFalse(NHSPDDValidadores.esAlfabetico(pruebaEspecial, true));
    }

    /**
     * Metodo test para validar si es FormatearFecha
     */
    @Test
    public void testFormatearFecha() {
        assertNotNull(NHSPDDValidadores.formatearFecha(fecha));
    }

    /**
     * Metodo test para validar si es Telefono
     */
    @Test
    public void testEsTelefono() {
        assertNotNull(NHSPDDValidadores.esTelefono(prueba));
    }

    /**
     * Metodo test para validar si es Direccion
     */
    @Test
    public void testEsDireccion() {
        assertNotNull(NHSPDDValidadores.esDireccion(prueba));
    }

    /**
     * Metodo test para validar si es Cantidad
     */
    @Test
    public void testEsCantidad() {
        assertNotNull(NHSPDDValidadores.esCantidad(prueba));
    }

    /**
     * Metodo test para validar si es Longitud
     */
    @Test
    public void testEsValidoLongitud() {
        assertTrue(NHSPDDValidadores.esValidoLongitud(prueba, 0, prueba.length()));
        assertFalse(NHSPDDValidadores.esValidoLongitud(prueba, 0, prueba.length() - 2));
        assertFalse(NHSPDDValidadores.esValidoLongitud(prueba, prueba.length() + 1, prueba.length() * 2));
    }

    /**
     * Metodo test para validar si es una Latitud Valida
     */
    @Test
    public void testEsLatitudValida() {
        assertTrue(NHSPDDValidadores.esLatitudValida(latitud));
        assertFalse(NHSPDDValidadores.esLatitudValida(-120D));
        assertFalse(NHSPDDValidadores.esLatitudValida(120D));
    }

    /**
     * Metodo test para validar si es un Longitud Valida
     */
    @Test
    public void testEsLongitudValida() {
        assertTrue(NHSPDDValidadores.esLongitudValida(latitud));
        assertFalse(NHSPDDValidadores.esLongitudValida(-190D));
        assertFalse(NHSPDDValidadores.esLongitudValida(190D));
    }

    /**
     * Metodo test para validar si es Numero de Cuenta
     */
    @Test
    public void testEsNumeroCuenta() {
        assertNotNull(NHSPDDValidadores.esNumeroCuenta(prueba));
    }

    /**
     * Metodo test para Convertir Date A String
     */
    @Test
    public void testConvertirDateAString() {
        assertNotNull(NHSPDDValidadores.convertirDateAString(conversion, fecha));
    }

    /**
     * Metodo test para Convertir Cadena A Fecha
     */
    @Test
    public void testConvertirCadenaAFecha() {
        assertNotNull(NHSPDDValidadores.convertirCadenaAFecha(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY, fechaAProbar));
        assertNull(NHSPDDValidadores.convertirCadenaAFecha(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY, "shdvc"));
    }
}
