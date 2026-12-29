package co.gov.sdp.nhspdd.common.validador;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import org.junit.Test;

/**
 * Clase que contiene los metodos con las correspondientes validaciones de campos NHSPDD
 *
 * @author Bryan Muños
 * @version 1.0 08/05/2020
 */
public class NHSPDDCamposValidarTest {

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
    public void testConstructorIsPrivate() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        Constructor<NHSPDDCamposValidar> constructor = NHSPDDCamposValidar.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()));
        constructor.setAccessible(true);
        constructor.newInstance();
    }

    /**
     * Metodo test para verificar las validaciones de cambiar la clave y obtener los campos de validacion
     */
    @Test
    public void testCambiarClaveObtenerCamposValidacion() {
        assertNotNull(NHSPDDCamposValidar.cambiarClaveObtenerCamposValidacion());
    }

    /**
     * Metodo test para verificar las validaciones de Asignar un Componente al Usuario
     */
    @Test
    public void testAsignarComponenteUsuario() {
        assertNotNull(NHSPDDCamposValidar.asignarComponenteUsuario());
    }

    /**
     * Metodo test para verificar las validaciones de Remover Componente de Usuario
     */
    @Test
    public void testRemoverComponenteUsuario() {
        assertNotNull(NHSPDDCamposValidar.removerComponenteUsuario());
    }

    /**
     * Metodo test para verificar las validaciones de Iniciar Sesion Obtener y Validacion de Campos
     */
    @Test
    public void testIniciarSesionObtenerCamposValidacion() {
        assertNotNull(NHSPDDCamposValidar.iniciarSesionObtenerCamposValidacion());
    }

    /**
     * Metodo test para verificar las validaciones de Restablcer Correo y Validacion de Campos
     */
    @Test
    public void testRestablcerCorreoCamposValidacion() {
        assertNotNull(NHSPDDCamposValidar.restablcerCorreoCamposValidacion());
    }

    /**
     * Metodo test para verificar las validaciones de Crear Proyecto Inversion y Validacion de Campos
     */
    @Test
    public void testCrearProyectoInversionCamposValidacion() {
        assertNotNull(NHSPDDCamposValidar.crearProyectoInversionCamposValidacion());
    }

    /**
     * Metodo test para verificar las validaciones de Asignar Proyecto Inversion Usuario y Validacion de Campos
     */
    @Test
    public void testAsignarProyectoInversionUsuarioCamposValidacion() {
        assertNotNull(NHSPDDCamposValidar.asignarProyectoInversionUsuarioCamposValidacion());
    }

    /**
     * Metodo test para verificar las validaciones de Remover Proyecto Inversion y Validacion de Campos
     */
    @Test
    public void testRemoverProyectoInversionCamposValidacion() {
        assertNotNull(NHSPDDCamposValidar.removerProyectoInversionCamposValidacion());
    }

    /**
     * Metodo test para verificar las validaciones de Obtener Usuario Componente
     */
    @Test
    public void testObtenerUsuarioComponente() {
        assertNotNull(NHSPDDCamposValidar.obtenerUsuarioComponente());
    }

    /**
     * Metodo test para verificar las validaciones de Crear Entidad y Campos de Validacion
     */
    @Test
    public void testCrearEntidadCamposValidacion() {
        assertNotNull(NHSPDDCamposValidar.crearEntidadCamposValidacion());
    }

    /**
     * Metodo test para verificar las validaciones de AsignarEntidadUsuarioCamposValidacion
     */
    @Test
    public void testAsignarEntidadUsuarioCamposValidacion() {
        assertNotNull(NHSPDDCamposValidar.asignarEntidadUsuarioCamposValidacion());
    }

    /**
     * Metodo test para verificar las validaciones de Remover Usuario Entidad Campos Validacion
     */
    @Test
    public void testRemoverUsuarioEntidadCamposValidacion() {
        assertNotNull(NHSPDDCamposValidar.removerUsuarioEntidadCamposValidacion());
    }

    /**
     * Metodo test para verificar las validaciones de Crear Lista Simple
     */
    @Test
    public void testCrearListaSimple() {
        assertNotNull(NHSPDDCamposValidar.crearListaSimple());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Lista Simple
     */
    @Test
    public void testModificarListaSimple() {
        assertNotNull(NHSPDDCamposValidar.modificarListaSimple());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Argumento Lista Simple
     */
    @Test
    public void testRegistrarArgumentoListaSimple() {
        assertNotNull(NHSPDDCamposValidar.registrarArgumentoListaSimple());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Argumento Lista Simple
     */
    @Test
    public void testModificarArgumentoListaSimple() {
        assertNotNull(NHSPDDCamposValidar.modificarArgumentoListaSimple());
    }

    /**
     * Metodo test para verificar las validaciones de Crear Componente Gasto
     */
    @Test
    public void testCrearComponenteGasto() {
        assertNotNull(NHSPDDCamposValidar.crearComponenteGasto());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Componente Gasto
     */
    @Test
    public void testModificarComponenteGasto() {
        assertNotNull(NHSPDDCamposValidar.modificarComponenteGasto());
    }

    /**
     * Metodo test para verificar las validaciones de Cambiar Estado Componente Gasto
     */
    @Test
    public void testCambiarEstadoComponenteGasto() {
        assertNotNull(NHSPDDCamposValidar.cambiarEstadoComponenteGasto());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pot Proyecto Instrumento
     */
    @Test
    public void testRegistrarPotProyectoInstrumento() {
        assertNotNull(NHSPDDCamposValidar.registrarPotProyectoInstrumento());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Pot Proyecto Instrumento
     */
    @Test
    public void testModificarPotProyectoInstrumento() {
        assertNotNull(NHSPDDCamposValidar.modificarPotProyectoInstrumento());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Estado Pot Proyecto Instrumento
     */
    @Test
    public void testModificarEstadoPotProyectoInstrumento() {
        assertNotNull(NHSPDDCamposValidar.modificarEstadoPotProyectoInstrumento());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Linea Inverision
     */
    @Test
    public void testRegistrarLineaInverision() {
        assertNotNull(NHSPDDCamposValidar.registrarLineaInverision());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Linea Inversion
     */
    @Test
    public void testModificarLineaInversion() {
        assertNotNull(NHSPDDCamposValidar.modificarLineaInversion());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Estado Linea Inversion
     */
    @Test
    public void testModificarEstadoLineaInversion() {
        assertNotNull(NHSPDDCamposValidar.modificarEstadoLineaInversion());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Territorializacion
     */
    @Test
    public void testRegistrarTerritorializacion() {
        assertNotNull(NHSPDDCamposValidar.registrarTerritorializacion());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Territorializacion
     */
    @Test
    public void testModificarTerritorializacion() {
        assertNotNull(NHSPDDCamposValidar.modificarTerritorializacion());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Estado Territorializacion
     */
    @Test
    public void testModificarEstadoTerritorializacion() {
        assertNotNull(NHSPDDCamposValidar.modificarEstadoTerritorializacion());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Consecutivo
     */
    @Test
    public void testRegistrarConsecutivo() {
        assertNotNull(NHSPDDCamposValidar.registrarConsecutivo());
    }

    /**
     * Metodo test para verificar las validaciones de CrearEstructuraMeta
     */
    @Test
    public void testCrearEstructuraMeta() {
        assertNotNull(NHSPDDCamposValidar.crearEstructuraMeta());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Consecutivo
     */
    @Test
    public void testModificarConsecutivo() {
        assertNotNull(NHSPDDCamposValidar.modificarConsecutivo());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Estado Consecutivo
     */
    @Test
    public void testModificarEstadoConsecutivo() {
        assertNotNull(NHSPDDCamposValidar.modificarEstadoConsecutivo());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Parametro General
     */
    @Test
    public void testModificarParametroGeneral() {
        assertNotNull(NHSPDDCamposValidar.modificarParametroGeneral());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Estructura Meta
     */
    @Test
    public void testModificarEstructuraMeta() {
        assertNotNull(NHSPDDCamposValidar.modificarEstructuraMeta());
    }

    /**
     * Metodo test para verificar las validaciones de Dar Repuesta Buzon
     */
    @Test
    public void testDarRepuestaBuzon() {
        assertNotNull(NHSPDDCamposValidar.darRepuestaBuzon());
    }

    /**
     * Metodo test para verificar las validaciones de Crear Mensaje
     */
    @Test
    public void testCrearMensaje() {
        assertNotNull(NHSPDDCamposValidar.crearMensaje());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Mensaje
     */
    @Test
    public void testModificarMensaje() {
        assertNotNull(NHSPDDCamposValidar.modificarMensaje());
    }

    /**
     * Metodo test para verificar las validaciones de Cambiar Estado Estructura Meta
     */
    @Test
    public void testCambiarEstadoEstructuraMeta() {
        assertNotNull(NHSPDDCamposValidar.cambiarEstadoEstructuraMeta());
    }

    /**
     * Metodo test para verificar las validaciones de Crear Equipamiento
     */
    @Test
    public void testCrearEquipamiento() {
        assertNotNull(NHSPDDCamposValidar.crearEquipamiento());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Equipamiento
     */
    @Test
    public void testModificarEquipamiento() {
        assertNotNull(NHSPDDCamposValidar.modificarEquipamiento());
    }

    /**
     * Metodo test para verificar las validaciones de Cambiar Estado Equipamiento
     */
    @Test
    public void testCambiarEstadoEquipamiento() {
        assertNotNull(NHSPDDCamposValidar.cambiarEstadoEquipamiento());
    }

    /**
     * Metodo test para verificar las validaciones de Cambiar Estado Informacion Presupuestal
     */
    @Test
    public void testCambiarEstadoInformacionPresupuestal() {
        assertNotNull(NHSPDDCamposValidar.cambiarEstadoInformacionPresupuestal());
    }

    /**
     * Metodo test para verificar las validaciones de Crear Informacion Presupuestal
     */
    @Test
    public void testCrearInformacionPresupuestal() {
        assertNotNull(NHSPDDCamposValidar.crearInformacionPresupuestal());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Informacion Presupuestal
     */
    @Test
    public void testModificarInformacionPresupuestal() {
        assertNotNull(NHSPDDCamposValidar.modificarInformacionPresupuestal());
    }

    /**
     * Metodo test para verificar las validaciones de Cargar Archivo Plano
     */
    @Test
    public void testCargarArchivoPlano() {
        assertNotNull(NHSPDDCamposValidar.cargarArchivoPlano());
    }

    /**
     * Metodo test para verificar las validaciones de Obtener Archivo Plano
     */
    @Test
    public void testObtenerArchivoPlano() {
        assertNotNull(NHSPDDCamposValidar.obtenerArchivoPlano());
    }

    /**
     * Metodo test para verificar las validaciones de Obtener Archivo Plano Por Id
     */
    @Test
    public void testObtenerArchivoPlanoPorId() {
        assertNotNull(NHSPDDCamposValidar.obtenerArchivoPlanoPorId());
    }

    /**
     * Metodo test para verificar las validaciones de Crear Historial Administrativo
     */
    @Test
    public void testCrearHistorialAdministrativo() {
        assertNotNull(NHSPDDCamposValidar.crearHistorialAdministrativo());
    }

    /**
     * Metodo test para verificar las validaciones de Crear Historial Sectorial
     */
    @Test
    public void testCrearHistorialSectorial() {
        assertNotNull(NHSPDDCamposValidar.crearHistorialSectorial());
    }

    /**
     * Metodo test para verificar las validaciones de Crear Funcionario Clave Entidad
     */
    @Test
    public void testCrearFuncionarioClaveEntidad() {
        assertNotNull(NHSPDDCamposValidar.crearFuncionarioClaveEntidad());
    }

    /**
     * Metodo test para verificar las validaciones de Consultar Usuarios
     */
    @Test
    public void testConsultarUsuarios() {
        assertNotNull(NHSPDDCamposValidar.consultarUsuarios());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Buzon Notificacion
     */
    @Test
    public void testRegistrarBuzonNotificacion() {
        assertNotNull(NHSPDDCamposValidar.registrarBuzonNotificacion());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Compromiso Especifico
     */
    @Test
    public void testRegistrarPddCompromisoEspecifico() {
        assertNotNull(NHSPDDCamposValidar.registrarPddCompromisoEspecifico());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Pdd Compromiso Especifico
     */
    @Test
    public void testModificarPddCompromisoEspecifico() {
        assertNotNull(NHSPDDCamposValidar.modificarPddCompromisoEspecifico());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Prb Valoracion
     */
    @Test
    public void testRegistrarPddPrbValoracion() {
        assertNotNull(NHSPDDCamposValidar.registrarPddPrbValoracion());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Competencia Asociada
     */
    @Test
    public void testRegistrarPddCompetenciaAsociada() {
        assertNotNull(NHSPDDCamposValidar.registrarPddCompetenciaAsociada());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Compromiso Estrategico
     */
    @Test
    public void testRegistrarCompromisoEstrategico() {
        assertNotNull(NHSPDDCamposValidar.registrarCompromisoEstrategico());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Compromiso Estrategico
     */
    @Test
    public void testModificarCompromisoEstrategico() {
        assertNotNull(NHSPDDCamposValidar.modificarCompromisoEstrategico());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Compromiso
     */
    @Test
    public void testRegistrarPddCompromiso() {
        assertNotNull(NHSPDDCamposValidar.registrarPddCompromiso());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Registrar Pdd
     */
    @Test
    public void testModificarRegistrarPdd() {
        assertNotNull(NHSPDDCamposValidar.registrarPdd());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Pdd
     */
    @Test
    public void testModificarPdd() {
        assertNotNull(NHSPDDCamposValidar.modificarPdd());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Nivel
     */
    @Test
    public void testRegistrarPddNivel() {
        assertNotNull(NHSPDDCamposValidar.registrarPddNivel());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Funcionario Clave Entidad
     */
    @Test
    public void testModificarFuncionarioClaveEntidad() {
        assertNotNull(NHSPDDCamposValidar.modificarFuncionarioClaveEntidad());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Meta
     */
    @Test
    public void testRegistrarPddMeta() {
        assertNotNull(NHSPDDCamposValidar.registrarPddMeta());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Obra Concreta
     */
    @Test
    public void testRegistrarPddObraConcreta() {
        assertNotNull(NHSPDDCamposValidar.registrarPddObraConcreta());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Obra Concreta
     */
    @Test
    public void testModificarObraConcreta() {
        assertNotNull(NHSPDDCamposValidar.modificarObraConcreta());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Pdd Meta
     */
    @Test
    public void testModificarPddMeta() {
        assertNotNull(NHSPDDCamposValidar.modificarPddMeta());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Problematica
     */
    @Test
    public void testRegistrarPddProblematica() {
        assertNotNull(NHSPDDCamposValidar.registrarPddProblematica());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Pdd Problematica
     */
    @Test
    public void testModificarPddProblematica() {
        assertNotNull(NHSPDDCamposValidar.modificarPddProblematica());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Pbr Poblacion
     */
    @Test
    public void testRegistrarPddPbrPoblacion() {
        assertNotNull(NHSPDDCamposValidar.registrarPddPbrPoblacion());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Pdd Pbr Poblacion
     */
    @Test
    public void testModificarPddPbrPoblacion() {
        assertNotNull(NHSPDDCamposValidar.modificarPddPbrPoblacion());

    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Prb Indicador
     */
    @Test
    public void testRegistrarPddPrbIndicador() {
        assertNotNull(NHSPDDCamposValidar.registrarPddPrbIndicador());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Pdd Prb Indicador
     */
    @Test
    public void testModificarPddPrbIndicador() {
        assertNotNull(NHSPDDCamposValidar.modificarPddPrbIndicador());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Meta Resultado
     */
    @Test
    public void testRegistrarPddMetaResultado() {
        assertNotNull(NHSPDDCamposValidar.registrarPddMetaResultado());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Pdd Meta Resultado
     */
    @Test
    public void testModificarPddMetaResultado() {
        assertNotNull(NHSPDDCamposValidar.modificarPddMetaResultado());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdd Indicador
     */
    @Test
    public void testRegistrarPddIndicador() {
        assertNotNull(NHSPDDCamposValidar.registrarPddIndicador());
    }

    /**
     * Metodo test para verificar las validaciones de ModificarPddIndicador
     */
    @Test
    public void testModificarPddIndicador() {
        assertNotNull(NHSPDDCamposValidar.modificarPddIndicador());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Proyecto Inversion TAB Indentificacion Proyecto
     */
    @Test
    public void testRegistrarProyectoInversion_TAB_IndentificacionProyecto() {
        assertNotNull(NHSPDDCamposValidar.registrarProyectoInversionTABIndentificacionProyecto());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Pdd Compromiso
     */
    @Test
    public void testModificarPddCompromiso() {
        assertNotNull(NHSPDDCamposValidar.modificarPddCompromiso());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Iniciativa Ciudadana
     */
    @Test
    public void testRegistrarIniciativaCiudadana() {
        assertNotNull(NHSPDDCamposValidar.registrarIniciativaCiudadana());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Iniciativa Ciudadana
     */
    @Test
    public void testModificarIniciativaCiudadana() {
        assertNotNull(NHSPDDCamposValidar.modificarIniciativaCiudadana());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Proyecto Inversion TAB Indentificacion Proyecto
     */
    @Test
    public void testRegistrarProyectoInversionTABIndentificacionProyecto() {
        assertNotNull(NHSPDDCamposValidar.registrarProyectoInversionTABIndentificacionProyecto());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Bp Proy Inv Aporte
     */
    @Test
    public void testRegistrarBpProyInvAporte() {
        assertNotNull(NHSPDDCamposValidar.registrarBpProyInvAporte());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Ip Pot
     */
    @Test
    public void testRegistrarIpPot() {
        assertNotNull(NHSPDDCamposValidar.registrarIpPot());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Ip Pot
     */
    @Test
    public void testModificarIpPot() {
        assertNotNull(NHSPDDCamposValidar.modificarIpPot());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdl
     */
    @Test
    public void testRegistrarPdl() {
        assertNotNull(NHSPDDCamposValidar.registrarPdl());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdl Nivel
     */
    @Test
    public void testRegistrarPdlNivel() {
        assertNotNull(NHSPDDCamposValidar.registrarPdlNivel());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pdl Nivel Atributo
     */
    @Test
    public void testRegistrarPdlNivelAtributo() {
        assertNotNull(NHSPDDCamposValidar.registrarPdlNivelAtributo());
    }

    /**
     * Metodo test para verificar las validaciones de Registrar Pot Obra
     * @throws Exception excepcion general
     */

    @Test
    public void testRegistrarPotObra() throws Exception {
        assertNotNull(NHSPDDCamposValidar.registrarPotObra());
    }

    /**
     * Metodo test para verificar las validaciones de Modificar Pot Obra
     * @throws Exception excepcion general
     */
    @Test
    public void testModificarPotObra() throws Exception {
        assertNotNull(NHSPDDCamposValidar.modificarPotObra());
    }

    /**
     * Metodo test para verificar las validaciones de Obtener Pot Intrumento Por Id Pot
     * @throws Exception excepcion general
     */
    @Test
    public void testObtenerPotIntrumentoPorIdPot() throws Exception {
        assertNotNull(NHSPDDCamposValidar.obtenerPotIntrumentoPorIdPot());
    }

    /**
     * Metodo test para verificar las validaciones de Registra Pot Instrumento
     * @throws Exception excepcion general
     */
    @Test
    public void testRegistraPotInstrumento() throws Exception {
        assertNotNull(NHSPDDCamposValidar.registraPotInstrumento());
    }

}
