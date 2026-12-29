package co.gov.sdp.spdd.core.bp.service.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static co.gov.sdp.spdd.util.TipoReferenciaConversion.typeBpProyInvProductoDTO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

/**
 * Clase que contiene los metodos y servicios de modificacion para el modulo de Proyecto Inversion BP
 *
 * @author Bryan Muños
 * @version 1.0 20/04/2020
 */
@ExtendWith(MockitoExtension.class)
class BPProyInvModificarServiceTest {

    @InjectMocks
    private BPProyInvModificarService bPProyInvModificarService;

    @Mock
    private ISessionFacadeBP sessionFacadeBP;

    @Mock
    private ISessionFacadeIP sessionFacadeIP;

    @Mock
    private ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    AuditoriaUtil util;

    @Mock
    ObjectMapper objectMapper;

    @Mock
    AppCoreUtil appcoreUtil;

    @Mock
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Mock
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Mock
    AuditoriaUtil auditoria;

    /**
     * Metodo que permite aprobar Version De Bp Proyecto Inversion
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void aprobarVersionDeBpProyectoInversion() throws SpddExceptions, JsonProcessingException {
        BpProyectoInversionDTO bpProyectoInversionDTO = new BpProyectoInversionDTO();
        BpProyectoInversionDTO res;
        BpProyectoInversionDTO modificado = new BpProyectoInversionDTO();
        bpProyectoInversionDTO.setIdProyInversion(1L);
        modificado.setIdProyInversion(1L);
        modificado.setCodigoProyecto(1L);
        modificado.setVersion(1L);
        Long idProyInversion = 1L;
        List<BpProyectoInversionDTO> proyectos = new ArrayList<>();
        proyectos.add(bpProyectoInversionDTO);
        proyectos.add(bpProyectoInversionDTO);
        GenericoDTO genericoDTO = new GenericoDTO();
        genericoDTO.setLstObjectsDTO(new ArrayList<>(proyectos));
        when(objectMapper.convertValue(genericoDTO.getLstObjectsDTO(), bPProyInvModificarService.typeReferenceListBpProyectoInversionDTO)).thenReturn(proyectos);
        when(sessionFacadeBP.consultarProyInvPorId(idProyInversion)).thenReturn(bpProyectoInversionDTO);
        when(sessionFacadeBP.consultarBpProyectoInversionPorFiltro(any())).thenReturn(genericoDTO);
        when(sessionFacadeBP.modificarProyectoInversionProyecto(bpProyectoInversionDTO)).thenReturn(modificado);
        res = bPProyInvModificarService.aprobarVersionDeBpProyectoInversion(1L, 1L, "", idProyInversion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

        when(sessionFacadeBP.consultarProyInvPorId(idProyInversion)).thenReturn(new BpProyectoInversionDTO());
        res = bPProyInvModificarService.aprobarVersionDeBpProyectoInversion(1L, 1L, "", idProyInversion);
        assertNotNull(res);


    }

    /**
     * Test para modificar BpProyInvProducto
     * @throws SpddExceptions excepcion generica
     * @throws JsonProcessingException excepcion json
     */
    @Test
    void modificarBpProyInvProductoTest() throws SpddExceptions, JsonProcessingException {
        BpProyInvMetaPlanDTO metaExpected = new BpProyInvMetaPlanDTO();
        BpProyInvProductoDTO peticion = new BpProyInvProductoDTO();
        GenericoDTO genericoExpected = new GenericoDTO();
        genericoExpected.setIdObraProyPot(1L);
        peticion.setIdProyInversion(1L);
        peticion.setIdProducto(1L);
        peticion.setMagnitud(1L);
        peticion.setIdProyObjEspecif(1L);
        metaExpected.setIdProyObjEspecif(1L);
        BpProyInvProductoDTO expected = new BpProyInvProductoDTO();
        expected.setIdProyInversion(1L);
        expected.setIdProducto(1L);
        expected.setMagnitud(2L);
        PddMetaProductoDTO mpEsperado = new PddMetaProductoDTO();
        mpEsperado.setIdPlanDesarrollo(10L);
        List<BpProyInvProductoDTO> lista = new ArrayList<>();
        lista.add(peticion);
        genericoExpected.setLstObjectsDTO(new ArrayList<>(lista));
        when(sessionFacadeBP.consultarBpProyInvProductoPorId(1L)).thenReturn(peticion);
        peticion.setMagnitud(2L);
        when(sessionFacadeBP.modificarBpProyInvProducto(peticion)).thenReturn(expected);
        when(sessionFacadeBP.consultarBpProyInvMetaPlanPorId(peticion.getIdProyMetaPlan())).thenReturn(metaExpected);
        when(objectMapper
                .convertValue(genericoExpected.getLstObjectsDTO(), typeBpProyInvProductoDTO)).thenReturn(lista);
        when(sessionFacadeBP .consultarBpProyInvProductoPorIdLsDenominacionYProyectoDiferenteBPProducto(
                       any(), any(), any())).thenReturn(genericoExpected);
        doNothing().when(auditoria).crearAuditoria(any(), any(), any(), any());
        lenient().when(sessionFacadeIP.consultarPddMetaProductoPorId(anyLong())).thenReturn(mpEsperado);
        BpProyInvProductoDTO result = bPProyInvModificarService.modificarBpProyInvProducto(peticion);
        assertNotNull(result);
        assertEquals(expected, result);
    }

    @Test
    void modificarBpProyInvMetaPlanTest() throws SpddExceptions, JsonProcessingException {
        BpProyInvMetaPlanDTO peticion = new BpProyInvMetaPlanDTO();
        peticion.setIdProyMetaPlan(1L);
        peticion.setIdMetaProducto(1L);
        peticion.setIdProyObjEspecif(1L);
        BpProyInvMetaPlanDTO expected = new BpProyInvMetaPlanDTO();
        expected.setIdProyMetaPlan(1L);
        expected.setIdMetaProducto(2L);
        expected.setIdProyObjEspecif(1L);
        PddDTO pddEsperado = new PddDTO();
        pddEsperado.setIdPlanDesarrollo(10L);
        PddMetaProductoDTO mpEsperado = new PddMetaProductoDTO();
        mpEsperado.setIdPlanDesarrollo(10L);
        when(sessionFacadeBP.consultarBpProyInvMetaPlanPorId(1L)).thenReturn(expected);
        when(sessionFacadeIP.consultarPddMetaProductoPorId(anyLong())).thenReturn(mpEsperado);
        peticion.setIdMetaProducto(2L);
        when(sessionFacadeIP.consultarPddVigente()).thenReturn(pddEsperado);
        when(sessionFacadeBP.modificarBpProyInvMetaPlan(expected)).thenReturn(expected);
        peticion.setIdsMetaProductoIndicadorConcatenados("1;2;3");
        peticion.setIdsProyInvIndConcatenados("1;2;3");
        doNothing().when(auditoria).crearAuditoria(any(), any(), any(), any());
        BpProyInvMetaPlanDTO result = bPProyInvModificarService.modificarBpProyInvMetaPlan(peticion);
        assertNotNull(result);
        assertEquals(expected, result);
    }

}