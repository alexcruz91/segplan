package co.gov.sdp.spdd.data.sesionfacade.impl;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidad;
import co.gov.sdp.spdd.data.serviciofacade.afs.SessionConsultaAFS;
import co.gov.sdp.spdd.data.serviciofacade.bp.SessionConsultaBP;
import co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP;
import co.gov.sdp.spdd.data.serviciofacade.ip.SessionEliminarIP;
import co.gov.sdp.spdd.data.serviciofacade.ip.SessionModificarIP;
import co.gov.sdp.spdd.data.serviciofacade.ip.SessionRegistroIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Clase del SessionFacade del modulo IP que permite la comunicacion entre appdata y appcore
 *
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
@Service
public class SessionFacadeIP implements ISessionFacadeIP {

    /**
     * Inyeccion del servicio Consultar del modulo IP
     */
    @Autowired
    SessionConsultaIP sessionConsultaIP;

    /**
     * Inyeccion del servicio Eliminar del modulo IP
     */
    @Autowired
    SessionEliminarIP sessionEliminarIP;

    /**
     * Inyeccion del servicio Registrar del modulo IP
     */
    @Autowired
    SessionRegistroIP sessionRegistroIP;

    /**
     * Inyeccion del servicio Modificar del modulo IP
     */
    @Autowired
    SessionModificarIP sessionModificarIP;

    @Autowired
    SessionConsultaAFS sessionConsultarAFS;

    @Autowired
    SessionConsultaBP sessionConsultaBP;

    @Autowired
    ObjectMapper objectMapper;

    @Override
    public PddCompromisoDTO consultarCompromisoPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarCompromisoPorId(id);
    }

    // METODOS DE CONSULTAR_COMPROMISO
    @Override
    public GenericoDTO consultarCompromisoPorFiltro(HisVPddCompromisoDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarCompromisoPorFiltro(peticion);
    }

    @Override
    public GenericoDTO consultarCompromisoEstrategicoPorFiltro(CompromisoEstrategicoDTO peticion)
            throws SpddExceptions {
        return sessionConsultaIP.consultarCompromisoEstrategicoPorFiltro(peticion);
    }

    @Override
    public CompromisoEstrategicoDTO consultarCompromisoEstrategicoPorID(Long idCompromisoEstrategico)
            throws SpddExceptions {
        return sessionConsultaIP.consultarCompromisoEstrategicoPorId(idCompromisoEstrategico);
    }

    @Override
    public CompromisoEstrategicoDTO consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(Long idTematica,
                                                                                                        Long idCompromisoEstrategico) throws SpddExceptions {
        return sessionConsultaIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(idTematica,
                idCompromisoEstrategico);
    }

    // METODOS DE METAS_COMPROMISO
    @Override
    public GenericoDTO consultarMetasCompromisoEstrategico(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarMetasCompromisoEstrategico(id);
    }

    @Override
    public PddObraConcretaDTO consultarObraConcretaPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarObraConcretaPorId(id);
    }

    @Override
    public GenericoDTO consultarObrasConcretasPorMetas(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarObrasConcretasPorMetas(id);
    }

    @Override
    public PddCompetenciaAsociadaDTO consultarPddCompetenciaAsociadaPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarPddCompetenciaAsociadaPorId(id);
    }

    @Override
    public GenericoDTO consultarPddCompetenciaAsociadaPorIdSector(Long idSector) throws SpddExceptions {
        return sessionConsultaIP.consultarPddCompetenciaAsociadaPorIdSector(idSector);
    }

    @Override
    public PddCompetenciaAsociadaDTO consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(Long idSector,
                                                                                              Long idLsCompetencia) throws SpddExceptions {
        return sessionConsultaIP.consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(idSector, idLsCompetencia);
    }

    @Override
    public GenericoDTO consultarPddCompromisosPorFiltro(PddCompromisoDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarPddCompromisosPorFiltro(peticion);
    }

    @Override
    public PddCompromisoDTO consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(Long idEstrategico, Long idPlan)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(idEstrategico, idPlan);
    }

    @Override
    public GenericoDTO consultarPddCompromisoPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions {
        return sessionConsultaIP.consultarPddCompromisoPorIdPlanDesarrollo(idPlan);
    }

    @Override
    public PddCompromisoEspecificoDTO consultarPddCompromisoEspecificoPorID(Long idPddCompromisoEspecifico)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddCompromisoEspecificoPorId(idPddCompromisoEspecifico);
    }

    @Override

    public ArbolCompromisoDTO consultarPddCompromisosEspecificosPorIdCompromiso(Long idCompromiso)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddCompromisosEspecificosPorIdCompromiso(idCompromiso);
    }

    @Override
    public PddCompromisoEspecificoDTO consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(Long idCompromiso,
                                                                                                  String decripcion) throws SpddExceptions {
        return sessionConsultaIP.consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(idCompromiso, decripcion);
    }

    @Override
    public PddIndicadorDTO consultarPddIndicadorPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarPddIndicadorPorId(id);
    }

    @Override
    public GenericoDTO consultarPddsPorEstado(Long idestado) throws SpddExceptions {
        return sessionConsultaIP.consultarPddsPorEstado(idestado);
    }

    // METODOS DE PDD
    @Override
    public PddDTO consultarPddVigente() throws SpddExceptions {
        ReglaNegocioLsDTO regla = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE);
//		ArgumentoListaSimpleDTO argumento = sessionConsultarAFS
//				.consultarArgumentoListaSimplePorArgumentoYNombreListaSimple(
//						NHSPDDConstantes.ARGUMENTO_LS_PDD_ESTADO_VIGENTE, NHSPDDConstantes.LS_ESTADOS_PDD);
//		Long idEstadoVigente = argumento.getIdArgumento() != null ? argumento.getIdArgumento() : 0;
        Long idEstadoVigente = regla.getValor() != null ? regla.getValor() : 0;
        GenericoDTO genericoPDDVigenteDTO = sessionConsultaIP.consultarPddsPorEstado(idEstadoVigente);

        return !genericoPDDVigenteDTO.getLstObjectsDTO().isEmpty()
                ? (PddDTO) genericoPDDVigenteDTO.getLstObjectsDTO().get(0)
                : new PddDTO();
    }

    @Override
    public GenericoDTO consultarPddPorFiltro(PddDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarPddPorFiltro(peticion);
    }

    @Override
    public PddDTO consultarPddPorID(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.consultarPddPorId(idPdd);
    }

    @Override
    public PddMetaDTO consultarPddMetaPorId(Long id) throws SpddExceptions {

        return sessionConsultaIP.consultarPddMetaPorId(id);
    }

    @Override
    public PddMetaResultadoDTO consultarPddMetaResultadoPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarPddMetaResultadoPorId(id);
    }

    // METODOS DE PDD_NIVEL
    @Override
    public PddNivelDTO consultarPddNivelPorID(Long idPddNivel) throws SpddExceptions {
        return sessionConsultaIP.consultarPddNivelPorId(idPddNivel);
    }

    @Override
    public GenericoDTO consultarPddNivelPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions {
        return sessionConsultaIP.consultarPddNivelesPorIdPlanDesarrollo(idPlan);
    }

    @Override
    public PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroYIdPddNivel(Long numero, Long idPddNivel,
                                                                             Long idAtributoPadre) throws SpddExceptions {
        return sessionConsultaIP.consultarPddNivelAtributoPorNumeroYIdPddNivel(numero, idPddNivel, idAtributoPadre);
    }

    @Override
    public PddNivelAtributoDTO consultarPddNivelAtributoPorDenominacionYIdPddNivelYIdAtributoPadre(String denominacion,
                                                                                                   Long idPddNivel, Long idAtributoPadre) throws SpddExceptions {
        return sessionConsultaIP.consultarPddNivelAtributoPorDenominacionYIdPddNivelYIdAtributoPadre(denominacion,
                idPddNivel, idAtributoPadre);
    }

    @Override
    public PddNivelAtributoDTO consultarPddNivelAtributoPorDenominacionYIdPddNivel(String denominacion, Long idPddNivel)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddNivelAtributoPorDenominacionYIdPddNivel(denominacion, idPddNivel);
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivelPaginado(PddNivelAtributoDTO pddNivelAtributoDTO, List<Long> idsFiltroNivelDos)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddNivelAtributoPorIdPddNivelPaginado(pddNivelAtributoDTO, idsFiltroNivelDos);
    }

    @Override
    public PddPrbValoracionDTO consultarPddPrbValoracionPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarPddPrbValoracionPorId(id);
    }

    @Override
    public PddPrbValoracionDTO consultarPddPrbValoracionPorIdProblematicaYMomento(Long idProblematica, Long momento)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddPrbValoracionPorIdProblematicaYMomento(idProblematica, momento);
    }

    @Override
    public PddProblematicaDTO consultarPddProblematicaPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarPddProblematicaPorId(id);
    }

    @Override
    public GenericoDTO consultarPddProblematicaPorCompromiso(PddProblematicaDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarPddProblematicaPorCompromiso(peticion);
    }

    // METODOS DE PDL
    @Override
    public GenericoDTO consultarTodosPdlPorFiltro(PdlDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlPorFiltro(peticion);
    }

    @Override
    public GenericoDTO consultarTodosPlanDesarrolloLocal() throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPlanDesarrolloLocal();
    }

    @Override
    public PdlDTO consultarPlanDesarrolloLocalPorId(Long idPlanLocal) throws SpddExceptions {
        return sessionConsultaIP.consultarPlanDesarrolloLocalPorId(idPlanLocal);
    }

    @Override
    public PdlNivelDTO consultarPdlNivelPorId(Long idPdlNivel) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlNivelPorId(idPdlNivel);
    }

    @Override
    public GenericoDTO consultarTodosPdlNivelPorIdPlanLocal(Long idPlanLocal) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlNivelesPorIdPlanLocal(idPlanLocal);
    }

    @Override
    public PdlNivelDTO consultarPdlNivelPorNivelYIdPlanLocal(Long nivel, Long idPlanLocal) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlNivelPorNivelYIdPlanLocal(nivel, idPlanLocal);
    }

    @Override
    public GenericoDTO consultarPdlPorIdLsEstadoPlanYCodigoEntidad(Long idLsEstadoPlan, String codigoEntidad) {
        return sessionConsultaIP.consultarPdlPorIdLsEstadoPlanYCodigoEntidad(idLsEstadoPlan, codigoEntidad);

    }

    @Override
    public GenericoDTO consultarPdlPorArgumentoLsEstadoPlanYCodigoEntidad(String argumento, String codigoEntidad)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPdlPorArgumentoLsEstadoPlanYCodigoEntidad(argumento, codigoEntidad);
    }

    @Override
    public PddPrbPoblacionDTO consultarPrbPoblacionPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarPrbPolacionPorId(id);
    }

    @Override
    public PddPrbIndicadorDTO consultarPrbIndicadorPorId(Long idProbInd) throws SpddExceptions {
        return sessionConsultaIP.consultarPddPrbIndicadorPorId(idProbInd);
    }

    @Override
    public GenericoDTO consultarPddIndicadorTodos() throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddIndicador();
    }

    @Override
    public GenericoDTO consultarPrbIndicadorPorProblematica(Long idProblematica) throws SpddExceptions {
        return sessionConsultaIP.consultarPddPrbIndicadorPorProblematica(idProblematica);
    }

    @Override
    public void eliminarPrbIndicador(Long idProbInd) throws SpddExceptions {
        sessionEliminarIP.eliminarPrbIndicador(idProbInd);
    }

    @Override
    public void elimanrPDDMeta(Long id) throws SpddExceptions {
        sessionEliminarIP.eliminarPddMeta(id);

    }

    @Override
    public void eliminarMetaResultado(Long idMetaResultado) throws SpddExceptions {
        sessionEliminarIP.eliminarPddMetaResultado(idMetaResultado);
    }

    @Override
    public GenericoDTO consultarPddMetaResultadoPorIDProblematicaIndicador(Long idProblematicaIndicador)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddMetaResultadoPorIDProblematicaIndicador(idProblematicaIndicador);
    }

    @Override
    public void eliminarPddObraConcreta(Long id) throws SpddExceptions {
        sessionEliminarIP.eliminarPddObraConcreta(id);

    }

    @Override
    public void eliminarPddCompromisoEspecifico(Long idPddCompromisoEspecifico) throws SpddExceptions {
        sessionEliminarIP.eliminarPddCompromisoEspecifico(idPddCompromisoEspecifico);
    }

    @Override
    public void eliminarPrbPolacion(Long idPoblacion) throws SpddExceptions {
        sessionEliminarIP.eliminarPrbPoblacion(idPoblacion);
    }

    @Override
    public CompromisoEstrategicoDTO guardarCompromisoEstrategico(CompromisoEstrategicoDTO peticion)
            throws SpddExceptions {
        // Se valida que no exista otr registro en BD con la combinacion entre los
        // identificadores de tematica y compromiso que se piensan ingresar.
        CompromisoEstrategicoDTO respuesta = sessionConsultaIP
                .consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(peticion.getIdTematica(),
                        peticion.getIdCompromisoEstrategico());

        return respuesta.getIdCompromiso() == null ? sessionRegistroIP.guardarCompromisoEstrategico(peticion)
                : new CompromisoEstrategicoDTO();
    }

    @Override
    public PddDTO guardarPdd(PddDTO peticion) throws SpddExceptions {
        ReglaNegocioLsDTO reglaPddEstado = sessionConsultarAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE);
        Long idEstadoVigente = reglaPddEstado.getValor() != null ? reglaPddEstado.getValor() : 0;

        reglaPddEstado = sessionConsultarAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION);
        Long idEstadoFormulacion = reglaPddEstado.getValor() != null ? reglaPddEstado.getValor() : 0;

        GenericoDTO respuestaFormulacion = sessionConsultaIP.consultarPddsPorEstado(idEstadoFormulacion);
        GenericoDTO respuestaVigente = sessionConsultaIP.consultarPddsPorEstado(idEstadoVigente);

        if ((peticion.getIdLsEstadoPlan().equals(idEstadoFormulacion)
                && respuestaFormulacion.getLstObjectsDTO().isEmpty())
                || (peticion.getIdLsEstadoPlan().equals(idEstadoVigente)
                && respuestaVigente.getLstObjectsDTO().isEmpty())) {
            return sessionRegistroIP.guardarPdd(peticion);
        }
        return new PddDTO();
    }

    @Override
    public PddCompetenciaAsociadaDTO guardarPddCompetenciaAsociada(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions {
        // validacion de la unicidad
        PddCompetenciaAsociadaDTO pddCompetenciaDTO = sessionConsultaIP
                .consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(peticion.getIdLsSector(),
                        peticion.getIdLsCompetencia());

        return pddCompetenciaDTO.getIdCompetencia() == null ? sessionRegistroIP.guardarPddCompetenciaAsociada(peticion)
                : new PddCompetenciaAsociadaDTO();
    }

    @Override
    public PddCompromisoDTO guardarPddCompromiso(PddCompromisoDTO peticion) throws SpddExceptions {
        PddCompromisoDTO pddCompromisoDTO = sessionConsultaIP.consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(
                peticion.getIdEstrategico(), peticion.getIdPlanDesarrollo());

        return pddCompromisoDTO.getIdCompromiso() == null ? sessionRegistroIP.guardadPddCompromiso(peticion)
                : new PddCompromisoDTO();
    }

    @Override
    public PddMetaDTO guardarPddMeta(PddMetaDTO pddMetaDTO) throws SpddExceptions {
        PddMetaDTO respuesta = sessionConsultaIP.validarMeta(pddMetaDTO.getMeta(), pddMetaDTO.getIdEspecifico(),
                pddMetaDTO.getIdTipoMetaLs());

        return respuesta.getIdMeta() == null ? sessionRegistroIP.guardarPddMeta(pddMetaDTO) : new PddMetaDTO();
    }

    @Override
    public PddMetaResultadoDTO guardarPddMetaResultado(PddMetaResultadoDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddMetaResultado(peticion);
    }

    @Override
    public PddObraConcretaDTO guardarPddObraConcreta(PddObraConcretaDTO pddObraConcretaDTO) throws SpddExceptions {
        PddObraConcretaDTO respuesta = sessionConsultaIP.validarObra(pddObraConcretaDTO.getIdMeta(),
                pddObraConcretaDTO.getObraConcreta());

        return respuesta.getIdConcreta() == null ? sessionRegistroIP.guardarObraConcreta(pddObraConcretaDTO)
                : new PddObraConcretaDTO();
    }

    @Override
    public PddNivelDTO guardarPddNivel(PddNivelDTO peticion) throws SpddExceptions {
        PddNivelDTO pddNivelDTO = sessionConsultaIP.consultarPddNivelPorNivelYIdPlanDesarrollo(peticion.getCodNivel(),
                peticion.getIdPlanDesarrollo());

        return pddNivelDTO.getIdPddNivel() == null ? sessionRegistroIP.guardarPddNivel(peticion) : new PddNivelDTO();
    }

    @Override
    public PddNivelAtributoDTO guardarPddNivelAtributo(PddNivelAtributoDTO pddNivelAtributoDTO) throws SpddExceptions {
        PddNivelAtributoDTO pddNivelAtributoDTOAux = sessionConsultaIP.consultarPddNivelAtributoPorNumeroYIdPddNivel(
                pddNivelAtributoDTO.getNumero(), pddNivelAtributoDTO.getIdPddNivel(),
                pddNivelAtributoDTO.getIdAtributoPadre());

        return pddNivelAtributoDTOAux.getIdAtributo() == null
                ? sessionRegistroIP.guardarPddNivelAtributo(pddNivelAtributoDTO)
                : new PddNivelAtributoDTO();
    }

    @Override
    public PddProblematicaDTO guardarPddProblematica(PddProblematicaDTO peticion) throws SpddExceptions {
        PddProblematicaDTO respuesta = sessionConsultaIP.validarProblematicaPorLlaveDeNegocio(peticion);
        return respuesta == null ? sessionRegistroIP.guardarPddProblematica(peticion) : new PddProblematicaDTO();
    }

    @Override
    public PddPrbPoblacionDTO guardarPrbPoblacion(PddPrbPoblacionDTO peticion) throws SpddExceptions {
        PddPrbPoblacionDTO res = sessionConsultaIP.validarPrbPoblacion(peticion.getDescripcion(),
                peticion.getIdProblematica());
        return res.getIdPoblacion() == null ? sessionRegistroIP.guardarPrbPoblacion(peticion)
                : new PddPrbPoblacionDTO();
    }

    @Override
    public PdlDTO guardarPdl(PdlDTO peticion) throws SpddExceptions {
        ReglaNegocioLsDTO reglaPdlEstadoVigente = sessionConsultarAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE);
        Long idEstadoVigente = reglaPdlEstadoVigente.getValor() != null ? reglaPdlEstadoVigente.getValor() : 0;

        GenericoDTO respuestaVigente = sessionConsultaIP
                .consultarPdlPorIdLsEstadoPlanYCodigoEntidad(idEstadoVigente, peticion.getCodigoEntidad());
        if (peticion.getIdLsEstadoPlan().equals(idEstadoVigente) && respuestaVigente.getLstObjectsDTO().isEmpty()) {
            return sessionRegistroIP.guardarPdl(peticion);
        }
        return new PdlDTO();
    }

    @Override
    public PdlNivelDTO guardarPdlNivel(PdlNivelDTO peticion) throws SpddExceptions {
        PdlNivelDTO pdlNivelDTO = sessionConsultaIP.consultarPdlNivelPorNivelYIdPlanLocal(peticion.getCodNivel(),
                peticion.getIdPlanLocal());

        return pdlNivelDTO.getIdPdlNivel() == null ? sessionRegistroIP.guardarPdlNivel(peticion) : new PdlNivelDTO();
    }

    @Override
    public PddNivelDTO modificarPddNivel(PddNivelDTO peticion) throws SpddExceptions {
        PddNivelDTO pddNivelDTO = sessionConsultaIP.consultarPddNivelPorNivelYIdPlanDesarrollo(peticion.getCodNivel(),
                peticion.getIdPlanDesarrollo());

        return pddNivelDTO.getIdPddNivel() == null
                || (pddNivelDTO.getIdPddNivel() != null && pddNivelDTO.getIdPddNivel().equals(peticion.getIdPddNivel()))
                ? sessionRegistroIP.guardarPddNivel(peticion)
                : new PddNivelDTO();
    }

    @Override
    public PddCompromisoEspecificoDTO guardarPddCompromisoEspecifico(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions {
        PddCompromisoEspecificoDTO pddCompromisoEspecificoDTO = sessionConsultaIP
                .consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(peticion.getIdCompromiso(),
                        peticion.getDescripcion());

        return pddCompromisoEspecificoDTO.getIdEspecifico() == null
                ? sessionRegistroIP.guardarPddCompromisoEspecifico(peticion)
                : new PddCompromisoEspecificoDTO();
    }

    @Override
    public PddPrbValoracionDTO guardarPddPrbValoracion(PddPrbValoracionDTO peticion) throws SpddExceptions {
        PddPrbValoracionDTO pddPrbValoracionDTO = sessionConsultaIP.consultarPddPrbValoracionPorIdProblematicaYMomento(
                peticion.getIdProblematica(), peticion.getMomento());

        return pddPrbValoracionDTO.getIdValoracion() == null ? sessionRegistroIP.guardarPddPrbValoracion(peticion)
                : new PddPrbValoracionDTO();
    }

    @Override
    public PddPrbIndicadorDTO guardarPrbIndicador(PddPrbIndicadorDTO peticion) throws SpddExceptions {
        PddPrbIndicadorDTO pddIndicador = sessionConsultaIP.validarPrbIndicador(peticion.getIdIndicador(),
                peticion.getIdProblematica());
        return pddIndicador.getIdProbInd() == null ? sessionRegistroIP.guardarPddPrbIndicador(peticion)
                : new PddPrbIndicadorDTO();
    }

    @Override
    public CompromisoEstrategicoDTO modificarCompromisoEstrategico(CompromisoEstrategicoDTO compromisoEstrategicoDTO)
            throws SpddExceptions {
        return sessionRegistroIP.guardarCompromisoEstrategico(compromisoEstrategicoDTO);
    }

    @Override
    public PddMetaDTO modificarMetaDeCompromiso(PddMetaDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddMeta(peticion);
    }

    @Override
    public PddObraConcretaDTO modificarObraConcreta(PddObraConcretaDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarObraConcreta(peticion);
    }

    @Override
    public PddDTO modificarPdd(PddDTO pddDTO) throws SpddExceptions {
        return sessionRegistroIP.guardarPdd(pddDTO);
    }

    @Override
    public PddCompetenciaAsociadaDTO modificarPddCompetenciaAsociada(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions {
        return sessionRegistroIP.guardarPddCompetenciaAsociada(peticion);
    }

    @Override
    public PddCompromisoDTO modificarPddCompromiso(PddCompromisoDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardadPddCompromiso(peticion);
    }

    @Override
    public PddCompromisoEspecificoDTO modificarPddCompromisoEspecifico(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions {
        return sessionRegistroIP.guardarPddCompromisoEspecifico(peticion);
    }

    @Override
    public PddMetaResultadoDTO modificarPddMetaResultado(PddMetaResultadoDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddMetaResultado(peticion);
    }

    @Override
    public PddPrbValoracionDTO modificarPddPrbValoracion(PddPrbValoracionDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddPrbValoracion(peticion);
    }

    @Override
    public PddPrbPoblacionDTO modificarPrbPoblacion(PddPrbPoblacionDTO peticion) {

        return sessionRegistroIP.guardarPrbPoblacion(peticion);
    }

    @Override
    public PddPrbIndicadorDTO modificarPrbIndicador(PddPrbIndicadorDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddPrbIndicador(peticion);
    }

    @Override
    public PddMetaDTO validarMeta(PddMetaDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.validarMeta(peticion.getMeta(), peticion.getIdEspecifico(),
                peticion.getIdTipoMetaLs());
    }

    @Override
    public PddObraConcretaDTO validarPddObraConcreta(PddObraConcretaDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.validarObra(peticion.getIdMeta(), peticion.getObraConcreta());
    }

    @Override
    public PddPrbPoblacionDTO validarPrbPoblacion(PddPrbPoblacionDTO peticion) throws SpddExceptions {

        return sessionConsultaIP.validarPrbPoblacion(peticion.getDescripcion(), peticion.getIdProblematica());
    }

    @Override
    public PddPrbIndicadorDTO validarPddPrbIndicador(Long idIndicador, Long idProblematica) throws SpddExceptions {
        return sessionConsultaIP.validarPrbIndicador(idIndicador, idProblematica);
    }

    @Override
    public PddIndicadorDTO guardarPddIndicador(PddIndicadorDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddIndicador(peticion);
    }

    @Override
    public PddIndicadorDTO modificarPddIndicador(PddIndicadorDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddIndicador(peticion);
    }

    @Override
    public GenericoDTO consultarPddMetaResultado(PddMetaResultadoDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarPddMetaResultadoPorProyecto(peticion);
    }

    /**
     * Metodo que permite validar Pdd Vigente
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo boolean con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public boolean validarPddVigente(Long idPlanDesarrollo) throws SpddExceptions {
        ReglaNegocioLsDTO reglaPddEstadoVigente = sessionConsultarAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE);
        Long idEstadoVigente = reglaPddEstadoVigente.getValor() != null ? reglaPddEstadoVigente.getValor() : 0;

        GenericoDTO genericoPDDVigenteDTO = sessionConsultaIP.consultarPddsPorEstado(idEstadoVigente);

        return !genericoPDDVigenteDTO.getLstObjectsDTO().isEmpty()
                && (((PddDTO) genericoPDDVigenteDTO.getLstObjectsDTO().get(0)).getIdPlanDesarrollo().equals(idPlanDesarrollo));
    }

    @Override
    public PdlDTO modificarPdl(PdlDTO pdlDTO) throws SpddExceptions {
        return sessionRegistroIP.guardarPdl(pdlDTO);
    }

    @Override
    public PdlNivelDTO modificarPdlNivel(PdlNivelDTO peticion) throws SpddExceptions {
        PdlNivelDTO pdlNivelDTO = sessionConsultaIP.consultarPdlNivelPorNivelYIdPlanLocal(peticion.getCodNivel(),
                peticion.getIdPlanLocal());

        return pdlNivelDTO.getIdPdlNivel() == null
                || (pdlNivelDTO.getIdPdlNivel() != null && pdlNivelDTO.getIdPdlNivel().equals(peticion.getIdPdlNivel()))
                ? sessionRegistroIP.guardarPdlNivel(peticion)
                : new PdlNivelDTO();
    }

    @Override
    public PddMRIndicadorDTO guardarMetaIndicador(PddMRIndicadorDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarIndicadorMetaResultado(peticion);
    }

    @Override
    public PddMRIndicadorDTO validarIndicadorMetaResultado(PddMRIndicadorDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.validarIndicadorMetaResultado(peticion);
    }

    @Override
    public PddIndicadorDTO obtenerPddIndicadorMetaResultado(PddIndicadorDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddIndicadorMetaResultado(peticion);
    }

    @Override
    public GenericoDTO consultarIndicadoresMetaResultado(PddMRIndicadorDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarMetaResultadoIndicador(peticion);
    }

    @Override
    public void eliminarIndicadorMetaResultado(Long id) throws SpddExceptions {
        sessionEliminarIP.eliminarIndicadorMetaResultado(id);
    }

    @Override
    public PddMRIndicadorDTO obtenerPddMRIndicadorPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddMRIndicadorPorId(id);
    }

    @Override
    public GenericoDTO consultarPotPorFiltro(PotDTO peticion) throws SpddExceptions {

        return sessionConsultaIP.consultarPotPorFiltro(peticion);
    }

    @Override
    public PotDTO guardarPot(PotDTO peticion) throws SpddExceptions {

        return sessionRegistroIP.guardarPot(peticion);
    }

    @Override
    public PotDTO obtenerPotCodigo(Long codigoPot) throws SpddExceptions {

        return sessionConsultaIP.obtenerPorCodigo(codigoPot);
    }

    @Override
    public PotDTO consultarPotPorId(Long idPot) throws SpddExceptions {
        return sessionConsultaIP.consultarPotPorId(idPot);
    }

    @Override
    public GenericoDTO consultarPotRamaPorIdPot(Long idPot) throws SpddExceptions {

        return sessionConsultaIP.consultarRamaPotPorIdPot(idPot);
    }

    @Override
    public GenericoDTO consultarMetaProductoPorMR(PddMetaProductoDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosMetaProductoPorMR(peticion);
    }

    @Override
    public PddMetaProductoDTO guardarMetaProducto(PddMetaProductoDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarMetaProducto(peticion);
    }

    @Override
    public void actualizarHistoricoMetaProducto(Long idMetaProducto, Float ponderacion, String anioVigente) throws SpddExceptions {
        sessionModificarIP.actualizarPonderacionHisPddMetaProducto(idMetaProducto, ponderacion, anioVigente);
    }

    @Override
    public void eliminarMetaProducto(Long idMetaProducto) throws SpddExceptions {
        sessionEliminarIP.eliminarMetaProducto(idMetaProducto);
    }

    @Override
    public PddMetaProductoDTO obtenerMetaProductoPorId(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaIP.obtenerMetaProductoPorId(idMetaProducto);
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(PddNivelAtributoDTO pddNivelAtributoDTO, List<Long> idsFiltroNivelDos)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddNivelAtributoPorIdAtributoPadre(pddNivelAtributoDTO, idsFiltroNivelDos);
    }

    @Override
    public PotRamaDTO guardarRamaPot(PotRamaDTO peticion) throws SpddExceptions {

        return sessionRegistroIP.guardarRamaPot(peticion);
    }

    @Override
    public GenericoDTO obtenerPotRamaPorIdPotNumeroRamaDesc(Long idPot) throws SpddExceptions {

        return sessionConsultaIP.obtenerPotRamaPorIdPotNumeroRamaDesc(idPot);
    }

    @Override
    public void eliminarRamaPot(Long idRamaPot) throws SpddExceptions {
        sessionEliminarIP.eliminarRamaPot(idRamaPot);

    }

    @Override
    public PotRamaDTO obtenerRamaPotPorid(Long idRamaPot) throws SpddExceptions {
        return sessionConsultaIP.obtenerRamaPotPorId(idRamaPot);
    }

    @Override
    public GenericoDTO obtenerTodosNivelPotPorIdRamaPot(Long idRamaPot) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosNivelPotPorIdRamaPot(idRamaPot);
    }

    @Override
    public GenericoDTO obtenerTodosNivelPotPorIdRamaPotDesc(Long idRamaPot) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosNivelPotPorIdRamaPotDesc(idRamaPot);
    }

    @Override
    public GenericoDTO obtenerTodosNivelPotPorIdNivel(Long idNivelPot) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosNivelPotPorIdNivel(idNivelPot);
    }

    @Override
    public GenericoDTO obtenerTodosNivelPotPorIdNivelDesc(Long idNivelPot) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosNivelPotPorIdNivelDesc(idNivelPot);
    }

    @Override
    public PotNivelDTO guardarNivelPot(PotNivelDTO peticion) throws SpddExceptions {

        return sessionRegistroIP.guardarNivelDTO(peticion);
    }

    @Override
    public void eliminarNivelPot(Long idNivelPot) throws SpddExceptions {
        sessionEliminarIP.eliminarNivelPot(idNivelPot);

    }

    @Override
    public PotNivelDTO obtenerNivelPotPorId(Long idNivelPot) throws SpddExceptions {

        return sessionConsultaIP.obtenerPotNivelPorId(idNivelPot);
    }

    @Override
    public GenericoDTO consultarTodosPotObraPorIdNivelPotPaginado(PotObraDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPotObraPorIdNivelPotPaginado(peticion);

    }

    @Override
    public PddCompromisoDTO consultarPddCompromisoPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.consultarCompromisoPorId(id);
    }

    @Override
    public PddNivelAtributoDTO modificarPddNivelAtributo(PddNivelAtributoDTO pddNivelAtributoDTO)
            throws SpddExceptions {
        return sessionRegistroIP.guardarPddNivelAtributo(pddNivelAtributoDTO);
    }

    @Override
    public PddNivelAtributoDTO consultarPddNivelAtributoPorId(Long idAtributo) throws SpddExceptions {
        return sessionConsultaIP.consultarPddNivelAtributoPorId(idAtributo);
    }

    @Override
    public void eliminarPddNivelAtributo(Long idAtributo) throws SpddExceptions {
        sessionEliminarIP.eliminarPddNivelAtributo(idAtributo);
    }

    @Override
    public PotObraDTO guardarPotObra(PotObraDTO potObraDTO) throws SpddExceptions {
        PotObraDTO potObraDTOAux = sessionConsultaIP.consultarPotObraPorCodigoYIdNivelPot(potObraDTO.getCodigoPotObra(),
                potObraDTO.getIdNivelPot());
        return potObraDTOAux.getIdObraProyPot() == null ? sessionRegistroIP.guardarPotObra(potObraDTO)
                : new PotObraDTO();
    }

    @Override
    public PotObraDTO consultarPotObraPorId(Long idPotObra) throws SpddExceptions {
        return sessionConsultaIP.consultarPotObraPorId(idPotObra);
    }

    @Override
    public PotObraDTO modificarPotObra(PotObraDTO potObraDTO) throws SpddExceptions {
        return sessionRegistroIP.guardarPotObra(potObraDTO);
    }

    @Override
    public void eliminarPotObra(Long idPotObra) throws SpddExceptions {
        sessionEliminarIP.eliminarPotObra(idPotObra);
    }

    @Override
    public PotObraDTO consultarPotObraPorCodigoYIdNivelPot(Long codigo, Long idNivelPot) throws SpddExceptions {
        return sessionConsultaIP.consultarPotObraPorCodigoYIdNivelPot(codigo, idNivelPot);
    }

    @Override
    public GenericoDTO consultarTodosPotObraEntidadPorIdPotObra(Long idPotObra) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPotObraEntidadPorIdPotObra(idPotObra);
    }

    @Override
    public void eliminarTodosPotObraEntidadPorIdPotObra(Long idPotObra) throws SpddExceptions {
        sessionEliminarIP.eliminarTodosPotObraEntidadPorIdPotObra(idPotObra);
    }

    @Override
    public GenericoDTO consultarIndicadorMetaProducto(PddMpIndicadorDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarIndicadoresMetaProducto(peticion);
    }

    @Override
    public PddMpIndicadorDTO validarMetaProductoIndicador(PddMpIndicadorDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.validarMetaProductoIndicador(peticion);
    }

    @Override
    public PddMpIndicadorDTO guardarIndicadorMetaProducto(PddMpIndicadorDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarIndicadorMetaProducto(peticion);
    }

    @Override
    public void agregarRegistrosHistoricosIndicadorMetaProducto(Long idMetaProdInd, Float ponderacion) {
        sessionRegistroIP.agregarRegistrosHistoricosIndicadorMetaProducto(idMetaProdInd, ponderacion);
    }

    @Override
    public void actualizarPonderacionHisPddIndicador(Long idIndicador, Float ponderacion, String anioVigente) throws SpddExceptions {
        sessionRegistroIP.actualizarPonderacionHisPddIndicador(idIndicador, ponderacion, anioVigente);
    }

    @Override
    public void agregarRegistrosHistoricosMetaProducto(Long idMetaProducto, Float ponderacion, Float magnitud) {
        sessionRegistroIP.agregarRegistrosHistoricosMetaProducto(idMetaProducto, ponderacion, magnitud);
    }


    @Override
    public void eliminarIndicadorMetaProducto(Long idIndMetaProducto) throws SpddExceptions {
        sessionEliminarIP.eliminarIndicadorMetaProducto(idIndMetaProducto);
    }

    @Override
    public void eliminarHistoricoMetaProducto(Long idMetaProducto) throws SpddExceptions {
        sessionEliminarIP.eliminarRegistrosHistoricosMetaProducto(idMetaProducto);
    }

    @Override
    public void eliminarHistoricoIndicadorMetaProducto(Long idIndMetaProducto) throws SpddExceptions {
        sessionEliminarIP.eliminarRegistrosHistoricos(idIndMetaProducto);
    }

    @Override
    public PddMpIndicadorDTO obtenerIndicadorMp(Long idIndicadorMp) throws SpddExceptions {
        return sessionConsultaIP.obtenerIndicadorMetaProductoPorId(idIndicadorMp);
    }

    @Override
    public PotObraEntidadDTO guardarPotObraEntidad(PotObraEntidadDTO potObraEntidadDTO) throws SpddExceptions {
        PotObraEntidadDTO potObraEntidadDTOAux = sessionConsultaIP.obtenerPotObraEntidadPorCodigoEntidadYIdPotObra(
                potObraEntidadDTO.getCodigoEntidad(), potObraEntidadDTO.getIdObraProyPot());

        return potObraEntidadDTOAux.getIdObraEntidad() == null
                ? sessionRegistroIP.guardarPotObraEntidad(potObraEntidadDTO)
                : new PotObraEntidadDTO();
    }

    @Override
    public GenericoDTO consultarTodosPotInstrumentoFiltrado(PotInstrumentoDTO potInstrumentoDTO) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPotInstrumentoFiltrado(potInstrumentoDTO);
    }

    @Override
    public PotInstrumentoDTO consultarPotInstrumentoPorId(Long idPotInstrumento) throws SpddExceptions {
        return sessionConsultaIP.consultarPotInstrumentoPorId(idPotInstrumento);
    }

    @Override
    public PotInstrumentoDTO consultarPotInstrumentoPorCodigoYIdPot(Long codigo, Long idPot) throws SpddExceptions {
        return sessionConsultaIP.consultarPotInstrumentoPorCodigoYIdPot(codigo, idPot);
    }

    @Override
    public PotInstrumentoDTO guardarPotInstrumento(PotInstrumentoDTO potInstrumentoDTO) throws SpddExceptions {
        PotInstrumentoDTO potInstrumentoDTOAux = sessionConsultaIP.consultarPotInstrumentoPorCodigoYIdPot(
                potInstrumentoDTO.getCodigoPotInstrumento(), potInstrumentoDTO.getIdPot());
        return potInstrumentoDTOAux.getIdInstrumentoPot() == null
                ? sessionRegistroIP.guardarPotInstrumento(potInstrumentoDTO)
                : new PotInstrumentoDTO();
    }

    @Override
    public PotInstrumentoDTO modificarPotInstrumento(PotInstrumentoDTO potInstrumentoDTO) throws SpddExceptions {
        return sessionRegistroIP.guardarPotInstrumento(potInstrumentoDTO);
    }

    @Override
    public void eliminarPotInstrumento(Long idPotInstrumento) throws SpddExceptions {
        sessionEliminarIP.eliminarPotInstrumento(idPotInstrumento);
    }

    @Override
    public GenericoDTO consultarTodosPdlNivelAtributoPorIdPdlNivelPaginado(PdlNivelAtributoDTO pdlNivelAtributoDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPdlNivelAtributoPorIdPdlNivelPaginado(pdlNivelAtributoDTO);
    }

    @Override
    public GenericoDTO consultarTodosPdlNivelAtributoPorIdAtributoPadre(PdlNivelAtributoDTO pdlNivelAtributoDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPdlNivelAtributoPorIdAtributoPadre(pdlNivelAtributoDTO);
    }

    @Override
    public PdlNivelAtributoDTO guardarPdlNivelAtributo(PdlNivelAtributoDTO pdlNivelAtributoDTO) throws SpddExceptions {

        PdlNivelAtributoDTO pdlNivelAtributoDTOAux = sessionConsultaIP
                .consultarPdlNivelAtributoPorNumeroYIdPddNivelYIdAtributoPadre(pdlNivelAtributoDTO.getNumero(),
                        pdlNivelAtributoDTO.getIdPdlNivel(), pdlNivelAtributoDTO.getIdAtributoPadre());
        return pdlNivelAtributoDTOAux.getIdAtributo() == null
                ? sessionRegistroIP.guardarPdlNivelAtributo(pdlNivelAtributoDTO)
                : new PdlNivelAtributoDTO();
    }

    @Override
    public PdlNivelAtributoDTO consultarPdlNivelAtributoPorDenominacionYIdPdlNivel(String denominacion, Long idPdlNivel)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPdlNivelAtributoPorDenominacionYIdPdlNivel(denominacion, idPdlNivel);
    }

    @Override
    public GenericoDTO consultarTodosMpEntidades(PddMpEntidadDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodasMpEntidades(peticion);
    }

    @Override
    public List<PddMpEntidad> consultarTodosMpEntidadesConId(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodasMpEntidadesConId(idMetaProducto);
    }

    @Override
    public PddMpEntidadDTO obtenerMpEntidadPorId(Long idMpEntidad) throws SpddExceptions {
        return sessionConsultaIP.obtenerMpEntidadPorId(idMpEntidad);
    }

    @Override
    public PddMpEntidadDTO validarMpEntidadPorMetaProductoYEntidad(String codigoEntidad, Long idMetaProducto)
            throws SpddExceptions {
        return sessionConsultaIP.validarMpEntidadPorMetaProductoYEntidad(codigoEntidad, idMetaProducto);
    }

    @Override
    public PddMpEntidadDTO guardarMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions {

        PddMpEntidadDTO auxiliar = sessionConsultaIP
                .validarMpEntidadPorMetaProductoYEntidad(peticion.getCodigoEntidad(), peticion.getIdMetaProducto());

        return auxiliar.getIdMpEntidad() == null ? sessionRegistroIP.guardarMpEntidad(peticion) : new PddMpEntidadDTO();
    }

    @Override
    public PddMpEntidadDTO modificarMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions {

        return sessionRegistroIP.guardarMpEntidad(peticion);
    }

    @Override
    public void eliminarMpEntidad(Long idMpEntidad) throws SpddExceptions {
        sessionEliminarIP.eliminarMpEntidad(idMpEntidad);

    }

    @Override
    public GenericoDTO obtenerTodosRangoPonderacion() throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosRangoPonderacion();
    }

    @Override
    public PddRangoPonderacionDTO obtenerPddRangoPonderacionPorId(Long idRango) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddRangoPonderacionPorId(idRango);

    }

    @Override
    public void eliminarPddRangoPonderacion(Long idRango) throws SpddExceptions {
        sessionEliminarIP.eliminarPddRangoPonderacion(idRango);
    }

    @Override
    public PddRangoPonderacionDTO guardarPddRangoPonderacion(PddRangoPonderacionDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddRangoPonderacion(peticion);
    }

    @Override
    public PddRangoPonderacionDTO modificarPddRangoPonderacion(PddRangoPonderacionDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddRangoPonderacion(peticion);
    }

    @Override
    public GenericoDTO obtenerPddRangoPonderacionPorIdPdd(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddRangoPonderacionPorIdPdd(idPdd);
    }

    @Override
    public GenericoDTO consultarTodosPotObra(PotObraDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPotObraPorPot(peticion);
    }

    @Override
    public ArbolCompromisoDTO consultarNivelesComponentesDesbalanceados(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.consultarNivelesComponentesDesbalanceados(idPlanDesarrollo);
    }

    @Override
    public ArbolCompromisoDTO consultarNivelesComponentesDesbalanceadosParaPdl(Long idPlanLocal) throws SpddExceptions {
        return sessionConsultaIP.consultarNivelesComponentesDesbalanceadosParaPdl(idPlanLocal);
    }

    @Override
    public GenericoDTO consultarIndicadorEntidadMetaProducto(PddMpIndicadorEntidadDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarIndicadoresEntidadesMetaProducto(peticion);
    }

    @Override
    public PddMpIndicadorEntidadDTO registrarMpIndicadorEntidad(PddMpIndicadorEntidadDTO peticion)
            throws SpddExceptions {
        return sessionRegistroIP.registrarIndicadorEntidadMetaProducto(peticion);
    }

    /**
     * Metodo que permite actualizar el histórico Mp Indicador Entidad
     *
     * @param idIndicadorEntidad Id del indicador entidad a filtrar
     * @param magnitud           magnitud a actualizar
     * @param anioVigente        anio vigente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Override
    public void actualizarHistoricoIndicadorEntidad(Long idIndicadorEntidad, Float magnitud, String anioVigente) throws SpddExceptions {
        sessionRegistroIP.actualizarHistoricoIndicadorEntidad(idIndicadorEntidad, magnitud, anioVigente);

    }

    @Override
    public void eliminarMpIndicadorEntidad(Long idMpEntidad) throws SpddExceptions {
        sessionEliminarIP.eliminarMpIndicadorEntidadProducto(idMpEntidad);
    }

    @Override
    public void eliminarHistoricoIndicadorEntidadProducto(Long idMpEntidad) throws SpddExceptions {
        sessionEliminarIP.eliminarHistoricoIndicadorEntidadProducto(idMpEntidad);

    }

    @Override
    public PddMpIndicadorEntidadDTO validarMpIndicadorEntidad(String codigoEntidad, Long idIndProd)
            throws SpddExceptions {
        return sessionConsultaIP.validarIndicadorEntidadMetaProducto(codigoEntidad, idIndProd);
    }

    @Override
    public PddMpIndicadorEntidadDTO consultarIndicadorEntidadPorId(Long idIndMetaProd) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddMpIndicadorEntidadPorId(idIndMetaProd);
    }

    @Override
    public void agregarRegistrosHistoricosIndicadorEntidad(Long idMpIndEntidad, Float magnitud) throws SpddExceptions {
        sessionRegistroIP.agregarRegistrosHistoricosIndicadorEntidad(idMpIndEntidad, magnitud);
    }


    @Override
    public PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroDePrimerNivelDeIdPlanDesarrollo(Long numero,
                                                                                                 Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.consultarPddNivelAtributoPorNumeroDePrimerNivelDeIdPlanDesarrollo(numero,
                idPlanDesarrollo);
    }

    @Override
    public PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(Long numero,
                                                                                                          Long codigoNumero, Long idAtributoPadre) throws SpddExceptions {
        return sessionConsultaIP.consultarPddNivelAtributoPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(numero,
                codigoNumero, idAtributoPadre);
    }

    @Override
    public GenericoDTO consultarTodosMetaProductosEntidades() {
        return sessionConsultaIP.consultarIndicadorMetaPorductoTodos();
    }

    @Override
    public GenericoDTO consultarProblematicasPorIdCompromiso(Long idCompromiso) throws SpddExceptions {
        return sessionConsultaIP.consultarProblematicaPorIdCompromiso(idCompromiso);
    }

    @Override
    public GenericoDTO consultarTodosPOTPorEstado(String estado) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPOTPorEstado(estado);
    }

    @Override
    public GenericoDTO consultarTodosPddPrbPoblacionPorIdProblematica(PddPrbPoblacionDTO peticion)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddPrbPoblacionPorIdProblematica(peticion);
    }

    @Override
    public GenericoDTO consultarTodasPddCompetenciaAsociada() throws SpddExceptions {
        return sessionConsultaIP.consultarTodasPddCompetenciaAsociada();
    }

    @Override
    public PddProblematicaDTO modificarPddProblematica(PddProblematicaDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.modificarPddProblematica(peticion);
    }

    @Override
    public GenericoDTO consultarTodosPrbIndicadorFiltrado(PddPrbIndicadorDTO pddPrbIndicadorDTO) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPrbIndicadorFiltrado(pddPrbIndicadorDTO);
    }

    @Override
    public GenericoDTO obtenerTodosPddProblematica() throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPrbProblematica();
    }

    @Override
    public GenericoDTO consultarPddCompromisoEspecificoFiltrado(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddCompromisoEspecificoFiltrado(peticion);
    }

    @Override
    public GenericoDTO consultarTodosPddPoliticaPublicaFiltrado(PddPoliticaPublicaDTO pddPoliticaPublicadDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddPoliticaPublicaFiltrado(pddPoliticaPublicadDTO);
    }

    @Override
    public GenericoDTO consultarTodosPddPoliticaPublicaSinRelacionConProyectoInversion(Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddPoliticaPublicaSinRelacionConProyectoInversion(idProyInversion);
    }

    @Override
    public GenericoDTO consultarTodosPddPoliticaPublicaOrdenadosPorNombrePolitica() throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddPoliticaPublicaOrdenadosPorNombrePolitica();
    }

    @Override
    public PdlDTO consultarPdlVigente(String codigoEntidad) throws SpddExceptions {
        ReglaNegocioLsDTO reglaPdlEstadoVigente = sessionConsultarAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE);
        Long idEstadoVigente = reglaPdlEstadoVigente.getValor() != null ? reglaPdlEstadoVigente.getValor() : 0;

        GenericoDTO genericoPDLVigenteDTO = sessionConsultaIP
                .consultarPdlPorIdLsEstadoPlanYCodigoEntidad(idEstadoVigente, codigoEntidad);

        return !genericoPDLVigenteDTO.getLstObjectsDTO().isEmpty()
                ? (PdlDTO) genericoPDLVigenteDTO.getLstObjectsDTO().get(0)
                : new PdlDTO();
    }

    @Override
    public PdlDTO consultarPdlUltimoFinalizado(String codigoEntidad) throws SpddExceptions {
        ReglaNegocioLsDTO reglaPdlEstadoFinalizado = sessionConsultarAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDL_ESTADO_FINALIZADO);
        Long idEstadoFinalizado = reglaPdlEstadoFinalizado.getValor() != null ? reglaPdlEstadoFinalizado.getValor() : 0;

        GenericoDTO genericoPDLFinalizadoDTO = sessionConsultaIP
                .consultarPdlPorIdLsEstadoPlanYCodigoEntidad(idEstadoFinalizado, codigoEntidad);

        return !genericoPDLFinalizadoDTO.getLstObjectsDTO().isEmpty()
                ? (PdlDTO) genericoPDLFinalizadoDTO.getLstObjectsDTO().get(0)
                : new PdlDTO();
    }

    @Override
    public GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigente() throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPotObraDeUltimoNivelDePotVigente();
    }

    @Override
    public GenericoDTO consultarPdlsPorEstado(Long idEstado) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlsPorEstado(idEstado);
    }

    @Override
    public PddMpAnualizarDTO guardarPddMpAnualiza(PddMpAnualizarDTO peticion) throws SpddExceptions {

        PddMpAnualizarDTO consulta = sessionConsultaIP.consultarPorIdMetaYVigencia(peticion.getIdMetaProducto(),
                peticion.getVigencia());

        if (consulta != null) {

            consulta.setMagnitud(peticion.getMagnitud());
            return sessionRegistroIP.guardarPddMpAnualiza(consulta);

        } else {

            return sessionRegistroIP.guardarPddMpAnualiza(peticion);

        }
    }

    @Override
    public PddMetaProductoDTO consultarPddMetaProductoPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.obtenerMetaProductoPorId(id);
    }

    @Override
    public GenericoDTO consultarTodosPddMetaResultadoPorIdProblematica(Long idProblematica) throws SpddExceptions {

        return sessionConsultaIP.consultarTodosPddMetaResultadoPorIdProblematica(idProblematica);
    }

    /**
     * Metodo que permite consultar Todos Pdd Techo Hacienda por Identificador Proyecto
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddTechoHaciendaPorIdProyecto(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddTechoHaciendaPorIdProyecto(idPlanDesarrollo);
    }

    @Override
    public PddTechoHaciendaDTO registrarTechoHacienda(PddTechoHaciendaDTO peticion) throws SpddExceptions {

        PddTechoHaciendaDTO techoHacienda = sessionConsultaIP.validarMpTechoHaciendaUnicidad(
                peticion.getIdPlanDesarrollo(), peticion.getCodigoEntidad(), peticion.getVigencia());

        return techoHacienda.getIdPlanDesarrollo() == null ? sessionRegistroIP.registrarTechoHacienda(peticion)
                : new PddTechoHaciendaDTO();
    }

    @Override
    public void eliminarTechoHaciendad(Long idTechoHacienda) throws SpddExceptions {
        sessionEliminarIP.eliminarTechoHacienda(idTechoHacienda);
    }

    @Override
    public PddTechoHaciendaDTO obtenerTechoHaciendaPorId(Long idTechoHacienda) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddTechoHacienda(idTechoHacienda);
    }

    @Override
    public PddTechoHaciendaDTO modificarTechoHacienda(PddTechoHaciendaDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.registrarTechoHacienda(peticion);
    }

    @Override
    public void registrarHistorico(Long idPlanDesarrollo, String version) throws SpddExceptions {
        sessionRegistroIP.registrarHistorico(idPlanDesarrollo, version);
    }

    @Override
    public PdlNivelAtributoDTO consultarPdlNivelAtributoPorId(Long idAtributo) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlNivelAtributoPorId(idAtributo);
    }

    @Override
    public GenericoDTO consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(Long idMpEntidad) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(idMpEntidad);
    }

    @Override
    public PddMpEntidadAnualizarDTO guardarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion)
            throws SpddExceptions {
        PddMpEntidadAnualizarDTO valido = sessionConsultaIP.validarMpEntidadYVigencia(peticion.getIdMpEntidad(),
                peticion.getVigencia());
        return valido.getIdMpEntAnualiza() == null ? sessionRegistroIP.guardarPddMpEntidadAnualizar(peticion)
                : new PddMpEntidadAnualizarDTO();
    }

    @Override
    public PddMpEntidadAnualizarDTO obtenerPddMpEntidadAnualizarPorId(Long idMpEntidad) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddMpEntidadAnualizarPorId(idMpEntidad);
    }

    @Override
    public PddMpEntidadAnualizarDTO validarMpEntidadAnualizarPorIdEntidadYVigencia(Long idMpEntidad, String vigencia)
            throws SpddExceptions {
        return sessionConsultaIP.validarMpEntidadYVigencia(idMpEntidad, vigencia);
    }

    @Override
    public PddMpEntidadAnualizarDTO modificarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion)
            throws SpddExceptions {
        return sessionRegistroIP.guardarPddMpEntidadAnualizar(peticion);
    }

    @Override
    public GenericoDTO consultarTodosPddMpEntidadPotAnualizarPorIdMpEntidadPot(Long idMpEntPot) throws SpddExceptions {

        return sessionConsultaIP.consultarTodosPddMpEntidadPotAnualizarPorIdMpEntidadPot(idMpEntPot);
    }

    @Override
    public GenericoDTO consultarTodosPddMpEntidadPotPorIdMpEntidad(Long idMpEntidad) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpEntidadPotPorIdMpEntidad(idMpEntidad);
    }

    @Override
    public GenericoDTO consultarTodosPddMpEntPotAnualizaPorIdMpEntPot(Long idMpEntPot) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpEntPotAnualizaPorIdMpEntPot(idMpEntPot);
    }

    @Override
    public PddMpEntidadPotDTO guardarPddMpEntidadPot(PddMpEntidadPotDTO peticion) throws SpddExceptions {
        PddMpEntidadPotDTO valido = sessionConsultaIP.validarIdMptEntYIdObraProyPot(peticion.getIdMpEntidad(),
                peticion.getIdObraProyPot());
        return valido.getIdMpEntPot() == null ? sessionRegistroIP.guardarPddMpEntidadPot(peticion)
                : new PddMpEntidadPotDTO();

    }

    @Override
    public PddMpEntidadPotDTO consultarPddMpEntidadPotPorId(Long idMpEntPot) throws SpddExceptions {
        return sessionConsultaIP.consultarPddMpEntidadPotPorId(idMpEntPot);
    }

    @Override
    public void eliminarPddMpEntidadPot(Long idMpEntPot) throws SpddExceptions {
        sessionEliminarIP.eliminarPddMpEntidadPot(idMpEntPot);

    }

    @Override
    public void eliminarTodosPddMpEntidadPotAnualizaPorIdMpEntidadPot(Long idMpEntPot) {
        sessionEliminarIP.eliminarTodosPddMpEntidadPotAnualizaPorIdMpEntidadPot(idMpEntPot);

    }

    @Override
    public PddMpEntidadPotDTO validarIdMptEntYIdObraProyPot(Long idMpEntidad, Long idObraProyPot)
            throws SpddExceptions {
        return sessionConsultaIP.validarIdMptEntYIdObraProyPot(idMpEntidad, idObraProyPot);
    }

    @Override
    public PddMpEntidadPotDTO modificarPddMpEntidadPot(PddMpEntidadPotDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddMpEntidadPot(peticion);
    }

    @Override
    public GenericoDTO consultarTodosPotNivelPorIdNivelPadreYIdRamaPot(Long idNivelPotPadre, Long idRamaPot)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPotNivelPorIdNivelPadreYIdRamaPot(idNivelPotPadre, idRamaPot);
    }

    @Override
    public GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(PddMpAnualizarDTO pddMpAnualizarDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(pddMpAnualizarDTO);
    }

    @Override
    public GenericoDTO obtenerBpProyInvMetaPlanPorYIdMetaProducto(Long idMetaProducto) throws SpddExceptions {

        return sessionConsultaBP.obtenerBpProyInvMetaPlanPorYIdMetaProducto(idMetaProducto);
    }

    @Override
    public GenericoDTO consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(Long idMetaProdInd)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(idMetaProdInd);
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvMpIndPorIdMetaProdInd(Long idMetaProdInd) throws SpddExceptions {
        return sessionConsultaBP.consultarTodosBpProyInvMpIndPorIdMetaProdInd(idMetaProdInd);
    }

    @Override
    public GenericoDTO consultarTodosMetaProductosAsociadosAMetaRFiltrado(PddMetaProductoDTO pddMetaProductoDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosMetaProductosAsociadosAMetaRFiltrado(pddMetaProductoDTO);
    }

    @Override
    public GenericoDTO consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(PddMpIndicadorDTO pddMpIndicadorDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(pddMpIndicadorDTO);
    }

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad por Codigo Entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMpEntidadPorCodigoEntidad(String codigoEntidad) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpEntidadPorCodigoEntidad(codigoEntidad);
    }

    @Override
    public GenericoDTO consultarTodosPddAjusteConcejoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddAjusteConcejoPorIdPdd(idPlanDesarrollo);
    }

    @Override
    public PddAjusteConcejoDTO guardarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO) throws SpddExceptions {
        return sessionRegistroIP.guardarPddAjusteConcejo(pddAjusteConsejoDTO);
    }

    @Override
    public PddAjusteConcejoDTO modificarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO)
            throws SpddExceptions {
        return sessionModificarIP.modificarPddAjusteConcejo(pddAjusteConsejoDTO);
    }

    @Override
    public PddAjusteConcejoDTO consultarPddAjusteConsejoPorId(Long idPddAjusteConcejo) throws SpddExceptions {
        return sessionConsultaIP.consultarPddAjusteConsejoPorId(idPddAjusteConcejo);
    }

    /**
     * Metodo que permite guardar Pdd Mp Ent Pot Anualiza
     *
     * @param peticion Objeto de tipo PddMpEntidadPotAnualizaDTO que contiene la informacion para guardar
     * @return un objeto de tipo PddMpEntidadPotAnualizaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMpEntidadPotAnualizaDTO guardarPddMpEntPotAnualiza(PddMpEntidadPotAnualizaDTO peticion)
            throws SpddExceptions {

        PddMpEntidadPotAnualizaDTO valido = sessionConsultaIP.validarMpEntPotYVigencia(peticion.getIdMpEntPot(),
                peticion.getVigencia());

        return valido.getIdAnualizaPot() == null ? sessionRegistroIP.guardarPddMpEntPotAnualiza(peticion)
                : new PddMpEntidadPotAnualizaDTO();

    }

    @Override
    public PddMpEntidadPotAnualizaDTO consultarPddMpEntidadPotAnualizaDTOPorVigencia(String vigencia)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddMpEntidadPotAnualizaDTOPorVigencia(vigencia);
    }

    @Override
    public PddMpEntidadPotAnualizaDTO validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(String vigencia, Long idMpEntPot)
            throws SpddExceptions {

        return sessionConsultaIP.validarMpEntPotYVigencia(idMpEntPot, vigencia);
    }

    @Override
    public PddMpEntidadPotAnualizaDTO modificarPddMpEntPotAnualiza(PddMpEntidadPotAnualizaDTO peticion)
            throws SpddExceptions {

        return sessionRegistroIP.guardarPddMpEntPotAnualiza(peticion);
    }

    @Override
    public GenericoDTO consultarTodasMpEntidadPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaIP.consultarTodasMpEntidadPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public void eliminarPddMpEntidadAnualizar(Long idMpEntidadAnualizar) throws SpddExceptions {
        sessionEliminarIP.eliminarPddMpEntidadAnualizar(idMpEntidadAnualizar);
    }

    /**
     * Metodo que permite consultar Todos Pdd Nivel Atributo por Identificador Pdd Nivel
     *
     * @param idPddNivel Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivel(Long idPddNivel) throws SpddExceptions {

        return sessionConsultaIP.obtenerTodosPddNivelAtributoPorIdPddNivel(idPddNivel);
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtribPpiPorIdAtributo(Long idAtributo) throws SpddExceptions {

        return sessionConsultaIP.consultarTodosPddNivelAtribPpiPorIdAtributo(idAtributo);
    }

    /**
     * Metodo que permite consultar Todos Pdd Meta por Filtro
     *
     * @param pddMetaDTO Objeto de tipo PddMetaDTO que contiene el Pdd Meta DTO
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMetaPorFiltro(PddMetaDTO pddMetaDTO) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMetaPorFiltro(pddMetaDTO);
    }

    @Override
    public GenericoDTO consultarTodosPddObraConcretaPorFiltro(PddObraConcretaDTO pddObraConcretaDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddObraConcretaPorFiltro(pddObraConcretaDTO);
    }

    @Override
    public BigDecimal consultarTotalAnualizacion(Long idMpEntidad) throws SpddExceptions {

        return sessionConsultaIP.consultarTotalAnualizacion(idMpEntidad);
    }

    /**
     * Metodo que permite validar Mp Techo Hacienda Unicidad
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param vigencia         String que representa la Vigencia
     * @return un objeto de tipo PddTechoHaciendaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddTechoHaciendaDTO validarMpTechoHaciendaUnicidad(Long idPlanDesarrollo, String codigoEntidad,
                                                              String vigencia) throws SpddExceptions {
        return sessionConsultaIP.validarMpTechoHaciendaUnicidad(idPlanDesarrollo, codigoEntidad, vigencia);
    }

    @Override
    public GenericoDTO consultarTodosPddAjusteConsejoPorFiltro(PddAjusteConcejoDTO pddAjusteConcejoDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddAjusteConsejoPorFiltro(pddAjusteConcejoDTO);

    }

    @Override
    public GenericoDTO consultarTodosPddTemaTransversalPorFiltro(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddTemaTransversalPorFiltro(pddTemaTransversalDTO);
    }

    @Override
    public GenericoDTO consultarTodosPddSubtemaTransversalPorFiltro(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddSubtemaTransversalPorFiltro(pddSubtemaTransversalDTO);
    }

    @Override
    public GenericoDTO consultarTodosPddSubtemaEntidadPorIdSubtema(Long idSubtema) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddSubtemaEntidadPorIdSubtema(idSubtema);
    }

    @Override
    public GenericoDTO obtenerEntidadPorIdTema(Long idTema) throws SpddExceptions {
        return sessionConsultaIP.obtenerEntidadPorIdTema(idTema);
    }

    @Override
    public PddTemaTransversalDTO guardarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions {
        PddTemaTransversalDTO valido = sessionConsultaIP.validarPddTemaTranversalPorDescripcionYIdPlanDesarrollo(
                pddTemaTransversalDTO.getDescripcion(), pddTemaTransversalDTO.getIdPlanDesarrollo());
        return valido.getIdTema() == null ? sessionRegistroIP.guardarPddTemaTransversal(pddTemaTransversalDTO)
                : new PddTemaTransversalDTO();
    }

    @Override
    public PddTemaTransversalDTO modificarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions {
        return sessionRegistroIP.guardarPddTemaTransversal(pddTemaTransversalDTO);
    }

    @Override
    public PddTemaTransversalDTO consultarPddTemaTransversalPorId(Long idPddTemaTransversal) throws SpddExceptions {
        return sessionConsultaIP.consultarPddTemaTransversalPorId(idPddTemaTransversal);
    }

    @Override
    public void eliminarPddTemaTransversal(Long idTema) throws SpddExceptions {
        sessionEliminarIP.eliminarPddTemaTransversal(idTema);

    }

    @Override
    public PddSubtemaTransversalDTO guardarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions {

        PddSubtemaTransversalDTO valido = sessionConsultaIP.validarPddSubtemaTransversalPorDescripcionYIdTema(
                pddSubtemaTransversalDTO.getDescripcion(), pddSubtemaTransversalDTO.getIdTema());
        return valido.getIdSubtema() == null ? sessionRegistroIP.guardarPddSubtemaTransversal(pddSubtemaTransversalDTO)
                : new PddSubtemaTransversalDTO();

    }

    @Override
    public PddSubtemaTransversalDTO consultarPddSubtemaTransversalPorId(Long idPddSubtemaTransversal)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddSubtemaTransversalPorId(idPddSubtemaTransversal);
    }

    @Override
    public PddSubtemaTransversalDTO modificarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions {
        return sessionRegistroIP.guardarPddSubtemaTransversal(pddSubtemaTransversalDTO);
    }

    @Override
    public void eliminarPddSubtemaTransversal(Long idSubtema) throws SpddExceptions {
        sessionEliminarIP.eliminarPddSubtemaTransversal(idSubtema);

    }

    @Override
    public PddSubtemaEntidadDTO guardarpddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions {
        PddSubtemaEntidadDTO valido = sessionConsultaIP.validarPddSubtemaEntidadPorIdSubtemaYCodigoEntidad(
                pddSubtemaEntidadDTO.getIdSubtema(), pddSubtemaEntidadDTO.getCodigoEntidad());
        return valido.getIdSubtemaEntidad() == null ? sessionRegistroIP.guardarPddSubtemaEntidad(pddSubtemaEntidadDTO)
                : new PddSubtemaEntidadDTO();
    }

    @Override
    public PddSubtemaEntidadDTO consultarPddSubtemaEntidadPorId(Long idPddSubtemaEntidad) throws SpddExceptions {
        return sessionConsultaIP.consultarPddSubtemaEntidadPorId(idPddSubtemaEntidad);
    }

    @Override
    public PddSubtemaEntidadDTO modificarPddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions {
        return sessionRegistroIP.guardarPddSubtemaEntidad(pddSubtemaEntidadDTO);
    }

    @Override
    public void eliminarPddSubtemaEntidad(Long idSubtemaEntidad) throws SpddExceptions {
        sessionEliminarIP.eliminarPddSubtemaEntidad(idSubtemaEntidad);

    }

    @Override
    public List<PddMpAnualizarDTO> obtenerMpAnualizarPorMetaProducto(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaIP.obtenerMpAnualizarPorMetaProducto(idMetaProducto);
    }

    @Override
    public GenericoDTO consultarTodosPotObra() throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPotObra();
    }

    @Override
    public GenericoDTO consultarTodosPddMpEntidad() throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpEntidad();

    }

    @Override
    public GenericoDTO obtenerTodosOrdenadosPorCodigoPot() throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosOrdenadosPorCodigoPot();
    }

    @Override
    public Long obtenerBloqueoCarga(Long id) throws SpddExceptions {
        return sessionConsultaIP.obtenerBloqueoCarga(id);
    }

    @Override
    public GenericoDTO obtenerPddMpEntidadPorObraPot(Long idObraProyPot) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddMpEntidadPorObraPot(idObraProyPot);
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtributoPorIdAtributoPadreYCodigoEntidad(Long idAtributoPadre,
                                                                                      String codigoEntidad) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddNivelAtributoPorIdAtributoPadreYCodigoEntidad(idAtributoPadre,
                codigoEntidad);
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivelYCodigoEntidad(Long idPddNivel, String codigoEntidad)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddNivelAtributoPorIdPddNivelYCodigoEntidad(idPddNivel, codigoEntidad);
    }

    @Override
    public List<PddMetaResultadoDTO> obtenerTodosMetaResultadoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosMetaResultadoPorIdPdd(idPlanDesarrollo);
    }

    @Override
    public List<PddMpEntidadDTO> obtenerTodosMpEntidadPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosMpEntidadPorIdPdd(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO consultarTodosPddMpEntidadFiltrados(PddMpEntidadDTO pddMpEntidadDTO) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpEntidadFiltrados(pddMpEntidadDTO);
    }

    @Override
    public GenericoDTO consultarTodosCompentenciaAsociadaFiltrado(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosCompentenciaAsociadaFiltrado(peticion);
    }

    @Override
    public GenericoDTO consultarTodosPddMetaProductoPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMetaProductoPorIdMetaResultado(idMetaResultado);
    }

    @Override
    public GenericoDTO consultarTodosPddIndicadorCargadoDeArchivo() throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddIndicadorCargadoDeArchivo();
    }

    @Override
    public GenericoDTO consultarTodosPddIndicadorCargadoDeArchivoMasOtroIndicador() throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddIndicadorCargadoDeArchivoMasOtroIndicador();
    }

    @Override
    public GenericoDTO consultarTodospdlNivelAtributoFiltrado(PdlNivelAtributoDTO pdlNivelAtributoDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodospdlNivelAtributoFiltrado(pdlNivelAtributoDTO);
    }

    @Override
    public PdlNivelAtributoDTO consultarPdlNivelAtributoPorNumeroYIdPddNivelYIdAtributoPadre(Long numero,
                                                                                             Long idPddNivel, Long idAtributoPadre) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlNivelAtributoPorNumeroYIdPddNivelYIdAtributoPadre(numero, idPddNivel,
                idAtributoPadre);
    }

    @Override
    public PdlNivelAtributoDTO modificarPdlNivelAtributo(PdlNivelAtributoDTO pdlNivelAtributoDTO)
            throws SpddExceptions {
        return sessionRegistroIP.guardarPdlNivelAtributo(pdlNivelAtributoDTO);
    }

    @Override
    public void eliminarPdlNivelAtributo(Long idAtributo) throws SpddExceptions {
        sessionEliminarIP.eliminarPdlNivelAtributo(idAtributo);
    }

    @Override
    public GenericoDTO validarAsociacionesTechoHacienda(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.validarAsociacionesTechoHacienda(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO validarAsociacionesMpAnualizar(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.validarAsociacionesMpAnualizar(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO validarAsociacionesMpEntidadAnualizar(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.validarAsociacionesMpEntidadAnualizar(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO validarAsociacionesMpEntidadPotAnualizar(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.validarAsociacionesMpEntidadPotAnualizar(idPlanDesarrollo);
    }

    @Override
    public void eliminarPddNivel(Long idPddNivel) throws SpddExceptions {
        sessionEliminarIP.eliminarPddNivel(idPddNivel);
    }

    @Override
    public GenericoDTO validarAsociacionesMpIndicadorAnualizar(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.validarAsociacionesMpIndicadorAnualizar(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO obtenerTodosPddMetaProductoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddMetaProductoPorIdPdd(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO obtenerTodosNivelesPotVaciosPorRamaPot(Long idRamaPot) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosNivelesPotVaciosPorRamaPot(idRamaPot);
    }

    @Override
    public List<Object[]> estructuraNivelPOT(Long id) {
        return sessionConsultaIP.estructuraNivelPOT(id);
    }

    @Override
    public PddNivelAtribPpiDTO obtenerPddNivelAtribPpiPorIdAtributoYVigencia(Long idAtributo, String vigencia)
            throws SpddExceptions {

        return sessionConsultaIP.obtenerPddNivelAtribPpiPorIdAtributoYVigencia(idAtributo, vigencia);
    }

    @Override
    public PddNivelAtribEntPpiDTO obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(Long idAtributo,
                                                                                                String vigencia, String codigoEntidad) throws SpddExceptions {

        return sessionConsultaIP.obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(idAtributo, vigencia,
                codigoEntidad);
    }

    @Override
    public PddNivelAtribPpiDTO guardarNivelAtribPpi(PddNivelAtribPpiDTO peticion) throws SpddExceptions {

        return sessionRegistroIP.guardarNivelAtribPpi(peticion);
    }

    @Override
    public PddNivelAtribEntPpiDTO guardarNivelAtribEntPpi(PddNivelAtribEntPpiDTO peticion) throws SpddExceptions {

        return sessionRegistroIP.guardarNivelAtribEntPpi(peticion);

    }

    @Override
    public GenericoDTO obtenerVersionesAsociadasAPDDPorIdPDD(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerVersionesAsociadasAPDDPorIdPDD(idPlanDesarrollo);

    }

    @Override
    public GenericoDTO consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(Long idPlanDesarrollo,
                                                                                   Long idPlanLocal) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(idPlanDesarrollo,
                idPlanLocal);
    }

    @Override
    public GenericoDTO consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(Long idPlanDesarrollo)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO obtenerTodosPddNivelAtributofiltrados(PddNivelAtributoDTO pddNivelAtributoDTO)
            throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddNivelAtributofiltrados(pddNivelAtributoDTO);
    }

    @Override
    public GenericoDTO consultarTodosMetaResultadoParaPdlFiltrados(PddMrPdlDTO pddMrPdlDTO) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosMetaResultadoParaPdlFiltrados(pddMrPdlDTO);
    }

    @Override
    public PddMrPdlDTO guardarPddMetaResultadoAPdl(PddMrPdlDTO pddMrPdlDTO) throws SpddExceptions {
        PddMrPdlDTO PddMrPdlDTOAux = sessionConsultaIP.consultarPddMrPdlPorIdMetaResultadoYIdProyectoEstrategicoLocal(
                pddMrPdlDTO.getIdMetaResultado(), pddMrPdlDTO.getIdProyEstrategicoLocal());
        return PddMrPdlDTOAux.getIdPddMrPdl() == null ? sessionRegistroIP.guardarPddMetaResultadoAPdl(pddMrPdlDTO)
                : new PddMrPdlDTO();
    }

    @Override
    public PddMrPdlDTO modificarPddMetaResultadoAPdl(PddMrPdlDTO pddMrPdlDTO) throws SpddExceptions {
        return sessionRegistroIP.guardarPddMetaResultadoAPdl(pddMrPdlDTO);
    }

    @Override
    public PddMrPdlDTO consultarPddMrPdlPorIdMetaResultadoYIdProyectoEstrategicoLocal(Long idMetaResultado,
                                                                                      Long idProyEstrategicoLocal) throws SpddExceptions {
        return sessionConsultaIP.consultarPddMrPdlPorIdMetaResultadoYIdProyectoEstrategicoLocal(idMetaResultado,
                idProyEstrategicoLocal);
    }

    @Override
    public PddMrPdlDTO consultarPddMrPdlPorId(Long idPddMrPdl) throws SpddExceptions {
        return sessionConsultaIP.consultarPddMrPdlPorId(idPddMrPdl);
    }

    @Override
    public void eliminarPddMrPdl(Long idPddMrPdl) throws SpddExceptions {
        sessionEliminarIP.eliminarPddMrPdl(idPddMrPdl);
    }

    @Override
    public GenericoDTO obtenerTodosMetaProductoPorDosRutas(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosMetaProductoPorDosRutas(idPlanDesarrollo);
    }

    @Override
    public BigDecimal totalizarMagnitudPorIdMpyVigencia(Long idMetaProducto, String vigencia) throws SpddExceptions {
        return sessionConsultaIP.totalizarMagnitudPorIdMpyVigencia(idMetaProducto, vigencia);
    }

    @Override
    public BigDecimal totalizarValorDeMpEntidadAnualizarPorIdMpyVigencia(Long idMetaProducto, String vigencia)
            throws SpddExceptions {
        return sessionConsultaIP.totalizarValorPorIdMpyVigencia(idMetaProducto, vigencia);
    }

    @Override
    public GenericoDTO obtenerMetaProductoPorIdPddRutaProblematica(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerMetaProductoPorIdPddRutaProblematica(idPdd);
    }

    @Override
    public GenericoDTO obtenerMetaResultadoPorIdPdd(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerMetaResultadoPorIdPdd(idPdd);
    }

    @Override
    public PdlNivelAtributoDTO consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(
            Long numeroNivelAtributo, Long numeroNivelAtributoPadre, Long idPlanLocal) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(
                numeroNivelAtributo, numeroNivelAtributoPadre, idPlanLocal);
    }

    @Override
    public PdlNivelAtributoDTO consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYIdPdlNivel(Long numeroNivelAtributo,
                                                                                               Long idPdlNivel) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYIdPdlNivel(numeroNivelAtributo,
                idPdlNivel);
    }

    @Override
    public PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroDePddNivelAtributoYIdPddNivel(Long numeroNivelAtributo,
                                                                                               Long idPddNivel) throws SpddExceptions {
        return sessionConsultaIP.consultarPddNivelAtributoPorNumeroDePddNivelAtributoYIdPddNivel(numeroNivelAtributo,
                idPddNivel);
    }

    @Override
    public void guardarMetaProductos(List<PddMetaProductoDTO> lista) throws SpddExceptions {
        sessionRegistroIP.guardarMetaProductos(lista);
    }

    @Override
    public void guardarMetaResultados(List<PddMetaResultadoDTO> lista) throws SpddExceptions {
        sessionRegistroIP.guardarMetaResultados(lista);
    }

    @Override
    public void guardarMpindicadores(List<PddMpIndicadorDTO> lista) throws SpddExceptions {
        sessionRegistroIP.guardarMpIndicadores(lista);
    }

    @Override
    public GenericoDTO consultarNivelesObraProyectoPorRamaPot(Long idRamaPot) throws SpddExceptions {
        return sessionConsultaIP.consultarNivelesObraProyectoPorRamaPot(idRamaPot);
    }

    @Override
    public void copiaAPlanDeAccion(Long idPlanDesarrollo, String version) throws SpddExceptions {
        sessionRegistroIP.copiaAPlanDeAccion(idPlanDesarrollo, version);
    }

    @Override
    public HisVPddDTO consultarHisPddPorIdYversion(Long id, String version) throws SpddExceptions {
        return sessionConsultaIP.consultarHisPddPorIdYversion(id, version);
    }

    @Override
    public void calcular_ponderacion_pddmpindicadorentidad(Long p_idMetaProdIndicador) throws SpddExceptions {
        sessionConsultaIP.calcular_ponderacion_pddmpindicadorentidad(p_idMetaProdIndicador);
    }

    @Override
    public List<Object[]> consultarPddRecursosNivel(Long idPdd, String idSector, String version) throws SpddExceptions {
        return sessionConsultaIP.consultarPddRecursosNivel(idPdd, idSector, version);
    }

    @Override
    public PddDTO obtenerPddPorVersionYId(String version, Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddPorVersionYId(version, idPlanDesarrollo);
    }

    @Override
    public List<Object[]> consultarPddRecursosNivelHis(Long idPdd, String idSector, String version)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPddRecursosNivelHis(idPdd, idSector, version);
    }

    /**
     * Metodo que permite obtener Mp Indicador Por Identificador Pdd
     *
     * @param idPdd Long que contiene el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerMpIndicadorPorIdPdd(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerMpIndicadorPorIdPdd(idPdd);
    }

    @Override
    public GenericoDTO obtenerTodosPddMpEntidadPotPorIdPdd(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddMpEntidadPotPorIdPdd(idPdd);
    }

    @Override
    public List<PddMpEntidadDTO> obtenerTodasMpEntidadesPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodasMpEntidadesPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public List<Object[]> consultarPddRecursosSector(Long idPdd, String idSector, String versionFnal) {
        return sessionConsultaIP.consultarPddRecursosSector(idPdd, idSector, versionFnal);
    }

    @Override
    public List<Object[]> consultarPddRecursosSectorHis(Long idPdd, String idSector, String versionFnal) {
        return sessionConsultaIP.consultarPddRecursosSectorHis(idPdd, idSector, versionFnal);
    }

    @Override
    public void eliminarPddIndicador(Long idIndicador) throws SpddExceptions {
        sessionEliminarIP.eliminarPddIndicador(idIndicador);
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtribEntPpiPorIdAtributo(Long idAtributo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddNivelAtribEntPpiPorIdAtributo(idAtributo);
    }

    @Override
    public List<Object[]> consultarPddNivelesPorProgramaDeGobiernoPorVersionPorNivelYPorIdAtributo(
            String programaGobierno, Long idAtributo, Long codigoNivel, String versionFinal) {
        return sessionConsultaIP.consultarPddNivelesPorProgramaDeGobiernoPorVersionPorNivelYPorIdAtributo(
                programaGobierno, idAtributo, codigoNivel, versionFinal);
    }

    @Override
    public List<Object[]> consultarMetaResultadoPorProyectoEstrategico(Long idProyectoEstrategico) {
        return sessionConsultaIP.consultarMetaResultadoPorProyectoEstrategico(idProyectoEstrategico);
    }

    @Override
    public PddNivelDTO obtenerNivelPorId(Long idNivel) throws SpddExceptions {
        return sessionConsultaIP.obtenerNivelPorId(idNivel);
    }

    @Override
    public List<Object[]> obtenerInfoEstructuraPddEstructuraPot(Long idPot) {
        return sessionConsultaIP.obtenerInfoEstructuraPddEstructuraPot(idPot);
    }

    @Override
    public List<Object[]> consultarPddNivelesPorProgramaDeGobiernoPorVersionPorNivelYPorIdAtributoHis(
            String programaGobierno, Long idAtributo, Long codigoNivel, String versionFinal) {
        return sessionConsultaIP.consultarPddNivelesPorProgramaDeGobiernoPorVersionPorNivelYPorIdAtributoHis(
                programaGobierno, idAtributo, codigoNivel, versionFinal);
    }

    @Override
    public List<Object[]> consultarMetaResultadoPorProyectoEstrategicoHis(Long idProyectoEstrategico) {
        return sessionConsultaIP.consultarMetaResultadoPorProyectoEstrategicoHis(idProyectoEstrategico);
    }

    @Override
    public GenericoDTO obtenerTemasPorCodigoEntidadYPDD(String codigoEntidad, Long idPdd) throws SpddExceptions {

        return sessionConsultaIP.obtenerTemasPorCodigoEntidadYPDD(codigoEntidad, idPdd);
    }

    @Override
    public GenericoDTO obtenerTemasPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTemasPorIdPdd(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtribEntPpiPorCodigoEntidad(String codigoEntidad) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddNivelAtribEntPpiPorCodigoEntidad(codigoEntidad);
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtribEntPpiPorIdAtributoYCodigoEntidad(Long idAtributo,
                                                                                    String codigoEntidad) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddNivelAtribEntPpiPorIdAtributoYCodigoEntidad(idAtributo, codigoEntidad);
    }

    @Override
    public void eliminarPddNivelAtribEntPpi(Long idNivelEntPpi) throws SpddExceptions {
        sessionEliminarIP.eliminarPddNivelAtribEntPpi(idNivelEntPpi);
    }

    @Override
    public void eliminarPddNivelAtribPpi(Long idNivelPpi) throws SpddExceptions {
        sessionEliminarIP.eliminarPddNivelAtribPpi(idNivelPpi);
    }

    @Override
    public GenericoDTO obtenerPddMpIndicadorEntidadPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddMpIndicadorEntidadPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public PddMetaResultadoSegDTO guardarPddMetaResultadoSeg(PddMetaResultadoSegDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddMetaResultadoSeg(peticion);
    }

    @Override
    public PddMrIndicadorSegDTO guardarPddMrIndicadorSeg(PddMrIndicadorSegDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddMrIndicadorSeg(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPddMetaResultadoSegPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddMetaResultadoSegPorIdMetaResultado(idMetaResultado);
    }

    @Override
    public GenericoDTO obtenerTodosPddMrindicadorPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddMrindicadorPorIdMetaResultado(idMetaResultado);
    }

    @Override
    public List<Object[]> obtenerEstructuraNivelesPDLPorIdPDL(Long idPlanLocal) {
        return sessionConsultaIP.obtenerEstructuraNivelesPDLPorIdPDL(idPlanLocal);
    }

    @Override
    public List<Object[]> obtenerEstructuraMRAEntidadPorIdProyectoEstrategicoLocal(Long idProyectoEstrategicoLocal) {
        return sessionConsultaIP.obtenerEstructuraMRAEntidadPorIdProyectoEstrategicoLocal(idProyectoEstrategicoLocal);
    }

    @Override
    public PddDTO consultarPddFormulacion() throws SpddExceptions {
        ReglaNegocioLsDTO regla = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION);
        Long idEstadoFormulacion = regla.getValor() != null ? regla.getValor() : 0;
        GenericoDTO genericoPDDFormulacionDTO = sessionConsultaIP.consultarPddsPorEstado(idEstadoFormulacion);

        return !genericoPDDFormulacionDTO.getLstObjectsDTO().isEmpty()
                ? (PddDTO) genericoPDDFormulacionDTO.getLstObjectsDTO().get(0)
                : new PddDTO();
    }

    @Override
    public GenericoDTO guardarListaPddArmonizacionProy(List<PddArmonizacionProyDTO> peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarListaPddArmonizacionProy(peticion);
    }

    @Override
    public PddEntArmonizacionDTO obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(String codigoEntidad,
                                                                                           Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(codigoEntidad,
                idPlanDesarrollo);
    }

    @Override
    public GenericoDTO obtenerTodosPddArmonizacionProyPorIdEntArmonizacion(Long idEntArmonizacion)
            throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddArmonizacionProyPorIdEntArmonizacion(idEntArmonizacion);
    }

    @Override
    public PddEntArmonizacionDTO guardarPddEntArmonizacion(PddEntArmonizacionDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddEntArmonizacion(peticion);
    }

    /**
     * Metodo que permite obtener Todos Pdd Proyecto Sgr por Identificador Nivel Atributo
     *
     * @param idNivelAtributo Long que contiene el id del nivel atributo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddProyectoSgrPorIdNivelAtributo(Long idNivelAtributo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddProyectoSgrPorIdNivelAtributo(idNivelAtributo);
    }

    @Override
    public GenericoDTO obtenerTodosPddProyectoSgrAvancePorIdProySgr(Long idProySgr) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddProyectoSgrAvancePorIdProySgr(idProySgr);
    }

    @Override
    public PddProyectoSgrAvanceDTO guardarPddProyectoSgrAvance(PddProyectoSgrAvanceDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddProyectoSgrAvance(peticion);
    }

    @Override
    public GenericoDTO consultarTodosMpEntidadPorIdMp(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosMpEntidadPorIdMp(idMetaProducto);
    }

    /**
     * Metodo que permite modificar Continuidad y Justificacion Pdd Armonizacion Proy
     *
     * @param peticion Objeto de tipo PddArmonizacionProyDTO  que contiene la informaciona filtrar
     * @return un objeto de tipo PddArmonizacionProyDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddArmonizacionProyDTO modificarContinuidadYJustificacionPddArmonizacionProy(PddArmonizacionProyDTO peticion)
            throws SpddExceptions {
        return sessionModificarIP.modificarContinuidadYJustificacionPddArmonizacionProy(peticion);
    }

    @Override
    public PddArmonizacionProyDTO obtenerPddArmonizacionProyPorId(Long idArmonizaProy) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddArmonizacionProyPorId(idArmonizaProy);
    }

    @Override
    public PddArmonizacionProyDTO guardarPddArmonizacionProy(PddArmonizacionProyDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddArmonizacionProy(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYContinua(Long idEntArmonizacion,
                                                                                    Short continua) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddArmonizacionProyPorIdEnrArmonizacionYContinua(idEntArmonizacion,
                continua);
    }

    @Override
    public GenericoDTO obtenerHisVPddNivelPorIdHisPlanDesarrollo(Long idHisPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerHisVPddNivelPorIdHisPlanDesarrollo(idHisPlanDesarrollo);
    }

    @Override
    public GenericoDTO obtenerTodosPddMetaProductoSegPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddMetaProductoSegPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public PddMetaProductoSegDTO guardarPddMetaProductoSegDTO(PddMetaProductoSegDTO peticion) throws SpddExceptions {
        return sessionRegistroIP.guardarPddMetaProductoSegDTO(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPddMrIndicadorSegPorIdIndMr(Long idIndMr) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddMrIndicadorSegPorIdIndMr(idIndMr);
    }

    @Override
    public List<Object[]> obtenerEstructuraPDDSectorEntidadd(Long idPdd, Long codNivel, Long idAtributo) {
        return sessionConsultaIP.obtenerEstructuraPDDSectorEntidadd(idPdd, codNivel, idAtributo);
    }

    @Override
    public GenericoDTO obtenerTodosPddMetaProductoPorIdPddRutaNivel(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddMetaProductoPorIdPddRutaNivel(idPlanDesarrollo);
    }

    @Override
    public List<Object[]> obtenerPddEstructuraNiveles(String programaGobierno, Long idAtributo, Long codigoNivel,
                                                      String versionFinal) {
        return sessionConsultaIP.obtenerPddEstructuraNiveles(programaGobierno, idAtributo, codigoNivel, versionFinal);
    }

    /**
     * Metodo que permite consultar Todos Pot Instrumento de Pot por Estado
     *
     * @param estadoPot String que representa el estado del POT
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPotInstrumentoDePotPorEstado(String estadoPot) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPotInstrumentoDePotPorEstado(estadoPot);
    }

    @Override
    public GenericoDTO guardarListaPdd(List<PddDTO> peticion) throws SpddExceptions {
        return sessionModificarIP.guardarListaPdd(peticion);
    }

    @Override
    public PddEntArmonizacionDTO obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(String codigoEntidad,
                                                                                            Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(codigoEntidad,
                idPlanDesarrollo);
    }

    @Override
    public PddArmonizacionProyDTO consultarPddArmonizacionProyPorId(Long id) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddArmonizacionProyPorId(id);
    }

    @Override
    public void eliminarPddArmonizacionProy(Long id) throws SpddExceptions {
        sessionEliminarIP.eliminarPddArmonizacionProy(id);
    }

    @Override
    public GenericoDTO obtenerTodosPddNivelAtributoPorIdPddYPorNivel(Long idPlanDesarrollo, Long idPddNivel)
            throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddNivelAtributoPorIdPddYPorNivel(idPlanDesarrollo, idPddNivel);
    }

    @Override
    public GenericoDTO consultarPotProyectoInstrumentoDTOPorFiltro(PotProyectoInstrumentoDTO peticion)
            throws SpddExceptions {
        return sessionConsultaIP.consultarPotProyectoInstrumentoDTOPorFiltro(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPddNivelAtributoPorIdAtributoPadre(Long idAtributo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddNivelAtributoPorIdAtributoPadre(idAtributo);
    }

    @Override
    public GenericoDTO obtenerTodosPddProyectoSgrAvancePorIdNivelAtributo(Long idAtributo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddProyectoSgrAvancePorIdNivelAtributo(idAtributo);

    }

    @Override
    public GenericoDTO consultarTodosPddMpEntidadAnualizarPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpEntidadAnualizarPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public GenericoDTO obtenerTodosMPIndicadorPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosMPIndicadorPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public GenericoDTO obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYProyNuevo(Long idEntArmonizacion,
                                                                                     Short proyNuevo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYProyNuevo(idEntArmonizacion, proyNuevo);
    }

    @Override
    public GenericoDTO consultarTodosPddEntArmonizacionPorIdPlanDesarrollo(Long idPlanDesarrollo)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddEntArmonizacionPorIdPlanDesarrollo(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO consultarTodosPddMpIndicadorEntidadFiltrados(PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddMpIndicadorEntidadFiltrados(pddMpIndicadorEntidadDTO);
    }

    @Override
    public GenericoDTO consultarTodosPotObraEntidadConPotObraDeUltimoNivelDePotPorCodigoEntidad(String codigoEntidad, String estadoPot)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPotObraEntidadConPotObraDeUltimoNivelDePotPorCodigoEntidad(codigoEntidad, estadoPot);
    }

    @Override
    public GenericoDTO consultarTodosPddProblematicaSubLocalPorIdProblematica(Long idProblematica)
            throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddProblematicaSubLocalPorIdProblematica(idProblematica);

    }

    @Override
    public GenericoDTO consultarTodosPddProblematiLzUpzUprPorIdProblematica(Long idProblematica) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPddProblematiLzUpzUprPorIdProblematica(idProblematica);
    }

    @Override
    public void eliminarTodosPddProblematicaSublocalPorIdProblematica(Long idProblematica) throws SpddExceptions {
        sessionEliminarIP.eliminarTodosPddProblematicaSublocalPorIdProblematica(idProblematica);
    }

    @Override
    public void eliminarTodosPddProblematiLzUpzUprPorIdProblematica(Long idProblematica) throws SpddExceptions {
        sessionEliminarIP.eliminarTodosPddProblematiLzUpzUprPorIdProblematica(idProblematica);
    }

    @Override
    public PddProblematicaSubLocalDTO guardarPddProblematicaSubLocal(
            PddProblematicaSubLocalDTO pddProblematicaSubLocalDTO) throws SpddExceptions {
        PddProblematicaSubLocalDTO pddProblematicaSubLocalDTOAux = sessionConsultaIP.consultarPddProblematicaSubLocalPorIdProblematicaYidLsSublocalizacion(pddProblematicaSubLocalDTO.getIdProblematica(), pddProblematicaSubLocalDTO.getIdLsSublocalizacion());
        return pddProblematicaSubLocalDTOAux.getIdProblematicaSubLocal() == null ? sessionRegistroIP.guardarPddProblematicaSubLocal(pddProblematicaSubLocalDTO) : new PddProblematicaSubLocalDTO();
    }

    @Override
    public PddProblematiLzUpzUprDTO guardarPddProblematiLzUpzUpr(PddProblematiLzUpzUprDTO pddProblematiLzUpzUprDTO)
            throws SpddExceptions {
        PddProblematiLzUpzUprDTO pddProblematiLzUpzUprDTOAux = sessionConsultaIP.consultarPddProblematiLzUpzUprPorIdProblematicaSublocalYIdLsUprUpz(pddProblematiLzUpzUprDTO.getIdProblematicaSubLocal(), pddProblematiLzUpzUprDTO.getIdLsUprUpz());

        return pddProblematiLzUpzUprDTOAux.getIdProblematiLzUpzUpr() == null ? sessionRegistroIP.guardarPddProblematiLzUpzUpr(pddProblematiLzUpzUprDTO) : new PddProblematiLzUpzUprDTO();
    }

    @Override
    public GenericoDTO consultarTodosPddProblematiLzUpzUprPorIdProblematicaSublocal(Long idProblematicaSubLocal)
            throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPddProblematiLzUpzUprPorIdProblematicaSublocal(idProblematicaSubLocal);
    }

    @Override
    public GenericoDTO consultarPDDsOrdenadoxActivo(PddDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarPddOrdenadoPorActivo(peticion);
    }


    @Override
    public GenericoDTO consultarPdlsNew(PdlDTO peticion) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlNew(peticion);
    }

    @Override
    public GenericoDTO consultarMetasResultadoxPdd(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.consultarMetasResultadoxPdd(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO consultarMetasResultadoProducto(Long idMetar) throws SpddExceptions {
        return sessionConsultaIP.consultarMetasResultadoProducto(idMetar);
    }

    @Override
    public GenericoDTO consultarEntidadesMetaResultadoProducto(Long idMetap) throws SpddExceptions {
        return sessionConsultaIP.consultarEntidadesMetaResultadoProducto(idMetap);
    }

    @Override
    public GenericoDTO consultarSectoresMetaResultadoProducto(Long idMetap) throws SpddExceptions {
        return sessionConsultaIP.consultarSectoresMetaResultadoProducto(idMetap);
    }

    @Override
    public GenericoDTO obtenerProgramasGobiernoF01Ss() throws SpddExceptions {
        return sessionConsultaIP.obtenerProgramasGobiernoF01Ss();
    }

    @Override
    public GenericoDTO obtenerVersionesF01Ss(Long idPdg) throws SpddExceptions {
        return sessionConsultaIP.obtenerVersionesF01Ss(idPdg);
    }

    @Override
    public GenericoDTO obtenerNivelesF01Ss(Long idPdg) throws SpddExceptions {
        return sessionConsultaIP.obtenerNivelesF01Ss(idPdg);
    }

    @Override
    public GenericoDTO obtenerNivelesF0101Ss(Long idPdg) throws SpddExceptions {
        return sessionConsultaIP.obtenerNivelesF0101Ss(idPdg);
    }

    @Override
    public GenericoDTO obtenerComponentesF01Ss(String para) throws SpddExceptions {
        return sessionConsultaIP.obtenerComponentesF01Ss(para);
    }

    @Override
    public GenericoDTO obtenerSectoresF01Ss(Long idPdg) throws SpddExceptions {
        return sessionConsultaIP.obtenerSectoresF01Ss(idPdg);
    }

    @Override
    public GenericoDTO obtenerSectores(Long idPdg) throws SpddExceptions {
        return sessionConsultaIP.obtenerSectores(idPdg);
    }

    @Override
    public GenericoDTO obtenerPots07Ss() throws SpddExceptions {
        return sessionConsultaIP.obtenerPots07Ss();
    }

    @Override
    public GenericoDTO obtenerPdd04Ss(Long idPot) throws SpddExceptions {
        return sessionConsultaIP.obtenerPdd04Ss(idPot);
    }

    @Override
    public GenericoDTO obtenerEntidad04Ss(Long idPot) throws SpddExceptions {
        return sessionConsultaIP.obtenerEntidad04Ss(idPot);
    }

    @Override
    public GenericoDTO obtenerFechaCorte09Ss(String para) throws SpddExceptions {
        return sessionConsultaIP.obtenerFechaCorte09Ss(para);
    }

    @Override
    public GenericoDTO obtenerPddE20Ss(Long idPddS) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddE20Ss(idPddS);
    }

    @Override
    public GenericoDTO obtenerComponentes16Ss(String para) throws SpddExceptions {
        return sessionConsultaIP.obtenerComponentes16Ss(para);
    }

    @Override
    public GenericoDTO obtenerNivel1_19Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerNivel1_19Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerNivel2_19Ss(Long idNivel2) throws SpddExceptions {
        return sessionConsultaIP.obtenerNivel2_19Ss(idNivel2);
    }

    @Override
    public GenericoDTO obtenerNivel8_19Ss(Long idNivel8) throws SpddExceptions {
        return sessionConsultaIP.obtenerNivel8_19Ss(idNivel8);
    }

    @Override
    public GenericoDTO obtenerEntidades21Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerEntidades21Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerEntidades23Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerEntidades23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerTemas21Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerTemas21Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerSubtemas21Ss(String para) throws SpddExceptions {
        return sessionConsultaIP.obtenerSubtemas21Ss(para);
    }

    @Override
    public GenericoDTO obtenerUbicaciones21Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerUbicaciones21Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerVigencias22Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerVigencias22Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerNivel2_23Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerNivel2_23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerRegion23Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerRegion23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerOcad23Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerOcad23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerBpin23Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerBpin23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerProyect23Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerProyect23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerSector23Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerSector23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerIndicadores24Ss(Long idPdd) throws SpddExceptions {
        return sessionConsultaIP.obtenerIndicadores24Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerVigencias25Ss(Long idPdl) throws SpddExceptions {
        return sessionConsultaIP.obtenerVigencias25Ss(idPdl);
    }

    @Override
    public GenericoDTO obtenerNivel3_26Ss(Long idNivel2) throws SpddExceptions {
        return sessionConsultaIP.obtenerNivel3_26Ss(idNivel2);
    }

    @Override
    public GenericoDTO obtenerPddSaliente20Ss() throws SpddExceptions {
        return sessionConsultaIP.obtenerPddSaliente20Ss();
    }

    @Override
    public GenericoDTO obtenerPddEntrante20Ss(Long idPddS) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddEntrante20Ss(idPddS);
    }

    @Override
    public GenericoDTO obtenerEntidades20Ss(String para) throws SpddExceptions {
        return sessionConsultaIP.obtenerEntidades20Ss(para);
    }

    @Override
    public GenericoDTO insertarEntidadesTempSs(List<EntidadSeguridadDTO> entidades) throws SpddExceptions {
        return sessionConsultaIP.insertarEntidadesTempSs(entidades);
    }

    @Override
    public GenericoDTO eliminarEntidadesTempSs(String tabla) throws SpddExceptions {
        return sessionConsultaIP.eliminarEntidadesTempSs(tabla);
    }

    @Override
    public String cargarMetaPlan(Long id_pa_actividad, Long id_pa_ubicacion) throws SpddExceptions {
        return sessionConsultaIP.cargarMetaPlan(id_pa_actividad, id_pa_ubicacion);
    }

    @Override
    public GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigentePorEntidad(String codigoEntidad) throws SpddExceptions {
        return sessionConsultaIP.consultarTodosPotObraDeUltimoNivelDePotVigentePorEntidad(codigoEntidad);
    }

    @Override
    public GenericoDTO consultarObrasPotPorEntidad(String codigoEntidad) throws SpddExceptions {
        return sessionConsultaIP.consultarObrasPotPorEntidad(codigoEntidad);
    }

    @Override
    public PddDTO consultarPddAnterior() throws SpddExceptions {
        ReglaNegocioLsDTO regla = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO);
//		ArgumentoListaSimpleDTO argumento = sessionConsultarAFS
//				.consultarArgumentoListaSimplePorArgumentoYNombreListaSimple(
//						NHSPDDConstantes.ARGUMENTO_LS_PDD_ESTADO_VIGENTE, NHSPDDConstantes.LS_ESTADOS_PDD);
//		Long idEstadoVigente = argumento.getIdArgumento() != null ? argumento.getIdArgumento() : 0;
        Long idEstadoVigente = regla.getValor() != null ? regla.getValor() : 0;
        GenericoDTO genericoPDDVigenteDTO = sessionConsultaIP.consultarPddsPorEstado(idEstadoVigente);

        if (!genericoPDDVigenteDTO.getLstObjectsDTO().isEmpty()) {
            return ((PddDTO) genericoPDDVigenteDTO.getLstObjectsDTO().get(0));
        } else {
            return new PddDTO();
        }
    }

    @Override
    public PddMpIndicadorEntidadDTO consultarMpIndicadorEntidadPorMetaProdIndYEntidad(Long idMetaProdInd, String codigoEntidad) throws SpddExceptions {
        return sessionConsultaIP.consultarMpIndicadorEntidadPorMetaProdIndYEntidad(idMetaProdInd, codigoEntidad);
    }

    @Override
    public PddMpIndicadorDTO consultarPddMpIndicadorPorId(Long idMetaProdInd) throws SpddExceptions {
        return sessionConsultaIP.consultarPddMpIndicadorPorId(idMetaProdInd);
    }

    @Override
    public List<PddMetaProductoDTO> consultarMetasResultadoProductoPorNivelAtributoProposito(Long idAtributo) throws SpddExceptions {
        return sessionConsultaIP.consultarMetasResultadoProductoPorNivelAtributoProposito(idAtributo);
    }

    @Override
    public PddEntArmonizacionDTO consultarPddEntArmonizacionPorId(Long idEntArmoniza) throws SpddExceptions {
        return sessionConsultaIP.consultarPddEntArmonizacionPorId(idEntArmoniza);
    }

    @Override
    public List<PddMetaProductoSegDTO> obtenerPddMetaProductoSegPorIdMetaProIndicadorYPlanificacion(Long idIndMetaProducto, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaIP.obtenerPddMetaProductoSegPorIdMetaProIndicadorYPlanificacion(idIndMetaProducto, idPlanificacion);
    }

    @Override
    public List<PddMetaProductoDTO> consultarMetasResultadoProductoPorNivelAtributoPropositoDosNiveles(Long idAtributo) throws SpddExceptions {
        return sessionConsultaIP.consultarMetasResultadoProductoPorNivelAtributoPropositoDosNiveles(idAtributo);
    }

    @Override
    public List<PddPoliticaPublicaDTO> consultarPoliticaPublicaPorPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaIP.obtenerTodosPorPlandeDesarrollo(idPlanDesarrollo);
    }

    @Override
    public PddNivelAtributoDTO consultarPddNivelAtributoPorIdYPDD(Long idPlanDesarrollo, Long idNivel) throws SpddExceptions {
        return sessionConsultaIP.consultarPddNivelAtributoPorIdYPDD(idPlanDesarrollo, idNivel);
    }

    @Override
    public void eliminarPddMpAnualizar(Long idAnualizar) throws SpddExceptions {
        sessionEliminarIP.eliminarPddMpAnualizar(idAnualizar);
    }

    @Override
    public List<PdlDTO> consultarPdlPorIdLsEstadoPlanYCodigoEntidadDiferenteIdPdl(Long idEstadoVigente, String codigoEntidad, Long idPlanLocal) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlPorIdLsEstadoPlanYCodigoEntidadDiferenteIdPdl(idEstadoVigente, codigoEntidad, idPlanLocal);
    }

    @Override
    public PddArmonizacionProyDTO armonizacionContinuaPorProyectoEntidadYPDD(Long idPddSaliente, String codigoEntidad, Long codigoProyecto) throws SpddExceptions {
        return sessionConsultaIP.armonizacionContinuaPorProyectoEntidadYPDD(idPddSaliente, codigoEntidad, codigoProyecto);
    }

    @Override
    public PdlDTO consultarPdlPorIdNivelAtributo(Long idNivelAtributoPDL) throws SpddExceptions {
        return sessionConsultaIP.consultarPdlPorIdNivelAtributo(idNivelAtributoPDL);
    }

    @Override
    public List<PddMetaResultadoDTO> consultarMRCreadasPDL(Long idPlanLocal) throws SpddExceptions {
        return sessionConsultaIP.consultarMRCreadasPDL(idPlanLocal);
    }

    @Override
    public List<PddMrPdlDTO> consultarPddMrPdlCreadasPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        return sessionConsultaIP.consultarPddMrPdlCreadasPorIdMetaResultado(idMetaResultado);
    }

    @Override
    public boolean pddContieneLocalidad(Long idPlanDesarrollo, String codigoEntidad) throws SpddExceptions {
        return sessionConsultaIP.pddContieneLocalidad(idPlanDesarrollo, codigoEntidad);
    }

    @Override
    public void pasarEstructuraCompletaPddAPdl(Long idPdd, Long idPdl, Long numNiveles) throws SpddExceptions {
        sessionConsultaIP.pasarEstructuraCompletaPddAPdl(idPdd, idPdl, numNiveles);
    }

    @Override
    public PddDTO consultarPddPorIdMetaProducto(Long idMetaProducto) {
        return sessionConsultaIP.consultarPddPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public PddDTO consultarPddPoridAtributoPdl(Long idAtributo) {
        return sessionConsultaIP.consultarPddPoridAtributoPdl(idAtributo);
    }

    @Override
    public PddDTO consultarPddPoridAtributoPdd(Long idAtributo) {
        return sessionConsultaIP.consultarPddPoridAtributoPdd(idAtributo);
    }

    @Override
    public GenericoDTO consultarMetasResultadoxProyEstrategico(Long idAtributo, Long idPdd) {
        return sessionConsultaIP.consultarMetasResultadoxProyEstrategico(idAtributo, idPdd);
    }
}
