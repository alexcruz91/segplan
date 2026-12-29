package co.gov.sdp.spdd.data.sesionfacade.impl;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.GestionArchivoUcmDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitTxDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoSDH;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;
import co.gov.sdp.spdd.data.serviciofacade.afs.SessionConsultaAFS;
import co.gov.sdp.spdd.data.serviciofacade.bp.SessionConsultaBP;
import co.gov.sdp.spdd.data.serviciofacade.bp.SessionEliminarBP;
import co.gov.sdp.spdd.data.serviciofacade.bp.SessionModificarBP;
import co.gov.sdp.spdd.data.serviciofacade.bp.SessionRegistroBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;
import java.util.Optional;

/**
 * Clase del SessionFacade del modulo BP que permite la comunicacion entre appdata y appcore
 *
 * @author bryanmunoz
 * @version 1.0 01/04/2020
 */
@Service
public class SessionFacadeBP implements ISessionFacadeBP {

    /**
     * Inyeccion del servicio Consultar del modulo IP
     */
    @Autowired
    SessionConsultaBP sessionConsultaBP;

    /**
     * Inyeccion del servicio Eliminar del modulo IP
     */
    @Autowired
    SessionEliminarBP sessionEliminarBP;

    /**
     * Inyeccion del servicio Registrar del modulo IP
     */
    @Autowired
    SessionRegistroBP sessionRegistroBP;

    /**
     * Inyeccion del servicio Modificar del modulo IP
     */
    @Autowired
    SessionModificarBP sessionModificarBP;
    /**
     * Inyección del servicio Consultar del módulo AFS
     */
    @Autowired
    SessionConsultaAFS sessionConsultarAFS;

    @Override
    public GenericoDTO consultarBpProyectoInversionPorFiltro(BpProyectoInversionDTO peticion) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyectoInversionPorFiltro(peticion);
    }

    @Override
    public GenericoDTO consultarBpProyectoInversionTodos() throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyectoInversionTodos();
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvLineaPorIdProyectoInversion(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvLineaPorIdProyectoInversion(idProyecto);
    }

    @Override
    public GenericoDTO consultarBpProyInvTipoPorIdProyectoInversion(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvTipoPorIdProyectoInversion(idProyecto);
    }

    @Override
    public BpProyInvTipoDTO consultarBpProyInvTipoPorIdLsTipoYIdProyInv(Long idLsTipo, Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvTipoPorIdLsTipoYIdProyInv(idLsTipo, idProyInversion);
    }

    @Override
    public GenericoDTO consultarBpAporteCiudadanoTodos() throws SpddExceptions {
        return sessionConsultaBP.consultarBpAporteCiudadanoTodos();
    }

    @Override
    public GenericoDTO consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(Long idProyecto)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(idProyecto);
    }

    @Override
    public GenericoDTO filtrarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion) throws SpddExceptions {
        return sessionConsultaBP.filtroInciativaCiudadana(peticion);
    }

    @Override
    public GenericoDTO consultarTodosIniciativaDeTablaOriginalPorFiltro(BpIniciativaCiudadanaDTO peticion)
            throws SpddExceptions, ParseException {
        return sessionConsultaBP.consultarTodosIniciativaDeTablaOriginalPorFiltro(peticion);
    }

    @Override
    public BpProyectoInversionDTO guardarProyectoInversionIndentificacionProyecto(
            BpProyectoInversionDTO bpProyectoInversionDTO) throws SpddExceptions {
        return sessionRegistroBP.guardarProyectoInversionTABIndentificacionProyecto(bpProyectoInversionDTO);
    }

    @Override
    public BpProyInvTipoDTO guardarProyInvTipo(BpProyInvTipoDTO bpProyInvTipoDTO) throws SpddExceptions {
        BpProyInvTipoDTO bpProyInvTipoDTOAux = sessionConsultaBP.consultarBpProyInvTipoPorIdLsTipoYIdProyInv(
                bpProyInvTipoDTO.getIdLsTipo(), bpProyInvTipoDTO.getIdProyInversion());

        return bpProyInvTipoDTOAux.getIdTipo() == null ? sessionRegistroBP.guardarProyInvTipo(bpProyInvTipoDTO)
                : new BpProyInvTipoDTO();
    }

    @Override
    public BpProyInvAporteDTO guardarBpProyInvAporte(BpProyInvAporteDTO bpProyInvAporteDTO) throws SpddExceptions {
        BpProyInvAporteDTO bpProyInvAporteDTOAux = sessionConsultaBP
                .consultarBpProyInvAportePorIdAporteYIdProyInversion(bpProyInvAporteDTO.getIdAporte(),
                        bpProyInvAporteDTO.getIdProyInversion());

        return bpProyInvAporteDTOAux.getIdProyAporte() == null
                ? sessionRegistroBP.guardarBpProyInvAporte(bpProyInvAporteDTO)
                : new BpProyInvAporteDTO();
    }

    @Override
    public void eliminarBpProyInvTiposDeIdProyectoInversion(Long idBpProyectoInversion) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvTiposDeIdProyectoInversion(idBpProyectoInversion);
    }

    @Override
    public BpProyectoInversionDTO consultarProyInvPorId(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.consultarProyInvPorId(idProyecto);
    }

    @Override
    public BpAporteCiudadanoDTO guardarBPAporteCiudadano(BpAporteCiudadanoDTO bpAporteCiudadanoDTO)
            throws SpddExceptions {
        BpAporteCiudadanoDTO bpAporteCiudadanoDTOAux = sessionConsultaBP
                .consultarBpAporteCiudadanoPorAccionYFuenteYIdNivelPdd(bpAporteCiudadanoDTO.getAccion(),
                        bpAporteCiudadanoDTO.getFuente(), bpAporteCiudadanoDTO.getIdNivelAtributoPdd());

        return bpAporteCiudadanoDTOAux.getIdAporte() == null
                ? sessionRegistroBP.guardarBPAporteCiudadano(bpAporteCiudadanoDTO)
                : new BpAporteCiudadanoDTO();
    }

    @Override
    public BpIniciativaCiudadanaDTO guardarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion)
            throws SpddExceptions {

        return sessionRegistroBP.guardarIniciativaCiudadana(peticion);
    }

    @Override
    public void eliminarGruposEtarios(Long idIniciativa) throws SpddExceptions {

        sessionEliminarBP.eliminarGruposEtarios(sessionConsultaBP.obtenerGruposEtariosPorIniciativa(idIniciativa));
    }

    @Override
    public void eliminarIniciativaCiudadana(Long idIniciativa) throws SpddExceptions {
        sessionEliminarBP.eliminatIniciativaCiudadana(idIniciativa);
    }

    @Override
    public void eliminarUbicaciones(Long idIniciativa) throws SpddExceptions {
        sessionEliminarBP.eliminarUbicaciones(sessionConsultaBP.obtenerUbicacionPorIniciativa(idIniciativa));
    }

    @Override
    public BpIniciativaEtarioDTO guardarGruposEtarios(BpIniciativaEtarioDTO peticion) throws SpddExceptions {
        BpIniciativaEtarioDTO bpIniciativaEtarioDTOAux = sessionConsultaBP
                .consultarBpIniciativaEtarioPorIdLsEtarioYIdIniciativa(peticion.getIdLsEtario(),
                        peticion.getIdIniciativa());

        return bpIniciativaEtarioDTOAux.getIdEtario() == null ? sessionRegistroBP.guardarGrupoEtario(peticion)
                : new BpIniciativaEtarioDTO();
    }

    @Override
    public BpIniciativaUbicacionDTO guardarUbicacionIniciativaCiudadana(BpIniciativaUbicacionDTO peticion)
            throws SpddExceptions {
        BpIniciativaUbicacionDTO bpIniciativaUbicacionDTOAux = sessionConsultaBP
                .consultarBpIniciativaUbicacionPorIdTerritorializacionYIdIniciativa(peticion.getIdTerritorializacion(),
                        peticion.getIdIniciativa());

        return bpIniciativaUbicacionDTOAux.getIdUbicacion() == null ? sessionRegistroBP.guardarUbicacion(peticion)
                : new BpIniciativaUbicacionDTO();
    }

    @Override
    public BpProyectoInversionDTO modificarProyectoInversionProyecto(BpProyectoInversionDTO bpProyectoInversionDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarProyectoInversionTABIndentificacionProyecto(bpProyectoInversionDTO);
    }

    @Override
    public List<BpIniciativaCondicionDTO> obtenerCondicionesPorIniciativa(Long idIniciativa) throws SpddExceptions {
        return sessionConsultaBP.obtenerCondicionesPorIniciativa(idIniciativa);
    }

    @Override
    public BpIniciativaCondicionDTO guardarIniciativaCondicion(BpIniciativaCondicionDTO peticion)
            throws SpddExceptions {
        BpIniciativaCondicionDTO bpIniciativaCondicionDTOAux = sessionConsultaBP
                .consultarBpIniciativaCondicionPorIdLsCondicionYIdIniciativa(peticion.getIdLsCondicion(),
                        peticion.getIdIniciativa());

        return bpIniciativaCondicionDTOAux.getIdCondicion() == null
                ? sessionRegistroBP.guardarCondicionIniciativa(peticion)
                : new BpIniciativaCondicionDTO();
    }

    @Override
    public void eliminarTodasCondicionIniciativa(Long idIniciativa) throws SpddExceptions {
        sessionEliminarBP
                .eliminarIniciativaCondiciones(sessionConsultaBP.obtenerCondicionesPorIniciativa(idIniciativa));
    }

    @Override
    public BpIniciativaCiudadanaDTO consultarBpIniciativaCiudadanaPorId(Long idIniciativa) throws SpddExceptions {
        return sessionConsultaBP.consultarBpIniciativaCiudadanaPorId(idIniciativa);
    }

    @Override
    public List<BpIniciativaEtarioDTO> consultarGruposEtariosPorIniciativa(Long idIniciativa) throws SpddExceptions {
        return sessionConsultaBP.obtenerGruposEtariosPorIniciativa(idIniciativa);
    }

    @Override
    public List<BpIniciativaUbicacionDTO> consultarUbicacionesGruposEtariosPorIniciativa(Long idIniciativa)
            throws SpddExceptions {
        return sessionConsultaBP.obtenerUbicacionPorIniciativa(idIniciativa);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvAportePorIdProyInversionPaginado(BpProyInvAporteDTO bpProyInvAporteDTO)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvAportePorIdProyInversionPaginado(bpProyInvAporteDTO);
    }

    @Override
    public BpAporteCiudadanoDTO consultarBpAporteCiudadanoPorId(Long idAporte) throws SpddExceptions {
        return sessionConsultaBP.consultarBpAporteCiudadanoPorId(idAporte);
    }

    @Override
    public void eliminarBpProyInvAporte(Long idProyAporte) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvAporte(idProyAporte);
    }

    @Override
    public void eliminarBpAporteCiudadano(Long idAporte) throws SpddExceptions {
        sessionEliminarBP.eliminarBpAporteCiudadano(idAporte);
    }

    @Override
    public BpProyInvAporteDTO consultarProyInvAportePorId(Long idProyInvAporte) throws SpddExceptions {
        return sessionConsultaBP.consultarProyInvAportePorId(idProyInvAporte);
    }

    @Override
    public BpAporteCiudadanoDTO modificarBpAporteCiudadano(BpAporteCiudadanoDTO bpAporteCiudadanoDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBPAporteCiudadano(bpAporteCiudadanoDTO);
    }

    @Override
    public BpAporteCiudadanoDTO consultarBpAporteCiudadanoPorAccionYFuenteYIdNivelPdd(String accion, String fuente,
                                                                                      Long idPddNivelAtributo) throws SpddExceptions {
        return sessionConsultaBP.consultarBpAporteCiudadanoPorAccionYFuenteYIdNivelPdd(accion, fuente,
                idPddNivelAtributo);

    }

    @Override
    public void eliminarTodosBpProyInvAporteCargadosArchivoPorIdProyecto(Long idProyInversion) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvAporteCargadosArchivoPorIdProyecto(idProyInversion);
    }

    @Override
    public GenericoDTO consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(
            Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP
                .consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(
                        idProyecto);
    }

    @Override
    public GenericoDTO colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(
            Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP
                .obtenerTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(idProyecto);
    }

    @Override
    public GenericoDTO consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(Long idProyecto)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(idProyecto);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvIniciativaPorIdProyInversion(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvIniciativaPorIdProyInversion(idProyecto);
    }

    @Override
    public void eliminarTodosBpProyInvIniciativaPorIdProyInversion(Long idProyecto) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvIniciativaPorIdProyInversion(idProyecto);
    }

    @Override
    public BpProyInvIniciativaDTO guardarBpProyInvIniciativa(BpProyInvIniciativaDTO bpProyInvIniciativaDTO)
            throws SpddExceptions {
        BpProyInvIniciativaDTO bpProyInvIniciativaDTOAux = sessionConsultaBP
                .consultarBpProyInvIniciativaPorIdIniciativaYIdProyInversion(bpProyInvIniciativaDTO.getIdIniciativa(),
                        bpProyInvIniciativaDTO.getIdProyInversion());

        return bpProyInvIniciativaDTOAux.getIdIniciativaInv() == null
                ? sessionRegistroBP.guardarBpProyInvIniciativa(bpProyInvIniciativaDTO)
                : new BpProyInvIniciativaDTO();
    }

    @Override
    public BpProyInvLocalizaDTO guardarBPProyectoInvLocaliza(BpProyInvLocalizaDTO BpProyInvLocalizaDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBPProyectoInvLocaliza(BpProyInvLocalizaDTO);
    }

    @Override
    public void eliminarTodosBpProyInvLocalizaPorIdProyecto(Long idProyInversion) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvLocalizaPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvEspecifDTO consultarBpProyInvEspecifPorId(Long idProyObjEspecif) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvEspecifPorId(idProyObjEspecif);
    }

    @Override
    public BpProyInvEspecifDTO guardarBpProyInvEspecif(BpProyInvEspecifDTO peticion) throws SpddExceptions {
        BpProyInvEspecifDTO bpProyInvEspecifDTO = sessionConsultaBP
                .obtenerBpProyInvEspecifPorEspecificoYIdProyInversion(peticion.getEspecifico(),
                        peticion.getIdProyInversion(), null);

        return bpProyInvEspecifDTO == null ? sessionRegistroBP.guardarBpProyInvEspecif(peticion)
                : new BpProyInvEspecifDTO();
    }

    @Override
    public BpProyInvMetaPlanDTO guardarBpProyInvMetaPlan(BpProyInvMetaPlanDTO peticion) throws SpddExceptions {
        BpProyInvMetaPlanDTO bpProyInvMetaPlanDTOAux = sessionConsultaBP
                .obtenerBpProyInvMetaPlanPorIdProyObjEspecifYIdMetaProducto(peticion.getIdProyObjEspecif(),
                        peticion.getIdMetaProducto());

        return bpProyInvMetaPlanDTOAux.getIdProyMetaPlan() == null
                ? sessionRegistroBP.guardarBpProyInvMetaPlan(peticion)
                : new BpProyInvMetaPlanDTO();
    }

    @Override
    public BpProyInvProductoDTO consultarBpProyInvProductoPorId(Long idProducto) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvProductoPorId(idProducto);
    }

    @Override
    public BpProyInvProductoDTO guardarBpProyInvProducto(BpProyInvProductoDTO peticion) throws SpddExceptions {
        BpProyInvProductoDTO bpProyInvProductoDTOAux = sessionConsultaBP
                .consultarBpProyInvProductoPorIdLsDenominacionYIdProyMetaPlan(peticion.getIdLsDenominacion(),
                        peticion.getIdProyMetaPlan());

        return bpProyInvProductoDTOAux.getIdProducto() == null ? sessionRegistroBP.guardarBpProyInvProducto(peticion)
                : new BpProyInvProductoDTO();
    }

    @Override
    public BpProyInvActividadDTO consultarBpProyInvActividadPorId(Long idActividad) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvActividadPorId(idActividad);
    }

    @Override
    public BpProyInvActividadDTO guardarBpProyInvActividad(BpProyInvActividadDTO peticion) throws SpddExceptions {
        BpProyInvActividadDTO bpProyInvActividadDTOAux = sessionConsultaBP
                .consultarBpProyInvActividadPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(
                        peticion.getConsecutivo(), peticion.getProceso(), peticion.getMagnitud(),
                        peticion.getIdLsUnidadMedida(), peticion.getIdProducto());

        return bpProyInvActividadDTOAux.getIdActividad() == null ? sessionRegistroBP.guardarBpProyInvActividad(peticion)
                : new BpProyInvActividadDTO();
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(Long idProyObjEspecif) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(idProyObjEspecif);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvIniciativaPorIdIniciativa(Long idIniciativa) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvIniciativaPorIdIniciativa(idIniciativa);
    }

    @Override
    public GenericoDTO consultarTodosProyInvFianciaPorIdProyInversionPaginado(BpProyInvFinanciaDTO bpProyInvFinanciaDTO)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosProyInvFianciaPorIdProyInversionPaginado(bpProyInvFinanciaDTO);

    }

    @Override
    public GenericoDTO consultarTodosProyInvAnualizaPorIdFuentePaginado(BpProyInvAnualizaDTO bpProyInvAnualizaDTO)
            throws SpddExceptions {

        return sessionConsultaBP.consultarTodosProyInvAnualizaPorIdFuentePaginado(bpProyInvAnualizaDTO);

    }

    @Override
    public BpProyInvFinanciaDTO registrarBpProyInvFinancia(BpProyInvFinanciaDTO peticion) throws SpddExceptions {

        BpProyInvFinanciaDTO auxBpProyInvFinanciaDTO = sessionConsultaBP
                .consultarProyInvFinanciaPorIdLSFuYIdProy(peticion.getIdLsFuente(), peticion.getIdProyInversion());

        return auxBpProyInvFinanciaDTO.getIdFuente() == null ? sessionRegistroBP.registrarBpProyInvFinancia(peticion)
                : new BpProyInvFinanciaDTO();

    }

    /**
     * Metodo que permite consultar Grupos Etarios
     *
     * @param bpProyInvPoblacionDTO objeto de tipo BpProyInvPoblacionDTO de bp Proy Inv Pobalecion DTO
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarGruposEtarios(BpProyInvPoblacionDTO bpProyInvPoblacionDTO) throws SpddExceptions {
        return sessionConsultaBP.consultarGruposEtarios(bpProyInvPoblacionDTO);
    }

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @return DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    @Override
    public GenericoDTO obtenerGrupoEtarioPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions {
        return sessionConsultaBP.obtenerGrupoEtarioPorIdProyectoInversion(idProyectoInversion);
    }

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @param idLsEtario          ID proyecto inversion a filtrar
     * @return DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    @Override
    public GenericoDTO obtenerGrupoEtarioPorIdProyectoInversionIdLsEtario(Long idProyectoInversion, Long idLsEtario) throws SpddExceptions {
        return sessionConsultaBP.obtenerGrupoEtarioPorIdProyectoInversionIdLsEtario(idProyectoInversion, idLsEtario);
    }

    @Override
    public GenericoDTO consultarTodosProyInvEtnicoAsociadosAProyectoInversion(BpProyInvEtnicoDTO bpProyInvEtnicoDTO)
            throws SpddExceptions {

        return sessionConsultaBP.consultarTodosProyInvEtnicoAsociadosAProyectoInversion(bpProyInvEtnicoDTO);
    }

    @Override
    public BpProyInvPoblacionDTO guardarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions {

        return sessionRegistroBP.guardarBpProyInvPoblacion(peticion);
    }

    @Override
    public BpProyInvEtnicoDTO guardarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvEtnico(peticion);
    }

    @Override
    public BpProyInvPoblacionDTO consultarBpProyInvPoblacionUnicidad(BpProyInvPoblacionDTO peticion)
            throws SpddExceptions {

        BpProyInvPoblacionDTO bpProyInvPoblacionDTOAux = sessionConsultaBP
                .consultarBpProyInvPoblacionPorIdLsEtarioYIdProyInv(peticion.getIdLsEtario(),
                        peticion.getIdProyInversion());

        if (bpProyInvPoblacionDTOAux.getIdPoblacion() == null) {
            bpProyInvPoblacionDTOAux.setValidacionUnicidad(true);
        } else {
            bpProyInvPoblacionDTOAux.setValidacionUnicidad(false);
        }

        return bpProyInvPoblacionDTOAux;
    }

    @Override
    public BpProyInvEtnicoDTO consultarBpProyInvEtnicoUnicidad(BpProyInvEtnicoDTO peticion) throws SpddExceptions {

        BpProyInvEtnicoDTO bpProyInvEtnicoDTOAux = sessionConsultaBP
                .consultarBpProyInvEtnicoPorIdLsEtnicoYIdPoblacion(peticion.getIdLsEtnico(), peticion.getIdPoblacion());

        if (bpProyInvEtnicoDTOAux.getIdEtnico() == null) {
            bpProyInvEtnicoDTOAux.setValidacionUnicidad(true);
        } else {
            bpProyInvEtnicoDTOAux.setValidacionUnicidad(false);
        }

        return bpProyInvEtnicoDTOAux;
    }

    @Override
    public BpProyInvPoblacionDTO modificarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions {
        return sessionModificarBP.modificarBpProyInvPoblacion(peticion);
    }

    @Override
    public BpProyInvPoblacionDTO consultarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions {

        return sessionConsultaBP.consultarBpProyInvPoblacionPorIdPoblacion(peticion.getIdPoblacion());
    }

    @Override
    public void eliminarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions {

        sessionEliminarBP.eliminarBpProyInvPoblacion(peticion);
    }

    @Override
    public BpProyectoInversionDTO consultarBpProyectoInversion(BpProyectoInversionDTO peticion) throws SpddExceptions {

        return sessionConsultaBP.consultarBpProyectoInversion(peticion.getIdProyInversion());
    }

    @Override
    public BpProyInvEtnicoDTO consultarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) throws SpddExceptions {

        return sessionConsultaBP.consultarBpProyInvEtnicoPorId(peticion.getIdEtnico());
    }

    @Override
    public void eliminarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) throws SpddExceptions {

        sessionEliminarBP.eliminarBpProyInvEtnico(peticion);
    }

    public BpProyInvFinanciaDTO consultarProyInvFinanciaPorIdLSFuYIdProy(Long idLsFUente, Long idProyectoInv) {

        return sessionConsultaBP.consultarProyInvFinanciaPorIdLSFuYIdProy(idLsFUente, idProyectoInv);
    }

    @Override
    public BpProyInvAnualizaDTO registrarBpProyInvAnualiza(BpProyInvAnualizaDTO peticion) throws SpddExceptions {
        return sessionRegistroBP.registrarBpProyInvAnualiza(peticion);
    }

    @Override

    public void eliminarTodosProyInvAnualizaPorIdFuente(Long idFuente) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosProyInvAnualizaPorIdFuente(idFuente);

    }

    @Override
    public void eliminarProyInvFinanciaPorId(Long idFuente) throws SpddExceptions {
        sessionEliminarBP.eliminarProyInvFinanciaPorId(idFuente);

    }

    @Override
    public BpProyInvFinanciaDTO consultarProyInvFinanciaPorId(Long idFuente) {

        return sessionConsultaBP.consultarProyInvFinanciaPorId(idFuente);
    }

    @Override
    public BpProyInvFinanciaDTO modificarProyInvFinancia(BpProyInvFinanciaDTO peticion) throws SpddExceptions {

        return sessionModificarBP.modificarTodosProyInvAnualizaDelProyInvFinancia(peticion);
    }

    @Override
    public List<BpProyInvAnualizaDTO> obtenerTodosProyInvAnualizacionPorIdFuente(Long idFuente) throws SpddExceptions {
        return sessionConsultaBP.obtenerTodosProyInvAnualizacionPorIdFuente(idFuente);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvPoliticaFiltrado(BpProyInvPoliticaDTO bpProyInvPoliticaDTO)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvPoliticaFiltrado(bpProyInvPoliticaDTO);
    }

    @Override
    public BpProyInvPoliticaDTO consultarBpProyInvPoliticaPorIdPolPubYIdProyInversion(Long idPolPub,
                                                                                      Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvPoliticaPorIdPolPubYIdProyInversion(idPolPub, idProyInversion);
    }

    @Override
    public BpProyInvPoliticaDTO guardarBpProyInvPolitica(BpProyInvPoliticaDTO bpProyInvPoliticaDTO)
            throws SpddExceptions {
        BpProyInvPoliticaDTO bpProyInvPoliticaDTOAux = sessionConsultaBP
                .consultarBpProyInvPoliticaPorIdPolPubYIdProyInversion(bpProyInvPoliticaDTO.getIdPolPub(),
                        bpProyInvPoliticaDTO.getIdProyInversion());

        return bpProyInvPoliticaDTOAux.getIdProyPolitica() == null
                ? sessionRegistroBP.guardarBpProyInvPolitica(bpProyInvPoliticaDTO)
                : new BpProyInvPoliticaDTO();
    }

    @Override
    public BpProyInvPoliticaDTO modificarBpProyInvPolitica(BpProyInvPoliticaDTO bpProyInvPoliticaDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvPolitica(bpProyInvPoliticaDTO);
    }

    @Override
    public BpProyInvPoliticaDTO consultarBpProyInvPoliticaPorId(Long idProyPol) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvPoliticaPorId(idProyPol);
    }

    @Override
    public void eliminarBpProyInvPolitica(Long idProyPolitica) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvPolitica(idProyPolitica);
    }

    @Override
    public BpProyInvLineaDTO consultarBpProyInvLineaPorIdLineaInversionYIdProyInversion(Long idLineaInversion,
                                                                                        Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvLineaPorIdLineaInversionYIdProyInversion(idLineaInversion,
                idProyecto);
    }

    @Override
    public BpProyInvLineaDTO consultarBpProyInvLineaPorId(Long idProyLinea) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvLineaPorId(idProyLinea);
    }

    @Override
    public BpProyInvLineaDTO guardarBpProyInvLinea(BpProyInvLineaDTO bpProyInvLineaDTO) throws SpddExceptions {
        BpProyInvLineaDTO bpProyInvLineaDTOAux = sessionConsultaBP
                .consultarBpProyInvLineaPorIdLineaInversionYIdProyInversion(bpProyInvLineaDTO.getIdLineaInversion(),
                        bpProyInvLineaDTO.getIdProyInversion());

        return bpProyInvLineaDTOAux.getIdProyLinea() == null
                ? sessionRegistroBP.guardarBpProyInvLinea(bpProyInvLineaDTO)
                : new BpProyInvLineaDTO();
    }

    @Override
    public BpProyInvLineaDTO modificarBpProyInvLinea(BpProyInvLineaDTO bpProyInvLineaDTO) throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvLinea(bpProyInvLineaDTO);
    }

    @Override
    public void eliminarBpProyInvLinea(Long idProyLinea) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvLinea(idProyLinea);
    }

    @Override
    public BpProyectoInversionDTO modificarResponsableDelProyecto(BpProyectoInversionDTO bpProyectoInversionDTO)
            throws SpddExceptions {
        return sessionModificarBP.modificarResponsableDelProyecto(bpProyectoInversionDTO);
    }

    /**
     * Metodo que permite consultar Bp Proy Inv Localizacion por Identificador Proy Inv
     *
     * @param idProyecto Long que representa el identificador del proyecto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBpProyInvLocalizacionPorIdProyInv(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvLocalizacionPorIdProyInv(idProyecto);
    }

    @Override
    public GenericoDTO obtenerBpProyInvFileArbolPorIdProy(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.obtenerBpProyInvFileArbolPorIdProy(idProyecto);
    }

    @Override
    public BpProyInvFileArbolDTO guardarBpProyInvFileArbol(BpProyInvFileArbolDTO peticion) throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvFileArbol(peticion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvPmrDTOFiltrado(BpProyInvPmrDTO bpProyInvPmrDTO) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvPmrDTOFiltrado(bpProyInvPmrDTO);
    }

    @Override
    public BpProyInvPmrDTO guardarBpProyInvPmr(BpProyInvPmrDTO bpProyInvPrmDTO) throws SpddExceptions {
        BpProyInvPmrDTO bpProyInvPmrDTOAux = sessionConsultaBP.consultarBpProyInvPmrPorIdIndMrYIdProyInversion(
                bpProyInvPrmDTO.getIdIndMr(), bpProyInvPrmDTO.getIdProyInversion());

        return bpProyInvPmrDTOAux.getIdProyPmr() == null ? sessionRegistroBP.guardarBpProyInvPmr(bpProyInvPrmDTO)
                : new BpProyInvPmrDTO();
    }

    @Override
    public BpProyInvPmrDTO consultarBpProyInvPmrPorIdIndMrYIdProyInversion(Long idIndMr, Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvPmrPorIdIndMrYIdProyInversion(idIndMr, idProyInversion);
    }

    @Override
    public BpProyInvPmrDTO consultarBpProyInvPmrPorId(Long idProyPmr) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvPmrPorId(idProyPmr);
    }

    @Override
    public BpProyInvPmrDTO modificarBpProyInvPmr(BpProyInvPmrDTO bpProyInvPrmDTO) throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvPmr(bpProyInvPrmDTO);
    }

    @Override
    public void eliminarBpProyInvPmr(Long idProyPmr) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvPmr(idProyPmr);

    }

    @Override
    public BpProyectoInversionDTO modificarEnfoqueGeneroBpProyectoInversion(BpProyectoInversionDTO peticion)
            throws SpddExceptions {

        return sessionModificarBP.modificarEnfoqueGeneroBpProyectoInversion(peticion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvObraPotPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvObraPotDTO consultarBpProyInvObraPotPorIdObraProyPotYIdProyInversion(Long idObraProyPot,
                                                                                         Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvObraPotPorIdObraProyPotYIdProyInversion(idObraProyPot,
                idProyInversion);
    }

    @Override
    public BpProyInvObraPotDTO consultarBpProyInvObraPotPorId(Long idPiObraPot) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvObraPotPorId(idPiObraPot);
    }

    @Override
    public BpProyInvObraPotDTO guardarBpProyInvObraPot(BpProyInvObraPotDTO bpProyInvObraPotDTO) throws SpddExceptions {
        BpProyInvObraPotDTO bpProyInvObraPotDTOAux = sessionConsultaBP
                .consultarBpProyInvObraPotPorIdObraProyPotYIdProyInversion(bpProyInvObraPotDTO.getIdObraProyPot(),
                        bpProyInvObraPotDTO.getIdProyInversion());

        return bpProyInvObraPotDTOAux.getIdPiObraPot() == null
                ? sessionRegistroBP.guardarBpProyInvObraPot(bpProyInvObraPotDTO)
                : new BpProyInvObraPotDTO();
    }

    @Override
    public BpProyInvObraPotDTO modificarBpProyInvObraPot(BpProyInvObraPotDTO bpProyInvObraPotDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvObraPot(bpProyInvObraPotDTO);
    }

    @Override
    public void eliminarBpProyInvObraPot(Long idPiObraPot) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvObraPot(idPiObraPot);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvEspecifPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvEspecifPorIdProyInversion(idProyInversion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvProductoPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvProductoPorIdProyMetaPlan(idProyMetaPlan);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvActividadPorIdProducto(Long idProducto, Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvActividadPorIdProducto(idProducto, idProyInversion);
    }

    @Override
    public BpProyInvActividadDTO modificarBpProyInvActividad(BpProyInvActividadDTO bpProyInvActividadDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvActividad(bpProyInvActividadDTO);
    }

    @Override
    public BpProyInvActividadDTO consultarBpProyInvActividadPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(
            Long consecutivo, String proceso, BigDecimal magnitud, Long idLsUnidadMedida, Long idProducto)
            throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvActividadPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(
                consecutivo, proceso, magnitud, idLsUnidadMedida, idProducto);
    }

    @Override
    public void eliminarTodosBpProyInvAtribPddPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvAtribPddPorIdProyInversion(idProyInversion);
    }

    @Override
    public void eliminarTodosBpProyInvAtribPdlPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvAtribPdlPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvAtribPddDTO guardarBpProyInvAtribPdd(BpProyInvAtribPddDTO bpProyInvAtribPddDTO)
            throws SpddExceptions {
        BpProyInvAtribPddDTO bpProyInvAtribPddDTOAux = sessionConsultaBP
                .consultarBpProyInvAtribPddPorIdAtributoYIdProyInversion(bpProyInvAtribPddDTO.getIdAtributo(),
                        bpProyInvAtribPddDTO.getIdProyInversion());

        return bpProyInvAtribPddDTOAux.getIdInvPdd() == null
                ? sessionRegistroBP.guardarBpProyInvAtribPdd(bpProyInvAtribPddDTO)
                : new BpProyInvAtribPddDTO();
    }

    @Override
    public BpProyInvAtribPdlDTO guardarBpProyInvAtribPdl(BpProyInvAtribPdlDTO bpProyInvAtribPdlDTO)
            throws SpddExceptions {
        BpProyInvAtribPdlDTO bpProyInvAtribPdlDTOAux = sessionConsultaBP
                .consultarBpProyInvAtribPdlPorIdAtributoYIdProyInversion(bpProyInvAtribPdlDTO.getIdAtributo(),
                        bpProyInvAtribPdlDTO.getIdProyInversion());

        return bpProyInvAtribPdlDTOAux.getIdInvPdl() == null
                ? sessionRegistroBP.guardarBpProyInvAtribPdl(bpProyInvAtribPdlDTO)
                : new BpProyInvAtribPdlDTO();
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvAtribPddPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consutarTodosBpProyInvAtribPddPorIdProyInversion(idProyInversion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvAtribPdlPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consutarTodosBpProyInvAtribPdlPorIdProyInversion(idProyInversion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(BpProyInvComponenteDTO peticion)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(peticion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvFlujoAsociadosABpProyInvComponente(Long idComponenteInv)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvFlujoAsociadosABpProyInvComponente(idComponenteInv);
    }

    @Override
    public BpProyInvTipoDTO obtenerBpProyInvTipoPorId(Long idTipo) throws SpddExceptions {
        return sessionConsultaBP.obtenerBpProyInvTipoPorId(idTipo);
    }

    @Override
    public BpProyInvComponenteDTO guardarBpProyInvComponente(BpProyInvComponenteDTO bpProyInvComponenteDTO)
            throws SpddExceptions {
        BpProyInvComponenteDTO bpProyInvComponenteDTOAux = sessionConsultaBP
                .obtenerPorIdProyectoPorIdProductoPorIdActividad(bpProyInvComponenteDTO.getIdProyInversion(),
                        bpProyInvComponenteDTO.getIdProducto(), bpProyInvComponenteDTO.getIdActividad(),
                        bpProyInvComponenteDTO.getIdLsInsumo());

        return bpProyInvComponenteDTOAux.getIdComponenteInv() == null
                ? sessionRegistroBP.guardarBpProyInvComponente(bpProyInvComponenteDTO)
                : new BpProyInvComponenteDTO();
    }

    @Override
    public BpProyInvComponenteDTO modificarBpProyInvComponente(BpProyInvComponenteDTO bpProyInvComponenteDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvComponente(bpProyInvComponenteDTO);
    }

    @Override
    public BpProyInvTipoDTO obtenerPorIdProyInversionYArgumentoLs(String argumento, Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaBP.obtenerPorIdProyInversionYArgumentoLs(argumento, idProyInversion);
    }

    @Override
    public BpProyInvComponenteDTO obtenerPorIdProyectoPorIdProductoPorIdActividad(Long idProyInversion, Long idProducto,
                                                                                  Long idActividad, Long idLsInsumo) throws SpddExceptions {
        return sessionConsultaBP.obtenerPorIdProyectoPorIdProductoPorIdActividad(idProyInversion, idProducto,
                idActividad, idLsInsumo);
    }

    @Override
    public void eliminarTodosBpProyInvMpIndPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvMpIndPorIdProyMetaPlan(idProyMetaPlan);
    }

    @Override
    public BpProyInvMpIndDTO guardarBpProyInvMpIndDTO(BpProyInvMpIndDTO bpProyInvMpIndDTO) throws SpddExceptions {
        BpProyInvMpIndDTO bpProyInvMpIndDTOAux = sessionConsultaBP
                .consultarBpProyInvMpIndPorIdProyMetaPlanYIdMetaProdInd(bpProyInvMpIndDTO.getIdProyMetaPlan(),
                        bpProyInvMpIndDTO.getIdMetaProdInd());

        return bpProyInvMpIndDTOAux.getIdProyInvInd() == null
                ? sessionRegistroBP.guardarBpProyInvMpIndDTO(bpProyInvMpIndDTO)
                : new BpProyInvMpIndDTO();
    }

    @Override
    public BpProyInvMpIndDTO consultarBpProyInvMpIndPorIdProyMetaPlanYIdMetaProdInd(Long idProyMetaPlan,
                                                                                    Long idMetaProdInd) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvMpIndPorIdProyMetaPlanYIdMetaProdInd(idProyMetaPlan, idMetaProdInd);
    }

    @Override
    public BpProyInvFlujoDTO guardarBpProyInvFlujo(BpProyInvFlujoDTO bpProyInvFlujoDTO) throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvFlujo(bpProyInvFlujoDTO);
    }

    @Override
    public GenericoDTO consultarTodosProductoPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosProductoPorIdProyInversion(idProyInversion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(BpProyInvPosteriorDTO peticion)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(peticion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvPosteriorAsociadosAProyectoInversionEdit(
            BpProyInvPosteriorDTO peticion) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvPosteriorAsociadosAProyectoInversionEdit(peticion);
    }

    @Override
    public List<BpProyectoInversionDTO> consultarBpProyectoInversionConNombrePoai(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyectoInversionConNombrePoai(idPlanDesarrollo);
    }

    @Override
    public List<BpProyInvMpIndDTO> consultarBpProyInvMpIndPorIdMetaProdInd(Long idMetaProdInd) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvMpIndPorIdMetaProdInd(idMetaProdInd);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(BpProyInvFuturaDTO peticion)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(peticion);
    }

    @Override
    public BpProyInvPosteriorDTO guardarBpProyInvPosterior(BpProyInvPosteriorDTO bpProyInvPosteriorDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvPosterior(bpProyInvPosteriorDTO);
    }

    @Override
    public BpProyInvFuturaDTO guardarBpProyInvFutura(BpProyInvFuturaDTO bpProyInvFuturaDTO) throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvFutura(bpProyInvFuturaDTO);
    }

    @Override
    public BpProyectoInversionDTO modificarTieneVigenciasFuturasElProyectoInv(BpProyectoInversionDTO peticion)
            throws SpddExceptions {
        return sessionModificarBP.modificarTieneVigenciasFuturasElProyectoInv(peticion);
    }

    @Override
    public void eliminarBpProyInvComponentePorId(Long idComponenteInv) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvComponentePorId(idComponenteInv);

    }

    @Override
    public void eliminarTodosBpProyInvFLujoPorIdComponenteInv(Long idComponenteInv) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvFLujoPorIdComponenteInv(idComponenteInv);

    }

    @Override
    public BpProyInvComponenteDTO consultarBpProyInvComponentePorId(Long idComponenteInv) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvComponentePorId(idComponenteInv);
    }

    @Override
    public List<BpProyInvFlujoDTO> obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(Long idComponenteInv)
            throws SpddExceptions {
        return sessionConsultaBP.obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(idComponenteInv);
    }

    @Override
    public void eliminarBpProyInvPosteriorPorId(Long idPosterior) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvPosteriorPorId(idPosterior);
    }

    @Override
    public BpProyInvPosteriorDTO consultarBpProyInvPosteriorPorId(Long idPosterior) throws SpddExceptions {

        return sessionConsultaBP.consultarBpProyInvPosteriorPorId(idPosterior);
    }

    @Override
    public BpProyInvFuturaDTO consultarBpProyInvFuturaPorId(Long idFuturas) throws SpddExceptions {
        BpProyInvFuturaDTO consulta = sessionConsultaBP.consultarBpProyInvFuturaPorId(idFuturas);
        return consulta == null ? new BpProyInvFuturaDTO() : consulta;
    }

    @Override
    public void eliminarBpProyInvFuturaPorId(Long idFutura) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvFuturaPorId(idFutura);
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionActualizar() throws SpddExceptions {
        ReglaNegocioLsDTO reglaBpProyectoInversionEstadoInscrito = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO);
        Long idLsEstadoInscrito = reglaBpProyectoInversionEstadoInscrito.getValor() != null
                ? reglaBpProyectoInversionEstadoInscrito.getValor()
                : 0;

        ReglaNegocioLsDTO reglaBpProyectoInversionEstadoRegistrado = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);
        Long idLsEstadoRegistrado = reglaBpProyectoInversionEstadoRegistrado.getValor() != null
                ? reglaBpProyectoInversionEstadoRegistrado.getValor()
                : 0;

        return sessionConsultaBP.consultarTodosBpProyectoInversionActualizar(idLsEstadoInscrito, idLsEstadoRegistrado);
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionPorEntidad(String codigoEntidad) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyectoInversionPorEntidad(codigoEntidad);
    }

    @Override
    public GenericoDTO obtenerTodosBpProyectoInversionPorEntidadNoActualizados(String codigoEntidad) throws SpddExceptions {
        return sessionConsultaBP.obtenerTodosBpProyectoInversionPorEntidadNoActualizados(codigoEntidad);
    }

    @Override
    public GenericoDTO consultarTodosProyInvFileEstudioPorIdProyInv(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO)
            throws SpddExceptions {

        return sessionConsultaBP.obtenerTodosProyInvFileEstudioPorIdProyInv(bpProyInvFileEstudioDTO);
    }

    @Override
    public BpProyInvFileFormulaDTO consultarProyInvFileFormulaPorId(Long idArchFormul) throws SpddExceptions {

        return sessionConsultaBP.consultarProyInvFileFormulaPorId(idArchFormul);
    }

    /**
     * Metodo que permite modificar Bp Proy Inv Especif
     *
     * @param peticion objeto de tipo BpProyInvEspecifDTO que contiene la informacion correspondiente
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvEspecifDTO modificarBpProyInvEspecif(BpProyInvEspecifDTO peticion) throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvEspecif(peticion);
    }

    @Override
    public BpProyInvEspecifDTO obtenerBpProyInvEspecifPorEspecificoYIdProyInversion(String especifico,
                                                                                    Long idProyInversion, Long idObjetivoDescartar) throws SpddExceptions {
        return sessionConsultaBP.obtenerBpProyInvEspecifPorEspecificoYIdProyInversion(especifico, idProyInversion, idObjetivoDescartar);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvMpIndTodosPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvMpIndTodosPorIdProyMetaPlan(idProyMetaPlan);
    }

    @Override
    public BpProyInvFuturaDTO consultarBpProyInvFUturaPorNumeroYIDproyInv(Long idProyInversion, Long numero)
            throws SpddExceptions {
        BpProyInvFuturaDTO consulta = sessionConsultaBP.consultarBpProyInvFUturaPorNumeroYIDproyInv(idProyInversion,
                numero);

        return consulta == null ? new BpProyInvFuturaDTO() : consulta;
    }

    @Override
    public BpProyInvFileFormulaDTO guardarBpPrroyInvFileFormula(BpProyInvFileFormulaDTO peticion)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBpPrroyInvFileFormula(peticion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvMetaPlanPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvMetaPlanPorIdProyInversion(idProyInversion);
    }

    @Override
    public GenericoDTO consutarTodosBpProyInvActividadPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consutarTodosBpProyInvActividadPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvMetaPlanDTO consultarBpProyInvMetaPlanPorId(Long idProyMetaPlan) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvMetaPlanPorId(idProyMetaPlan);
    }

    @Override
    public BpProyInvFileEstudioDTO guardarBpProyInvFileEstudio(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvFileEstudio(bpProyInvFileEstudioDTO);
    }

    @Override
    public void eliminarBpProyInvFileEstudioPorId(Long IdBpProyInvFileEstudio) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvFileEstudioPorId(IdBpProyInvFileEstudio);
    }

    @Override
    public BpProyInvFileEstudioDTO consultarBpProyInvFileEstudioPorId(Long bpProyInvFileEstudio) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvFileEstudioPorId(bpProyInvFileEstudio);
    }

    /**
     * Metodo que permite consultar Bp Proy Inv Viabilidad por Identificador Proy Inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvViabilidadDTO consultarBpProyInvViabilidadPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvViabilidadPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvViabilidadDTO consultarBpProyInvViabilidadPorId(Long idViabilidad) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvViabilidadPorId(idViabilidad);
    }

    @Override
    public BpProyInvViabilidadDTO guardarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion) throws SpddExceptions {

        return sessionRegistroBP.guardarBpProyInvViabilidad(peticion);

    }

    @Override
    public BpProyInvViabilidadDTO modificarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion) throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvViabilidad(peticion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvFileResFiltrado(BpProyInvFileRespDTO bpProyInvFileRespDTO)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvFileResFiltrado(bpProyInvFileRespDTO);
    }

    @Override
    public BpProyInvFileRespDTO consultarBpProyInvFileResPorId(Long idViabResp) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvFileResPorId(idViabResp);
    }

    @Override
    public BpProyInvFileRespDTO guardarBpProyInvFileResp(BpProyInvFileRespDTO bpProyInvFileRespDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvFileResp(bpProyInvFileRespDTO);
    }

    @Override
    public BpProyInvFileRespDTO modificarBpProyInvFileResp(BpProyInvFileRespDTO bpProyInvFileRespDTO)
            throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvFileResp(bpProyInvFileRespDTO);
    }

    @Override
    public void eliminarBpProyInvFileRespPorId(Long idViabResp) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvFileRespPorId(idViabResp);
    }

    @Override
    public void eliminarTodosBpProyInvAportes(Long idProyInv) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvAportes(idProyInv);
    }

    @Override
    public void eliminarBpProyInvTodasIniciativasCiudadanas(Long idProyInv) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvTodasIniciativasCiudadanas(idProyInv);

    }

    @Override
    public GenericoDTO obtenerTodosBpProyInvCompAppPorIdProyectoInversion(Long idProyectoInversion)
            throws SpddExceptions {
        return sessionConsultaBP.obtenerTodosBpProyInvCompAppPorIdProyectoInversion(idProyectoInversion);
    }

    @Override
    public BpProyInvCompAppDTO obtenerBpProyInvCompAppPorId(Long idProyectoInversion) throws SpddExceptions {
        return sessionConsultaBP.obtenerBpProyInvCompAppPorId(idProyectoInversion);
    }

    @Override
    public BpProyInvCompAppDTO guardarBpProyInvCompApp(BpProyInvCompAppDTO peticion) throws SpddExceptions {
        return sessionRegistroBP.guardarBpProyInvCompApp(peticion);
    }

    @Override
    public void eliminarBpProyInvCompApp(Long idCompApp) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvCompApp(idCompApp);

    }

    @Override
    public GenericoDTO consultarTodosBpProyInvPreguntaViaPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvPreguntaViaPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvPreguntaViaDTO guardarBpProyInvPreguntaVia(BpProyInvPreguntaViaDTO bpProyInvPreguntaViaDTO)
            throws SpddExceptions {
        BpProyInvPreguntaViaDTO bpProyInvPreguntaViaDTOAux = sessionConsultaBP
                .consultarBpProyInvPreguntaViaPorIdPregDirigYIdProyInversion(bpProyInvPreguntaViaDTO.getIdPregDirig(),
                        bpProyInvPreguntaViaDTO.getIdProyInversion());

        return bpProyInvPreguntaViaDTOAux.getIdPreguntaEstado() == null
                ? sessionRegistroBP.guardarBpProyInvPreguntaVia(bpProyInvPreguntaViaDTO)
                : new BpProyInvPreguntaViaDTO();
    }

    @Override
    public void eliminarTodosBpProyInvPreguntaViaPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvPreguntaViaPorIdProyInversion(idProyInversion);
    }

    @Override
    public GenericoDTO obtenerBpProyInvObraPotPorIdObraPot(Long idObraPot) throws SpddExceptions {

        return sessionConsultaBP.obtenerBpProyInvObraPotPorIdObraPot(idObraPot);
    }

    @Override
    public BpProyInvFileFormulaDTO obtenerBpProyectoInversionPorIdProyInv(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.obtenerBpProyectoInversionPorIdProyInv(idProyInversion);
    }

    @Override
    public BpProyInvFileFormulaDTO consultarProyInvFileFormulaPorIdroyInv(Long idProyInversion) throws SpddExceptions {

        return sessionConsultaBP.obtenerProyInvFileFormulaPorIdroyInv(idProyInversion);
    }

    @Override
    public BpProyInvFileFormulaDTO modificarBpProyInvFileFormula(BpProyInvFileFormulaDTO peticion)
            throws SpddExceptions {
        return sessionModificarBP.modificarBpProyInvFileFormula(peticion);
    }

    @Override
    public void eliminarBpProyInvFileFormulaPorIdProyInv(Long idArchFormul) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvFileFormulaPorIdProyInv(idArchFormul);
    }

    @Override
    public BpProyInvFileRespDTO consultarProyInvFileRespPorIdProyInv(Long idProyInversion) throws SpddExceptions {

        return sessionConsultaBP.obtenerProyInvFileRespPorIdProyInv(idProyInversion);
    }

    @Override
    public List<BpProyectoInversionDTO> consultarBpProyectoInversionPorNombre(String nombre) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyectoInversionPorNombre(nombre);
    }

    @Override
    public void eliminarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvObraPotPorIdProyInversion(idProyInversion);
    }

    @Override
    public void eliminarTodosBpProyInvPmrPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvPmrPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvActividadDTO consultarBpProyInvActividadPorIdActividad(Long idActividad) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvActividadPorId(idActividad);
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionPorCodigoyIdPdd(Long codigo, Long idPlanDesarrollo)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyectoInversionPorCodigoyIdPdd(codigo, idPlanDesarrollo);
    }

    @Override
    public void realizarFichaEBI(Long idProyInversion) {
//		ApplicationContext context = new AnnotationConfigApplicationContext(JobBatchConfiguration.class);
//
//        JobLauncher jobLauncher = context.getBean(JobLauncher.class);
//        Job job = context.getBean("job", Job.class);
//
////        JobParametersBuilder jobBuilder= new JobParametersBuilder();
////        jobBuilder.addLong("idProyInversion", idProyInversion);
////        JobParameters jobParameters = jobBuilder.toJobParameters();
//        
//        JobParameters jobParameters = new JobParametersBuilder().toJobParameters();
//    
//        try {
//            JobExecution jobExecution = jobLauncher.run(job, jobParameters);
//        }
//        catch (JobExecutionAlreadyRunningException e) {
//            e.printStackTrace();
//        }
//        catch (JobRestartException e) {
//            e.printStackTrace();
//        }
//        catch (JobInstanceAlreadyCompleteException e) {
//            e.printStackTrace();
//        }
//        catch (JobParametersInvalidException e) {
//            e.printStackTrace();
//        }

    }

    @Override
    public GenericoDTO consultarTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(String nombreUsuario) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(nombreUsuario);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvGrupoPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvGrupoPorIdProyInversion(idProyInversion);
    }

    @Override
    public Long realizarVersionamientoDeBpProyectoInversion(Long idProyInversion) throws SpddExceptions {
        return sessionRegistroBP.realizarVersionamientoDeBpProyectoInversion(idProyInversion);
    }

    @Override
    public void realizarCopiaCronogramaTareasVersionamiento(Long idProyInversion, Long idProyInversionNuevo) throws SpddExceptions {
        sessionRegistroBP.realizarCopiaCronogramaTareasVersionamiento(idProyInversion, idProyInversionNuevo);
    }

    @Override
    public BpProyInvFileRespDTO consultarBpProyInvFileRespPorId(Long idViabResp) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvFileRespPorId(idViabResp);
    }

    @Override
    public BpProyInvFileArbolDTO obtenerUltimoArchivoPorIdProyectoInversion(Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaBP.obtenerUltimoArchivoPorIdProyectoInversion(idProyInversion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionPorActualizado(String codigoEntidad) throws SpddExceptions {
        ReglaNegocioLsDTO reglaBpProyectoInversionEstadoInscrito = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO);
        Long idLsEstadoInscrito = reglaBpProyectoInversionEstadoInscrito.getValor() != null
                ? reglaBpProyectoInversionEstadoInscrito.getValor()
                : 0;

        ReglaNegocioLsDTO reglaBpProyectoInversionEstadoRegistrado = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);
        Long idLsEstadoRegistrado = reglaBpProyectoInversionEstadoRegistrado.getValor() != null
                ? reglaBpProyectoInversionEstadoRegistrado.getValor()
                : 0;

        return sessionConsultaBP.consultarTodosBpProyectoInversioPorActualizado(idLsEstadoInscrito,
                idLsEstadoRegistrado, 1L, codigoEntidad);
    }

    @Override
    public void eliminarBpProyInvFileArbolPorId(Long id) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvFileArbolPorId(id);
    }

    @Override
    public BpProyectoInversionDTO modificarBpProyectoInversionNombrePOAI(BpProyectoInversionDTO peticion)
            throws SpddExceptions {

        BpProyectoInversionDTO aux = sessionConsultaBP.consultarBpProyectoInversionPorNombrePOAI(peticion);

        return aux.getIdProyInversion() == null
                ? sessionRegistroBP.guardarProyectoInversionTABIndentificacionProyecto(peticion)
                : new BpProyectoInversionDTO();
    }

    @Override
    public void eliminarTodosBpProyInvPreguntasViaPorIdProyInversionYIdLsDirigido(Long idProyInversion,
                                                                                  Long idLsDirigido) throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvPreguntasViaPorIdProyInversionYLsDirigido(idProyInversion,
                idLsDirigido);

    }

    @Override
    public GenericoDTO consultarTodosBpProyInvAtribPddPorIdAtributo(Long idAtributoPdd) throws SpddExceptions {
        return sessionConsultaBP.obtenerTodosBpProyInvAtribPddPorIdAtributo(idAtributoPdd);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvAtribPdlPorIdAtributo(Long idAtributoPdl) throws SpddExceptions {
        return sessionConsultaBP.obtenerTodosBpProyInvAtribPdlPorIdAtributo(idAtributoPdl);
    }

    @Override
    public BpProyInvViabilidadDTO obtenerBpProyInvViabilidadDTOPorIdProyCabeza(Long idProyInversion)
            throws SpddExceptions {

        return sessionConsultaBP.obtenerBpProyInvViabilidadDTOPorIdProyCabeza(idProyInversion);
    }

    @Override
    public GenericoDTO obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(Long idProyInv, Long idLsDirigido)
            throws SpddExceptions {

        return sessionConsultaBP.obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(idProyInv, idLsDirigido);
    }

    @Override
    public GenericoDTO consultarTodosBpAporteCiudadanoPorIdPddNivelAtributo(Long idAtributo) throws SpddExceptions {
        return sessionConsultaBP.obtenerTodosBpAporteCiudadanoPorIdPddNivelAtributo(idAtributo);

    }

    @Override
    public BpProyInvMpIndDTO consultarBpProyInvMpIndPorId(Long idProyInvInd) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvMpIndPorId(idProyInvInd);
    }

    @Override
    public GenericoDTO consultarComponentesSinGuardar(Long idProyInv) throws SpddExceptions {

        return sessionConsultaBP.consultarTodosComponentesSinGuardar(idProyInv);
    }

    @Override
    public GenericoDTO consultarPosterioresSinGuardar(Long idProyInv) throws SpddExceptions {

        return sessionConsultaBP.consultarTodosPosterioresSinGuardar(idProyInv);
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionParaArmonizacion(String codigoEntidad, Long idPddSaliente)
            throws SpddExceptions {
        return sessionConsultaBP.contultarTodosBpProyectoInversionParaArmonizacion(codigoEntidad, idPddSaliente);
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionParaArmonizacioPorEstadoProyecto(String codigoEntidad, Long pddId, List<Long> idEstadoProyecto) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyectoInversionParaArmonizacionPorEstadoProyecto(codigoEntidad, pddId, idEstadoProyecto);
    }

    @Override
    public List<BpUbicacionHisDTO> obtenerHistoricoUbicacionesPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.obtenerHistoricoUbicacionesPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvActividadDTO consultarBpProyInvActividadPorProcesoYDescripcionDeProyectoInversion(String proceso,
                                                                                                      String descripcion, Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvActividadPorProcesoYDescripcionDeProyectoInversion(proceso,
                descripcion, idProyInversion);
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionPorIdPlanDesarrollo(Long idPlanDesarrollo)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyectoInversionPorIdPlanDesarrollo(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(Long idProyectoInversion)
            throws SpddExceptions {
        return sessionConsultaBP.obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(idProyectoInversion);
    }

    @Override
    public BpProyectoInversionDTO obtenerBpProyectoInversionPorCodigoEntidadYCodigo(String codigoEntidad,
                                                                                    Long codigoProyecto) throws SpddExceptions {
        return sessionConsultaBP.obtenerBpProyectoInversionPorCodigoEntidadYCodigo(codigoEntidad, codigoProyecto);
    }

    @Override
    public List<BpProyectoInversionDTO> obtenerTodosBpProyectoInversionPorCodigoEntidadYCodigo(String codigoEntidad,
                                                                                               Long codigoProyecto) throws SpddExceptions {
        return sessionConsultaBP.obtenerTodosBpProyectoInversionPorCodigoEntidadYCodigo(codigoEntidad, codigoProyecto);
    }

    @Override
    public GenericoDTO actualizarTodosBpProyectoInversion(List<BpProyectoInversionDTO> lista) throws SpddExceptions {
        return sessionModificarBP.actualizarTodosBpProyectoInversion(lista);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvAporteDeArvhivosYPantallaPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvAporteDeArvhivosYPantallaPorIdProyInversion(idProyInversion);
    }

    @Override
    public void eliminarTodosBpProyInvAportesLista(List<BpProyInvAporteDTO> listaBpProyInvAporteDTO)
            throws SpddExceptions {
        sessionEliminarBP.eliminarTodosBpProyInvAportesLista(listaBpProyInvAporteDTO);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvAporteCargadosPorArchivoPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvAporteCargadosPorArchivoPorIdProyInversion(idProyInversion);
    }

    @Override
    public GenericoDTO obtenerTodosBpProyInvEtnicoPorIdPoblacion(Long idPoblacion) throws SpddExceptions {

        return sessionConsultaBP.obtenerTodosBpProyInvEtnicoPorIdPoblacion(idPoblacion);
    }

    @Override
    public List<Long> consultarProyectosDeInversionConActividadesAsociadas() {

        return sessionConsultaBP.consultarInconsistenciaSinActividadesAsociadas();
    }

    @Override
    public List<Long> consultarInconsistenciasGruposEtarios() throws SpddExceptions {

        return sessionConsultaBP.consultarInconsistenciasGruposEtarios();
    }

    @Override
    public List<Long> consultarInconsistenciasUbicacionesSinAsociacion() throws SpddExceptions {

        return sessionConsultaBP.consultarInconsistenciasUbicacionesSinAsociacion();
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvEtnicoPorIdProyInv(Long idProyInv) throws SpddExceptions {

        return sessionConsultaBP.consultarTodosBpProyInvEtnicoPorIdProyInv(idProyInv);
    }

    @Override
    public List<Long> consultarIncosistenciasPoliticasPublicas() throws SpddExceptions {

        return sessionConsultaBP.consultarIncosistenciasPoliticasPublicas();
    }

    @Override
    public List<Long> consultarInconsistenciaGruposEtnicos() throws SpddExceptions {

        return sessionConsultaBP.consultarInconsistenciaGruposEtnicos();
    }

    @Override
    public List<Long> consultarInconsistencia01Cus046() throws SpddExceptions {

        return sessionConsultaBP.consultarInconsistencia01Cus046();
    }

    @Override
    public List<Long> consultarInconsistencia03Cus046() throws SpddExceptions {

        return sessionConsultaBP.consultarInconsistencia03Cus046();
    }

    @Override
    public List<Long> consultarInconsistencias06Cus046() throws SpddExceptions {

        return sessionConsultaBP.consultarInconsistencias06Cus046();
    }

    @Override
    public boolean crearReporteDiferenciaFichaEbi(String codigoEntidad, Long codigo, String versionInicial, String versionFinal) {
        return sessionRegistroBP.crearReporteDiferenciaFichaEbi(codigoEntidad, codigo, versionInicial, versionFinal);
    }

    @Override
    public GenericoDTO consultarUbicacionesInversionPorIdProyectoInversion(GeoLimitTxDTO geoLimitTxDTO) throws SpddExceptions {
        return sessionConsultaBP.consultarUbicacionesInversionPorIdProyectoInversion(geoLimitTxDTO);
    }

    @Override
    public boolean registrarArchivoUcmFichaEbi(GestionArchivoUcmDTO gestionArchivoUcmDTO) {
        return sessionRegistroBP.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
    }

    @Override
    public Optional<List<ArchivoUcm>> consultarArchivoUcmFichaEbi(List<String> estados) {
        return sessionConsultaBP.consultarArchivoUcmFichaEbi(estados);
    }

    @Override
    public void actualizarArchivoUcmFichaEbi(ArchivoUcm archivoUcm) {
        sessionRegistroBP.actualizarArchivoUcmFichaEbi(archivoUcm);
    }

    @Override
    public BpProyInvFileEstudioDTO obtenerBpProyInvFileEstudio(Long idEstudio) {
        return sessionConsultaBP.obtenerBpProyInvFileEstudio(idEstudio);
    }

    @Override
    public BpProyInvFileArbolDTO obtenerBpProyInvFileArbolPorID(Long idArchivoArbol) {
        return sessionConsultaBP.obtenerBpProyInvFileArbolPorID(idArchivoArbol);
    }

    @Override
    public void guardarArchivoSdh(List<ArchivoSDH> listaArchivoSdh) {
        sessionRegistroBP.guardarArchivoSdh(listaArchivoSdh);
    }

    @Override
    public GenericoDTO consutarTodosBpProyInvActividadPorIdProyInversionVigentes(Long idProyInversion) throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsAgregacionIndicador = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(
                        NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ACTIVIDAD_ESTADO_VIGENTE);
        return sessionConsultaBP.consutarTodosBpProyInvActividadPorIdProyInversionVigentes(idProyInversion,
                reglaLsAgregacionIndicador.getValor());
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvActividadPorIdProyInversionAsociadasPA(Long idProyInversion) throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsAgregacionIndicador = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(
                        NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ACTIVIDAD_ESTADO_VIGENTE);
        return sessionConsultaBP.consutarTodosBpProyInvActividadPorIdProyInversionVigentesAsociadasPA(idProyInversion,
                reglaLsAgregacionIndicador.getValor());
    }

    @Override
    public GenericoDTO consultarBpProyInvPoliticaPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvPoliticaPorIdProyInversion(idProyInversion);
    }

    @Override
    public GenericoDTO consultarBpProyInvPoliticaPorProyectoNotInUbicacion(BpProyInvPoliticaDTO peticion) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvPoliticaPorProyectoNotInUbicacion(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosCondicionPoblacionalPorIdLsEtarioYProyectos(List<Long> idPoblacion, List<Long> idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.obtenerTodosCondicionPoblacionalPorIdLsEtarioYProyectos(idPoblacion, idProyInversion);
    }

    @Override
    public GenericoDTO obtenerTodosArgumentoCondicionPoblacionalPorIdLsEtarioYProyectos(List<Long> idPoblacion, List<Long> idProyInversion) throws SpddExceptions {
        return sessionConsultarAFS.obtenerTodosArgumentoCondicionPoblacionalPorIdLsEtarioYProyectos(idPoblacion, idProyInversion);
    }

    @Override
    public List<ArchivoUcm> consultarArchivoUcmFichaEbiPorIdProy(long idProyectoInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarArchivoUcmFichaEbiPorIdProy(idProyectoInversion);
    }

    @Override
    public Long consultarBpProyectoInversionPorIdActividad(Long idActividad) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyectoInversionPorIdActividad(idActividad);
    }

    @Override
    public List<Long> obtenerCodigosPorIdProyectos(List<Long> idProyectos, String codigoEntidad, Long idPlanDesarrollo) {
        return sessionConsultaBP.obtenerCodigosPorIdProyectos(idProyectos, codigoEntidad, idPlanDesarrollo);
    }

    @Override
    public List<Long> obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(List<Long> codigosProyecto, Long idPlanDesarrollo, String codigoEntidad, List<Long> idPlanesApertura, List<Long> idPlanesValidacion) {
        return sessionConsultaBP.obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(codigosProyecto, idPlanDesarrollo, codigoEntidad, idPlanesApertura, idPlanesValidacion);
    }

    @Override
    public List<BpProyInvActividadDTO> consutarTodosBpProyInvActividadPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions {
        return sessionConsultaBP.consutarTodosBpProyInvActividadPorIdProyMetaPlan(idProyMetaPlan);
    }

    @Override
    public List<BpProyectoInversionDTO> consultarProyectosRegistradosPorProyectoAsc(Long idProyInversion, Long estadoRegistrado) throws SpddExceptions {
        return sessionConsultaBP.consultarProyectosRegistradosPorProyectoAsc(idProyInversion, estadoRegistrado);
    }

    @Override
    public List<BpProyInvPreguntaViaDTO> obtenerPreguntasViabilidadPorIdPregDirig(Long idPregDirig) throws SpddExceptions {
        return sessionConsultaBP.obtenerPreguntasViabilidadPorIdPregDirig(idPregDirig);
    }

    @Override
    public BpProyInvUplDto obtenerBpProyInvUplPorId(Long idBpProyInvUpl) throws SpddExceptions{
        return sessionConsultaBP.obtenerBpProyInvUplPorId(idBpProyInvUpl);
    }

    @Override
    public List<BpProyInvUplDto> obtenerBpProyInvUplPorIdProyectoInversion(Long idProyecto) throws SpddExceptions{
        return sessionConsultaBP.obtenerBpProyInvUplPorIdProyectoInversion(idProyecto);
    }

    @Override
    public void eliminarBpProyInvUplsPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvUplsPorIdProyectoInversion(idProyectoInversion);
    }

    @Override
    public BpProyInvUplDto guardarProyInvUpl(BpProyInvUplDto bpProyInvUplDto) throws SpddExceptions {
        return sessionRegistroBP.guardarProyInvUpl(bpProyInvUplDto);
    }

    @Override
    public void eliminarBpProyInvEspecifPorId(Long idEspecif) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvEspecifPorId(idEspecif);
    }

    @Override
    public void eliminarBpProyInvMetaPlanPorId(Long idProyMetaPlan) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvMetaPlanPorId(idProyMetaPlan);
    }

    @Override
    public void eliminarBpProyInvProductoPorId(Long idProducto) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvProductoPorId(idProducto);
    }

    @Override
    public BpProyInvProductoDTO modificarBpProyInvProducto(BpProyInvProductoDTO bpProyInvProductoDTO) throws SpddExceptions {
        return sessionModificarBP.modificarBpProyInvProducto(bpProyInvProductoDTO);
    }

    @Override
    public BpProyInvMetaPlanDTO modificarBpProyInvMetaPlan(BpProyInvMetaPlanDTO bpProyInvMetaPlanDTO) throws SpddExceptions {
        return sessionModificarBP.modificarBpProyInvMetaPlan(bpProyInvMetaPlanDTO);
    }

    @Override
    public BpProyInvMpIndDTO modificarBpProyInvMpInd(BpProyInvMpIndDTO bpProyInvIndDTO) throws SpddExceptions {
        return sessionModificarBP.modificarBpProyInvMpInd(bpProyInvIndDTO);
    }

    @Override
    public void eliminarBpProyInvActividad(Long idActividad) throws SpddExceptions {
        sessionEliminarBP.eliminarBpProyInvActividad(idActividad);
    }

    @Override
    public List<BpProyInvComponenteDTO> consultarBpProyInvComponentePorIdActividad(Long idActividad) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvComponentePorIdActividad(idActividad);
    }

    @Override
    public List<BpProyInvMetaPlanDTO> consultarTodosBpProyInvMetaPlanPorIdProyObjEspecifYMP(Long idProyObjEspecif, Long idMetaProducto, Long idProyMetaPlan) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvMetaPlanPorIdProyObjEspecifYMP(idProyObjEspecif, idMetaProducto, idProyMetaPlan);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvProductoPorIdLsDenominacionYProyecto(Long idLsDenominacion, Long idProyInversion) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvProductoPorIdLsDenominacionYProyecto(idLsDenominacion, idProyInversion);
    }

    @Override
    public GenericoDTO consultarBpProyInvProductoPorIdLsDenominacionYProyectoDiferenteBPProducto(Long idLsDenominacion, Long idProyInversion, Long idProducto) throws SpddExceptions {
        return sessionConsultaBP.consultarBpProyInvProductoPorIdLsDenominacionYProyectoDiferenteBPProducto(idLsDenominacion, idProyInversion, idProducto);
    }

    @Override
    public List<BpProyInvProductoDTO> consultarProductoPorIdLsDenominacionYIdProyMetaPlanDiferenteBPProducto(Long idLsDenominacion, Long idProyMetaPlan, Long idProducto) throws SpddExceptions {
        return sessionConsultaBP.consultarProductoPorIdLsDenominacionYIdProyMetaPlanDiferenteBPProducto(idLsDenominacion, idProyMetaPlan, idProducto);
    }

    @Override
    public boolean pestaniaClasificacionDiligenciada(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.pestaniaClasificacionDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaIdentificacionProblemaDiligenciada(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.pestaniaIdentificacionProblemaDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaFuentesFinanciaDiligenciada(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.pestaniaFuentesFinanciaDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaCompInversionFlujoDiligenciada(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.pestaniaCompInversionFlujoDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaPoblacionObjetivoDiligenciada(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.pestaniaPoblacionObjetivoDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaUbicacionInversionoDiligenciada(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.pestaniaUbicacionInversionoDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaFormulacionEstudioDiligenciada(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.pestaniaFormulacionEstudioDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaViabilidadDiligenciada(Long idProyecto) throws SpddExceptions {
        return sessionConsultaBP.pestaniaViabilidadDiligenciada(idProyecto);
    }

    @Override
    public boolean tieneCertificadoPot(Long idProyInversion) {
        return sessionConsultaBP.tieneCertificadoPot(idProyInversion);
    }
}
