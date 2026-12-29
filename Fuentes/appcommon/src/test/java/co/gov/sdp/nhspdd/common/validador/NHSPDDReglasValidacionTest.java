package co.gov.sdp.nhspdd.common.validador;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

import org.junit.Before;
import org.junit.Test;

import co.gov.sdp.nhspdd.common.dto.ArchivoProcesadoDTO;
import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.ComponenteGastoDTO;
import co.gov.sdp.nhspdd.common.dto.ComponenteGestionUsuarioDTO;
import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.EquipamientoDTO;
import co.gov.sdp.nhspdd.common.dto.EstructuraMetaDTO;
import co.gov.sdp.nhspdd.common.dto.FuncionarioClaveEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.HistorialAdministrativoDTO;
import co.gov.sdp.nhspdd.common.dto.HistorialSectorialDTO;
import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelDTO;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.ProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ProyectosInversionUsuarioDTO;
import co.gov.sdp.nhspdd.common.dto.TerritorializacionDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAporteDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;

/**
 * Clase que contiene los metodos con las correspondientes reglas de validaciones de campos NHSPDD
 *
 * @author Bryan Muños
 * @version 1.0 19/05/2020
 */
public class NHSPDDReglasValidacionTest {

    private UsuariosDTO usuarioDTO;
    private ComponenteGestionUsuarioDTO componenteGestionUsuarioDTO;
    private ListaSimpleDTO listaSimpleDTO;
    private ProyectoInversionDTO proyectoInversionDTO;
    private ProyectosInversionUsuarioDTO proyectosInversionUsuarioDTO;
    private EntidadDTO entidadDTO;
    private EstructuraMetaDTO estructuraMetaDTO;
    private UsuarioEntidadDTO usuarioEntidadDTO;
    private ArgumentoListaSimpleDTO argumentoListaSimpleDTO;
    private ComponenteGastoDTO componenteGastoDTO;
    private PotProyectoInstrumentoDTO potProyectoInstrumentoDTO;
    private LineaDeInversionDTO lineaDeInversionDTO;
    private TerritorializacionDTO territorializacionDTO;
    private ConsecutivoDTO consecutivoDTO;
    private ParametroGeneralDTO parametroGeneralDTO;
    private BuzonNotificacionesDTO buzonNotificacionesDTO;
    private ConfiguracionNotificacionDTO configuracionNotificacionDTO;
    private EquipamientoDTO equipamientoDTO;
    private InformacionPresupuestalDTO informacionPresupuestalDTO;
    private ArchivoProcesadoDTO archivoProcesadoDTO;
    private HistorialAdministrativoDTO historialAdministrativoDTO;
    private HistorialSectorialDTO historialSectorialDTO;
    private FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO;
    private UsuariosDTO usuariosDTO;
    private PddCompromisoEspecificoDTO pddCompromisoEspecificoDTO;
    private PddCompetenciaAsociadaDTO pddCompetenciaAsociadaDTO;
    private PddPrbValoracionDTO pddPrbValoracionDTO;
    private CompromisoEstrategicoDTO compromisoEstrategicoDTO;
    private PddCompromisoDTO pddCompromiso;
    private PddDTO pddDTO;
    private PddNivelDTO pddNivelDTO;
    private PddMetaDTO pddMetaDTO;
    private PddObraConcretaDTO pddObraConcretaDTO;
    private PddPrbPoblacionDTO pddPrbPoblacionDTO;
    private PddProblematicaDTO pddProblematicaDTO;
    private PddPrbIndicadorDTO pddPrbIndicadorDTO;
    private PddMetaResultadoDTO pddMetaResultadoDTO;
    private PddIndicadorDTO pddIndicadorDTO;
    private BpIniciativaCiudadanaDTO bpIniciativaCiudadanaDTO;
    private BpProyectoInversionDTO bpProyectoInversionDTO;
    private BpProyInvAporteDTO bpProyInvAporteDTO;
    private PotDTO potDTO;
    private PdlDTO pdlDTO;
    private PdlNivelDTO pdlNivelDTO;
    private PdlNivelAtributoDTO pdlNivelAtributoDTO;
    private PotObraDTO potObraDTO;
    private Map<String, Boolean> camposAValidar;
    private PotInstrumentoDTO potInstrumentoDTO;

    /**
     * Metodo constructor
     *
     * @throws Exception general
     */
    @Before
    public void setUp() throws Exception {
        usuarioDTO = new UsuariosDTO();
        componenteGestionUsuarioDTO = new ComponenteGestionUsuarioDTO();
        listaSimpleDTO = new ListaSimpleDTO();
        proyectoInversionDTO = new ProyectoInversionDTO();
        proyectosInversionUsuarioDTO = new ProyectosInversionUsuarioDTO();
        entidadDTO = new EntidadDTO();
        estructuraMetaDTO = new EstructuraMetaDTO();
        usuarioEntidadDTO = new UsuarioEntidadDTO();
        argumentoListaSimpleDTO = new ArgumentoListaSimpleDTO();
        componenteGastoDTO = new ComponenteGastoDTO();
        potProyectoInstrumentoDTO = new PotProyectoInstrumentoDTO();
        lineaDeInversionDTO = new LineaDeInversionDTO();
        territorializacionDTO = new TerritorializacionDTO();
        consecutivoDTO = new ConsecutivoDTO();
        parametroGeneralDTO = new ParametroGeneralDTO();
        buzonNotificacionesDTO = new BuzonNotificacionesDTO();
        configuracionNotificacionDTO = new ConfiguracionNotificacionDTO();
        equipamientoDTO = new EquipamientoDTO();
        informacionPresupuestalDTO = new InformacionPresupuestalDTO();
        archivoProcesadoDTO = new ArchivoProcesadoDTO();
        historialAdministrativoDTO = new HistorialAdministrativoDTO();
        historialSectorialDTO = new HistorialSectorialDTO();
        funcionarioClaveEntidadDTO = new FuncionarioClaveEntidadDTO();
        usuariosDTO = new UsuariosDTO();
        pddCompromisoEspecificoDTO = new PddCompromisoEspecificoDTO();
        camposAValidar = new HashMap<>();
        pddCompetenciaAsociadaDTO = new PddCompetenciaAsociadaDTO();
        pddPrbValoracionDTO = new PddPrbValoracionDTO();
        compromisoEstrategicoDTO = new CompromisoEstrategicoDTO();
        pddCompromiso = new PddCompromisoDTO();
        pddDTO = new PddDTO();
        pddMetaDTO = new PddMetaDTO();
        pddObraConcretaDTO = new PddObraConcretaDTO();
        pddPrbPoblacionDTO = new PddPrbPoblacionDTO();
        pddProblematicaDTO = new PddProblematicaDTO();
        pddPrbIndicadorDTO = new PddPrbIndicadorDTO();
        pddMetaResultadoDTO = new PddMetaResultadoDTO();
        pddIndicadorDTO = new PddIndicadorDTO();
        bpIniciativaCiudadanaDTO = new BpIniciativaCiudadanaDTO();
        bpProyectoInversionDTO = new BpProyectoInversionDTO();
        pddNivelDTO = new PddNivelDTO();
        bpProyInvAporteDTO = new BpProyInvAporteDTO();
        potDTO = new PotDTO();
        pdlDTO = new PdlDTO();
        potObraDTO = new PotObraDTO();
        potInstrumentoDTO = new PotInstrumentoDTO();
        pdlNivelDTO = new PdlNivelDTO();
        pdlNivelAtributoDTO = new PdlNivelAtributoDTO();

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
    public void testConstructorIsPrivate() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        Constructor<NHSPDDReglasValidacion> constructor = NHSPDDReglasValidacion.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()));
        constructor.setAccessible(true);
        constructor.newInstance();
    }

    /**
     * Metodo test para verificar las validaciones de Usuario
     */
    @Test
    public void testValidarUsuario() {
        assertNotNull(NHSPDDReglasValidacion.validarUsuario(usuarioDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Componente Gestion Usuario
     */
    @Test
    public void testValidarComponenteGestionUsuario() {
        assertNotNull(NHSPDDReglasValidacion.validarComponenteGestionUsuario(componenteGestionUsuarioDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Lista Simple
     */
    @Test
    public void testValidarListaSimple() {
        assertNotNull(NHSPDDReglasValidacion.validarListaSimple(listaSimpleDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Proyecto Inversion
     */
    @Test
    public void testValidarProyectoInversion() {
        assertNotNull(NHSPDDReglasValidacion.validarProyectoInversion(proyectoInversionDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Proyectos Inversion Usuario
     */
    @Test
    public void testValidarProyectosInversionUsuario() {
        assertNotNull(NHSPDDReglasValidacion.validarProyectosInversionUsuario(proyectosInversionUsuarioDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Entidad
     */
    @Test
    public void testValidarEntidad() {
        assertNotNull(NHSPDDReglasValidacion.validarEntidad(entidadDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Estrucura Meta
     */
    @Test
    public void testValidarEstrucuraMeta() {
        assertNotNull(NHSPDDReglasValidacion.validarEstrucuraMeta(estructuraMetaDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Usuario Entidad
     */
    @Test
    public void testValidarUsuarioEntidad() {
        assertNotNull(NHSPDDReglasValidacion.validarUsuarioEntidad(usuarioEntidadDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Argumento Lista Simple
     */
    @Test
    public void testValidarArgumentoListaSimple() {
        assertNotNull(NHSPDDReglasValidacion.validarArgumentoListaSimple(argumentoListaSimpleDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Componente Gasto
     */
    @Test
    public void testValidarComponenteGasto() {
        assertNotNull(NHSPDDReglasValidacion.validarComponenteGasto(componenteGastoDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pot Proyecto Instrumento
     */
    @Test
    public void testValidarPotProyectoInstrumento() {
        assertNotNull(NHSPDDReglasValidacion.validarPotProyectoInstrumento(potProyectoInstrumentoDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Linea Inversion
     */
    @Test
    public void testValidarLineaInversion() {
        assertNotNull(NHSPDDReglasValidacion.validarLineaInversion(lineaDeInversionDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Territorializacion
     */
    @Test
    public void testValidarTerritorializacion() {
        assertNotNull(NHSPDDReglasValidacion.validarTerritorializacion(territorializacionDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Consecutivo
     */
    @Test
    public void testValidarConsecutivo() {
        assertNotNull(NHSPDDReglasValidacion.validarConsecutivo(consecutivoDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de ParametroGeneral
     */
    @Test
    public void testValidarParametroGeneral() {
        assertNotNull(NHSPDDReglasValidacion.validarParametroGeneral(parametroGeneralDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Buzon Notificacion
     */
    @Test
    public void testValidarBuzonNotificacion() {
        assertNotNull(NHSPDDReglasValidacion.validarBuzonNotificacion(buzonNotificacionesDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Configuracion Notificacion
     */
    @Test
    public void testValidarConfiguracionNotificacion() {
        assertNotNull(NHSPDDReglasValidacion.validarConfiguracionNotificacion(configuracionNotificacionDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Validar Equipamiento
     */
    @Test
    public void testValidarEquipamiento() {
        assertNotNull(NHSPDDReglasValidacion.validarEquipamiento(equipamientoDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Informacion Presupuestal
     */
    @Test
    public void testValidarInformacionPresupuestal() {
        assertNotNull(NHSPDDReglasValidacion.validarInformacionPresupuestal(informacionPresupuestalDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Archivo Procesado
     */
    @Test
    public void testValidarArchivoProcesado() {
        assertNotNull(NHSPDDReglasValidacion.validarArchivoProcesado(archivoProcesadoDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Crear Historial Administrativo
     */
    @Test
    public void testValidarCrearHistorialAdministrativo() {
        assertNotNull(NHSPDDReglasValidacion.validarCrearHistorialAdministrativo(historialAdministrativoDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Crear Historial Sectorial
     */
    @Test
    public void testValidarCrearHistorialSectorial() {
        assertNotNull(NHSPDDReglasValidacion.validarCrearHistorialSectorial(historialSectorialDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Funcionario Clave Entidad
     */
    @Test
    public void testValidarFuncionarioClaveEntidad() {
        assertNotNull(NHSPDDReglasValidacion.validarCrearFuncionarioClaveEntidad(funcionarioClaveEntidadDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Consultar Usuario
     */
    @Test
    public void testValidarConsultarUsuario() {
        assertNotNull(NHSPDDReglasValidacion.consultarUsuario(usuariosDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Compromiso Especifico
     */
    @Test
    public void testValidarPddCompromisoEspecifico() {
        assertNotNull(NHSPDDReglasValidacion.validarPddCompromisoEspecifico(pddCompromisoEspecificoDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Competencia Asociada
     */
    @Test
    public void testValidarPddCompetenciaAsociada() {
        assertNotNull(NHSPDDReglasValidacion.validarPddCompetenciaAsociada(pddCompetenciaAsociadaDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Prb Valoracion
     */
    @Test
    public void testValidarPddPrbValoracion() {
        assertNotNull(NHSPDDReglasValidacion.validarPddPrbValoracion(pddPrbValoracionDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Validar Compromiso Estrategico
     */
    @Test
    public void testValidarCompromisoEstrategico() {
        assertNotNull(NHSPDDReglasValidacion.validarCompromisoEstrategico(compromisoEstrategicoDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Compromiso
     */
    @Test
    public void testValidarPddCompromiso() {
        assertNotNull(NHSPDDReglasValidacion.validarPddCompromiso(pddCompromiso, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd
     */
    @Test
    public void testValidarPdd() {
        assertNotNull(NHSPDDReglasValidacion.validarPdd(pddDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Nivel
     */
    @Test
    public void testValidarPddNivel() {
        assertNotNull(NHSPDDReglasValidacion.validarPddNivel(pddNivelDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Meta
     */
    @Test
    public void testValidarPddMeta() {
        assertNotNull(NHSPDDReglasValidacion.validarPddMeta(pddMetaDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Obra Concreta
     */
    @Test
    public void testValidarPddObraConcreta() {
        assertNotNull(NHSPDDReglasValidacion.validarPddObraConcreta(pddObraConcretaDTO, camposAValidar));

    }

    /**
     * Metodo test para verificar las validaciones de Pdd Pbr Poblacion
     */
    @Test
    public void testValidarPddPbrPoblacion() {
        assertNotNull(NHSPDDReglasValidacion.validarPddPbrPoblacion(pddPrbPoblacionDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Problematica
     */
    @Test
    public void testValidarPddProblematica() {
        assertNotNull(NHSPDDReglasValidacion.validarPddProblematica(pddProblematicaDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Prb Indicador
     */
    @Test
    public void testValidarPddPrbIndicador() {
        assertNotNull(NHSPDDReglasValidacion.validarPddPrbIndicador(pddPrbIndicadorDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Meta Resultado
     */
    @Test
    public void testValidarPddMetaResultado() {
        assertNotNull(NHSPDDReglasValidacion.validarPddMetaResultado(pddMetaResultadoDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Indicador Y Prb Indicador
     */
    @Test
    public void testValidarPddIndicadorYPrbIndicador() {
        assertNotNull(NHSPDDReglasValidacion.validarPddIndicadorYPrbIndicador(pddPrbIndicadorDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdd Indicador
     */
    @Test
    public void testValidarPddIndicador() {
        assertNotNull(NHSPDDReglasValidacion.validarPddIndicador(pddIndicadorDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Iniciativa Ciudadana
     */
    @Test
    public void testValidarIniciativaCiudadana() {
        assertNotNull(NHSPDDReglasValidacion.validarIniciativaCiudadana(bpIniciativaCiudadanaDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Proyecto Inversion TAB Indentificacion Proyecto
     */
    @Test
    public void testValidarProyectoInversionTABIndentificacionProyecto() {
        assertNotNull(NHSPDDReglasValidacion.validarProyectoInversionTABIndentificacionProyecto(bpProyectoInversionDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Bp Proy Inv Aporte
     */
    @Test
    public void testValidarBpProyInvAporte() {
        assertNotNull(NHSPDDReglasValidacion.validarBpProyInvAporte(bpProyInvAporteDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Validar Ip Pot
     */
    @Test
    public void testValidarIpPot() {
        assertNotNull(NHSPDDReglasValidacion.validarIpPot(potDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdl
     */
    @Test
    public void testValidarPdl() {
        assertNotNull(NHSPDDReglasValidacion.validarPdl(pdlDTO, camposAValidar));

    }

    /**
     * Metodo test para verificar las validaciones de Pdl Nivel
     */
    @Test
    public void testValidarPdlNivel() {
        assertNotNull(NHSPDDReglasValidacion.validarPdlNivel(pdlNivelDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pdl Nivel Atributo
     */
    @Test
    public void testValidarPdlNivelAtributo() {
        assertNotNull(NHSPDDReglasValidacion.validarPdlNivelAtributo(pdlNivelAtributoDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pot Obra
     *
     * @throws Exception excepcion general
     */
    @Test
    public void testValidarPotObra() throws Exception {
        assertNotNull(NHSPDDReglasValidacion.validarPotObra(potObraDTO, camposAValidar));
    }

    /**
     * Metodo test para verificar las validaciones de Pot Intrumento
     *
     * @throws Exception excepcion general
     */
    @Test
    public void testValidarPotIntrumento() throws Exception {
        assertNotNull(NHSPDDReglasValidacion.validarPotIntrumento(potInstrumentoDTO, camposAValidar));
    }

}
