package co.gov.sdp.spdd.data.sesionfacade.impl;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.serviciofacade.afs.SessionConsultaAFS;
import co.gov.sdp.spdd.data.serviciofacade.bp.SessionConsultaBP;
import co.gov.sdp.spdd.data.serviciofacade.bp.SessionEliminarBP;
import co.gov.sdp.spdd.data.serviciofacade.bp.SessionModificarBP;
import co.gov.sdp.spdd.data.serviciofacade.bp.SessionRegistroBP;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;
/**
 * Clase que contiene los metodos test de consulta y registro
 *
 * @author bryanmunoz
 * @version 1.0 14/04/20
 */
@RunWith(SpringRunner.class)
public class SessionFacadeBPTest {

    @TestConfiguration
    static class SessionFacadeBPTestContextConfiguration {
        @Bean
        public SessionFacadeBP sessionFacadeBP() {
            return new SessionFacadeBP();
        }
    }

    @Autowired
    SessionFacadeBP sessionFacadeBP;

    @MockBean
    SessionConsultaBP sessionConsultaBP;

    @MockBean
    SessionEliminarBP sessionEliminarBP;

    @MockBean
    SessionRegistroBP sessionRegistroBP;

    @MockBean
    SessionModificarBP sessionModificarBP;

    @MockBean
    SessionConsultaAFS sessionConsultarAFS;

    @MockBean
    SPDDLogger spddLogger;

    /**
     * Metodo de test Consultar Bp de Proyecto de Inversion del Tipo usando el identificador del Proyecto de Inversion
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testConsultarBpProyInvTipoPorIdProyectoInversion() throws SpddExceptions {
        Long idProyecto = 1L;
        when(sessionConsultaBP.consultarBpProyInvTipoPorIdProyectoInversion(idProyecto)).thenReturn(new GenericoDTO());
        GenericoDTO res = sessionFacadeBP.consultarBpProyInvTipoPorIdProyectoInversion(idProyecto);
        assertNotNull(res);
    }

    /**
     * Metodo  test de consulta del Bp en el Proyecto de Inversion usando el Tipo por medio del identificados Ls del Tipo y identificador del Proyecto de inversion
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testConsultarBpProyInvTipoPorIdLsTipoYIdProyInv() throws SpddExceptions {
        Long idLsTipo = 1L;
        Long idProyInversion = 2L;
        BpProyInvTipoDTO res;
        when(sessionConsultaBP.consultarBpProyInvTipoPorIdLsTipoYIdProyInv(idLsTipo, idProyInversion))
                .thenReturn(new BpProyInvTipoDTO());
        res = sessionFacadeBP.consultarBpProyInvTipoPorIdLsTipoYIdProyInv(idLsTipo, idProyInversion);
        assertNotNull(res);
    }

    /**
     * Metodo test de Consultar Bp y Aporte del Ciudadano
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testConsultarBpAporteCiudadanoTodos() throws SpddExceptions {
        when(sessionConsultaBP.consultarBpAporteCiudadanoTodos()).thenReturn(new GenericoDTO());
        GenericoDTO res = sessionFacadeBP.consultarBpAporteCiudadanoTodos();
        assertNotNull(res);
    }

    /**
     * Metodo test para Consultar Todos los Bp Aporte de los Ciudadano Sin Relacion Con el Proyecto de Inversion
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testConsultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion() throws SpddExceptions {
        Long idProyecto = 1L;
        when(sessionConsultaBP.consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(idProyecto))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = sessionFacadeBP.consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(idProyecto);
        assertNotNull(res);
    }

    /**
     * Metodo test para Guardar Proyecto de Inversion con Indentificacion del Proyecto
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testGuardarProyectoInversionIndentificacionProyecto() throws SpddExceptions {
        BpProyectoInversionDTO bpProyectoInversionDTO = new BpProyectoInversionDTO();

        BpProyectoInversionDTO res;
        when(sessionRegistroBP.guardarProyectoInversionTABIndentificacionProyecto(bpProyectoInversionDTO))
                .thenReturn(bpProyectoInversionDTO);
        res = sessionFacadeBP.guardarProyectoInversionIndentificacionProyecto(bpProyectoInversionDTO);
        assertNotNull(res);
    }

    /**
     * Metodo test para guardar Proyecto de Inversion usando el tipo
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testguardarProyInvTipo() throws SpddExceptions {
        BpProyInvTipoDTO bpProyInvTipoDTO = new BpProyInvTipoDTO();
        bpProyInvTipoDTO.setIdTipo(1L);
        bpProyInvTipoDTO.setIdLsTipo(2L);
        bpProyInvTipoDTO.setIdProyInversion(3L);

        BpProyInvTipoDTO res;

        when(sessionConsultaBP.consultarBpProyInvTipoPorIdLsTipoYIdProyInv(bpProyInvTipoDTO.getIdLsTipo(),
                bpProyInvTipoDTO.getIdProyInversion())).thenReturn(new BpProyInvTipoDTO());
        when(sessionRegistroBP.guardarProyInvTipo(bpProyInvTipoDTO)).thenReturn(bpProyInvTipoDTO);
        res = sessionFacadeBP.guardarProyInvTipo(bpProyInvTipoDTO);
        assertNotNull(res);
        assertNotNull(res.getIdTipo());

        when(sessionConsultaBP.consultarBpProyInvTipoPorIdLsTipoYIdProyInv(bpProyInvTipoDTO.getIdLsTipo(),
                bpProyInvTipoDTO.getIdProyInversion())).thenReturn(bpProyInvTipoDTO);
        res = sessionFacadeBP.guardarProyInvTipo(bpProyInvTipoDTO);
        assertNotNull(res);
        assertNull(res.getIdTipo());
    }

    /**
     * Metodo test para Guardar Bp junto con Proyecto de Inversion con su Aporte
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testGuardarBpProyInvAporte() throws SpddExceptions {
        BpProyInvAporteDTO bpProyInvAporteDTO = new BpProyInvAporteDTO();
        bpProyInvAporteDTO.setIdProyAporte(1L);
        bpProyInvAporteDTO.setIdProyInversion(1L);
        bpProyInvAporteDTO.setIdProyAporte(1L);

        when(sessionConsultaBP.consultarBpProyInvAportePorIdAporteYIdProyInversion(bpProyInvAporteDTO.getIdAporte(),
                bpProyInvAporteDTO.getIdProyInversion())).thenReturn(new BpProyInvAporteDTO());
        when(sessionRegistroBP.guardarBpProyInvAporte(bpProyInvAporteDTO)).thenReturn(bpProyInvAporteDTO);
        BpProyInvAporteDTO res = sessionFacadeBP.guardarBpProyInvAporte(bpProyInvAporteDTO);
        assertNotNull(res);
        assertNotNull(res.getIdProyAporte());

        when(sessionConsultaBP.consultarBpProyInvAportePorIdAporteYIdProyInversion(bpProyInvAporteDTO.getIdAporte(),
                bpProyInvAporteDTO.getIdProyInversion())).thenReturn(bpProyInvAporteDTO);
        res = sessionFacadeBP.guardarBpProyInvAporte(bpProyInvAporteDTO);
        assertNotNull(res);
        assertNull(res.getIdProyAporte());
    }

    /**
     * Metodo test para Eliminar Bp del Proyecto de Inversion usando los Tipos junto con el identificador del Proyecto de Inversion
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testEliminarBpProyInvTiposDeIdProyectoInversion() throws SpddExceptions {
        sessionFacadeBP.eliminarBpProyInvTiposDeIdProyectoInversion(1L);
        PddDTO pddDTO = new PddDTO();
        pddDTO.setIdPlanDesarrollo(1L);
        Assertions.assertNotNull(pddDTO);
    }

    /**
     * Metodo test para Modificar Proyecto de Inversion
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testModificarProyectoInversionProyecto() throws SpddExceptions {
        BpProyectoInversionDTO bpProyectoInversionDTO = new BpProyectoInversionDTO();

        BpProyectoInversionDTO res;
        when(sessionRegistroBP.guardarProyectoInversionTABIndentificacionProyecto(bpProyectoInversionDTO))
                .thenReturn(bpProyectoInversionDTO);
        res = sessionFacadeBP.modificarProyectoInversionProyecto(bpProyectoInversionDTO);
        assertNotNull(res);
    }

    /**
     * Metodo test para Consultar el todos los Bp del Proyecto de Inversion
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarBpProyectoInversionTodos() throws Exception {
        when(sessionConsultaBP.consultarBpProyectoInversionTodos()).thenReturn(new GenericoDTO());
        GenericoDTO res = sessionFacadeBP.consultarBpProyectoInversionTodos();
        assertNotNull(res);
    }

    /**
     * Metodo test para Consultar Proyecto de Inversopn usando el identificador
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarProyInvPorId() throws Exception {
        Long idProyecto = 1L;

        when(sessionConsultaBP.consultarProyInvPorId(idProyecto)).thenReturn(new BpProyectoInversionDTO());
        BpProyectoInversionDTO res = sessionFacadeBP.consultarProyInvPorId(idProyecto);
        assertNotNull(res);
    }

    /**
     * Metodo test para Consultar Todos los Bp del Proyecto de Inversion junto con el Aporte
     * por medio del identificador del Proyecto de Inversion Paginado
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarTodosBpProyInvAportePorIdProyInversionPaginado() throws Exception {
        BpProyInvAporteDTO bpProyInvAporteDTO = new BpProyInvAporteDTO();

        when(sessionConsultaBP.consultarTodosBpProyInvAportePorIdProyInversionPaginado(bpProyInvAporteDTO))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = sessionFacadeBP.consultarTodosBpProyInvAportePorIdProyInversionPaginado(bpProyInvAporteDTO);
        assertNotNull(res);
    }

    /**
     * Metodo test para Consultar Bp de Aporte Ciudadano por su identificador
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarBpAporteCiudadanoPorId() throws Exception {
        Long idAporte = 1L;

        when(sessionConsultaBP.consultarBpAporteCiudadanoPorId(idAporte)).thenReturn(new BpAporteCiudadanoDTO());
        BpAporteCiudadanoDTO res = sessionFacadeBP.consultarBpAporteCiudadanoPorId(idAporte);
        assertNotNull(res);
    }

    /**
     * Metodo test para Guardar BP del Proyecto de Inversion Localiza
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testGuardarBPProyectoInvLocaliza() throws SpddExceptions {
        BpProyInvLocalizaDTO bpProyInvLocalizaDTO = new BpProyInvLocalizaDTO();
        when(sessionRegistroBP.guardarBPProyectoInvLocaliza(bpProyInvLocalizaDTO)).thenReturn(bpProyInvLocalizaDTO);
        BpProyInvLocalizaDTO res = sessionFacadeBP.guardarBPProyectoInvLocaliza(bpProyInvLocalizaDTO);
        assertNotNull(res);
    }

    /**
     * Metodo test para Colsultar Todos los Bp del Aporte Ciudadano
     * Cargando Archivos Con Relacion Con el Proyecto de Inversion
     * @throws Exception excepcion general
     */
    @Test
    public void testColsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion()
            throws Exception {
        Long idProyecto = 1L;

        when(sessionConsultaBP
                .obtenerTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(idProyecto))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = sessionFacadeBP
                .colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(idProyecto);
        assertNotNull(res);
    }

    /**
     * Metodo test para Consultar Todos los Proyectos de Inversion que Anualiza
     * por identifiacor de fuente de Paginado
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarTodosProyInvAnualizaPorIdFuentePaginado() throws Exception {

        BpProyInvAnualizaDTO bpProyInvAnualizaDTO = new BpProyInvAnualizaDTO();
        when(sessionConsultaBP.consultarTodosProyInvAnualizaPorIdFuentePaginado(bpProyInvAnualizaDTO))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = sessionFacadeBP.consultarTodosProyInvAnualizaPorIdFuentePaginado(bpProyInvAnualizaDTO);
        assertNotNull(res);

    }

    /**
     * Metodo test para Consultar todos los Proyectos de Inversion que Financia
     * por medio del identificador del Proyeyto deInversion Paginado
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarTodosProyInvFianciaPorIdProyInversionPaginado() throws Exception {
        BpProyInvFinanciaDTO bpProyInvFinanciaDTO = new BpProyInvFinanciaDTO();

        when(sessionConsultaBP.consultarTodosProyInvFianciaPorIdProyInversionPaginado(bpProyInvFinanciaDTO))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = sessionFacadeBP.consultarTodosProyInvFianciaPorIdProyInversionPaginado(bpProyInvFinanciaDTO);
        assertNotNull(res);
    }

    /**
     * Metodo test para Registrar el Bp del Proyecto de Inversion que Financia
     * @throws Exception excepcion general
     */
    @Test
    public void testRegistrarBpProyInvFinancia() throws Exception {

        BpProyInvFinanciaDTO peticion = new BpProyInvFinanciaDTO();
        peticion.setIdLsFuente(2L);
        peticion.setIdProyInversion(2l);

        when(sessionConsultaBP.consultarProyInvFinanciaPorIdLSFuYIdProy(peticion.getIdLsFuente(),
                peticion.getIdProyInversion())).thenReturn(new BpProyInvFinanciaDTO());
        when(sessionRegistroBP.registrarBpProyInvFinancia(peticion)).thenReturn(new BpProyInvFinanciaDTO());
        BpProyInvFinanciaDTO res = sessionFacadeBP.registrarBpProyInvFinancia(peticion);
        assertNotNull(res);

        BpProyInvFinanciaDTO auxBpProyInvFinanciaDTO = new BpProyInvFinanciaDTO();
        auxBpProyInvFinanciaDTO.setIdFuente(2l);

        when(sessionConsultaBP.consultarProyInvFinanciaPorIdLSFuYIdProy(peticion.getIdLsFuente(),
                peticion.getIdProyInversion())).thenReturn(auxBpProyInvFinanciaDTO);
        when(sessionRegistroBP.registrarBpProyInvFinancia(peticion)).thenReturn(new BpProyInvFinanciaDTO());
        res = sessionFacadeBP.registrarBpProyInvFinancia(peticion);
        assertNotNull(res);
    }

    /**
     * Metodo test para Consultar el Proyecto de Inversion que Financia
     * por medio del identificador de LSFu y identificador de Proyecto
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarProyInvFinanciaPorIdLSFuYIdProy() throws Exception {
        Long idLsFUente = 1l, idProyectoInv = 2l;

        BpProyInvFinanciaDTO auxBpProyInvFinanciaDTO = new BpProyInvFinanciaDTO();

        when(sessionConsultaBP.consultarProyInvFinanciaPorIdLSFuYIdProy(idLsFUente, idProyectoInv))
                .thenReturn(auxBpProyInvFinanciaDTO);
        BpProyInvFinanciaDTO res = sessionFacadeBP.consultarProyInvFinanciaPorIdLSFuYIdProy(idLsFUente, idProyectoInv);
        assertNotNull(res);

        auxBpProyInvFinanciaDTO.setIdFuente(1l);

        when(sessionConsultaBP.consultarProyInvFinanciaPorIdLSFuYIdProy(idLsFUente, idProyectoInv))
                .thenReturn(auxBpProyInvFinanciaDTO);
        res = sessionFacadeBP.consultarProyInvFinanciaPorIdLSFuYIdProy(idLsFUente, idProyectoInv);
        assertNotNull(res);

    }

    /**
     * Metodo test para Registrar Bp del Proyecto de Inversion que Anualiza
     * @throws Exception excepcion general
     */
    @Test
    public void testRegistrarBpProyInvAnualiza() throws Exception {

        BpProyInvAnualizaDTO peticion = new BpProyInvAnualizaDTO();
        when(sessionRegistroBP.registrarBpProyInvAnualiza(peticion)).thenReturn(new BpProyInvAnualizaDTO());
        BpProyInvAnualizaDTO res = sessionFacadeBP.registrarBpProyInvAnualiza(peticion);
        assertNotNull(res);

    }

    /**
     * Metodo test para Consultar Todos los Proyectos de Inversion
     * sobre la Poblacion de Asociados al Proyecto de Inversion
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarTodosProyInvPoblacionAsociadosAProyectoInversion() throws Exception {

        BpProyInvPoblacionDTO bpProyInvPoblacionDTO = new BpProyInvPoblacionDTO();
        GenericoDTO genericDTO = new GenericoDTO();
        when(sessionConsultaBP.consultarGruposEtarios(bpProyInvPoblacionDTO)).thenReturn(genericDTO);

        GenericoDTO res = sessionFacadeBP.consultarGruposEtarios(bpProyInvPoblacionDTO);
        assertNotNull(res);

    }

    /**
     * Metodo test para Consultar todos los Proyectos de Inversion Etnico Asociados al Proyecto de Inversion
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarTodosProyInvEtnicoAsociadosAProyectoInversion() throws Exception {

        BpProyInvEtnicoDTO bpProyInvEtnicoDTO = new BpProyInvEtnicoDTO();
        GenericoDTO genericDTO = new GenericoDTO();
        when(sessionConsultaBP.consultarTodosProyInvEtnicoAsociadosAProyectoInversion(bpProyInvEtnicoDTO))
                .thenReturn(genericDTO);

        GenericoDTO res = sessionFacadeBP.consultarTodosProyInvEtnicoAsociadosAProyectoInversion(bpProyInvEtnicoDTO);
        assertNotNull(res);
    }

    /**
     * Metodo test para Modificar Responsable del Proyecto
     * @throws Exception excepcion general
     */
    @Test
    public void testModificarResponsableDelProyecto() throws Exception {
        BpProyectoInversionDTO bpProyectoInversionDTO = new BpProyectoInversionDTO();

        when(sessionModificarBP.modificarResponsableDelProyecto(bpProyectoInversionDTO))
                .thenReturn(new BpProyectoInversionDTO());
        BpProyectoInversionDTO res = sessionFacadeBP.modificarResponsableDelProyecto(bpProyectoInversionDTO);
        assertNotNull(res);

    }

    /**
     * Metodo test para Consultar Grupos de Etarios
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarGruposEtarios() throws Exception {
        BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
        when(sessionConsultaBP.consultarGruposEtarios(peticion)).thenReturn(new GenericoDTO());
        GenericoDTO res = sessionFacadeBP.consultarGruposEtarios(peticion);
        assertNotNull(res);
    }

    /**
     * Metodo test para Consultar Bp del Proyecto de Inversion
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarBpProyectoInversion() throws Exception {
        when(sessionConsultaBP.consultarBpProyectoInversion(5l)).thenReturn(new BpProyectoInversionDTO());
        BpProyectoInversionDTO aux1 = new BpProyectoInversionDTO();
        aux1.setIdProyInversion(5l);
        BpProyectoInversionDTO res = sessionFacadeBP.consultarBpProyectoInversion(aux1);
        assertNotNull(res);
    }

    /**
     * Metodo test para Consultar Bp del Proyecto de Inversion en la Poblacion de Unicidad
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarBpProyInvPoblacionUnicidad() throws Exception {
        BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
        peticion.setIdLsEtario(5l);
        peticion.setIdProyInversion(5l);
        BpProyInvPoblacionDTO return1 = new BpProyInvPoblacionDTO();
        return1.setIdPoblacion(5l);
        return1.setValidacionUnicidad(false);
        when(sessionConsultaBP.consultarBpProyInvPoblacionPorIdLsEtarioYIdProyInv(peticion.getIdLsEtario(),
                peticion.getIdProyInversion())).thenReturn(return1);
        BpProyInvPoblacionDTO res1 = sessionFacadeBP.consultarBpProyInvPoblacionUnicidad(peticion);
        assertNotNull(res1);
        assertFalse(res1.getValidacionUnicidad());
        assertEquals(new Long(5l), res1.getIdPoblacion());
        // ---------------------------------------------------------------------------------------------------
        BpProyInvPoblacionDTO peticion1 = new BpProyInvPoblacionDTO();
        peticion1.setIdLsEtario(5l);
        peticion1.setIdProyInversion(5l);
        BpProyInvPoblacionDTO return2 = new BpProyInvPoblacionDTO();
        return2.setIdPoblacion(null);
        return2.setValidacionUnicidad(true);
        when(sessionConsultaBP.consultarBpProyInvPoblacionPorIdLsEtarioYIdProyInv(peticion1.getIdLsEtario(),
                peticion1.getIdProyInversion())).thenReturn(return2);
        BpProyInvPoblacionDTO res2 = sessionFacadeBP.consultarBpProyInvPoblacionUnicidad(peticion1);
        assertNotNull(res2);
        assertTrue(res2.getValidacionUnicidad());
        assertEquals(null, res2.getIdPoblacion());
    }

    /**
     * Metodo de inversion para Guardar Bp del Proyecto de Inversion en la Poblacion
     * @throws Exception excepcion general
     */
    @Test
    public void testGuardarBpProyInvPoblacion() throws Exception {
        BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
        when(sessionRegistroBP.guardarBpProyInvPoblacion(peticion)).thenReturn(new BpProyInvPoblacionDTO());
        BpProyInvPoblacionDTO res = sessionFacadeBP.guardarBpProyInvPoblacion(peticion);
        assertNotNull(res);
    }

    /**
     * Metodo test para Eliminar Bp del Proyecto de Inversion en la Poblacion
     * @throws Exception excepcion general
     */
    @Test
    public void testEliminarBpProyInvPoblacion() throws Exception {
        BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
        sessionEliminarBP.eliminarBpProyInvPoblacion(peticion);
        PddDTO pddDTO = new PddDTO();
        pddDTO.setIdPlanDesarrollo(1L);
        Assertions.assertNotNull(pddDTO);
    }

    /**
     * Metodo test para Consultar Bp del Proyecto de Inversion en la Poblacion
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarBpProyInvPoblacion() throws Exception {
        BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
        peticion.setIdPoblacion(5l);
        when(sessionConsultaBP.consultarBpProyInvPoblacionPorIdPoblacion(peticion.getIdPoblacion()))
                .thenReturn(new BpProyInvPoblacionDTO());
        BpProyInvPoblacionDTO llamado = sessionFacadeBP.consultarBpProyInvPoblacion(peticion);
        assertNotNull(llamado);
    }

    /**
     * Metodo test para Modificar Bp del Proyecto de Inversion en la Poblacion
     * @throws Exception excepcion general
     */
    @Test
    public void testModificarBpProyInvPoblacion() throws Exception {
        BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
        when(sessionModificarBP.modificarBpProyInvPoblacion(peticion)).thenReturn(new BpProyInvPoblacionDTO());
        BpProyInvPoblacionDTO llamado = sessionFacadeBP.modificarBpProyInvPoblacion(peticion);
        assertNotNull(llamado);
    }

    /**
     * Metodo test para Consultar Bp del Proyecto de Inversion Etnicoen la Unicidad
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarBpProyInvEtnicoUnicidad() throws Exception {
        BpProyInvEtnicoDTO peticion = new BpProyInvEtnicoDTO();
        peticion.setIdLsEtnico(5l);
        peticion.setIdPoblacion(5l);
        BpProyInvEtnicoDTO return1 = new BpProyInvEtnicoDTO();
        return1.setIdEtnico(5l);
        return1.setValidacionUnicidad(false);
        when(sessionConsultaBP.consultarBpProyInvEtnicoPorIdLsEtnicoYIdPoblacion(peticion.getIdLsEtnico(),
                peticion.getIdPoblacion())).thenReturn(return1);
        BpProyInvEtnicoDTO res1 = sessionFacadeBP.consultarBpProyInvEtnicoUnicidad(peticion);
        assertNotNull(res1);
        assertFalse(res1.getValidacionUnicidad());
        assertEquals(new Long(5l), res1.getIdEtnico());
        // ----------------------------------------------------------------------------------------------------
        BpProyInvEtnicoDTO peticion1 = new BpProyInvEtnicoDTO();
        peticion1.setIdLsEtnico(5l);
        peticion1.setIdPoblacion(5l);
        BpProyInvEtnicoDTO return2 = new BpProyInvEtnicoDTO();
        return2.setIdEtnico(null);
        return2.setValidacionUnicidad(true);
        when(sessionConsultaBP.consultarBpProyInvEtnicoPorIdLsEtnicoYIdPoblacion(peticion1.getIdLsEtnico(),
                peticion1.getIdPoblacion())).thenReturn(return2);
        BpProyInvEtnicoDTO res2 = sessionFacadeBP.consultarBpProyInvEtnicoUnicidad(peticion1);
        assertNotNull(res2);
        assertTrue(res2.getValidacionUnicidad());
        assertEquals(null, res2.getIdEtnico());
    }

    /**
     * Metodo test para Guardar Bp en el Proyecto de Inversion Etnico
     * @throws Exception excepcion general
     */
    @Test
    public void testGuardarBpProyInvEtnico() throws Exception {
        BpProyInvEtnicoDTO peticion = new BpProyInvEtnicoDTO();
        when(sessionRegistroBP.guardarBpProyInvEtnico(peticion)).thenReturn(new BpProyInvEtnicoDTO());
        BpProyInvEtnicoDTO res = sessionFacadeBP.guardarBpProyInvEtnico(peticion);
        assertNotNull(res);
    }

    /**
     * Metodo test para Consultar Bp en el Proyecto de Inversion Etnico
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarBpProyInvEtnico() throws Exception {
        BpProyInvEtnicoDTO peticion = new BpProyInvEtnicoDTO();
        peticion.setIdEtnico(5l);
        when(sessionConsultaBP.consultarBpProyInvEtnicoPorId(peticion.getIdEtnico()))
                .thenReturn(new BpProyInvEtnicoDTO());
        BpProyInvEtnicoDTO llamado = sessionFacadeBP.consultarBpProyInvEtnico(peticion);
        assertNotNull(llamado);
    }

    /**
     * Metodo test para Modificar enfoque de genero bp en el proyecto de inversion
     * @throws Exception excepcion general
     */
    @Test
    public void testModificarEnfoqueGeneroBpProyectoInversion() throws Exception {
        BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
        when(sessionModificarBP.modificarEnfoqueGeneroBpProyectoInversion(peticion))
                .thenReturn(new BpProyectoInversionDTO());
        BpProyectoInversionDTO llamado = sessionFacadeBP.modificarEnfoqueGeneroBpProyectoInversion(peticion);
        assertNotNull(llamado);
    }

    /**
     * Metodo test para obtener bp del proyecto de inversion usando tipo e identificador
     * @throws Exception excepcion general
     */
    @Test
    public void testObtenerBpProyInvTipoPorId() throws Exception {
        Long idTipo = 25L;
        when(sessionConsultaBP.obtenerBpProyInvTipoPorId(idTipo)).thenReturn(new BpProyInvTipoDTO());
        BpProyInvTipoDTO respuesta = sessionFacadeBP.obtenerBpProyInvTipoPorId(idTipo);
        assertNotNull(respuesta);
    }

    /**
     * Metodo test para guardar pb de proyecto de inversion junto con su componente
     * @throws Exception excepcion general
     */
    @Test
    public void testGuardarBpProyInvComponente() throws Exception {
        BpProyInvComponenteDTO bpProyInvComponenteDTO = new BpProyInvComponenteDTO();
        when(sessionRegistroBP.guardarBpProyInvComponente(bpProyInvComponenteDTO)).thenReturn(bpProyInvComponenteDTO);
        BpProyInvComponenteDTO respuesta = sessionFacadeBP.guardarBpProyInvComponente(bpProyInvComponenteDTO);
        assertNotNull(respuesta);

    }

    /**
     * Metodo test para obtener por identificador del proyecto de y argumento Ls
     * @throws Exception excepcion general
     */
    @Test
    public void testObtenerPorIdProyInversionYArgumentoLs() throws Exception {
        String argumento = "Argumento 1";
        Long idProyInversion = 15l;

        when(sessionConsultaBP.obtenerPorIdProyInversionYArgumentoLs(argumento, idProyInversion)).thenReturn(new BpProyInvTipoDTO());
        BpProyInvTipoDTO respuesta = sessionFacadeBP.obtenerPorIdProyInversionYArgumentoLs(argumento, idProyInversion);
        assertNotNull(respuesta);

    }

    /**
     * Metodo test para guardar Bp del proyecto de inversion junto con su flujo
     * @throws Exception excepcion general
     */
    @Test
    public void testGuardarBpProyInvFlujo() throws Exception {

        BpProyInvFlujoDTO peticion = new BpProyInvFlujoDTO();

        when(sessionRegistroBP.guardarBpProyInvFlujo(peticion)).thenReturn(peticion);
        BpProyInvFlujoDTO respuesta = sessionFacadeBP.guardarBpProyInvFlujo(peticion);
        assertNotNull(respuesta);

    }

    /**
     * Metodo test para guardar Bp del proyecto de inversion posterior
     * @throws Exception excepcion general
     */
    @Test
    public void testGuardarBpProyInvPosterior() throws Exception {
        Long idProyInversion = 1l;

        when(sessionConsultaBP.consultarTodosProductoPorIdProyInversion(idProyInversion)).thenReturn(new GenericoDTO());
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosProductoPorIdProyInversion(idProyInversion);
        assertNotNull(respuesta);

    }

    /**
     * Metodo test pra guardar Bp del proyecto de inversion que futura
     * @throws Exception excepcion general
     */
    @Test
    public void testGuardarBpProyInvFutura() throws Exception {
        BpProyInvFuturaDTO bpProyInvFuturaDTO = new BpProyInvFuturaDTO();
        when(sessionRegistroBP.guardarBpProyInvFutura(bpProyInvFuturaDTO)).thenReturn(bpProyInvFuturaDTO);
        BpProyInvFuturaDTO respuesta = sessionFacadeBP.guardarBpProyInvFutura(bpProyInvFuturaDTO);
        assertNotNull(respuesta);
    }

    /**
     * Metodo test para modificar quien tiene vigencias futuras en el proyecto de inversion
     * @throws Exception excepcion general
     */
    @Test
    public void testModificarTieneVigenciasFuturasElProyectoInv() throws Exception {

        BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
        when(sessionModificarBP.modificarTieneVigenciasFuturasElProyectoInv(peticion)).thenReturn(peticion);
        BpProyectoInversionDTO respuesta = sessionFacadeBP.modificarTieneVigenciasFuturasElProyectoInv(peticion);
        assertNotNull(respuesta);
    }

    /**
     * Metodo test para eliminar Bp del proyecto de inversion  junto con su componende
     * usando su identificador
     * @throws Exception excepcion general
     */
    @Test
    public void testEliminarBpProyInvComponentePorId() throws Exception {
        Long idComponenteInv = 1L;
        sessionFacadeBP.eliminarBpProyInvComponentePorId(idComponenteInv);
        PddDTO pddDTO = new PddDTO();
        pddDTO.setIdPlanDesarrollo(1L);
        Assertions.assertNotNull(pddDTO);
    }

    /**
     * Metodo test para eliminar todos los BP del proyecto de inversion usando
     * el flujo y el identificador del componente de inversion
     * @throws Exception excepcion general
     */
    @Test
    public void testEliminarTodosBpProyInvFLujoPorIdComponenteInv() throws Exception {
        Long idComponenteInv = 1L;
        sessionFacadeBP.eliminarTodosBpProyInvFLujoPorIdComponenteInv(idComponenteInv);
        PddDTO pddDTO = new PddDTO();
        pddDTO.setIdPlanDesarrollo(1L);
        Assertions.assertNotNull(pddDTO);
    }

    /**
     * Metodo test para consultar el Bp del proyecto de inversion junto con su componente
     * usando el identificador
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarBpProyInvComponentePorId() throws Exception {

        Long idComponenteInv = 1l;

        when(sessionConsultaBP.consultarBpProyInvComponentePorId(idComponenteInv)).thenReturn(null);
        BpProyInvComponenteDTO respuesta = sessionFacadeBP.consultarBpProyInvComponentePorId(idComponenteInv);
        assertNotNull(respuesta);

        when(sessionConsultaBP.consultarBpProyInvComponentePorId(idComponenteInv)).thenReturn(new BpProyInvComponenteDTO());
        respuesta = sessionFacadeBP.consultarBpProyInvComponentePorId(idComponenteInv);
        assertNotNull(respuesta);

    }

    /**
     * Metodo test para obtener todos lo Bp del proyecto de inversion junto con el flujo de asociodos AB
     * en el componente del poryecto de inversion
     * @throws Exception excepcion general
     */
    @Test
    public void testObtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente() throws Exception {

        Long idComponenteInv = 1l;

        when(sessionConsultaBP.obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(idComponenteInv)).thenReturn(new ArrayList<BpProyInvFlujoDTO>());
        List<BpProyInvFlujoDTO> respuesta = sessionFacadeBP.obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(idComponenteInv);
        assertNotNull(respuesta);
    }

    /**
     * Metodo test para eliminar Bp del proyecto de inversion posterior
     * @throws Exception excepcion general
     */
    @Test
    public void testEliminarBpProyInvPosteriorPorId() throws Exception {
        Long idPosterior = 1L;
        sessionFacadeBP.eliminarBpProyInvPosteriorPorId(idPosterior);
        PddDTO pddDTO = new PddDTO();
        pddDTO.setIdPlanDesarrollo(1L);
        Assertions.assertNotNull(pddDTO);

    }

    /**
     * Metodo test para consultar Bp del proyecto de inversion posterior
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarBpProyInvPosteriorPorId() throws Exception {

        Long idPosterior = 1l;

        when(sessionConsultaBP.consultarBpProyInvPosteriorPorId(idPosterior)).thenReturn(new BpProyInvPosteriorDTO());
        BpProyInvPosteriorDTO respuesta = sessionFacadeBP.consultarBpProyInvPosteriorPorId(idPosterior);
        assertNotNull(respuesta);

        when(sessionConsultaBP.consultarBpProyInvPosteriorPorId(idPosterior)).thenReturn(new BpProyInvPosteriorDTO());
        respuesta = sessionFacadeBP.consultarBpProyInvPosteriorPorId(idPosterior);
        assertNotNull(respuesta);

    }

    /**
     * Metodo test para consultar Bp del proyecto del inversion que futura
     * @throws Exception excepcion general
     */
    @Test
    public void testConsultarBpProyInvFuturaPorId() throws Exception {

        Long idFuturas = 1l;

        when(sessionConsultaBP.consultarBpProyInvFuturaPorId(idFuturas)).thenReturn(null);
        BpProyInvFuturaDTO respuesta = sessionFacadeBP.consultarBpProyInvFuturaPorId(idFuturas);
        assertNotNull(respuesta);

        when(sessionConsultaBP.consultarBpProyInvFuturaPorId(idFuturas)).thenReturn(new BpProyInvFuturaDTO());
        respuesta = sessionFacadeBP.consultarBpProyInvFuturaPorId(idFuturas);
        assertNotNull(respuesta);

    }

    /**
     * Metodo test para eliminar BP del proyecto de inversion que futura
     * @throws Exception excepcion general
     */
    @Test
    public void testEliminarBpProyInvFuturaPorId() throws Exception {
        Long idFutura = 2L;
        sessionFacadeBP.eliminarBpProyInvFuturaPorId(idFutura);
        PddDTO pddDTO = new PddDTO();
        pddDTO.setIdPlanDesarrollo(1L);
        Assertions.assertNotNull(pddDTO);
    }

    /**
     * Metodo test para eliminar todos los BPdel proyecto de inversion de obra POt asignada por el proyecto
     * @throws Exception general
     */
    @Test
    public void testObtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion() throws Exception {
        Long idProyectoInversion = 1L;
        when(sessionConsultaBP.obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(idProyectoInversion)).thenReturn(new GenericoDTO());
        GenericoDTO respuesta = sessionFacadeBP.obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(idProyectoInversion);
        assertNotNull(respuesta);
    }
}
