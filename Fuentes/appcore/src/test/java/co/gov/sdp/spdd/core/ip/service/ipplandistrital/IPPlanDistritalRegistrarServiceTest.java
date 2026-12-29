/**
 *
 */
package co.gov.sdp.spdd.core.ip.service.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.service.ip.administracionppi.IAdministraciosPPIService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de registro
 * de IP Plan Test
 *
 * @author Bryan Muños
 * @version 1.0 27/04/2020
 */
@ExtendWith(MockitoExtension.class)
class IPPlanDistritalRegistrarServiceTest {

    @InjectMocks
    IPPlanDistritalRegistrarService iPPlanDistritalRegistrarService;

    @Mock
    ISessionFacadeIP sessionFacadeIP;

    @Mock
    ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    SPDDLogger spddLogger;

    @Mock
    AuditoriaUtil auditoriaUtil;

    @Mock
    ObjectMapper objectMapper;

    @Mock
    ISessionFacadePA sessionFacadePA;

    @Mock
    AuditoriaUtil auditoria;

    @Mock
    AppCoreUtil appCoreUtil;

    @Mock
    IAdministraciosPPIService tablasPPI;


    /**
     * Metodo que permite registrar Pdd
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void registrarPdd() throws SpddExceptions, JsonProcessingException {
        PddDTO peticion = new PddDTO();
        peticion.setIdLsNiveles(1L);
        PddDTO respuesta = new PddDTO();
        respuesta.setIdPlanDesarrollo(1L);
        PddDTO registroAuditoria = new PddDTO();
        registroAuditoria.setIdPlanDesarrollo(1L);
        PddDTO res;
        respuesta.setIdLsNiveles(1L);
        ReglaNegocioLsDTO reglaLsNumeroNiveles = new ReglaNegocioLsDTO();
        reglaLsNumeroNiveles.setValor(1L);
        reglaLsNumeroNiveles.setLlave("PDD_NIVEL_3");
        when(sessionFacadeAFS.consultarReglaNegocioLsPorValor(peticion.getIdLsNiveles())).thenReturn(reglaLsNumeroNiveles);
        when(sessionFacadeIP.guardarPdd(peticion)).thenReturn(respuesta);
        when(sessionFacadeIP.consultarPddPorID(respuesta.getIdPlanDesarrollo())).thenReturn(registroAuditoria);

        res = iPPlanDistritalRegistrarService.registrarPdd(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);
    }

    /**
     * Metodo que permite Registrar Pdd Nivel Atributo
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddNivelAtributo() throws SpddExceptions, JsonProcessingException {
        PddNivelAtributoDTO peticion = getPddNivelAtributoDTO();
        PddNivelAtributoDTO respuesta = getPddNivelAtributoDTO();
        PddNivelAtributoDTO pddNivelAtributoDTOAux = getPddNivelAtributoDTO();
        PddNivelAtributoDTO res;
        PddNivelDTO pddNivelDTO = new PddNivelDTO();
        pddNivelDTO.setIdPlanDesarrollo(1L);
        pddNivelDTO.setIdPddNivel(3L);
        pddNivelDTO.setCodNivel(3L);
        respuesta.setIdAtributo(1L);
        GenericoDTO genericoPddNiveles = new GenericoDTO();
        List<PddNivelDTO> lista = new ArrayList<PddNivelDTO>();
        lista.add(pddNivelDTO);
        genericoPddNiveles.setLstObjectsDTO(new ArrayList<>(lista));
        when(objectMapper.convertValue(genericoPddNiveles.getLstObjectsDTO().get(genericoPddNiveles.getLstObjectsDTO().size() - 1), iPPlanDistritalRegistrarService.typeReferencePddNivelDTO)).thenReturn(pddNivelDTO);
        when(sessionFacadeIP.consultarPddNivelPorIdPlanDesarrollo(pddNivelDTO.getIdPlanDesarrollo())).thenReturn(genericoPddNiveles);
        when(sessionFacadeIP.consultarPddNivelPorID(peticion.getIdPddNivel())).thenReturn(pddNivelDTO);
        when(sessionFacadeIP.consultarPddNivelAtributoPorDenominacionYIdPddNivel(peticion.getDenominacion(), peticion.getIdPddNivel())).thenReturn(pddNivelAtributoDTOAux);
        when(sessionFacadeIP.guardarPddNivelAtributo(peticion)).thenReturn(respuesta);
        when(sessionFacadeIP.consultarPddNivelAtributoPorId(respuesta.getIdAtributo())).thenReturn(respuesta);
        res = iPPlanDistritalRegistrarService.registrarPddNivelAtributo(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

    }

    /**
     * Metodo que permite obtener Pdd Nivel Atributo DTO
     *
     * @return objeto de tipo PddNivelAtributoDTO que contiene la informacion requerida
     */
    private PddNivelAtributoDTO getPddNivelAtributoDTO() {
        PddNivelAtributoDTO peticion = new PddNivelAtributoDTO();
        peticion.setIdPddNivel(3L);
        peticion.setDenominacion("Deno");
        peticion.setStringIdPddNivel("Nivel");
        return peticion;
    }

    /**
     * Metodo que permite registrar Pdl Nivel Atributo
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void registrarPdlNivelAtributo() throws SpddExceptions, JsonProcessingException {
        PdlNivelAtributoDTO peticion = getPdlNivelAtributoDTO();
        PdlNivelAtributoDTO pdlNivelAtributoDTOAux = getPdlNivelAtributoDTO();
        PdlNivelAtributoDTO registroAuditoria = getPdlNivelAtributoDTO();
        PdlNivelDTO pdlNivelDTO = new PdlNivelDTO();
        PdlNivelAtributoDTO respuesta = getPdlNivelAtributoDTO();
        pdlNivelDTO.setIdPlanLocal(1L);
        pdlNivelDTO.setIdPdlNivel(1L);
        respuesta.setIdAtributo(1L);
        PdlNivelAtributoDTO res;
        List<PdlNivelDTO> lista = new ArrayList<PdlNivelDTO>();
        lista.add(pdlNivelDTO);
        lista.add(pdlNivelDTO);
        GenericoDTO genericopdlNiveles = new GenericoDTO();


        genericopdlNiveles.setLstObjectsDTO(new ArrayList<>(lista));
        when(sessionFacadeIP.consultarTodosPdlNivelPorIdPlanLocal(pdlNivelDTO.getIdPlanLocal())).thenReturn(genericopdlNiveles);
        when(sessionFacadeIP.consultarPdlNivelPorId(peticion.getIdPdlNivel())).thenReturn(pdlNivelDTO);
        when(sessionFacadeIP.consultarPdlNivelAtributoPorDenominacionYIdPdlNivel(peticion.getDenominacion(), peticion.getIdPdlNivel())).thenReturn(pdlNivelAtributoDTOAux);
        when(objectMapper.convertValue(genericopdlNiveles.getLstObjectsDTO().get(genericopdlNiveles.getLstObjectsDTO().size() - 1), iPPlanDistritalRegistrarService.typeReferencePdlNivelDTO)).thenReturn(pdlNivelDTO);
        when(sessionFacadeIP.guardarPdlNivelAtributo(peticion)).thenReturn(respuesta);
        when(sessionFacadeIP.consultarPdlNivelAtributoPorId(respuesta.getIdAtributo())).thenReturn(registroAuditoria);
        res = iPPlanDistritalRegistrarService.registrarPdlNivelAtributo(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

    }

    /**
     * Metodo que permite obtener Pdl Nivel Atributo DTO
     *
     * @return objeto de tipo PdlNivelAtributoDTO que contiene la informacion requerida
     */
    private PdlNivelAtributoDTO getPdlNivelAtributoDTO() {
        PdlNivelAtributoDTO pdlNivelAtributoDTO = new PdlNivelAtributoDTO();

        pdlNivelAtributoDTO.setDenominacion("prueba unitaria");
        pdlNivelAtributoDTO.setIdPdlNivel(1L);
        return pdlNivelAtributoDTO;
    }

    /**
     * Metodo que permite Guardar Pdd Proyecto Sgr Avance
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testGuardarPddProyectoSgrAvance() throws SpddExceptions {

        PddProyectoSgrAvanceDTO peticion = getPddProyectoSgrAvanceDTO();

        PddProyectoSgrAvanceDTO respuesta = getPddProyectoSgrAvanceDTO();

        respuesta.setIdSgrAvance(2L);

        when(sessionFacadeIP.guardarPddProyectoSgrAvance(peticion)).thenReturn(respuesta);

        PddProyectoSgrAvanceDTO res = null;
        try {
            res = iPPlanDistritalRegistrarService.guardarPddProyectoSgrAvance(peticion);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

        res.setIdSgrAvance(null);

        try {
            res = iPPlanDistritalRegistrarService.guardarPddProyectoSgrAvance(peticion);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite obtener Pdd Proyecto Sgr Avance DTO
     *
     * @return objeto de tipo PddProyectoSgrAvanceDTO que contiene la informacion requerida
     */
    private PddProyectoSgrAvanceDTO getPddProyectoSgrAvanceDTO() {

        PddProyectoSgrAvanceDTO peticion = new PddProyectoSgrAvanceDTO();

        peticion.setAporte(new BigDecimal("0"));
        peticion.setObservaciones("observaciones");
        peticion.setFechaCreacion("29/10/2020");
        peticion.setFechaReporte("29/10/2020");
        peticion.setIdProySgr(1L);

        return peticion;
    }

    /**
     * Metodo que permite registrar Pdd Ajuste Concejo
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void registrarPddAjusteConcejo() throws SpddExceptions, JsonProcessingException {
        PddAjusteConcejoDTO pddAjusteConsejoDTO = new PddAjusteConcejoDTO();
        pddAjusteConsejoDTO.setJustificacion("ajuste");
        PddAjusteConcejoDTO respuesta = new PddAjusteConcejoDTO();
        respuesta.setIdAjuste(1L);
        PddAjusteConcejoDTO res;
        when(sessionFacadeIP.guardarPddAjusteConcejo(pddAjusteConsejoDTO)).thenReturn(respuesta);
        res = iPPlanDistritalRegistrarService.registrarPddAjusteConcejo(pddAjusteConsejoDTO);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);
    }

    /**
     * Metodo que permite Registrar Metas Resultado
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testRegistrarMetasResultado() throws SpddExceptions {

        PddMetaResultadoSegDTO peticion = getPddMetaResultadoSegDTO();

        PddMetaResultadoSegDTO respuesta = getPddMetaResultadoSegDTO();

        respuesta.setIdPddMrSeg(2L);

        when(sessionFacadeIP.guardarPddMetaResultadoSeg(peticion)).thenReturn(respuesta);

        PddMetaResultadoSegDTO res = null;
        try {
            res = iPPlanDistritalRegistrarService.registrarMetasResultado(peticion);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

        res.setIdPddMrSeg(null);

        try {
            res = iPPlanDistritalRegistrarService.registrarMetasResultado(peticion);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite obtener Pdd Meta Resultado Seg DTO
     *
     * @return objeto de tipo PddMetaResultadoSegDTO que contiene la informacion requerida
     */
    private PddMetaResultadoSegDTO getPddMetaResultadoSegDTO() {

        PddMetaResultadoSegDTO peticion = new PddMetaResultadoSegDTO();

        peticion.setFechaReporte("20/10/2020");
        peticion.setMagnitud(new BigDecimal(10));
        peticion.setAvance(new BigDecimal(15));
        peticion.setAnalisis("analisis");
        peticion.setIdMetaResultado(1L);

        return peticion;
    }

    /**
     * Metodo que permite Registrar Seguimiento Indicador Meta Resultado
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testRegistrarSeguimientoIndicadorMetaResultado() throws SpddExceptions, JsonProcessingException {

        PddMrIndicadorSegDTO peticion = getPddMrIndicadorSegDTO();

        PddMrIndicadorSegDTO respuesta = getPddMrIndicadorSegDTO();

        respuesta.setIdMrIndSeg(2L);

        when(sessionFacadeIP.guardarPddMrIndicadorSeg(peticion)).thenReturn(respuesta);

        PddMrIndicadorSegDTO res = iPPlanDistritalRegistrarService.registrarSeguimientoIndicadorMetaResultado(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

        res.setIdMrIndSeg(null);

        res = iPPlanDistritalRegistrarService.registrarSeguimientoIndicadorMetaResultado(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite obtener Pdd Mr Indicador Seg DTO
     *
     * @return objeto de tipo PddMrIndicadorSegDTO que contiene la informacion requerida
     */
    private PddMrIndicadorSegDTO getPddMrIndicadorSegDTO() {

        PddMrIndicadorSegDTO peticion = new PddMrIndicadorSegDTO();
        peticion.setFechaRegistro("18/10/2020");
        peticion.setFechaSeguimiento("19/10/2020");
        peticion.setProgramacion(new BigDecimal("5"));
        peticion.setEjecucionAcumulada(new BigDecimal("6"));
        peticion.setObservaciones("Observaciones");
        peticion.setIdIndMR(21L);

        return peticion;
    }

    /**
     * Metodo que permite guardar Avance De Entidades
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testguardarAvanceDeEntidades() throws SpddExceptions {

        PaIndSeguimientoDTO peticion = getPaIndSeguimientoDTO();

        PaIndSeguimientoDTO respuesta = getPaIndSeguimientoDTO();

        respuesta.setIdSegInd(2L);

//		when(sessionFacadeIP.guardarPddMrIndicadorSeg(peticion)).thenReturn(respuesta);
//
//		PddMrIndicadorSegDTO res = iPPlanDistritalRegistrarService.registrarSeguimientoIndicadorMetaResultado(peticion);
//		assertNotNull(res);
//		assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
//
//		res.setIdMrIndSeg(null);
//
//		res = iPPlanDistritalRegistrarService.registrarSeguimientoIndicadorMetaResultado(peticion);
//		assertNotNull(res);
//		assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite registrar Entidad Y Anualizaciones Al PPI
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void registrarEntidadYAnualizacionesAlPPI() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadDTO peticion = getPddMpEntidadDTO();
        PddMpEntidadDTO respuesta = getPddMpEntidadDTO();
        PddMpEntidadDTO res;
        respuesta.setIdMpEntidad(1L);
        PddMpEntidadAnualizarDTO respuestaAux = new PddMpEntidadAnualizarDTO();
        respuestaAux.setIdMpEntAnualiza(1L);
        respuestaAux.setIdMpEntidad(1L);
        when(sessionFacadeIP.guardarMpEntidad(peticion)).thenReturn(respuesta);
        when(sessionFacadeIP.obtenerMpEntidadPorId(respuesta.getIdMpEntidad())).thenReturn(respuesta);
        when(sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null, peticion.getVigenciaMpEntAnualiza1(), null, peticion.getValorMpEntAnualiza1(), respuesta.getIdMpEntidad()))).thenReturn(respuestaAux);
        when(sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null, peticion.getVigenciaMpEntAnualiza2(), null, peticion.getValorMpEntAnualiza2(), respuesta.getIdMpEntidad()))).thenReturn(respuestaAux);
        when(sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null, peticion.getVigenciaMpEntAnualiza3(), null, peticion.getValorMpEntAnualiza3(), respuesta.getIdMpEntidad()))).thenReturn(respuestaAux);
        when(sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null, peticion.getVigenciaMpEntAnualiza4(), null, peticion.getValorMpEntAnualiza4(), respuesta.getIdMpEntidad()))).thenReturn(respuestaAux);
        when(sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null, peticion.getVigenciaMpEntAnualiza5(), null, peticion.getValorMpEntAnualiza5(), respuesta.getIdMpEntidad()))).thenReturn(respuestaAux);
        res = iPPlanDistritalRegistrarService.registrarEntidadYAnualizacionesAlPPI(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);
    }

    /**
     * Metodo que permite obtener Pdd Mp Entidad DTO
     *
     * @return objeto de tipo PddMpEntidadDTO que contiene la informacion requerida
     */
    private PddMpEntidadDTO getPddMpEntidadDTO() {
        PddMpEntidadDTO peticion = new PddMpEntidadDTO();
        peticion.setIdMetaProducto(1L);
        peticion.setCodigoEntidad("0222");
        peticion.setVigenciaMpEntAnualiza1("1");
        peticion.setVigenciaMpEntAnualiza2("2");
        peticion.setVigenciaMpEntAnualiza3("3");
        peticion.setVigenciaMpEntAnualiza4("4");
        peticion.setVigenciaMpEntAnualiza5("5");
        peticion.setValorMpEntAnualiza1(new BigDecimal("100"));
        peticion.setValorMpEntAnualiza2(new BigDecimal("100"));
        peticion.setValorMpEntAnualiza3(new BigDecimal("100"));
        peticion.setValorMpEntAnualiza4(new BigDecimal("100"));
        peticion.setValorMpEntAnualiza5(new BigDecimal("100"));

        return peticion;
    }


    /**
     * Metodo que permite obtener Pa Ind Seguimiento DTO
     *
     * @return objeto de tipo PaIndSeguimientoDTO que contiene la informacion requerida
     */
    private PaIndSeguimientoDTO getPaIndSeguimientoDTO() {

        PaIndSeguimientoDTO peticion = new PaIndSeguimientoDTO();

        return peticion;
    }

    /**
     * Metodo que permite registrar Pdd Tema Transversal
     *
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     * @throws SpddExceptions          excepcion general de Segplan
     */
    @Test
    void registrarPddTemaTransversal() throws JsonProcessingException, SpddExceptions {
        PddTemaTransversalDTO pddTemaTransversalDTO = new PddTemaTransversalDTO();
        pddTemaTransversalDTO.setIdPlanDesarrollo(1L);
        PddTemaTransversalDTO respuesta = new PddTemaTransversalDTO();
        respuesta.setIdTema(1L);
        PddTemaTransversalDTO res;
        when(sessionFacadeIP.guardarPddTemaTransversal(pddTemaTransversalDTO)).thenReturn(respuesta);
        res = iPPlanDistritalRegistrarService.registrarPddTemaTransversal(pddTemaTransversalDTO);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);
    }
}
