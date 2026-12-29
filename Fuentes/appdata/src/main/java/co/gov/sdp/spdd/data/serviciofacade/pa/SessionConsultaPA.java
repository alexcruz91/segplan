package co.gov.sdp.spdd.data.serviciofacade.pa;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.GenericSelectDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddServiceRepo;
import co.gov.sdp.spdd.data.model.pa.PaIndicador;
import co.gov.sdp.spdd.data.model.pa.*;
import co.gov.sdp.spdd.data.model.pa.historicas.*;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtaGrupoSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarioSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import co.gov.sdp.spdd.data.model.view.VLocalidadesEVW;
import co.gov.sdp.spdd.data.model.view.VPlanificacionesEntidad;
import co.gov.sdp.spdd.data.serviciofacade.afs.SessionConsultaAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase que representa el Facade para el servicio Consultar del modulo PA
 *
 * @author eleal@sumset.com
 * @version 1.0 17/06/2020
 */
@Component
public class SessionConsultaPA extends SessionPA implements Serializable {

    /**
     * Atributo de serialización
     */
    public SessionConsultaPA() {
        super();
    }

    @Autowired
    IPddServiceRepo pddServiceRepo;
    @Autowired
    SessionConsultaAFS sessionConsultarAFS;
    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;
    @Autowired
    ISessionFacadePA sessionFacadePA;

    /**
     * Metodo que permite obtener PaActividadAsociada relacionada a una actividad
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo PaActividadAsociada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaDTO consultarPaActividadAsociadaPorIdActividad(Long idActividad) throws SpddExceptions {
        PaActividadAsociada paActividadAsociada = paActividadAsociadaServiceRepo.obtenerPorIdActividad(idActividad);

        return paActividadAsociada != null
                ? paActividadAsociadaMapper.paActividadAsociadaEntityToDTO(paActividadAsociada)
                : new PaActividadAsociadaDTO();
    }

    /**
     * Metodo que permite consultar Pa Actividad Asociada Historico Por Ide
     *
     * @param idActividad            Long que representa el identificador de la actividad
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo pddProblematiLzUpzUprDTO con la informacion guradada
     */
    public PaActividadAsociadaHisDTO consultarPaActividadAsociadaHisPorIdActividadYPlanApertura(Long idActividad, Long idPlanAperturaAnterior) {
        PaActividadAsociadaHis paActividadAsociada = paActividadAsociadaHisServiceRepo.obtenerPorIdActividadYPlanApertura(idActividad, idPlanAperturaAnterior);

        return paActividadAsociada != null
                ? paActividadAsociadaHisMapper.paActividadAsociadaHisEntityToDTO(paActividadAsociada)
                : new PaActividadAsociadaHisDTO();
    }

    /**
     * Metodo que permite obtener todos los registos PaActUbiTransv por idSubtema
     *
     * @param idSubtema Long que representa el identificador de el subtema transversal
     * @return un objeto de tipo GenericDto que contiene la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiTransvPorIdSubtema(Long idSubtema) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiTransvDTO> listaPaActUbiTransvDTO = paActUbiTransvMapper
                .paActUbiTransvEntitiesToDTO(paActUbiTransvServiceRepo.obtenerTodosPorIdSubtema(idSubtema));

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiTransvDTO));
        return respuesta;
    }

    /**
     * Método que permite obtener todos los registros de PaActUbiDesagregacion por idPaUbicacion
     *
     * @param idPaUbicacion long identificador de la ubicación
     * @return un objeto de tipo GenericoDTO que contiene la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

//		List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacionDTO = paActUbiDesagregacionMapper
//				.paActUbiDesagregacionEntitiesToDTO(paActUbiDesagregacionServiceRepo
//						.obtenerTodosPaActUbiDesagregacionPorIdPaUbicacion(idPaUbicacion));
//
//		respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiDesagregacionDTO));
        return respuesta;
    }

    /**
     * Método que permite obtener todos los registros de PaActUbiEtario por idPaUbicacion
     *
     * @param idPaUbicacion long identificador de la ubicación
     * @return un objeto de tipo GenericoDTO que contiene la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtarioDTO> obtenerGrupoEtarioPorIdUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return paActUbiEtarioMapper
                .paActUbiEtarioEntitiesToDTO(paActUbiEtarioServiceRepo.obtenerGrupoEtarioPorIdUbicacion(idPaUbicacion));
    }

    /**
     * Método que permite obtener todos los registros de PaActUbicacion por idPaActividad
     *
     * @param idPaActividad long identificador de la ubicación
     * @return un objeto de tipo GenericoDTO que contiene la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerUbicacionAsocidaPorActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionDTO> listaPaActUbiDesagregacionDTO = paActUbicacionMapper.paActUbicacionEntitiesToDTO(
                paActUbicacionServiceRepo.obtenerUbicacionAsocidaPorActividad(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiDesagregacionDTO));
        return respuesta;
    }

    /**
     * Método que permite obtener el registro de PaActUbicacion por idPaUbicacion
     *
     * @param idPaUbicacion long identificador de la ubicación
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     */
    public PaActUbicacionDTO obtenerPaActUbicacionPorIdPaUbicacion(Long idPaUbicacion) {
        PaActUbicacionDTO paActUbicacionDTO = paActUbicacionMapper.paActUbicacionEntityToDTO(paActUbicacionServiceRepo.obtener(idPaUbicacion));
        paActUbicacionDTO.setTipoUbicacion(geoUbicacionPtActTxRepo.consultarNivelGeograficoUbicacion(idPaUbicacion));
        return paActUbicacionDTO;
    }

    /**
     * Método que obtiene las localidades de la vista V_LOCALIDADES_EVW
     *
     * @return una lista de localidades encontradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VLocalidadesEVW> obtenerLocalidadesEVW() throws SpddExceptions {
        return geoUbicacionPtActTxRepo.consultarLocalidadesEVW();
    }

    /**
     * Método que permite obtener todos los registros de PaActUbiEtarioAnual por idPaUbicacion
     *
     * @param idPaUbicacion long identificador de la ubicación
     * @return un objeto de tipo GenericoDTO que contiene la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtarioAnualDTO> obtenerAnualizacionPoblacionPorUbicacion(Long idPaUbicacion)
            throws SpddExceptions {
        return paActUbiEtarioAnualMapper.paActUbiEtarioAnualEntitiesToDTO(
                paActUbiEtarioAnualServiceRepo.obtenerAnualizacionPoblacionPorUbicacion(idPaUbicacion));
    }

    /**
     * Método que permite obtener todos los registros de PaActUbiEtGrAnualDTO por idPaUbicacion
     *
     * @param idPaUbicacion long identificador de la ubicación
     * @return un objeto de tipo GenericoDTO que contiene la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtGrAnualDTO> obtenerAnualidadGrupoPorUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return paActUbiEtGrAnualMapper.paActUbiEtGrAnualEntitiesToDTO(
                paActUbiEtGrAnualServiceRepo.obtenerAnualidadGrupoPorUbicacion(idPaUbicacion));
    }

    /**
     * Metodo que me permite obtener el PaActividadAsociada por idPaActividad
     *
     * @param idPaActividad long de Parametro por el cual se obtiene el PaActividadAsociada
     * @return PaActividadAsociada que se obtiene
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaDTO consultarPaActividadAsociadaPorIdPaActividad(Long idPaActividad)
            throws SpddExceptions {
        PaActividadAsociada paActividadAsociada = paActividadAsociadaServiceRepo.obtener(idPaActividad);

        return paActividadAsociada != null
                ? paActividadAsociadaMapper.paActividadAsociadaEntityToDTO(paActividadAsociada)
                : new PaActividadAsociadaDTO();
    }

    /**
     * Metodo que me permite consultar Todos Pa Act Ubicacion por Identificador Pa Actividad
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionDTO> listaPaActUbicacionDTO = paActUbicacionMapper
                .paActUbicacionEntitiesToDTO(paActUbicacionServiceRepo.obtenerTodosPorIdPaActividad(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
        return respuesta;
    }

    /**
     * Metodo que me permite consultar Todos Pa Act Ubicacion por identificador Pa Actividad Historico
     *
     * @param idPaActividad          Long que contiene un idPa de actividad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionHisDTO> listaPaActUbicacionDTO = paActUbicacionHisMapper
                .paActUbicacionHisEntitiesToDTO(paActUbicacionHisServiceRepo.obtenerTodosPorIdPaActividadHis(idPaActividad, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
        return respuesta;
    }

    /**
     * Metodo que me permite consultar Todos Pa Act Ubicacion por Identificador Pa Actividad Historico Validacion
     *
     * @param idPaActividad            Long que contiene un idPa de actividad para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividadHisValidacion(Long idPaActividad, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionHisDTO> listaPaActUbicacionDTO = paActUbicacionHisMapper
                .paActUbicacionHisEntitiesToDTO(paActUbicacionHisServiceRepo.obtenerTodosPorIdPaActividadHisValidacion(idPaActividad, idPlanValidacionAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener una PaActUbiDesagregacionDTO por su identificador
     *
     * @param idDesagrega Long identificador de la entidad
     * @return un objeto de tipo PaActUbiDesagregacionDTO que contiene la informacion correspondiente
     */
    public PaActUbiDesagregacionDTO obtenerPaActUbiDesagregacion(Long idDesagrega) {
        PaActUbiDesagregacion paActUbiDesagregacion = paActUbiDesagregacionServiceRepo.obtener(idDesagrega);

        return paActUbiDesagregacion != null
                ? paActUbiDesagregacionMapper.paActUbiDesagregacionEntityToDTO(paActUbiDesagregacion)
                : new PaActUbiDesagregacionDTO();
    }

    /**
     * Metodo que me valida si existe o no una PaProyInvAsociado por medio del codigo de proyecto de inversion, la
     * vigencia asociada y la version que esta asocaida en PA
     *
     * @param codigo  Long Codigo del proyecto de inversion
     * @param version Long Version asocaida a PA
     * @return un objeto de tipo PaProyInvAsociadoDTO con la informacion obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoDTO validarPaProyInvAsociadoPorVersionVigenciaYCodigo(Long codigo, Long version)
            throws SpddExceptions {
        PaProyInvAsociado paProyInvAsociado = paProyInvAsociadoServiceRepo.obtenerPorVersionVigenciaYCodigo(codigo,
                version);

        return paProyInvAsociado != null ? paProyInvAsociadoMapper.paProyInvAsociadoEntityToDTO(paProyInvAsociado)
                : new PaProyInvAsociadoDTO();
    }

    /**
     * Metodo que permite obtener una PaActUbiEtarioDTO por su identificador
     *
     * @param idUbiEtario Long identificador de la entidad
     * @return un objeto de tipo PaActUbiEtarioDTO con la informacion obtenida
     */
    public PaActUbiEtarioDTO obtenerGrupoEtarioUbicacion(Long idUbiEtario) {
        PaActUbiEtario paActUbiEtario = paActUbiEtarioServiceRepo.obtener(idUbiEtario);

        return paActUbiEtario != null ? paActUbiEtarioMapper.PaActUbiEtarioEntityToDTO(paActUbiEtario)
                : new PaActUbiEtarioDTO();
    }

    /**
     * Metodo que permite obtener todos PaActividadAsociada por idProyInversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion obtenida
     */
    public GenericoDTO obtenerTodosActividadAsociadaPorIdProyInversion(Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActividadAsociadaDTO> lista = paActividadAsociadaMapper.paActividadAsociadaEntitiesToDTO(
                paActividadAsociadaServiceRepo.obtenerTodosPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Anualizacion Grupo Etario por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnualDTO obtenerAnualizacionGrupoEtarioPorId(Long id) throws SpddExceptions {
        return paActUbiEtarioAnualMapper
                .paActUbiEtarioAnualEntityToDTO(paActUbiEtarioAnualServiceRepo.obtenerPorIdUbiEtario(id));
    }

    /**
     * Metodo que permite consultar Grupo Etario Anualizacion por Vigencia y Identificador Ubi Etario
     *
     * @param vigencia    Short que representa la vigencia para consulta
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnualDTO consultarGrupoEtarioAnualizacionPorVigenciaYIdUbiEtario(Short vigencia,
                                                                                          Long idUbiEtario) throws SpddExceptions {
        PaActUbiEtarioAnual paActUbiEtarioAnualDTO = paActUbiEtarioAnualServiceRepo
                .obtenerPorVigenciaYIdUbiEtario(vigencia, idUbiEtario);
        return paActUbiEtarioAnualDTO != null
                ? paActUbiEtarioAnualMapper.paActUbiEtarioAnualEntityToDTO(paActUbiEtarioAnualDTO)
                : new PaActUbiEtarioAnualDTO();
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Etario Grupo por Identificador Ubi Etario y Identificador Grupo Proy
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @param idGrupoProy Long que representa el identificador de la llave de unicidad referente a la tabla
     *                    BpProyInvGrupo
     * @return un objeto de tipo PaActUbiEtarioGrupoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioGrupoDTO obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(Long idUbiEtario,
                                                                                       Long idGrupoProy) throws SpddExceptions {

        PaActUbiEtarioGrupo paActUbiEtarioGrupo = paActUbiEtarioGrupoServiceRepo
                .obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(idUbiEtario, idGrupoProy);

        return paActUbiEtarioGrupo != null
                ? paActUbiEtarioGrupoMapper.paActUbiEtarioGrupoEntityToDTO(paActUbiEtarioGrupo)
                : new PaActUbiEtarioGrupoDTO();

    }

    /**
     * Metodo que permite validar Pa Act Ubi Etario Gr Anual por Identificador Etario Grupo y Vigencia
     *
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @param vigencia  Long que contiene la vigencia para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtGrAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtGrAnualDTO validarPaActUbiEtGrAnualPorIdEtGrupoYVigencia(Long idEtGrupo, Long vigencia)
            throws SpddExceptions {
        PaActUbiEtGrAnual paActUbiEtGrAnual = paActUbiEtGrAnualServiceRepo.obtenerPorIdEtGrupoYVigencia(idEtGrupo,
                vigencia);

        return paActUbiEtGrAnual != null ? paActUbiEtGrAnualMapper.paActUbiEtGrAnualEntityToDTO(paActUbiEtGrAnual)
                : new PaActUbiEtGrAnualDTO();
    }

    /**
     * Metodo que permite obtener una asociacion de un proyecto de inversion a plan de accion por medio del codigo de
     * proyecto, codigo de entidad, identificador del plan de desarrollo y la vigencia o año de sociacion
     *
     * @param codigoProyecto   Long que representa el codigo del proyecto de inversion
     * @param codigoEntidad    string que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el idenficador del proyecto de inversion
     * @return un objeto de tipo PaProyInvAsociado con la iformacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoDTO consultarProyectoInversionAsociado(Long codigoProyecto, String codigoEntidad,
                                                                   Long idPlanDesarrollo) throws SpddExceptions {
        PaProyInvAsociado paProyInvAsociado = paProyInvAsociadoServiceRepo
                .obtenerProyectoInversionAsociado(codigoProyecto, codigoEntidad, idPlanDesarrollo);

        return paProyInvAsociado != null ? paProyInvAsociadoMapper.paProyInvAsociadoEntityToDTO(paProyInvAsociado)
                : new PaProyInvAsociadoDTO();
    }

    /**
     * Metodo que permite filtrar por algun campo en especifico y paginar los registros de PaProyInvAsociado
     *
     * @param paProyInvAsociadoDTO objeto DTO de tipo PaProyInvAsociadoDTO que contiene la informacion para filtrar y
     *                             paginar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions Excepcion propia que puede ser lanzada
     */
    public GenericoDTO consultarTodosPaProyInvAsociadofiltrardo(PaProyInvAsociadoDTO paProyInvAsociadoDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (paProyInvAsociadoDTO.getTamanioPagina() == null || paProyInvAsociadoDTO.getPagina() == null) {
            paProyInvAsociadoDTO.setPagina(0);
            paProyInvAsociadoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(paProyInvAsociadoDTO.getPagina(),
                paProyInvAsociadoDTO.getTamanioPagina());
        FiltroDTO filtro = paProyInvAsociadoServiceRepo.filtrarPorCampo(paProyInvAsociadoDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaProyInvAsociado> listaPage = new PageImpl<>((List<PaProyInvAsociado>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(paProyInvAsociadoMapper.paProyInvAsociadoEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Etario Grupo por Identificador
     *
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioGrupoDTO con la informacion correspondiente
     */
    public PaActUbiEtarioGrupoDTO obtenerPaActUbiEtarioGrupoPorId(Long idEtGrupo) {
        PaActUbiEtarioGrupo respuesta = paActUbiEtarioGrupoServiceRepo.obtener(idEtGrupo);

        return respuesta != null ? paActUbiEtarioGrupoMapper.paActUbiEtarioGrupoEntityToDTO(respuesta)
                : new PaActUbiEtarioGrupoDTO();
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Seg Cond por Identificador Etario Grupo
     *
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerPaActUbiSegCondPorIdEtGrupo(Long idEtGrupo) {

        GenericoDTO respuesta = new GenericoDTO();

        List<PaActUbiSegCondDTO> lista = paActUbiSegCondMapper
                .paActUbiSegCondEntitiesToDTO(paActUbiSegCondServiceRepo.obtenerPorIdEtGrupo(idEtGrupo));

        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registos PaActUbiTransv por iduicacion
     *
     * @param idUbicacion Long que representa el identificador de el ubicacion transversal
     * @return un objeto de tipo GenericDTO que contiene la lista correspondiente
     * @throws SpddExceptions Excepcion propia que puede ser lanzada
     */
    public GenericoDTO consultarTodosPaActUbiTransvPorIdUbicacion(Long idUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        List<PaActUbiTransv> lista = paActUbiTransvServiceRepo.obtenerTodosPorIdUbicacion(idUbicacion);

        List<PaActUbiTransvDTO> listaPaActUbiTransvDTO = paActUbiTransvMapper.paActUbiTransvEntitiesToDTO(lista);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiTransvDTO));
        return respuesta;
    }

    /**
     * Metodo que se encarga de consultar todos por idPaActividad los Crp de actividad seguimiento
     * @param idPaActividad identificador de la actividad asocida
     * @return GenericoDTO que es utilizado para las listas
     * @throws SpddExceptions
     */
//	public GenericoDTO consultarTodosPorIdPaCrpActividadSeg(Long idPaActividad) throws SpddExceptions {
//		GenericoDTO respuesta = new GenericoDTO();
//
//		List<PaCrpActividadSegDTO> listaPaCrpActividadSegDTO = paCrpActividadSegMapper
//				.paCrpActividadSegEntitiesToDTO(paCrpActividadSegServiceRepo.obtenerTodosPorIdPaCrpActividadSeg(idPaActividad));
//
//		respuesta.setLstObjectsDTO(new ArrayList<>(listaPaCrpActividadSegDTO));
//		return respuesta;
//	}

    /**
     * Metodo que se permite obtener por Identificador Subtema y Indicador Ubi Trans
     *
     * @param idSubtema   long que representa el identificador de el subtema transversal
     * @param idUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo PaActUbiTransvDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiTransvDTO obtenerPorIdSubtemaYIdUbiTrans(Long idSubtema, Long idUbicacion) throws SpddExceptions {

        PaActUbiTransv respuesta = paActUbiTransvServiceRepo.obtenerPorIdSubtemaYIdUbiTrans(idSubtema, idUbicacion);

        return respuesta != null ? paActUbiTransvMapper.paActUbiTransvEntityToDTO(respuesta) : new PaActUbiTransvDTO();

    }

    /**
     * Metodo que se permite obtener Pa Act Ubi Transv por Identificador
     *
     * @param idUbiTransv long que que representa el identificador de la ubicacion transverrsal
     * @return un objeto de tipo PaActUbiTransvDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiTransvDTO obtenerPaActUbiTransvPorId(Long idUbiTransv) throws SpddExceptions {
        PaActUbiTransv respuesta = paActUbiTransvServiceRepo.obtenerPorId(idUbiTransv);

        return respuesta != null ? paActUbiTransvMapper.paActUbiTransvEntityToDTO(respuesta) : new PaActUbiTransvDTO();
    }

    /**
     * Metodo que se permite obtener por Proyecto Pot Instr
     *
     * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
     * @return un objeto de tipo PaActUbiPotObraInstrDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraInstrDTO otenerPorProyectoPotInstr(Long idProyectoInstrumento) throws SpddExceptions {

        PaActUbiPotObraInstr respuesta = paActUbiPotObraInstrServiceRepo
                .obtenerPorIdProyectoInstrumento(idProyectoInstrumento);

        return respuesta != null ? paActUbiPotObraInstrMapper.paActUbiObraPotInstrEntityToDTO(respuesta)
                : new PaActUbiPotObraInstrDTO();

    }

    /**
     * Metodo que se permite consultar Pa Act Ubi Pot Obra por Identificador Nivel
     *
     * @param idNivel Long que contiene el id Nivel para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaActUbiPotObraPorIdNivel(Long idNivel) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        List<PaActUbiPotObra> lista = (List<PaActUbiPotObra>) paActUbiPotObraServiceRepo.obtenerPorIdNivel(idNivel);

        List<PaActUbiPotObraDTO> listaPaActUbiPotObraDTO = paActUbiPotObraMapper.paActUbiPotObraEntitiesToDTO(lista);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiPotObraDTO));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiEquipamento por idUbicación
     *
     * @param idUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEquipamentoPorIdUbicacion(Long idUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEquipamentoDTO> lista = paActUbiEquipamentoMapper.paActUbiEquipamentoEntitiesToDTO(
                iPaActUbiEquipamentoServiceRepo.obtenerTodosPaActUbiEquipamentoPorIdUbicacion(idUbicacion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiPolitica por idUbicación
     *
     * @param idUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     */
    public GenericoDTO obtenerTodosPaActUbiPoliticaPorIdUbicacion(Long idUbicacion) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPoliticaDTO> lista = paActUbiPoliticaMapper.paActUbiPoliticaEntitiesToDTO(
                iPaActUbiPoliticaServiceRepo.obtenerTodosPaActUbiPoliticaPorIdUbicacion(idUbicacion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los PaActUbiPotObra por idPaUbicacio
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPiObraPot   Long que representa el primary key de la relación entre la obra POT y el proyecto de
     *                      inversión
     * @return un objeto de tipo PaActUbiPotObraDTO que contiene la informacion correspondiente
     */
    public PaActUbiPotObraDTO otenerPorUbicacionPot(Long idPaUbicacion, Long idPiObraPot) {

        PaActUbiPotObra respuesta = paActUbiPotObraServiceRepo.obtenerPorIdPaUbicacion(idPaUbicacion, idPiObraPot);

        return respuesta != null ? paActUbiPotObraMapper.paActUbiPotObraEntityToDTO(respuesta)
                : new PaActUbiPotObraDTO();
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Politica por Identificador Proy Politica y Identificador Pa Ubicacion
     *
     * @param idProyPolitica Long que representa el identificador del proyecto
     * @param idPaUbicacion  Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return un objeto de tipo PaActUbiPoliticaDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoliticaDTO consultarPaActUbiPoliticaPorIdProyPoliticaYIdPaUbicacion(Long idProyPolitica,
                                                                                        Long idPaUbicacion) throws SpddExceptions {
        PaActUbiPolitica paActUbiPolitica = iPaActUbiPoliticaServiceRepo
                .obtenerPorIdProyPoliticaYIdPaUbicacion(idProyPolitica, idPaUbicacion);

        return paActUbiPolitica != null ? paActUbiPoliticaMapper.paActUbiPoliticaEntityToDTO(paActUbiPolitica)
                : new PaActUbiPoliticaDTO();
    }

    /**
     * Metodo que permite obtener el PaActUbiPotObraDTO por idPaUbicacion
     *
     * @param idPaUbicacion Long identificador de la ubicación
     * @return un objeto PaActUbiPotObraDTO necesario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPotObraDTO> consulta = paActUbiPotObraMapper
                .paActUbiPotObraEntitiesToDTO(paActUbiPotObraServiceRepo.obtenerPorIdPaActUbicacion(idPaUbicacion));
        respuesta.setLstObjectsDTO(new ArrayList<>(consulta));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los Proyecto de inversión por codigoEntidad y idPdd y que esten en estado
     * registrado
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     */
    public GenericoDTO obtenerTodosBpProyectoInversionPorCodigoEntidadYIdPdd(String codigoEntidad,
                                                                             Long idPlanDesarrollo) {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyectoInversionDTO> lista = bpProyectoInversionMapper
                .bpProyectosInversionEntitiesToDTO(iBpProyectoInversionServiceRepo
                        .obtenerTodosBpProyectoInversionPorCodigoEntidadYIdPdd(codigoEntidad, idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;

    }

    /**
     * Metodo que permite obtener Pa Act Ubi Pot Obra por Identificador
     *
     * @param idUbiObra Long que representa el identificador de la ubicacion de la obra
     * @return un objeto de tipo PaActUbiPotObraDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraDTO obtenerPaActUbiPotObraPorId(Long idUbiObra) throws SpddExceptions {
        PaActUbiPotObraDTO respuesta = paActUbiPotObraMapper
                .paActUbiPotObraEntityToDTO(paActUbiPotObraServiceRepo.obtener(idUbiObra));

        return respuesta != null ? respuesta : new PaActUbiPotObraDTO();
    }

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener una lista de quipamento por sector
     *
     * @param sector Long que representa el sector por el cual se quiere filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosEquipamentoPorSector(Long sector) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<EquipamientoDTO> lista = equipamientoMapper
                .equipamientoEntitiesToDTO(iEquipamientoServiceRepo.obtenerTodosEquipamentoPorSector(sector));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaActUbiEquipamento, la relación entre equipamento y ubicación, por su id
     *
     * @param idUbiEquip Long que representa el identificador del equipamento
     * @return un objeto de tipo PaActUbiEquipamentoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEquipamentoDTO obtenerPaActUbiEquipamentoPorId(Long idUbiEquip) throws SpddExceptions {
        return paActUbiEquipamentoMapper
                .paActUbiEquipamentoEntityToDTO(iPaActUbiEquipamentoServiceRepo.obtener(idUbiEquip));
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Politica
     *
     * @param idPaActUbiPolitica Long que representa el identificador de la politica pública
     * @return un objeto de tipo PaActUbiPoliticaDTO que contiene la informacion correspondiente
     */
    public PaActUbiPoliticaDTO obtenerPaActUbiPolitica(Long idPaActUbiPolitica) {
        PaActUbiPolitica politica = iPaActUbiPoliticaServiceRepo.obtener(idPaActUbiPolitica);

        return politica != null ? paActUbiPoliticaMapper.paActUbiPoliticaEntityToDTO(politica)
                : new PaActUbiPoliticaDTO();
    }

    /**
     * Metodo que permite obtener por Vigencia Origen
     *
     * @param vigencia Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO  que contiene la informacion correspondiente
     */
    public GenericoDTO obtenerPorVigenciaOrigen(Long vigencia) {
        GenericoDTO respuesta = new GenericoDTO();
//		List<PaActUbiDesagregacionDTO> lista = paActUbiDesagregacionMapper.paActUbiDesagregacionEntitiesToDTO(
//				paActUbiDesagregacionServiceRepo.obtenerPorVigenciaOrigen(vigencia));
//		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Pa Ubi Trans por Filtro
     *
     * @param peticion objeto de tipo PaActUbiTransvDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO  que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaUbiTransPorFiltro(PaActUbiTransvDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = paActUbiTransvServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaActUbiTransv> listaPage = new PageImpl<>((List<PaActUbiTransv>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(paActUbiTransvMapper.paActUbiTransvEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualiza por idPaIndicador
     *
     * @param idPaIndicador Long que representa el identificador un PaIndicador
     * @return un objeto de tipo GenericoDTO  que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorAnualizaDTO> lista = paIndicadorAnualizaMapper.paIndicadorAnualizaEntitiesToDTO(
                ipaIndicadorAnualizaServiceRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualiza por idPaIndicador con base en la nueva tabla para
     * Seguimiento
     *
     * @param idPaIndicador Long que representa el identificador un PaIndicador
     * @return un objeto de tipo GenericoDTO  que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segpla
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(Long idPaIndicador) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorAnualizaSegDTO> lista = paIndicadorAnualizaSegMapper.paIndicadorAnualizaSegEntitiesToDTO(
                ipaIndicadorAnualizaServiceRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(idPaIndicador));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Planificacion por Identificador Plan Desarrollo
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO  que contiene la informacion correspondiente
     */
    public GenericoDTO consultarTodosPlanificacionPorIdPlanDesarrollo(Long idPlanDesarrollo) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanificacionDTO> lista = paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(
                iPaAfsPlanificacionServiceRepo.consultarTodosPlanificacionPorIdPlanDesarrollo(idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Planificacion por Vigencia
     *
     * @param vigencia        Long que contiene la vigencia para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO  que contiene la informacion correspondiente
     */
    public PaAfsPlanAperturaDTO consultarPlanificacionPorVigencia(Long vigencia, Long idPlanificacion) {

        PaAfsPlanApertura respuesta = paAfsPlanAperturaServiceRepo.obtenerPorVigencia(vigencia, idPlanificacion);

        return respuesta != null ? paAfsPlanAperturaMapper.paAfsPlanAperturaEntityToDTO(respuesta)
                : new PaAfsPlanAperturaDTO();
    }

    /**
     * Metodo que permite obtener Ponderacion De Tareas por Proyecto Inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo GenericoDTO  que contiene la informacion correspondiente
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversion(Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaDTO> lista = paCronogramaTareaMapper.paCronogramaTareaEntitiesToDTO(
                iPaCronogramaTareaServiceRepo.obtenerPonderacionDeTareasPorProyectoInversion(idProyInversion));
        for (PaCronogramaTareaDTO tarea : lista) {
            tarea.setTieneProgramacion(!paCronogramaProgramaServiceRepo.obtenerTodosPorIdTarea(tarea.getIdTarea()).isEmpty());
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar la ponderacion de tareas de un proyecto de inversion con la nueva tabla de
     * seguimiento
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo GenericoDTO  que contiene la informacion correspondiente
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionSeguimiento(Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaSegDTO> lista = paCronogramaTareaSegMapper.paCronogramaTareaSegEntitiesToDTO(
                iPaCronogramaTareaServiceRepo.obtenerPonderacionDeTareasPorProyectoInversionSeguimiento(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un paIndicador por su id
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @return un objeto de tipo PaIndicadorDTO  que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorDTO obtenerPaIndicadorPorId(Long idPaIndicador) throws SpddExceptions {
        return paIndicadorMapper.paIndicadorEntityToDTO(iPaIndicadorServiceRepo.obtener(idPaIndicador));

    }

    /**
     * Metodo que permite obtener todos Pa Indicador por Identificador Mp Ind Entidad
     *
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @return un objeto de tipo GenericoDTO  que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdMpIndEntidad(Long IdMpIndEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorDTO> lista = paIndicadorMapper.paIndicadorEntitiesToDTO(
                iPaIndicadorServiceRepo.obtenerTodosPaIndicadorPorIdMpIndEntidad(IdMpIndEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos PaIndSeguimiento por idPaIndicador
     *
     * @param idPaIndicador Long que representa el identificador un PaIndicador
     * @return un objeto de tipo GenericoDTO  que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicador(Long idPaIndicador) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndSeguimientoDTO> lista = paIndSeguimientoMapper.paIndSeguimientoEntitiesToDTO(
                iPaIndSeguimientoServiceRepo.obtenerTodosPaIndSeguimientoPorIdPaIndicador(idPaIndicador));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaIndSeguimiento por idMpIndicador
     *
     * @param idMpIndicador Long que contiene el id del indicador del producto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdMpIndicador(Long idMpIndicador) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndSeguimientoDTO> lista = paIndSeguimientoMapper.paIndSeguimientoEntitiesToDTO(
                iPaIndSeguimientoServiceRepo.obtenerTodosPaIndSeguimientoPorIdMpIndicador(idMpIndicador));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Pa Ind Seguimiento por Identificador Mp Indicador Fecha
     *
     * @param idMpIndicador   Long que contiene el id del indicador del producto para filtrar la consulta
     * @param idPlanificacion Long que contiene la idPlanificacion
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdMpIndicadorFecha(Long idMpIndicador, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndSeguimientoDTO> lista = paIndSeguimientoMapper.paIndSeguimientoEntitiesToDTO(
                iPaIndSeguimientoServiceRepo.obtenerTodosPaIndSeguimientoPorIdMpIndicadorFecha(idMpIndicador, idPlanificacion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaIndSeguimiento por su id
     *
     * @param idSegInd Long que contiene el id de seguimiento indicador para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndSeguimientoDTO obtenerPaIndSeguimientoPorId(Long idSegInd) throws SpddExceptions {
        return paIndSeguimientoMapper.paIndSeguimientoEntityToDTO(iPaIndSeguimientoServiceRepo.obtener(idSegInd));
    }

    /**
     * Metodo que permite obtener una lista de PaAfsPlanificacion por idPdd y idLsProceso
     *
     * @param idPdd       Long que representa el identificador del plan de desarrollo
     * @param idLsProceso Long que contiene el  id ls del proceso para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(Long idPdd, Long idLsProceso)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanificacionDTO> lista = paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(
                iPaAfsPlanificacionServiceRepo.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(idPdd, idLsProceso));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener el proyecto asociado a plan de acción por medio de su identificador
     *
     * @param idPaProyInv Long que representa el identificador del proyecto asociado
     * @return un objeto de tipo PaProyInvAsociadoDTO con la información correspondiente
     */
    public PaProyInvAsociadoDTO obtenerPaProyInvAsociadoPorId(Long idPaProyInv) {
        PaProyInvAsociadoDTO respuesta = paProyInvAsociadoMapper
                .paProyInvAsociadoEntityToDTO(paProyInvAsociadoServiceRepo.obtener(idPaProyInv));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idMetaProducto
     *
     * @param idMetaProducto Long que representa el id del meta producto
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndSeguimientoDTO> lista = paIndSeguimientoMapper.paIndSeguimientoEntitiesToDTO(
                iPaIndSeguimientoServiceRepo.obtenerTodosPaIndSeguimientoPorIdMetaProducto(idMetaProducto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiPotObraInstr por idProyectoInstrumento
     *
     * @param idProyectoInstrumento Long de identificacion del proyecto instrumento
     * @return registro asociado al id del proyecto instrumento
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrPorIdProyectoInstrumento(Long idProyectoInstrumento)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPotObraInstrDTO> lista = paActUbiPotObraInstrMapper.paActUbiPotObraInstrEntitiesToDTO(
                paActUbiPotObraInstrServiceRepo.obtenerTodosPorIdProyectoInstrumento(idProyectoInstrumento));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiEtarioAnual por idUbiEtario
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtarioAnualDTO> lista = paActUbiEtarioAnualMapper.paActUbiEtarioAnualEntitiesToDTO(
                paActUbiEtarioAnualServiceRepo.obtenerPaActUbiEtarioAnualPorIdUbiEtario(idUbiEtario));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiPotObraInstr filtrados
     *
     * @param peticion objeto de tipo PaActUbiPotObraInstrDTO con la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con los resultados correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrFiltrado(PaActUbiPotObraInstrDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = paActUbiPotObraInstrServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaActUbiPotObraInstr> listaPage = new PageImpl<>(
                (List<PaActUbiPotObraInstr>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(paActUbiPotObraInstrMapper.paActUbiPotObraInstrEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite obtener una actividad asociada al plan de acción por el idPaActividad para la consulta del
     * visor geográfico
     *
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @return un objeto de tipo PaActividadAsociadaGeoDTO con el resultado correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaGeoDTO obtenerActividadAsociadaPorIdActividad(Long idPaActividad) throws SpddExceptions {

        PaActividadAsociadaGeoDTO paActividadAsociadaGeoDTO = new PaActividadAsociadaGeoDTO();

        PaActividadAsociada paActividadAsociada = paActividadAsociadaServiceRepo
                .obtenerActividadAsociadaPorId(idPaActividad);

        // AJUSTE Realizado Por: RCOSTA; Caso: 22879
        if (paActividadAsociada != null) {
            String nombreActividad = paActividadAsociada.getIdActividad().getProceso() + " " +
                    paActividadAsociada.getIdActividad().getMagnitud() + " " +
                    paActividadAsociada.getIdActividad().getIdLsUnidadMedida().getResultado() + " " +
                    paActividadAsociada.getIdActividad().getDescripcion();

            paActividadAsociadaGeoDTO = paActividadAsociadaGeoMapper.paActividadAsociadaEntityToDTO(paActividadAsociada);
            paActividadAsociadaGeoDTO.setNombreActividad(nombreActividad);
        }

        return paActividadAsociadaGeoDTO;
    }

    /**
     * Metodo que permite consultar todas las temáticas existentes en la base de datos
     *
     * @return un objeto de tipo GenericoDTO con el resultado correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodasLasTematicasGeo() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GeoTematicTxDTO> lista = geoTematicTxMapper.geoTematicTxEntitiesToDTO(paGeoTematicTxRepo.obtenerTodos());
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener PaActUbiEtarioGrupo por idUbiEtario
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con el resultado correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtarioGrupoDTO> lista = paActUbiEtarioGrupoMapper.paActUbiEtarioGrupoEntitiesToDTO(
                paActUbiEtarioGrupoServiceRepo.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(idUbiEtario));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener PaActUbiEtGrAnual por idEtGrupo
     *
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con el resultado correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(Long idEtGrupo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtGrAnualDTO> lista = paActUbiEtGrAnualMapper.paActUbiEtGrAnualEntitiesToDTO(
                paActUbiEtGrAnualServiceRepo.obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(idEtGrupo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todas las Ubicaciones con Info Geo por Identificador Actividad
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con el resultado correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodasLasUbicacionesConInfoGeoPorIdActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionDTO> listaPaActUbicacionDTO = paActUbicacionMapper
                .paActUbicacionEntitiesToDTO(paActUbicacionServiceRepo.obtenerTodosPorIdPaActividad(idPaActividad));
        if (listaPaActUbicacionDTO != null && listaPaActUbicacionDTO.size() > 0) {

            List<PaActUbicacionDTO> listPaActUbicacionDTO = new ArrayList<PaActUbicacionDTO>();
            for (PaActUbicacionDTO paActUbicacionDTO : listaPaActUbicacionDTO) {
                paActUbicacionDTO = obtenerAsociacionGEOUbicacion(paActUbicacionDTO);
                listPaActUbicacionDTO.add(paActUbicacionDTO);
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(listPaActUbicacionDTO));
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener Plan Apertura por Planificacion
     *
     * @param idPlanificacion Long que representa el id de la planificacion
     * @return un objeto de tipo GenericoDTO con el resultado correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPlanAperturaPorPlanificacion(Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanApertura> listaPaAfsPlanApertura = paAfsPlanAperturaServiceRepo
                .obtenerPorPlanificacion(idPlanificacion);
        List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = paAfsPlanAperturaMapper
                .paAfsPlanAperturaEntitiesToDTO(listaPaAfsPlanApertura);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaAfsPlanAperturaDto));
        return respuesta;
    }

    /**
     * Metodo que me filtra los objetos de PaAfsPlanificacion por alguno de sus campos
     *
     * @param paAfsPlanificacionDTO objeto de tipo PaAfsPlanificacionDTO que contiene la informacion para filtrar la
     *                              consulta
     * @return un objeto de tipo GenericoDTO con el resultado correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     * @throws ParseException excepción de conversión de fechas
     */
    public GenericoDTO consultarTodosPaAfsPlanificacionfiltrardo(PaAfsPlanificacionDTO paAfsPlanificacionDTO)
            throws SpddExceptions, ParseException {
        GenericoDTO respuesta = new GenericoDTO();
        if (paAfsPlanificacionDTO.getTamanioPagina() == null || paAfsPlanificacionDTO.getPagina() == null) {
            paAfsPlanificacionDTO.setPagina(0);
            paAfsPlanificacionDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(paAfsPlanificacionDTO.getPagina(),
                paAfsPlanificacionDTO.getTamanioPagina());
        FiltroDTO filtro = iPaAfsPlanificacionServiceRepo.obtenerPorFiltro(paAfsPlanificacionDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PaAfsPlanificacion> listaPage = new PageImpl<>((List<PaAfsPlanificacion>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Pa Afs Plan Validacion
     *
     * @return un objeto de tipo GenericoDTO con el resultado correspondiente
     */
    public GenericoDTO consultarTodosPaAfsPlanValidacion() {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanValidacion> listaPlanValidacion = iPaAfsPlanValidacionServiceRepo.obtenerTodos();
        respuesta.setLstObjectsDTO(
                new ArrayList<>(paAfsPlanValidacionMapper.paAfsPlanValidacionEntitiesToDTO(listaPlanValidacion)));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Proyecto Inversion Asociado por Identificador Proy Inv
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo PaProyInvAsociadoDTO con el resultado correspondiente
     */
    public PaProyInvAsociadoDTO obtenerProyectoInversionAsociadoPorIdProyInv(Long idProyInversion) {
        PaProyInvAsociadoDTO respuesta = paProyInvAsociadoMapper.paProyInvAsociadoEntityToDTO(
                paProyInvAsociadoServiceRepo.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInversion));
        return respuesta != null ? respuesta : new PaProyInvAsociadoDTO();
    }

    /**
     * Metodo que permite obtener un PaActUbiPotObraInstr por idUbiObra y por idProyectoInstrumento
     *
     * @param idUbiObra             Long identificacion de la ubicacion de la obra
     * @param idProyectoInstrumento Long identificador del proyecto instrumento
     * @return un objeto de tipo PaActUbiPotObraInstrDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraInstrDTO obtenerPaActUbiPotObraInstrPorIdUbiObraYidProyInstrumento(Long idUbiObra,
                                                                                             Long idProyectoInstrumento) throws SpddExceptions {
        PaActUbiPotObraInstrDTO respuesta = paActUbiPotObraInstrMapper
                .paActUbiObraPotInstrEntityToDTO(paActUbiPotObraInstrServiceRepo
                        .obtenerPorIdUbiObraYidProyInstrumento(idUbiObra, idProyectoInstrumento));

        return respuesta != null ? respuesta : new PaActUbiPotObraInstrDTO();
    }

    /**
     * Metodo que permite obtener Actividad Asociada Filtro
     *
     * @param peticion objeto de tipo PaActividadAsociadaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion requerida
     */
    public PaActividadAsociadaDTO obtenerActividadAsociadaFiltro(PaActividadAsociadaDTO peticion) {
        PaActividadAsociadaDTO respuesta = paActividadAsociadaMapper
                .paActividadAsociadaEntityToDTO(paActividadAsociadaServiceRepo
                        .obtenerPorIdActividadFiltro(peticion.getIdActividad(), peticion.getDescripcion()));
        return respuesta != null ? respuesta : new PaActividadAsociadaDTO();
    }

    /**
     * Metodo que permite obtener Pa Afs Plan Validacion por Identificador
     *
     * @param idValidacion Long que contiene el id de la validacion para filtrar la consulta
     * @return un objeto de tipo PaAfsPlanValidacionDTO con la informacion requerida
     */
    public PaAfsPlanValidacionDTO obtenerPaAfsPlanValidacionPorId(Long idValidacion) {
        return paAfsPlanValidacionMapper
                .paAfsPlanValidacionEntityToDTO(iPaAfsPlanValidacionServiceRepo.obtener(idValidacion));

    }

    /**
     * Metodo que permite obtener Pa Act Ubi Pot Obra Instr por Identificador
     *
     * @param idPotInstr Long que representa el identificador del instrumento
     * @return un objeto de tipo PaActUbiPotObraInstrDTO con la informacion requerida
     */
    public PaActUbiPotObraInstrDTO obtenerPaActUbiPotObraInstrPorId(Long idPotInstr) {
        return paActUbiPotObraInstrMapper
                .paActUbiObraPotInstrEntityToDTO(paActUbiPotObraInstrServiceRepo.obtener(idPotInstr));
    }

    /**
     * Metodo que permite obtener un PaActUbiEtarioAnual por id
     *
     * @param idEtAnual Long que representa el identificador Et Anual
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnualDTO obtenerPaActUbiEtarioAnualPorId(Long idEtAnual) throws SpddExceptions {
        return paActUbiEtarioAnualMapper
                .paActUbiEtarioAnualEntityToDTO(paActUbiEtarioAnualServiceRepo.obtener(idEtAnual));
    }

    /**
     * Metodo que permite obtener una lista de PaActUbicacionDTO por medio de la actividad asociada y dirección
     *
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @param direccion     String que representa la dirección por la cual se quiere consultar la ubicación
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaActUnicacionPorIdActividadyDireccion(Long idPaActividad, String direccion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionDTO> lista = paActUbicacionMapper.paActUbicacionEntitiesToDTO(
                paActUbicacionServiceRepo.obtenerPorIdActividadyDireccion(idPaActividad, direccion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo para obtener ponderacion de tareas por proyecto de inversion y vigencia
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @param vigencia        Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(Long idProyInversion, Long vigencia)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaDTO> lista = paCronogramaTareaMapper
                .paCronogramaTareaEntitiesToDTO(iPaCronogramaTareaServiceRepo
                        .obtenerPonderacionDeTareasPorProyectoInversionVigencia(idProyInversion, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo para obtener ponderacion de tareas por poryecto de inversion y vigencia con la nueva tabla de seguimiento
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(Long idProyInversion, Long vigencia) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaSegDTO> lista = paCronogramaTareaSegMapper
                .paCronogramaTareaSegEntitiesToDTO(iPaCronogramaTareaServiceRepo
                        .obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(idProyInversion, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo para obtener la ponderacion de tareas no desagregar
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia
     * @param idTipoTarea     Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea,
                                                            Long idLsEstadoTarea) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaDTO> lista = paCronogramaTareaMapper
                .paCronogramaTareaEntitiesToDTO(iPaCronogramaTareaServiceRepo
                        .obtenerPonderacionDeTareasDesagregar(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite la consulta de todas las tareas cuyo tipo sea desagregar en las nuevas tablas de Seguimiento
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia
     * @param idTipoTarea     Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea Id estado tarea a filtrar
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     */
    public GenericoDTO obtenerPonderacionDeTareasDesagregarSeguimiento(
            Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaSegDTO> lista = paCronogramaTareaSegMapper
                .paCronogramaTareaSegEntitiesToDTO(iPaCronogramaTareaServiceRepo
                        .obtenerPonderacionDeTareasDesagregarSeguimiento(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar un PaActUbiEquipamentoDTO por medio del identificador del equipamento y el
     * identificador de la ubicación
     *
     * @param idUbicacion   Long que representa el id de la ubicación
     * @param idEquipamento Long que representa el id del equipamento
     * @return un objeto de tipo PaActUbiEquipamentoDTO con la información correspondiente o un objeto vacío en caso
     * contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEquipamentoDTO obtenerPaActUbiEquipamentoDTOPorIdEquipamentoEIdUbicacion(Long idUbicacion,
                                                                                            Long idEquipamento) throws SpddExceptions {
        PaActUbiEquipamentoDTO respuesta = paActUbiEquipamentoMapper.paActUbiEquipamentoEntityToDTO(
                iPaActUbiEquipamentoServiceRepo.consultarPorIdEquipamentoEIdUbicacion(idUbicacion, idEquipamento));
        return respuesta != null ? respuesta : new PaActUbiEquipamentoDTO();
    }

    /**
     * Metodo que permite consultar PaAfsPlanValidacionDTO a partir de una planificacion y un codigo entidad
     *
     * @param idPlanificacion Long que representa el id de la planificacion
     * @param codigoEntidad   String que representa el codigo de la entidad
     * @return un objeto de tipo PaAfsPlanValidacionDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanValidacionDTO obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion,
                                                                                         String codigoEntidad) throws SpddExceptions {
        PaAfsPlanValidacion paAfsPlanValidacion = iPaAfsPlanValidacionServiceRepo
                .obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(idPlanificacion, codigoEntidad);

        return paAfsPlanValidacion != null
                ? paAfsPlanValidacionMapper.paAfsPlanValidacionEntityToDTO(paAfsPlanValidacion)
                : new PaAfsPlanValidacionDTO();
    }

    /**
     * Metodo que permite obtener Version Pa Afs Validacion por Codigo Entidad y Identificador Planificacion
     *
     * @param idPlanificacion Long que representa el id de la planificacion
     * @param codigoEntidad   String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerVersionPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion, String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanValidacionDTO> lista = paAfsPlanValidacionMapper.paAfsPlanValidacionEntitiesToDTO(iPaAfsPlanValidacionServiceRepo.
                obtenerVersionPaAfsValidacionPorCodigoEntidadYIdPlanificacion(idPlanificacion, codigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<Object>(lista));
        return respuesta;
    }

    /**
     * Método que me permite consultar las planificaciones de manera ordenada descendentemente por le campo consecutivo
     *
     * @return Un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanificacionDTO> lista = paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(
                iPaAfsPlanificacionServiceRepo.obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc());
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Método que permite consultar PaActubiDesagregacioinDTO por medio del id Ubicacion y por medio de la vigencia
     *
     * @param idPaUbicacion Long que corresponde al identificador de la ubicación del módulo de PA
     * @param vigOrigen     Long que corresponde al anio que esta junto al plan de desarrollo
     * @return un objeto tipo lista con la informacion de ese DTO
     * @throws SpddExceptions excepcion general de Segplan
     */

    public GenericoDTO obtenerDesagregacionSeguimientoPorIdUbicacionYPorVigenciaOrigen(Long idPaUbicacion, Long vigOrigen)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacSegDTO> lista = paActUbiDesagregacSegMapper
                .paActUbiDesagregacionSegEntitiesToDTO(iPaActUbiDesagregacionServiceRepo
                        .obtenerDesagregacionPorIdUbicacionYPorVigenciaOrigen(idPaUbicacion, vigOrigen));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Método que obtiene los registros de seguimiento poblacion asociados a una ubicacion
     *
     * @param idPaUbicacion Lon que representa el identificador ubicacion a filtrar
     * @return Un objeto tipo lista con la informacion de ese DTO
     * @throws SpddExceptions excepcion general de segplan
     */
    public List<PaActUbiDesagAnuaSegDTO> obtenerDesagAnuaSegPorUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return paActUbiDesagAnuaSegMapper
                .paActUbiDesagregaAnuaSegEntitiesToDTO(iPaActUbiDesagregacionServiceRepo.obtenerDesagAnuaSegPorUbicacion(idPaUbicacion));
    }

    /**
     * Método que permite obtener una lista de PaAfsPlanificacion por idPdd, idLsTipoPlan y idLsProceso
     *
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @param idLsTipoPlan     long que contien el id ls del tipo de plan
     * @param idLsProceso      Long contiene el idLsProceso para filtrar la consulta
     * @param vigencia         Long que represnta el año de asociacion
     * @return Un objeto tipo GenericoDTO con la informacion obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(Long idPlanDesarrollo,
                                                                                 Long idLsTipoPlan, Long idLsProceso, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (vigencia != null) {
            List<PaAfsPlanificacionDTO> lista = paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(
                    iPaAfsPlanificacionServiceRepo.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(
                            idPlanDesarrollo, idLsTipoPlan, idLsProceso, vigencia));
            respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        } else {
            List<PaAfsPlanificacionDTO> lista = paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(
                    iPaAfsPlanificacionServiceRepo.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProcesoSinVigencia(
                            idPlanDesarrollo, idLsTipoPlan, idLsProceso));
            respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        }

        return respuesta;
    }

    /**
     * Metodo para consultar las actividades relacionadas a un cronograma tarea
     *
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaActividadDTO que contiene la informacion filtrada
     */
    public List<PaCronogramaTareaActividadDTO> consultarCronogramaTareaActividadPorTarea(Long idPaCronogramaTarea) {
        List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto = iPaCronogramaTareaActividadMapper
                .paCronogramaTareaActividadEntitiesToDto(
                        iPaCronogramaTareaServiceRepo.consultarCronogramaTareaActividadPorTarea(idPaCronogramaTarea));
        return listaPaCronogramaTareaActDto;
    }

    /**
     * Metodo que permite consultar el las actividades relacionadas a un cronograma tarea con la nueva tabla para Seguimiento
     *
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return una lista de tipo PaCronoTareaActSegDTO que contiene la informacion filtrada
     */
    public List<PaCronoTareaActSegDTO> consultarCronogramaTareaActividadPorTareaSeguimiento(Long idPaCronogramaTarea) {
        List<PaCronoTareaActSegDTO> listaPaCronoTareaActSegDTO = iPaCronoTareaActSegMapper
                .paCronogramaTareaActividadSegEntitiesToDto(
                        iPaCronogramaTareaServiceRepo.consultarCronogramaTareaActividadPorTareaSeguimiento(idPaCronogramaTarea));
        return listaPaCronoTareaActSegDTO;
    }

    /**
     * Metodo que permite consultar la lista de tareas de diferentes niveles por medio de la tarea padre
     *
     * @param idTareaPadre Long que contiene el id de la tarea padre para filtrar la consulta
     * @return Un objeto tipo GenericoDTO con la informacion obtenida
     */
    public GenericoDTO consultarTareaPorTareaPadre(Long idTareaPadre) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaDTO> lista = paCronogramaTareaMapper.paCronogramaTareaEntitiesToDTO(
                iPaCronogramaTareaServiceRepo.consultarTareaPorTareaPadre(idTareaPadre));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos PaAfsPOAI por idPlanDesarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return Un objeto tipo GenericoDTO con la informacion obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPOAIDTO> lista = paAfsPOAIMapper
                .paAfsPOAIEntitiesToDTO(iPaAfsPOAIServiceRepo.obtenerTodosPaAfsPOAIPorIdPdd(idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaAfsPOAIGlobal por idPAPOAI y codigoEntidad
     *
     * @param idPaPOAI      Long que sirve como identificador del registro en la tabla para realizar la consulta
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return Un objeto tipo PaAfsPOAIGlobalDTO con la informacion obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(Long idPaPOAI, String codigoEntidad)
            throws SpddExceptions {
        PaAfsPOAIGlobal respuesta = iPaAfsPOAIGlobalServiceRepo
                .obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(idPaPOAI, codigoEntidad);

        return respuesta != null ? paAfsPOAIGlobalMapper.paAfsPOAIGlobalEntityToDTO(respuesta)
                : new PaAfsPOAIGlobalDTO();
    }

    /**
     * Metodo que retorna las asociaciones GEO de una ubicacion
     *
     * @param paActUbicacionDTO objeto de tipo PaActUbicacionDTO que contiene la informacion requerida
     * @return Un objeto tipo PaActUbicacionDTO con la informacion obtenida
     */
    public PaActUbicacionDTO obtenerAsociacionGEOUbicacion(PaActUbicacionDTO paActUbicacionDTO) {
        List<GeoUbicacionPgActTxDTO> geoUbicacionPgActTxDTO = new ArrayList<GeoUbicacionPgActTxDTO>();
        List<GeoUbicacionPtActTxDTO> geoUbicacionPtActTxDTO = new ArrayList<GeoUbicacionPtActTxDTO>();
        List<GeoUbicacionPlActTxDTO> geoUbicacionPlActTxDTO = new ArrayList<GeoUbicacionPlActTxDTO>();
        geoUbicacionPgActTxDTO = geoUbicacionPgActTxMapper.geoUbicacionPgActTxEntitiesToDTO(
                geoUbicacionPgActTxRepo.obtenerPorIdubicacion(paActUbicacionDTO.getIdPaUbicacion()));
        // nuevo método
        geoUbicacionPgActTxDTO = obtenerUbiDetalleLocalidadPg(geoUbicacionPgActTxDTO);
        geoUbicacionPtActTxDTO = geoUbicacionPtActTxMapper.geoUbicacionPtActTxEntitiesToDTO(
                geoUbicacionPtActTxRepo.obtenerPorIdubicacion(paActUbicacionDTO.getIdPaUbicacion()));
        // nuevo método
        geoUbicacionPtActTxDTO = obtenerUbiDetalleLocalidadPt(geoUbicacionPtActTxDTO);
        geoUbicacionPlActTxDTO = geoUbicacionPlActTxMapper.geoUbicacionPlActTxEntitiesToDTO(
                geoUbicacionPlActTxRepo.obtenerPorIdubicacion(paActUbicacionDTO.getIdPaUbicacion()));
        // nuevo método
        geoUbicacionPlActTxDTO = obtenerUbiDetalleLocalidadPl(geoUbicacionPlActTxDTO);
        paActUbicacionDTO.setGeoPgActTx(geoUbicacionPgActTxDTO);
        paActUbicacionDTO.setGeoPtActTx(geoUbicacionPtActTxDTO);
        paActUbicacionDTO.setGeoPlActTx(geoUbicacionPlActTxDTO);
        return paActUbicacionDTO;

    }

    /**
     * Metodo que permite obtener Ubi Detalle Localidad Pg
     *
     * @param listaGeo objeto de tipo GeoUbicacionPgActTxDTO que contiene la informacion requerida
     * @return una lista de tipo GeoUbicacionPgActTxDTO que contiene la informacion filtrada
     */
    private List<GeoUbicacionPgActTxDTO> obtenerUbiDetalleLocalidadPg(List<GeoUbicacionPgActTxDTO> listaGeo) {

        if (listaGeo != null && !listaGeo.isEmpty()) {
            for (GeoUbicacionPgActTxDTO geo : listaGeo) {
                // seteo de localidades
                List<UbiDetalleLocalidadDTO> listaUbiDetalleLocalidadDTOs = iUbiDetalleLocalidadPgRepo
                        .obtenerListaUbiDetalleLocalidadByIdUbicPgTx(geo.getIdUbicPgTx());
                geo.setLocalidadPG(listaUbiDetalleLocalidadDTOs);
                // seteo de departamentos
                List<UbiDetalleDepartamenDTO> listUbiDetalleDepartamenDTOs = iUbiDetalleDepartamenPgRepo
                        .obtenerListaUbiDetalleDepartamentoByIdUbicPgTx(geo.getIdUbicPgTx());
                geo.setDepartamentoPG(listUbiDetalleDepartamenDTOs);
            }
        }
        return listaGeo;
    }

    /**
     * Metodo que obtiene el detalle de departamentos de una ubicacion PG
     *
     * @param idUbicPgTx Long de ID a filtrar de la relación entre el detalle y la ubicacion
     * @return una lista de tipo UbiDetalleDepartamenPg de departamentos obtenidos
     */
    public List<UbiDetalleDepartamenPg> obtenerListaUbiDetalleDepartamentoByIdUbicPgTx(Long idUbicPgTx) {
        return iUbiDetalleDepartamenPgRepo.obtenerListaUbiDetalleDepartamentoPGByIdUbicPgTx(idUbicPgTx);
    }

    /**
     * Metodo que permite obtener Ubi Detalle Localidad Pt
     *
     * @param listaGeo objeto de tipo GeoUbicacionPtActTxDTO que contiene la informacion requerida
     * @return una lista de tipo GeoUbicacionPtActTxDTO de departamentos obtenidos
     */
    private List<GeoUbicacionPtActTxDTO> obtenerUbiDetalleLocalidadPt(List<GeoUbicacionPtActTxDTO> listaGeo) {

        if (listaGeo != null && !listaGeo.isEmpty()) {
            for (GeoUbicacionPtActTxDTO geo : listaGeo) {
                // seteo de localidades
                List<UbiDetalleLocalidadDTO> listaUbiDetalleLocalidadDTOs = iUbiDetalleLocalidadPtRepo
                        .obtenerListaUbiDetalleLocalidadByidUbicPtTx(geo.getIdUbicPtTx());
                geo.setLocalidadPT(listaUbiDetalleLocalidadDTOs);
                // seteo de departamentos
                List<UbiDetalleDepartamenDTO> listUbiDetalleDepartamenDTOs = iUbiDetalleDepartamenPtRepo
                        .obtenerListaUbiDetalleDepartamentoByidUbicPtTx(geo.getIdUbicPtTx());
                geo.setDepartamentoPT(listUbiDetalleDepartamenDTOs);
            }
        }
        return listaGeo;
    }

    /**
     * Metodo que permite obtener Ubi Detalle Localidad Pl
     *
     * @param listaGeo objeto de tipo GeoUbicacionPlActTxDTO que contiene la informacion requerida
     * @return una lista de tipo GeoUbicacionPlActTxDTO de departamentos obtenidos
     */
    private List<GeoUbicacionPlActTxDTO> obtenerUbiDetalleLocalidadPl(List<GeoUbicacionPlActTxDTO> listaGeo) {
        if (listaGeo != null && !listaGeo.isEmpty()) {
            for (GeoUbicacionPlActTxDTO geo : listaGeo) {
                // seteo de localidades
                List<UbiDetalleLocalidadDTO> listaUbiDetalleLocalidadDTOs = iUbiDetalleLocalidadPlRepo
                        .obtenerListaUbiDetalleLocalidadByidUbicPlTx(geo.getIdUbicPlTx());
                geo.setLocalidadPL(listaUbiDetalleLocalidadDTOs);
                // seteo de departamentos
                List<UbiDetalleDepartamenDTO> listUbiDetalleDepartamenDTOs = iUbiDetalleDepartamenPlRepo
                        .obtenerListaUbiDetalleDepartamentoByidUbicPlTx(geo.getIdUbicPlTx());
                geo.setDepartamentoPL(listUbiDetalleDepartamenDTOs);
            }
        }
        return listaGeo;
    }

    /**
     * Metodo que permite consultar todos Pa Afs POAI filtrado
     *
     * @param paAfsPOAIDTO objeto tipo PaAfsPOAIDTO que contiene informacion necesaria para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaAfsPOAIfiltrado(PaAfsPOAIDTO paAfsPOAIDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (paAfsPOAIDTO.getTamanioPagina() == null || paAfsPOAIDTO.getPagina() == null) {
            paAfsPOAIDTO.setPagina(0);
            paAfsPOAIDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(paAfsPOAIDTO.getPagina(), paAfsPOAIDTO.getTamanioPagina());
        FiltroDTO filtro = iPaAfsPOAIServiceRepo.obtenerPaAfsPOAIPorFiltro(paAfsPOAIDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());

        Page<PaAfsPOAI> listaPage = new PageImpl<>((List<PaAfsPOAI>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());

        respuesta.setLstObjectsDTO(new ArrayList<>(paAfsPOAIMapper.paAfsPOAIEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar Pa Afs POAI
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @param idLsEstadoPOAI   Long que contiene el id ls del estado POAI para filtrar la consulta
     * @return un objeto de tipo PaAfsPOAIDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIDTO consultarPaAfsPOAI(Long idPlanDesarrollo, Long vigencia, Long idLsEstadoPOAI)
            throws SpddExceptions {

        return paAfsPOAIMapper.paAfsPOAIEntityToDTO(
                iPaAfsPOAIServiceRepo.obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(idPlanDesarrollo,
                        vigencia, idLsEstadoPOAI));
    }

    /**
     * Metodo que permite obtener todos PaPOAIProyecto por idProyInversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIProyectoPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIProyectoDTO> lista = paPOAIProyectoMapper.paPOAIProyectoEntitiesToDTO(
                paPOAIProyectoServiceRepo.obtenerTodosPaPOAIProyectoPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar un cronograma tarea por Id
     *
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaDTO con la informacion correspondiente
     */
    public PaCronogramaTareaDTO consultarCronogramaTareaPorId(Long idPaCronogramaTarea) {
        PaCronogramaTareaDTO respuesta = paCronogramaTareaMapper.paCronogramaTareaEntityToDTO(
                (iPaCronogramaTareaServiceRepo.consultarCronogramaTareaPorId(idPaCronogramaTarea)));
        return respuesta;
    }

    /**
     * Metodo para consultar un cronograma de tarea nueva tabla de seguimiento por Id
     *
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaSegDTO con la informacion correspondiente
     */
    public PaCronogramaTareaSegDTO consultarCronogramaTareaSegPorId(Long idPaCronogramaTarea) {
        PaCronogramaTareaSegDTO respuesta = paCronogramaTareaSegMapper.paCronogramaTareaSegEntityToDTO(
                (iPaCronogramaTareaServiceRepo.consultarCronogramaTareaSegPorId(idPaCronogramaTarea)));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por proyecto de inversión y vigencia
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
//		List<PaActUbiDesagregacionDTO> lista = paActUbiDesagregacionMapper
//				.paActUbiDesagregacionEntitiesToDTO(paActUbiDesagregacionServiceRepo
//						.obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(idPaUbicacion, vigencia));
//		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos PaAfsPOAI por plan de desarrollo y vigencia
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPddYVigencia(Long idPlanDesarrollo, Long vigencia)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPOAIDTO> lista = paAfsPOAIMapper.paAfsPOAIEntitiesToDTO(
                iPaAfsPOAIServiceRepo.obtenerTodosPaAfsPOAIPorIdPddYVigencia(idPlanDesarrollo, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por proyecto de inversión y vigencia
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacionDTO> lista = paActUbiDesagregacionMapper
                .paActUbiDesagregacionEntitiesToDTO(paActUbiDesagregacionServiceRepo
                        .obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(idProyInversion, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos PaProyInvAsociado por plan de desarrollo y entidad
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(Long idPlanDesarrollo, String codigoEntidad)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaProyInvAsociadoDTO> lista = paProyInvAsociadoMapper
                .paProyInvAsociadoEntitiesToDTO(paProyInvAsociadoServiceRepo
                        .obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(idPlanDesarrollo, codigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos PaProyInvAsociado por plan de desarrollo, Proyecto inversion y entidad
     *
     * @param idPlanDesarrollo    Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad       String que representa el codigo de la entidad
     * @param idProyectoInversion Long que representa el ID proyecto inversion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(
            Long idPlanDesarrollo, String codigoEntidad, Long idProyectoInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaProyInvAsociadoDTO> lista = paProyInvAsociadoMapper
                .paProyInvAsociadoEntitiesToDTO(paProyInvAsociadoServiceRepo
                        .obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(idPlanDesarrollo, codigoEntidad, idProyectoInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Pa Afs POAI
     *
     * @param vigencia         Long que representa la vigencia
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param idPlanLocal      Long que representa el identificador del plan local
     * @return un objeto de tipo PaAfsPOAIDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIDTO consultarTodosPaAfsPOAI(Long vigencia, Long idPlanDesarrollo, Long idPlanLocal)
            throws SpddExceptions {

        PaAfsPOAI paAfsPOAI = iPaAfsPOAIServiceRepo.consultarTodosPaAfsPOAI(vigencia, idPlanDesarrollo, idPlanLocal);

        return paAfsPOAI != null ? paAfsPOAIMapper.paAfsPOAIEntityToDTO(paAfsPOAI) : new PaAfsPOAIDTO();
    }

    /**
     * Metodo que permite obtener Todos Pa Afs POAI Global
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaAfsPOAIGlobal() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPOAIGlobalDTO> lista = paAfsPOAIGlobalMapper
                .paAfsPOAIGlobalEntitiesToDTO(iPaAfsPOAIGlobalServiceRepo.obtenerTodosPaAfsPOAIGlobal());
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaPOAIInconsistencia de forma ordenada
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIInconsistenciaOrdenados() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIInconsistenciaDTO> lista = paPOAIInconsistenciaMapper.paPOAIInconsistenciaEntitiesToDTO(
                paPOAIInconsistenciaServiceRepo.obtenerTodosPaPOAIInconsistenciaOrdenados());
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * metodo que permite consultar un cronograma por proyecto de inversion y vigencia
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia            Long que contiene la vigencia para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaDTO ConsultarCronogramaPorProyectoInversion(Long idProyectoInversion, Long vigencia)
            throws SpddExceptions {
        return iPaCronogramaMapper.paCronogramaEntityToDto(
                iPaCronogramaServiceRepo.ConsultarCronogramaPorProyectoInversion(idProyectoInversion, vigencia));
    }

    /**
     * Metodo que permite obtener todos los PaPOAIProyecto por idProyInversion y vigencia
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @param vigencia        Long que contiene la vigencia para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIProyectoPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIProyectoDTO> lista = paPOAIProyectoMapper.paPOAIProyectoEntitiesToDTO(paPOAIProyectoServiceRepo
                .obtenerTodosPaPOAIProyectoPorIdProyInversionYVigencia(idProyInversion, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaPOAIProyecto por su id
     *
     * @param idPOAIProyecto Long que contiene el id PO AI Proyecto para filtrar la consulta
     * @return un objeto de tipo PaPOAIProyectoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIProyectoDTO obtenerPaPOAIProyectoPorId(Long idPOAIProyecto) throws SpddExceptions {
        return paPOAIProyectoMapper.paPOAIProyectoEntityToDTO(paPOAIProyectoServiceRepo.obtener(idPOAIProyecto));
    }

    /**
     * Metodo que permite obtener un PaAfsPOAI por id plan desarrollo, vigencia y estado poai
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param vigencia         Long que contiene la vigencia para filtrar la consulta
     * @param idLsEstadoPOAI   Long que contiene el id ls del estado POAI para filtrar la consulta
     * @return un objeto de tipo PaAfsPOAIDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIDTO obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(Long idPlanDesarrollo, Long vigencia,
                                                                                   Long idLsEstadoPOAI) throws SpddExceptions {
        PaAfsPOAI paAfsPOAI = iPaAfsPOAIServiceRepo.obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(vigencia,
                idPlanDesarrollo, idLsEstadoPOAI);
        return paAfsPOAI != null ? paAfsPOAIMapper.paAfsPOAIEntityToDTO(paAfsPOAI) : new PaAfsPOAIDTO();
    }

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaPrograma por el identificador de la tarea y
     * ordenados por la vigencia y por el mes
     *
     * @param idTarea Long que representa el identificador de la tarea
     * @return un objeto de tipo GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaProgramaDTO> lista = paCronogramaProgramaMapper
                .paCronogramaProgramaEntitiesToDto(paCronogramaProgramaServiceRepo.obtenerTodosPorIdTarea(idTarea));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaPrograma por el identificador de la tarea y la
     * vigencia y ordenados por la por el mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @return una lista de tipo PaCronogramaPrograma con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTareaYVigencia(Long idTarea, Long vigencia)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaProgramaDTO> lista = paCronogramaProgramaMapper.paCronogramaProgramaEntitiesToDto(
                paCronogramaProgramaServiceRepo.obtenerTodosPorIdTareaYVigencia(idTarea, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que consulta las tareas programadas por ID tarea y vigencia
     *
     * @param idTarea  Long de id de la tarea a consultar
     * @param vigencia Long que representa la vigencia a consultar
     * @return lista de programaciones de la tarea si existen
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaCronogramaProgramSegDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigencia(Long idTarea, Long vigencia)
            throws SpddExceptions {
        return paCronogramaProgramSegMapper.paCronogramaProgramSegEntitiesToDto(
                paCronogramaProgramaServiceRepo.obtenerTodosSegPorIdTareaYVigencia(idTarea, vigencia));
    }

    /**
     * Metodo que permite consultar Todos Pa Cronograma Programa Seg por Identificador Tarea y Vigencia Posterior
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia a consultar
     * @return una lista de tipo PaCronogramaProgramSegDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaCronogramaProgramSegDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaPosterior(Long idTarea, Long vigencia) throws SpddExceptions {
        return paCronogramaProgramSegMapper.paCronogramaProgramSegEntitiesToDto(
                paCronogramaProgramaServiceRepo.obtenerTodosSegPorIdTareaYVigenciaPosterior(idTarea, vigencia));
    }

    /**
     * Metodo que permite consultar Todos Pa Cronograma Programa Seg Por Identificador Tarea y Vigencia Posterior
     * Historico
     *
     * @param idTarea                  Long que representa el identificador de la tarea
     * @param vigencia                 Long que representa la vigencia a consultar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaProgramaHisDTO con la informacion correspondiente.
     */
    public List<PaCronogramaProgramaHisDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaPosteriorHis(Long idTarea, Long vigencia, Long idPlanValidacionAnterior) {
        return paCronogramaProgramaHisMapper.paCronogramaProgramaHisEntitiesToDto(
                iPaCronogramaProgramaHisServiceRepo.obtenerTodosSegPorIdTareaYVigenciaPosteriorHis(idTarea, vigencia, idPlanValidacionAnterior));
    }

    /**
     * Metodo que permite obtener Pa Afs POAI Global por identificador Plan Desarrollo Vigencia y Codigo Entidad
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia a consultar
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return un objeto de tipo PaAfsPOAIGlobalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(Long idPlanDesarrollo,
                                                                                              Long vigencia, String codigoEntidad) throws SpddExceptions {
        PaAfsPOAIGlobal paAfsPOAIGlobal = iPaAfsPOAIGlobalServiceRepo
                .obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(idPlanDesarrollo, vigencia,
                        codigoEntidad);

        return paAfsPOAIGlobal != null ? paAfsPOAIGlobalMapper.paAfsPOAIGlobalEntityToDTO(paAfsPOAIGlobal)
                : new PaAfsPOAIGlobalDTO();
    }

    /**
     * Metodo que permite obtener todos los PaIndicador por idPdd, vigencia y codigoEntidad
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia a consultar
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(Long idPlanDesarrollo, Long vigencia,
                                                                       String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorDTO> lista = paIndicadorMapper.paIndicadorEntitiesToDTO(iPaIndicadorServiceRepo
                .obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(idPlanDesarrollo, vigencia, codigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaIndicador por idPdd,
     * vigencia y codigoEntidad con la nueva tabla para Seguimiento
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia a consultar
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimiento(
            Long idPlanDesarrollo, Long vigencia, String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorSegDTO> lista = paIndicadorSegMapper.paIndicadorSegEntitiesToDTO(iPaIndicadorServiceRepo
                .obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimiento(idPlanDesarrollo, vigencia, codigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Actividad Asociada por Identificador Actividad y por Identificador Proy Ind
     *
     * @param idActividad   Long que representa el identificador de la actividad
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerActividadAsociadaPorIdActividadYPorIdProyInd(Long idActividad, Long idMetaProdInd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActividadAsociadaDTO> lista = paActividadAsociadaMapper.paActividadAsociadaEntitiesToDTO(
                paActividadAsociadaServiceRepo.obtenerActividadAsociadaPorIdActividadYPorIdProyInd(idActividad, idMetaProdInd));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;

    }

    /**
     * Metodo que permite obtener todos los PaActUbiEquipamento
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEquipamento() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEquipamentoDTO> lista = paActUbiEquipamentoMapper
                .paActUbiEquipamentoEntitiesToDTO(iPaActUbiEquipamentoServiceRepo.obtenerTodos());
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos el registro PaCronogramaPrograma por la llave de unicidad la cual es el
     * identificador de la tarea, la vigencia y el mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @param mes      Long que representa el mes
     * @return un objeto de tipo PaCronogramaPrograma con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaDTO consultarPaCronogramaProgramaPorIdTareaYVigenciaYMes(Long idTarea, Long vigencia,
                                                                                        Long mes) throws SpddExceptions {
        PaCronogramaPrograma paCronogramaPrograma = paCronogramaProgramaServiceRepo
                .obtenerPorIdTareaYVigenciaYMes(idTarea, vigencia, mes);
        return paCronogramaPrograma != null
                ? paCronogramaProgramaMapper.paCronogramaProgramaEntityToDto(paCronogramaPrograma)
                : new PaCronogramaProgramaDTO();
    }

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por idPaActividad
     *
     * @param idPaActividad Long que contiene el id del Pa Actividad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacionDTO> lista = paActUbiDesagregacionMapper.paActUbiDesagregacionEntitiesToDTO(
                paActUbiDesagregacionServiceRepo.obtenerTodosPaActUbiDesagregacionPorIdPaActividad(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite filtrar por algun campo en especifico y paginar los registros de PaInconsistencia
     *
     * @param paInconsistenciaDTO objeto de tipo PaInconsistenciaDTO con los datos a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodasPaInconsistenciafiltrardo(PaInconsistenciaDTO paInconsistenciaDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (paInconsistenciaDTO.getTamanioPagina() == null || paInconsistenciaDTO.getPagina() == null) {
            paInconsistenciaDTO.setPagina(0);
            paInconsistenciaDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(paInconsistenciaDTO.getPagina(), paInconsistenciaDTO.getTamanioPagina());
        FiltroDTO filtro = paInconsistenciaServiceRepo.obtenerPorFiltro(paInconsistenciaDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaInconsistencia> listaPage = new PageImpl<>((List<PaInconsistencia>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(paInconsistenciaMapper.paInconsistenciaEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Método que me permite obtener todos los PaPlanificacion por idPdd y IdLsTipoPlan
     *
     * @param idPlanDesarrollo Long que contiene el identificador del plan de desarollo
     * @param idLsTipoPlan     Long que contien el id ls del tipo de plan
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsTipoPlan(Long idPlanDesarrollo, Long idLsTipoPlan)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanificacionDTO> lista = paAfsPlanificacionMapper
                .paAfsPlanificacionEntitiesToDTO(iPaAfsPlanificacionServiceRepo
                        .obtenerPaAfsPlanificacionPorIdPddYIdLsTipoPlan(idPlanDesarrollo, idLsTipoPlan));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Peticion que permite obtener un PaIndicador por su unicidad (idMpIndicadorEntidad y vigencia)
     *
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @param vigencia       Long que representa la vigencia o año
     * @return un objeto de tipo PaIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorDTO consultarPaIndicadorPorIdMpIndEntidadYVigencia(Long IdMpIndEntidad, Long vigencia)
            throws SpddExceptions {
        PaIndicador paIndicador = iPaIndicadorServiceRepo.obtenerPorIdMpIndEntidadYVigencia(IdMpIndEntidad, vigencia);

        return paIndicador != null ? paIndicadorMapper.paIndicadorEntityToDTO(paIndicador) : new PaIndicadorDTO();
    }

    /**
     * Metodo que permite filtrar por algun campo en especifico
     *
     * @param paIndicadorDTO objeto de tipo PaIndicadorDTO con la informacion para filtrar u ordenar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaIndicadorfiltradosPorCampo(PaIndicadorDTO paIndicadorDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (paIndicadorDTO.getTamanioPagina() == null || paIndicadorDTO.getPagina() == null) {
            paIndicadorDTO.setPagina(0);
            paIndicadorDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(paIndicadorDTO.getPagina(), paIndicadorDTO.getTamanioPagina());

        FiltroDTO filtro = iPaIndicadorServiceRepo.filtrarPorCampo(paIndicadorDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaIndicador> listaPage = new PageImpl<>((List<PaIndicador>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());

        respuesta.setLstObjectsDTO(new ArrayList<>(paIndicadorMapper.paIndicadorEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por idProyInversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @param anioFiltro      Long que contiene el año a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdProyInversion(Long idProyInversion, Long anioFiltro) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacionDTO> lista = paActUbiDesagregacionMapper.paActUbiDesagregacionEntitiesToDTO(
                paActUbiDesagregacionServiceRepo.obtenerTodosPaActUbiDesagregacionPorIdProyInversion(idProyInversion, anioFiltro));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que se encarga de obtener por el id el objeto relacionado a la cuota global hijo tabla POAI
     *
     * @param idPaPOAI Long que sirve como identificador del registro en la tabla para filtrar la consulta
     * @return un objeto de tipo PaAfsPOAIDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIDTO obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(Long idPaPOAI) throws SpddExceptions {

        PaAfsPOAI paAfsPOAI = iPaAfsPOAIServiceRepo.obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(idPaPOAI);

        return paAfsPOAI != null ? paAfsPOAIMapper.paAfsPOAIEntityToDTO(paAfsPOAI) : new PaAfsPOAIDTO();
    }

    /**
     * Metodo que se encarga de obtener por el id el objeto relacionado a la cuota global Padre Tabla CuotaGlobal
     *
     * @param idPaPOAI Long que sirve como identificador del registro en la tabla para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaAFSCuotaGlobalPorIdPAPOAI(Long idPaPOAI) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPOAIGlobalDTO> lista = paAfsPOAIGlobalMapper.paAfsPOAIGlobalEntitiesToDTO(
                iPaAfsPOAIGlobalServiceRepo.obtenerTodosPaAFSCuotaGlobalPorIdPAPOAI(idPaPOAI));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaPOAIVUbicacion por idPOAIProyecto
     *
     * @param idPOAIProyecto Long que contiene el id PO AI Proyecto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVUbicacionPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIVUbicacionDTO> lista = paPOAIVUbicacionMapper.paPOAIVUbicacionEntitiesToDTO(
                paPOAIVUbicacionServiceRepo.obtenerTodosPaPOAIVUbicacionPorIdPOAIProyecto(idPOAIProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaPOAIVActividad por idPOAIProyecto
     *
     * @param idPOAIProyecto Long que contiene el id PO AI Proyecto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVActividadPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIVActividadDTO> lista = paPOAIVActividadMapper.paPOAIVActividadEntitiesToDTO(
                paPOAIVActividadServiceRepo.obtenerTodosPaPOAIVActividadPorIdPOAIProyecto(idPOAIProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que obtiene las actividades de copia POAI relacionadas al proyecto y vigencia a consultar
     *
     * @param idProyInversion    Long de ID del proyecto de inversión
     * @param vigencia           Long que representa la vigencia
     * @param idPlanAperturaPOAI Long de ID plan apertura POAI a filtrar
     * @return Generico con lista de PaPOAIVActividad
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVActividadPorIdProyInversionYAnio(Long idProyInversion, Long vigencia, Long idPlanAperturaPOAI) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIVActividadDTO> lista = paPOAIVActividadMapper.paPOAIVActividadEntitiesToDTO(
                paPOAIVActividadServiceRepo.obtenerTodosPaPOAIVActividadPorIdProyInversionYAnio(idProyInversion, vigencia, idPlanAperturaPOAI));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }


    /**
     * Método que obtiene las ubicaciones de copia POAI relacionadas a la actividad y vigencia a consultar
     *
     * @param idProyInversion    Long de ID proy inversion a filtrar
     * @param idPaActividad      Long de ID de la actividad asociada a PA
     * @param vigencia           Long que representa la vigencia
     * @param idPlanAperturaPOAI Long de ID plan apertura a filtrar.
     * @return Generico con lista de PaPOAIVActividad
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnio(Long idProyInversion, Long idPaActividad, Long vigencia, Long idPlanAperturaPOAI) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIVUbicacionDTO> lista = paPOAIVUbicacionMapper.paPOAIVUbicacionEntitiesToDTO(
                paPOAIVActividadServiceRepo.obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnio(idProyInversion, idPaActividad, vigencia, idPlanAperturaPOAI));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaPOAIVProyecto por idPOAIProyecto
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVProyectoPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIVProyectoDTO> lista = paPOAIVProyectoMapper.paPOAIVProyectoEntitiesToDTO(
                paPOAIVProyectoServiceRepo.obtenerTodosPaPOAIVProyectoPorIdPOAIProyecto(idPOAIProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador del MetaProductoIndicador <p>
     * Nota: Este metodo se utiliza para la seccion de Indicadores de Alcaldia local del CUS37.
     *
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro
     *                      principal
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaOrigenYVigenciaYIdMetaProdInd(
            Long vigOrigen, Long vigencia, Long idMetaProdInd) throws SpddExceptions {
        return paActUbiDesagregacionServiceRepo.consultarSumatoriaDeMagnitudPorVigenciaOrigenYVigenciaYIdMetaProdInd(
                vigOrigen, vigencia, idMetaProdInd);
    }

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador de la ubicacion
     *
     * @param vigOrigen     Long que representa la vigencia origen, es decir la
     *                      vigencia seleccionada en el filtro principal
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
            Long vigOrigen, Long vigencia, Long idPaUbicacion) throws SpddExceptions {
        return paActUbiDesagregacionServiceRepo.consultarSumatoriaDeMagnitudSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
                vigOrigen, vigencia, idPaUbicacion);
    }

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador de la ubicacion HISTORICA
     *
     * @param vigOrigen                Long que representa la vigencia origen, es decir la vigencia seleccionada en el
     *                                 filtro principal
     * @param vigencia                 Long que representa la vigencia de la desagregacion
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(
            Long vigOrigen, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paActUbiDesagregacHisServiceRepo.consultarSumatoriaDeMagnitudSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(
                vigOrigen, vigencia, idPaUbicacion, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador de las ubicaciones asignadas para seguimiento
     *
     * @param vigOrigen                 Long que representa la vigencia origen, es decir la vigencia seleccionada en el
     *                                  filtro principal
     * @param vigencia                  Long que representa la vigencia de la desagregacion
     * @param idsUbicacionesSeguimiento Long que representa lista de identificadores de ubicación a consultar
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidado(
            Long vigOrigen, Long vigencia, List<Long> idsUbicacionesSeguimiento) throws SpddExceptions {
        return paActUbiDesagregacionServiceRepo
                .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidado(
                        vigOrigen, vigencia, idsUbicacionesSeguimiento);
    }

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador de las ubicaciones asignadas para seguimiento HISTORICO
     *
     * @param vigOrigen                 Long que representa la vigencia origen, es decir la vigencia seleccionada en el
     *                                  filtro principal
     * @param vigencia                  Long que representa la vigencia de la desagregacion
     * @param idsUbicacionesSeguimiento Long que representa lista de identificadores de ubicación a consultar
     * @param idPlanValidacionAnterior  Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidadoHis(Long vigOrigen, Long vigencia, List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paActUbiDesagregacHisServiceRepo
                .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidadoHis(
                        vigOrigen, vigencia, idsUbicacionesSeguimiento, idPlanValidacionAnterior);
    }

    /**
     * Meodo que permite obtener la cantidad de recursos registrados para la vigencia correspondiente por medio de los
     * datos ingresados
     *
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro
     *                      principal
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo BigDecimal con el registro correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(Long vigOrigen,
                                                                                                                  Long vigencia, Long idPaUbicacion) throws SpddExceptions {
        return paActUbiDesagregacionServiceRepo.consultarRecursosSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(vigOrigen,
                vigencia, idPaUbicacion);
    }

    /**
     * Metodo que permite obtener la cantidad de recursos registrados para la vigencia correspondiente por medio de los
     * datos ingresados HISTORICO
     *
     * @param vigOrigen                Long que representa la vigencia origen, es decir la vigencia seleccionada en el
     *                                 filtro principal
     * @param vigencia                 Long que representa la vigencia de la desagregacion
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(
            Long vigOrigen, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paActUbiDesagregacHisServiceRepo.consultarRecursosSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(vigOrigen,
                vigencia, idPaUbicacion, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite obtener todos los PaPOAIProyectoCopia por idPOAIProyecto
     *
     * @param idPOAIProyecto Long que contiene el id PO AI Proyecto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIProyectoCopiaPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIProyectoCopiaDTO> lista = paPOAIProyectoCopiaMapper.paPOAIProyectoCopiaEntitiesToDTO(
                paPOAIProyectoCopiaServiceRepo.obtenerTodosPaPOAIProyectoCopiaPorIdPOAIProyecto(idPOAIProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaIndicador por su id
     *
     * @param idPaIndicador Long que contiene el id PO AI Proyecto para filtrar la consulta
     * @return un objeto de tipo PaIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorDTO obtenerPaIndicador(Long idPaIndicador) throws SpddExceptions {
        PaIndicador paIndicador = iPaIndicadorServiceRepo.obtener(idPaIndicador);

        return paIndicador != null ? paIndicadorMapper.paIndicadorEntityToDTO(paIndicador) : new PaIndicadorDTO();
    }

    /**
     * Obtiene el registro de la tabla SPDD_PA_INDICADOR_SEG por su ID
     *
     * @param idPaIndicador Long de identificador del indicador
     * @return indicador encontrado
     */
    public PaIndicadorSegDTO obtenerPaIndicadorSeg(Long idPaIndicador) {
        PaIndicadorSeg paIndicadorSeg = iPaIndicadorSegServiceRepo.obtenerPorId(idPaIndicador);

        return paIndicadorSeg != null ? paIndicadorSegMapper.paIndicadorSegEntityToDTO(paIndicadorSeg) : new PaIndicadorSegDTO();
    }

    /**
     * Metodo que permite obtener una inconsistencia por medio de su id
     *
     * @param idInconsistencia Long de identifiador Inconsistencia
     * @return un objeto de tipo PaInconsistenciaDTO con la informacion correspondiente
     */
    public PaInconsistenciaDTO consultarIncosistenciaPorId(Long idInconsistencia) {
        PaInconsistenciaDTO respuesta = paInconsistenciaMapper
                .paInconsistenciaEntityToDTO(paInconsistenciaServiceRepo.obtener(idInconsistencia));
        return respuesta != null ? respuesta : new PaInconsistenciaDTO();

    }

    /**
     * Metodo que permite obtener todos los PaAfsPOAI por id plan local y vigencia
     *
     * @param idPlanLocal Long que representa el identificador del plan de desarrollo local
     * @param vigencia    Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPdlYVigencia(Long idPlanLocal, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPOAIDTO> lista = paAfsPOAIMapper.paAfsPOAIEntitiesToDTO(
                iPaAfsPOAIServiceRepo.obtenerTodosPaAfsPOAIPorIdPdlYVigencia(idPlanLocal, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener el PaAfsGlobal por id
     *
     * @param idPOAIGlobal Long que sirve como identificador del registro en la tabla para realizar la consulta
     * @return un objeto de tipo PaAfsPOAIGlobalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPOAIGlobal(Long idPOAIGlobal) throws SpddExceptions {
        PaAfsPOAIGlobal respuesta = iPaAfsPOAIGlobalServiceRepo.obtener(idPOAIGlobal);

        return respuesta != null ? paAfsPOAIGlobalMapper.paAfsPOAIGlobalEntityToDTO(respuesta)
                : new PaAfsPOAIGlobalDTO();
    }

    /**
     * Metodo que permite obtener los registros de PaPOAIInconsistencia segun los filtros y ordenamiento
     *
     * @param paPOAIInconsistenciaDTO Objeto de tipo PaPOAIInconsistenciaDTO con los filtros y ordenamientos a tener en
     *                                cuenta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltro(PaPOAIInconsistenciaDTO paPOAIInconsistenciaDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (paPOAIInconsistenciaDTO.getTamanioPagina() == null || paPOAIInconsistenciaDTO.getPagina() == null) {
            paPOAIInconsistenciaDTO.setPagina(0);
            paPOAIInconsistenciaDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(paPOAIInconsistenciaDTO.getPagina(),
                paPOAIInconsistenciaDTO.getTamanioPagina());

        FiltroDTO filtro = paPOAIInconsistenciaServiceRepo.obtenerPorFiltro(paPOAIInconsistenciaDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PaPOAIInconsistencia> listaPage = new PageImpl<>(
                (List<PaPOAIInconsistencia>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(paPOAIInconsistenciaMapper.paPOAIInconsistenciaEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite filtrar por algun campo en especifico
     *
     * @param paActUbiSegPobDTO objeto de tipo paActUbiSegPobDTO con la informacion para filtrar u ordenar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegPobPorFiltro(PaActUbiSegPobDTO paActUbiSegPobDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (paActUbiSegPobDTO.getTamanioPagina() == null || paActUbiSegPobDTO.getPagina() == null) {
            paActUbiSegPobDTO.setPagina(0);
            paActUbiSegPobDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(paActUbiSegPobDTO.getPagina(), paActUbiSegPobDTO.getTamanioPagina());

        FiltroDTO filtro = paActUbiSegPobServiceRepo.obtenerPorFiltro(paActUbiSegPobDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaActUbiSegPob> listaPage = new PageImpl<>((List<PaActUbiSegPob>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(paActUbiSegPobMapper.paActUbiSegPobEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacHis por idPaUbicacion
     *
     * @param idPaUbicacion Long representa el identificador de la ubicación
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
//		List<PaActUbiDesagregacHisDTO> lista = paActUbiDesagregacHisMapper.paActUbiDesagregacHisEntitiesToDTO(
//				paActUbiDesagregacHisServiceRepo.obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacion(idPaUbicacion));
//		respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbicacionHis por idPaActividad
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbicacionHisPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        List<PaActUbicacionHis> lista2 = paActUbicacionHisServiceRepo
                .obtenerTodosPaActUbicacionHisPorIdPaActividad(idPaActividad);
        List<PaActUbicacionHisDTO> lista = paActUbicacionHisMapper.paActUbicacionHisEntitiesToDTO(lista2);
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaActividadAsociadaHis por su id
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaHisDTO obtenerPaActividadAsociadaHisPorId(Long idPaActividad) throws SpddExceptions {
        PaActividadAsociadaHis respuesta = paActividadAsociadaHisServiceRepo.obtener(idPaActividad);

        return respuesta != null ? paActividadAsociadaHisMapper.paActividadAsociadaHisEntityToDTO(respuesta)
                : new PaActividadAsociadaHisDTO();
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Desagregacion
     *
     * @param idDesagrega long de ID desagregacion a consultar
     * @param vigencia    Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaActUbiDesagregacion(Long idDesagrega, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
//		List<PaActUbiDesagregacionDTO> lista = paActUbiDesagregacionMapper.paActUbiDesagregacionEntitiesToDTO(
//				iPaActUbiDesagregacionServiceRepo.obtenerPaActubiDesagreacionPorIdyVigencia(idDesagrega, vigencia));
//		respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar poai
     *
     * @param idProyInversion Long que representa el identificador proyecto de inversion
     * @param idLsEtapa       Long que contiene el id Ls de la Etapa
     * @param idPlanApertura  Long de ID plan apertura a filtrar
     * @param vigencia        Long que representa la vigencia
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void copiarPOAI(Long idProyInversion, Long idLsEtapa, Long idPlanApertura, Long vigencia) throws SpddExceptions {
        paActividadAsociadaHisServiceRepo.copiarPOAI(idProyInversion, idLsEtapa, idPlanApertura, vigencia);

    }

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar al histórico de tablas de PA
     *
     * @param idPlanificacion     Long de ID del plan apertura
     * @param idLsEtapa           Long de id de la etapa (programacion,reprogramacion.actualizacion)
     * @param idProyectoInversion Long de ID del proyecto de inversión
     * @param idPlanDesarrollo    Long de ID plan de desarrollo para los indicadores
     * @param codigoEntidad       String de Codigo entidad para los indicadores
     * @param vigencia            Long de Vigencia para los indicadores
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void copiarHistoricoTablasPA(
            Long idPlanificacion, Long idLsEtapa, Long idProyectoInversion,
            Long idPlanDesarrollo, String codigoEntidad, Long vigencia) throws SpddExceptions {
        paActividadAsociadaHisServiceRepo.copiarHistoricoTablasPA(
                idPlanificacion, idLsEtapa, idProyectoInversion, idPlanDesarrollo, codigoEntidad, vigencia);

    }

    /**
     * Metodo que permite obtener todos los PaActividadAsociadaHis por su version
     *
     * @param version Long que contiene la version para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActividadAsociadaHisPorVersion(Long version) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActividadAsociadaHisDTO> lista = paActividadAsociadaHisMapper.paActividadAsociadaHisEntitiesToDTO(
                paActividadAsociadaHisServiceRepo.obtenerTodosPaActividadAsociadaHisPorVersion(version));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacHis por idPaUbicacion y vigencia
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacHisDTO> lista = paActUbiDesagregacHisMapper
                .paActUbiDesagregacHisEntitiesToDTO(paActUbiDesagregacHisServiceRepo
                        .obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacionYVigencia(idPaUbicacion, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActividadAsociadaHis por idProyInversion y version
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param version         Long que contiene la version para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActividadAsociadaHisPorIdProyInversionYVersion(Long idProyInversion, Long version)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActividadAsociadaHisDTO> lista = paActividadAsociadaHisMapper
                .paActividadAsociadaHisEntitiesToDTO(paActividadAsociadaHisServiceRepo
                        .obtenerTodosPaActividadAsociadaHisPorIdProyInversionYVersion(idProyInversion, version));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaPOAIInconsistencia por idPOAIProyecto
     *
     * @param idPOAIProyecto Long que contiene el id PO AI Proyecto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIInconsistenciaPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIInconsistenciaDTO> lista = paPOAIInconsistenciaMapper.paPOAIInconsistenciaEntitiesToDTO(
                paPOAIInconsistenciaServiceRepo.obtenerTodosPaPOAIInconsistenciaPorIdPOAIProyecto(idPOAIProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiSegMag por ubicación
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicación
     * @return un objeto de tipo GenericoDTO con la lista información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegMagPorUbicacion(Long idPaUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegMagDTO> lista = paActUbiSegMagMapper.paActUbiSegMagEntitiesToDTO(
                paActUbiSegMagServiceRepo.obtenerPaActUbiSegMagPorIdPaUbicacion(idPaUbicacion, null));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Consulta todos los registros de seguimiento para GSCSPoblacion
     *
     * @param idEtGrupo Long de id relación ubicación y GSCS
     * @return lista de coincidencias
     */
    public List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorIdEtGrupo(Long idEtGrupo) {
        return paActUbiSegCondServiceRepo.consultarTodosPaActUbiSegCondPorIdEtGrupo(idEtGrupo);
    }

    /**
     * Metodo que permite obtener todos los PaActUbicacion por medio de la denominación y actividad
     *
     * @param denominacion  String que representa el campo por el cual se va a filtar la denominación
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la lista información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarUbicacionPorDenominacionYIdPaActividad(String denominacion, Long idPaActividad)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionDTO> lista = paActUbicacionMapper.paActUbicacionEntitiesToDTO(
                paActUbicacionServiceRepo.obtenerPorDenominacionYPorIdActividad(denominacion, idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaCrp por idProyInversion
     *
     * @param peticion Objeto de tipo PaCrpDTO con los datos necesarios para la consulta
     * @return un objeto de tipo GenericoDTO con la lista información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaCrpPorIdProyInversionFiltrado(PaCrpDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getTamanioPagina() == null || peticion.getPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = paCrpServiceRepo.obtenerTodosPaCrpPorIdProyInversionFiltrado(peticion,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PaCrp> listaPage = new PageImpl<>((List<PaCrp>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());

        respuesta.setLstObjectsDTO(new ArrayList<>(paCrpMapper.paCrpEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la lista información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaActUbiSegPobPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegPobDTO> lista = paActUbiSegPobMapper.paActUbiSegPobEntitiesToDTO(
                paActUbiSegPobServiceRepo.consultarPaActUbiSegPobPorIdPaUbicacion(idPaUbicacion));
        respuesta.setLstObjectsDTO(new ArrayList(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Grupo Etario por Identificador Ubi Etario
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioDTO con la lista información correspondiente
     */
    public PaActUbiEtarioDTO obtenerGrupoEtarioPorIdUbiEtario(Long idUbiEtario) {
        PaActUbiEtarioDTO respuesta = paActUbiEtarioMapper
                .PaActUbiEtarioEntityToDTO(paActUbiEtarioServiceRepo.obtener(idUbiEtario));
        return respuesta;
    }

    /**
     * Metodo que obtiene una lista de PaTareaSegDTO por tarea.
     *
     * @param idTarea Long que representa el identificador de la tarea
     * @return un objeto de tipo GenericoDTO con la lista información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaTareaSegPorIdTarea(Long idTarea) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaTareaSegDTO> lista = paTareaSegMapper
                .paPaTareaSegEntitiesToDTO(paTareaSegServiceRepo.obtenerTodosTareaSegPorIdTarea(idTarea));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que obtiene una lista de PaTareaSegDTO por tarea sin importar version.
     *
     * @param idTarea Long que representa el identificador de la tarea
     * @return un objeto de tipo GenericoDTO con la lista información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaParaEliminar(Long idTarea) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaTareaSegDTO> lista = paTareaSegMapper
                .paPaTareaSegEntitiesToDTO(paTareaSegServiceRepo.obtenerTodosPaTareaSegPorIdTareaParaEliminar(idTarea));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Método que obtiene un objeto de tipo TareaSegDTO por idtarea, vigencia y mes.
     *
     * @param paTareaSegDTO Objeto de tipo PaTareaSegDTO con la infromacion correspondiente
     * @return un objeto de tipo PaTareaSegDTO con la lista información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegDTO obtenerPaTareaSegPorIdTareaYVigenciaYMes(PaTareaSegDTO paTareaSegDTO) throws SpddExceptions {
        PaTareaSegDTO respuesta = new PaTareaSegDTO();
        respuesta = paTareaSegMapper.paTareaSegEntityToDTO(paTareaSegServiceRepo.obtenerTareaSegPorIdTareaVigenciaYMes(
                paTareaSegDTO.getIdTarea(), paTareaSegDTO.getVigencia(), paTareaSegDTO.getMes()));
        return respuesta;
    }

    /**
     * Metodo que obtiene un objeto PaCronogramaPrograma por su id
     *
     * @param idProgramacion Long de identificador programacion
     * @return un objeto de tipo PaCronogramaProgramaDTO con la lista información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaDTO obtenerPaCronogramaProgramaPorIdProgramacion(Long idProgramacion)
            throws SpddExceptions {
        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();
        respuesta = paCronogramaProgramaMapper
                .paCronogramaProgramaEntityToDto(paCronogramaProgramaServiceRepo.obtener(idProgramacion));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros de PaTareaSeg por el identificador de la tarea y la vigencia y
     * ordenados por el mes
     *
     * @param paTareaSegDTO Objeto de tipo PaTareaSegDTO con la informacion correspondiente
     * @return un objeto de tipo PaCronogramaProgramaDTO con la lista información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosTareaSegPorIdTareaYVigencia(PaTareaSegDTO paTareaSegDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaTareaSegDTO> lista = paTareaSegMapper.paPaTareaSegEntitiesToDTO(paTareaSegServiceRepo
                .obtenerTodosTareaSegPorIdTareaYVigencia(paTareaSegDTO.getIdTarea(), paTareaSegDTO.getVigencia()));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los PaActUbiEtario por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtarioDTO> lista = paActUbiEtarioMapper.paActUbiEtarioEntitiesToDTO(
                paActUbiEtarioServiceRepo.obtenerGrupoEtarioPorIdPaActividad(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultor los sPaActUbiEtarioGrupo por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtarioGrupoDTO> lista = paActUbiEtarioGrupoMapper.paActUbiEtarioGrupoEntitiesToDTO(
                paActUbiEtarioGrupoServiceRepo.obetenerTodosPorIdActividad(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar las PaActUbiObraPot por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiObraPotPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPotObraDTO> lista = paActUbiPotObraMapper
                .paActUbiPotObraEntitiesToDTO(paActUbiPotObraServiceRepo.obtenerTodosPorIdPaActividad(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagVig por medio del identificador de ubiSeg
     *
     * @param idUbiSeg Long que representa el identificador de ubiSeg
     * @return una lista de tipo PaActUbiSegMagVig con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */

    public GenericoDTO obtenerTodosPaActUbiSegMagVigPorIdUbiSeg(Long idUbiSeg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegMagVigDTO> lista = paActUbiSegMagVigMapper
                .paActUbiSegMagVigEntitiesToDTO(paActUbiSegMagVigServiceRepo.obtenerTodosPorIdUbiSeg(idUbiSeg));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos el registro por su llave de unicidad
     *
     * @param idUbiSeg Long que representa el identificador de la ubiSeg
     * @param vigencia Long que representa la vigencia
     * @return un objeto de tipo PaActUbiSegMagVig con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagVigDTO obtenerPaActUbiSegMagVigPorIdUbiSegYVigencia(Long idUbiSeg, Long vigencia)
            throws SpddExceptions {
        PaActUbiSegMagVig paActUbiSegMagVig = paActUbiSegMagVigServiceRepo.obtenerPorIdUbiSegYVigencia(idUbiSeg,
                vigencia);

        return paActUbiSegMagVig != null ? paActUbiSegMagVigMapper.paActUbiSegMagVigEntityToDTO(paActUbiSegMagVig)
                : new PaActUbiSegMagVigDTO();
    }

    /**
     * Metodo que permite obtente un registro de PaActUbiSegMag por su llave de unicidad.
     *
     * @param idPaUbicacion   Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMag con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagDTO obtenerPaActUbiSegMagPorIdPaUbicacionYPlanificacion(Long idPaUbicacion, Long idPlanificacion)
            throws SpddExceptions {
        PaActUbiSegMag paActUbiSegMag = paActUbiSegMagServiceRepo.obtenerPorIdPaUbicacionYPlanificacion(idPaUbicacion, idPlanificacion);

        return paActUbiSegMag != null ? paActUbiSegMagMapper.paActUbiSegMagEntityToDTO(paActUbiSegMag)
                : new PaActUbiSegMagDTO();
    }

    /**
     * Metodo que permite obtener un registro de PaActUbiMag por su identificador
     *
     * @param idUbiSeg Long que representa el identificador del registro
     * @return un objeto de tipo PaActUbiSegMagDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */

    public PaActUbiSegMagDTO obtenerPaActUbiSegMagPorId(Long idUbiSeg) throws SpddExceptions {
        PaActUbiSegMag paActUbiSegMag = paActUbiSegMagServiceRepo.obtener(idUbiSeg);

        return paActUbiSegMag != null ? paActUbiSegMagMapper.paActUbiSegMagEntityToDTO(paActUbiSegMag)
                : new PaActUbiSegMagDTO();
    }

    /**
     * Metodo que permite obtener un PaCrpActividadSeg por idCrpSeg
     *
     * @param idCrpSeg    Long de indentificador Crp Seg
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo PaCrpActividadSegDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCrpActividadSegDTO obtenerPaCrpActividadSegPorIdCrpSeg(Long idCrpSeg, Long idActividad) throws SpddExceptions {
        PaCrpActividadSeg respuesta = paCrpActividadSegServiceRepo.obtenerTodosPorIdPaCrpActividadIdCrp(idActividad, idCrpSeg);

        return respuesta != null ? paCrpActividadSegMapper.paCrpActividadSegEntityToDTO(respuesta)
                : new PaCrpActividadSegDTO();
    }

    /**
     * Metodo que permite obtener todos los PaTareaSeg y filtrarlo por mes y ejecutado
     *
     * @param peticion Objeto de tipo PaTareaSegDTO con los datos necesarios para la consulta
     * @return un objeto de tipo PaCrpActividadSegDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutado(PaTareaSegDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getTamanioPagina() == null || peticion.getPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = paTareaSegServiceRepo.obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutado(peticion,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PaTareaSeg> listaPage = new PageImpl<>((List<PaTareaSeg>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());

        respuesta.setLstObjectsDTO(new ArrayList<>(paTareaSegMapper.paPaTareaSegEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaActUbiSegPob por su identificador
     *
     * @param idSegPob Long que representa el identificador de PaActUbiSegPob
     * @return un objeto de tipo PaActUbiSegPobDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegPobDTO consultarPaActUbiSegPobPorId(Long idSegPob) throws SpddExceptions {
        PaActUbiSegPob respuesta = paActUbiSegPobServiceRepo.obtener(idSegPob);

        return respuesta != null ? paActUbiSegPobMapper.paActUbiSegPobEntityToDTO(respuesta) : new PaActUbiSegPobDTO();
    }

    /**
     * Metodo que obtiene todos los PaActUbiDesagregaAnua por idPaUbicacion y vigOrigen
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro
     *                      principal
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(Long idPaUbicacion, Long vigOrigen)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregaAnuaDTO> lista = paActUbiDesagregaAnuaMapper
                .paActUbiDesagregaAnuaEntitiesToDTO(paActUbiDesagregaAnuaServiceRepo
                        .obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(idPaUbicacion, vigOrigen));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que obtiene todos los PaActUbiDesagregaAnuaHis por idPaUbicacion y vigOrigen
     *
     * @param idPaUbicacion          Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigOrigen              Long que representa la vigencia origen, es decir la vigencia seleccionada en el
     *                               filtro principal
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigenHis(
            Long idPaUbicacion, Long vigOrigen, Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagAnuaHisDTO> lista = paActUbiDesagAnuaHisMapper
                .paActUbiDesagAnuaHisEntitiesToDTO(paActUbiDesagAnuaHisServiceRepo
                        .obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigenHis(idPaUbicacion, vigOrigen, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos PaActUbiDesagregacion por idDesagrega
     *
     * @param idDesagrega long de ID desagregacion a consultar
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagrega(Long idDesagrega) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacionDTO> lista = paActUbiDesagregacionMapper.paActUbiDesagregacionEntitiesToDTO(
                paActUbiDesagregacionServiceRepo.obtenerTodosPaActUbiDesagregacionPorIdDesagrega(idDesagrega));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos PaActUbiDesagregacionHis por idDesagrega
     *
     * @param idDesagrega            long de ID desagregacion a consultar
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(Long idDesagrega, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacHisDTO> lista = paActUbiDesagregacHisMapper.paActUbiDesagregacHisEntitiesToDTO(
                paActUbiDesagregacHisServiceRepo.obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(idDesagrega, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagVig por medio del identificador de pa ubicacion y
     * el año de financiacion de PaActUbiSegMagVig
     *
     * @param idPaUbicacion    Long que representa el identificador de la ubicacion
     * @param yearFinanciacion Long que representa el año de financiacion por el cual se quiere filtrar
     * @return una lista de tipo PaActUbiSegMagVig con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacion(Long idPaUbicacion,
                                                                                        Long yearFinanciacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegMagVigDTO> lista = paActUbiSegMagVigMapper
                .paActUbiSegMagVigEntitiesToDTO(paActUbiSegMagVigServiceRepo
                        .obtenerTodosPorIdPaUbicacionYAnioFinanciacion(idPaUbicacion, yearFinanciacion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes contratadas y magnitudes Entregadas de
     * todas las ubicaciones de una actividad segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el año de financiacion
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiSegMagVig con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
            Long yearFinanciacion, Long idPaActividad, Long vigencia) throws SpddExceptions {
        return paActUbiSegMagVigServiceRepo
                .obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaPorYearFinanciacionYIdPaActividadYVigencia(
                        yearFinanciacion, idPaActividad, vigencia);
    }

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de una
     * actividad segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro
     *                         principal
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
            Long yearFinanciacion, Long idPaActividad, Long vigencia) throws SpddExceptions {
        return paActUbiSegMagVigServiceRepo
                .obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdPaActividadYVigencia(yearFinanciacion,
                        idPaActividad, vigencia);
    }

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas las ubicaciones de una actividad
     * segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro
     *                         principal
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
            Long yearFinanciacion, Long idPaActividad, Long vigencia) throws SpddExceptions {
        return paActUbiSegMagVigServiceRepo.obtenerConsolidadoDeGirosPorYearFinanciacionYIdPaActividadYVigencia(
                yearFinanciacion, idPaActividad, vigencia);
    }

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de todas
     * las actividad del proyecto de inversion segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro
     *                         principal
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
            Long yearFinanciacion, Long idProyInversion, Long vigencia) throws SpddExceptions {
        return paActUbiSegMagVigServiceRepo
                .obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdProyInversionYVigencia(yearFinanciacion,
                        idProyInversion, vigencia);
    }

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas todas las ubicaciones de todas las
     * actividad del proyecto de inversion segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro
     *                         principal
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
            Long yearFinanciacion, Long idProyInversion, Long vigencia) throws SpddExceptions {
        return paActUbiSegMagVigServiceRepo
                .obtenerConsolidadoDeGirosPorYearFinanciacionYIdProyInversionYVigencia(yearFinanciacion,
                        idProyInversion, vigencia);
    }

    /**
     * Metodo que permite obtener todos los registros por medio del identificador de la ubicacion y el año de
     * finanaciacion
     *
     * @param idPaUbicacion    Long que representa el identificador de la ubicacion
     * @param yearFinanciacion Long que representa el año de financiacion
     * @return una lista de tipo PaActUbiSegMag con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacion(Long idPaUbicacion,
                                                                                   Long yearFinanciacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegMagDTO> lista = paActUbiSegMagMapper.paActUbiSegMagEntitiesToDTO(paActUbiSegMagServiceRepo
                .obtenerTodosPorIdPaUbicacionYYearFinanciacion(idPaUbicacion, yearFinanciacion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun el proyecto de inversion especificado
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el
     * consolidado de giro
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdProyInversion(
            Long idProyInversion) throws SpddExceptions {
        return paActUbiSegMagServiceRepo.consultarConsolidadoDeCompromisosYGirosPorIdProyInversion(idProyInversion);
    }

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun la actividad de pa indicada
     *
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el
     * consolidado de giro
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdPaActividad(Long idPaActividad)
            throws SpddExceptions {
        return paActUbiSegMagServiceRepo.consultarConsolidadoDeCompromisosYGirosPorIdPaActividad(idPaActividad);
    }

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes contratadas por todas las ubicaciones de
     * la actividad pasada como parametro y por el yearFinanciacion especificado
     *
     * @param idPaActividad          Long que representa el identificador de la actividad
     * @param yearFinanciacion       Long que representa el year de financiacion
     * @param idPlanificacion        Long que representa el id de la planificacion
     * @param ubicacionesSeguimiento lista tipo Long de identificadores de seguimiento  de ubicaciones para filtrar la
     *                               consulta
     * @return un objeto de tipo BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacion(
            Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento) throws SpddExceptions {
        return paActUbiSegMagServiceRepo
                .consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCortePorIdActividadYYearFinanciacion(
                        idPaActividad, yearFinanciacion, idPlanificacion, ubicacionesSeguimiento);
    }

    /**
     * Metodo que permite obtener un PaActUbiDesagregaAnua porsu id
     *
     * @param idDesagrega long de ID desagregacion a consultar
     * @return un objeto de tipo PaActUbiDesagregaAnuaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiDesagregaAnuaDTO consultarPaActUbiDesagregaAnuaPorId(Long idDesagrega) throws SpddExceptions {
        PaActUbiDesagregaAnua respuesta = paActUbiDesagregaAnuaServiceRepo.obtener(idDesagrega);

        return respuesta != null ? paActUbiDesagregaAnuaMapper.paActUbiDesagregaAnuaEntityToDTO(respuesta)
                : new PaActUbiDesagregaAnuaDTO();
    }

    /**
     * Metodo que permite consultar la sumatoria de las magnitudes de grupo etario por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un objeto de tipo BigDecimal con el resultado de las sumatorias
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerTotalPorActividadYGrupoEtario(Long idPaActividad, Long idPoblacion) throws SpddExceptions {
        return paActUbiEtarioServiceRepo.obtenerTotalPorActividadYGrupoEtario(idPaActividad, idPoblacion);
    }

    /**
     * Metodo que permite consultar la sumatoria de las magnitudes de grupo etario por actividad con la nueva tabla de
     * seguimiento
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un objeto de tipo BigDecimal con el resultado de las sumatorias
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioSeg(Long idPaActividad, Long idPoblacion) throws SpddExceptions {
        return paActUbiEtarioServiceRepo.obtenerTotalPorActividadYGrupoEtarioSeg(idPaActividad, idPoblacion);
    }

    /**
     * Metodo que permite consultar los seguimientos de un indicador por vigencia y el identificador de PA
     *
     * @param idPaIndicador Long que representa el identificador un PaIndicador
     * @param vigencia      Long que representa la vigencia por la cual se quiere buscar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndSeguimientoDTO> lista = paIndSeguimientoMapper
                .paIndSeguimientoEntitiesToDTO(iPaIndSeguimientoServiceRepo
                        .obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(idPaIndicador, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Pa Ind Seguimiento por Identificador Pa Indicador y Vigencia Historico
     *
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia                 Long que representa la vigencia
     * @param idPlanValidacionAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndSeguimientoHisDTO> lista = paIndSeguimientoHisMapper
                .paIndSeguimientoEntitiesToDTO(iPaIndSeguimientoHisServiceRepo
                        .obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(idPaIndicador, vigencia, idPlanValidacionAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Devolucion
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param idIndicador   Long que representa el identificador del indicador
     * @return una lista de tipo BuzonNotificacionesDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BuzonNotificacionesDTO> consultarDevolucion(String codigoEntidad, Long idIndicador)
            throws SpddExceptions {
        return buzonNotificacionesMapper.buzonNotificacionesEntitiesToDTO(
                iBuzonNotificacioneServiceRepo.consultarDevolucionPorEntidadYIdIndicador(codigoEntidad, idIndicador));
    }

    /**
     * Metodo que me permite obtener el plan apertura por codigo entidad y planificacion
     *
     * @param codigoEntidad   String que representa el codigo de la entidad
     * @param idPlanificacion Long que representa el id de la planificacion
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(String codigoEntidad,
                                                                                       Long idPlanificacion) throws SpddExceptions {
        PaAfsPlanApertura respuesta = paAfsPlanAperturaServiceRepo
                .obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, idPlanificacion);

        return respuesta != null ? paAfsPlanAperturaMapper.paAfsPlanAperturaEntityToDTO(respuesta)
                : new PaAfsPlanAperturaDTO();
    }

    /**
     * Metodo que me permite obtener Version Pa Afs Plan Apertura por Codigo Entidad y Planificacion
     *
     * @param codigoEntidad   String que representa el codigo de la entidad
     * @param idPlanificacion Long que representa el id de la planificacion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerVersionPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(String codigoEntidad, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanAperturaDTO> lista = paAfsPlanAperturaMapper.paAfsPlanAperturaEntitiesToDTO(paAfsPlanAperturaServiceRepo
                .obtenerVersionPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, idPlanificacion));
        respuesta.setLstObjectsDTO(new ArrayList<Object>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaTareaSeg por idTarea, vigencia y mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @param mes      Long que representa el mes
     * @return un objeto de tipo PaTareaSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegDTO obtenerPaTareaSegPorIdTareaVigenciaYMes(Long idTarea, Long vigencia, Long mes)
            throws SpddExceptions {
        PaTareaSegDTO respuesta = new PaTareaSegDTO();
        respuesta = paTareaSegMapper.paTareaSegEntityToDTO(
                paTareaSegServiceRepo.obtenerTareaSegPorIdTareaVigenciaYMes(idTarea, vigencia, mes));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaAfsPlanApertura por id
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorId(Long id) throws SpddExceptions {

        return paAfsPlanAperturaMapper.paAfsPlanAperturaEntityToDTO(paAfsPlanAperturaServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite obtener todos los BpProyectoInversion por idPlanDesarrollo, codigoEntidad y idLsEstado
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad    String que indica el codigo de la entidad
     * @param idLsEstado       Long que representa el estado inscrito que puede tener el proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(Long idPlanDesarrollo,
                                                                                                  String codigoEntidad, Long idLsEstado) {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyectoInversionDTO> lista = bpProyectoInversionMapper
                .bpProyectosInversionEntitiesToDTO(iBpProyectoInversionServiceRepo
                        .obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(idPlanDesarrollo,
                                codigoEntidad, idLsEstado));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaInconsistencia por idProyInversion y idLsEstadoInc
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param idLsEstadoInc   Long que contiene el id ls del estado inc para filtrar la consulta
     * @param anio            Long que contiene el anio que  para filtrar la consulta
     * @param momentos        lista que contiene los momentos para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaInconsistenciaPorIdProyInversionYDiferenteIdLsEstadoInc(Long idProyInversion,
                                                                                             Long idLsEstadoInc,
                                                                                             Long anio, List<Long> momentos) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaInconsistenciaDTO> lista = paInconsistenciaMapper
                .paInconsistenciaEntitiesToDTO(paInconsistenciaServiceRepo
                        .obtenerTodosPaInconsistenciaPorIdProyInversionYDiferenteIdLsEstadoInc(idProyInversion, idLsEstadoInc, anio, momentos));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener Cronogramas por Vigencia
     *
     * @param vigencia Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerCronogramasPorVigencia(Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaDTO> lista = iPaCronogramaMapper
                .paCronogramaEntitiesToDto(iPaCronogramaServiceRepo.findByVigencia(vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<Object>(lista));
        return respuesta;

    }

    /**
     * Metodo que permite listar Tareas De Primer Nivel por Proyecto de Inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO listarTareasDePrimerNivelPorProyectoDeInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaDTO> lista = paCronogramaTareaMapper.paCronogramaTareaEntitiesToDTO(
                iPaCronogramaTareaServiceRepo.listarTareasDePrimerNivel(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<Object>(lista));
        return respuesta;

    }

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregaAnua por idProyInversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregaAnuaDTO> lista = paActUbiDesagregaAnuaMapper.paActUbiDesagregaAnuaEntitiesToDTO(
                paActUbiDesagregaAnuaServiceRepo.obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;

    }

    /**
     * Metodo que permite obtener Pa Tarea Seg por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PaTareaSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegDTO obtenerPaTareaSegPorId(Long id) throws SpddExceptions {

        PaTareaSeg respuesta = paTareaSegServiceRepo.obtener(id);

        return respuesta != null ? paTareaSegMapper.paTareaSegEntityToDTO(respuesta) : new PaTareaSegDTO();
    }

    /**
     * Metodo que permite ejecutar Sql GEO
     *
     * @param strQuery String que representa la Query de consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO ejecutarSqlGEO(String strQuery) throws SpddExceptions {
        GenericoDTO resultados = geoUbicacionPtActTxRepo.ejecutarSqlGEO(strQuery);
        return resultados != null ? resultados : new GenericoDTO();
    }

    /**
     * Metodo que permite cargar Meta Plan
     *
     * @param strQuery String que representa la Query de consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO cargarMetaPlan(String strQuery) throws SpddExceptions {
        GenericoDTO resultados = geoUbicacionPtActTxRepo.cargarMetaPlan(strQuery);
        return resultados != null ? resultados : new GenericoDTO();
    }

    /**
     * Metodo que permite GENERAR INCONSISTENCIAS POAI
     *
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion
     * @param codigoEntidad    String que indica el codigo de la entidad
     * @param idPdd            Long que representa el id del PDD
     * @param vigencia         Long que representa la vigencia
     * @param primeraEjecucion Int 1 si es primera ejecución dentro del flujo, 0 si es mas de una
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void inconsistenciasPOAI(Long idProyInversion, String codigoEntidad, Long idPdd, Long vigencia, int primeraEjecucion)
            throws SpddExceptions {
        paPOAIInconsistenciaServiceRepo.inconsistenciasPOAI(idProyInversion, codigoEntidad, idPdd, vigencia, primeraEjecucion);
    }

    /**
     * Metodo que permite obtener Geo Limit por Identificador Geo Limit Tx
     *
     * @param idGeoLimit Long que representa el identificador del GeoLimit
     * @return un objeto de tipo GeoLimit con la informacion correspondiente
     */
    public GeoLimit obtenerGeoLimitPorIdGeoLimitTx(Long idGeoLimit) {
        return iPaActUbicacionRepo.obtenerGeoLimitPorIdGeoLimitTx(idGeoLimit);
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Politica por Politica
     *
     * @param idProyPolitica Long que representa el identificador de la relacion entre proyecto de inversion y politica
     *                       publica
     * @return una lista de tipo PaActUbiPoliticaDTO con la informacion correspondiente
     */
    public List<PaActUbiPoliticaDTO> consultarPaActUbiPoliticaPorPolitica(Long idProyPolitica) {
        List<PaActUbiPolitica> list = iPaActUbiPoliticaServiceRepo.consultarPaActUbiPoliticaPorPolitica(idProyPolitica);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiPoliticaMapper.paActUbiPoliticaEntitiesToDTO(list);
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Obra Pot Por Identificador Pi Obra Pot
     *
     * @param idPiObraPot Long que representa el primary key de la relación
     * @return una lista de tipo PaActUbiPotObraDTO con la informacion correspondiente
     */
    public List<PaActUbiPotObraDTO> consultarPaActUbiObraPotPoridPiObraPot(Long idPiObraPot) {
        List<PaActUbiPotObra> list = paActUbiPotObraServiceRepo.consultarPaActUbiPotObraPorIdPiObraPot(idPiObraPot);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiPotObraMapper.paActUbiPotObraEntitiesToDTO(list);
    }

    /**
     * Metodo que permite consultar Ubi Etarios por Bp Identificador Poblacion
     *
     * @param idPoblacion Long que representa el identificador de la Poblacion
     * @return una lista de tipo PaActUbiEtarioDTO con la informacion correspondiente
     */
    public List<PaActUbiEtarioDTO> consultarUbiEtariosPorBpIdPoblacion(Long idPoblacion) {
        List<PaActUbiEtario> list = paActUbiEtarioGrupoServiceRepo.consultarUbiEtariosPorBpIdPoblacion(idPoblacion);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiEtarioMapper.paActUbiEtarioEntitiesToDTO(list);
    }

    /**
     * Metodo que permite consultar Todos Ubi Etario Grupo por Bp Identificador Etnico
     *
     * @param idEtnico        Long que representa el identificador de Etnico
     * @param idProyInversion Long que representa el proyecto de inversion a filtrar
     * @param idLsPoblacion   Long que representa el ID lista simple de poblacion asociada
     * @return una lista de tipo PaActUbiEtarioGrupoDTO con la informacion correspondiente
     */
    public List<PaActUbiEtarioGrupoDTO> consultarTodosUbiEtarioGrupoPorBpIdEtnico(Long idEtnico, Long idProyInversion, Long idLsPoblacion) {
        List<PaActUbiEtarioGrupo> list = paActUbiEtarioGrupoServiceRepo.consultarTodosUbiEtarioGrupoPorBpIdEtnico(
                idEtnico, idProyInversion, idLsPoblacion);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiEtarioGrupoMapper.paActUbiEtarioGrupoEntitiesToDTO(list);
    }

    /**
     * Metodo que permite obtener Grupo Etario por Identificador Ubicacion y Identificador Pa Actividad
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPaActividad Long que contiene el id del Pa Actividad para filtrar la consulta
     * @return una lista de tipo PaActUbiEtarioDTO con la informacion correspondiente
     */
    public List<PaActUbiEtarioDTO> obtenerGrupoEtarioPorIdUbicacionYIdPaActividad(Long idPaUbicacion, Long idPaActividad) {
        List<PaActUbiEtario> list = paActUbiEtarioGrupoServiceRepo.obtenerGrupoEtarioPorIdUbicacionYIdPaActividad(idPaUbicacion, idPaActividad);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiEtarioMapper.paActUbiEtarioEntitiesToDTO(list);
    }

    /**
     * Metodo que permite obtener Grupo Etario Seg por Identificador Ubicacion y Identificador Pa Actividad
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPaActividad Long que contiene el id del Pa Actividad para filtrar la consulta
     * @return una lista de tipo aActUbiEtarioSegDTO con la informacion correspondiente
     */
    public List<PaActUbiEtarioSegDTO> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividad(Long idPaUbicacion, Long idPaActividad) {
        List<PaActUbiEtarioSeg> list = paActUbiEtarioGrupoServiceRepo.obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividad(idPaUbicacion, idPaActividad);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiEtarioSegMapper.paActUbiEtarioSegEntitiesToDTO(list);
    }

    /**
     * Metodo que permite obtener Grupo Etario por Actividad
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerGrupoEtarioPorActividad(Long idActividad) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtarioDTO> lista = paActUbiEtarioMapper.paActUbiEtarioEntitiesToDTO(
                paActUbiEtarioServiceRepo.obtenerGrupoEtarioPorActividad(idActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener Temas Transversales Actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerTemasTransversalesActividad(Long idPaActividad) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiTransvDTO> lista = paActUbiTransvMapper.paActUbiTransvEntitiesToDTO(
                paActUbiTransvServiceRepo.obtenerTemasTransversalesActividad(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(Long.parseLong(String.valueOf(lista.size())));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Consolidado de Recursos Ejecutados de Pa Act Ubi Seg Mag Vig Actividad
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     */
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigActividad(Long idActividad) {
        return paActUbiDesagregacionServiceRepo.obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigActividad(idActividad);
    }

    /**
     * Metodo que permite consultar Vista Ubicacion
     *
     * @param ub Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarVistaUbicacion(Long ub) {
        GenericoDTO resultados = geoUbicacionPtActTxRepo.consultarVistaUbicacion(ub);
        return resultados != null ? resultados : new GenericoDTO();
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Seg Mag por identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigencia      Long que representa la vigencia de planificacion a filtrar
     * @return una lista de tipo PaActUbiSegMag con la informacion correspondiente
     */
    public List<PaActUbiSegMag> obtenerPaActUbiSegMagPorIdPaUbicacion(Long idPaUbicacion, Long vigencia) {
        return paActUbiSegMagServiceRepo.obtenerPaActUbiSegMagPorIdPaUbicacion(idPaUbicacion, vigencia);
    }

    /**
     * Metodo que permite obtener por Entidad
     *
     * @param codigoEntidad String que indica el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPorEntidad(String codigoEntidad) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanApertura> listaPaAfsPlanApertura = paAfsPlanAperturaServiceRepo
                .obtenerPorEntidad(codigoEntidad);
        List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = paAfsPlanAperturaMapper
                .paAfsPlanAperturaEntitiesToDTO(listaPaAfsPlanApertura);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaAfsPlanAperturaDto));
        return respuesta;

    }

    /**
     * Metodo que permite obtener por Identificador Tema Identificador Planificacion
     *
     * @param idTema          Long que contiene el id del tema para filtrar la consulta
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPorIdTemaIdPlanificacion(Long idTema, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanApertura> listaPaAfsPlanApertura = paAfsPlanAperturaServiceRepo
                .obtenerPorIdTemaIdPlanificacion(idTema, idPlanificacion);
        List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = paAfsPlanAperturaMapper
                .paAfsPlanAperturaEntitiesToDTO(listaPaAfsPlanApertura);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaAfsPlanAperturaDto));
        return respuesta;
    }

    /**
     * Metodo que permite obtener por Identificador Tema Identificador Planificacion para seguimiento
     *
     * @param idTema          Long que contiene el id del tema para filtrar la consulta
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPorIdTemaIdPlanificacionSeg(Long idTema, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanValidacion> listaPaAfsPlanValidacion = iPaAfsPlanValidacionServiceRepo
                .obtenerPorIdTemaIdPlanificacion(idTema, idPlanificacion);
        List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacionDto = paAfsPlanValidacionMapper
                .paAfsPlanValidacionEntitiesToDTO(listaPaAfsPlanValidacion);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaAfsPlanValidacionDto));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Pa Act Ubi Desagrega Anua por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagregaAnua con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return paActUbiDesagregaAnuaServiceRepo.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(idPaUbicacion);
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob por Pa Ubicacion Ubi Etario Fecha Reporte
     *
     * @param idPaUbicacion   Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idUbiEtario     Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPob con la informacion correspondiente
     */
    public List<PaActUbiSegPob> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporte(Long idPaUbicacion, Long idUbiEtario, Long idPlanificacion) {
        return paActUbiSegPobServiceRepo.consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporte(idPaUbicacion, idUbiEtario, idPlanificacion);
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubi Seg Cond por Identificador Seg Pob
     *
     * @param idSegPob Long que contiene el id SegPob para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarTodosPaActUbiSegCondPorIdSegPob(Long idSegPob) {
        return paActUbiSegCondServiceRepo.consultarTodosPaActUbiSegCondPorIdSegPob(idSegPob);
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Cond por Identificador
     *
     * @param idSegCond Long que representa el identificador Seg Cond
     * @return un objeto de tipo PaActUbiSegCondDTO con la informacion correspondiente
     */
    public PaActUbiSegCondDTO consultarPaActUbiSegCondPorId(Long idSegCond) {
        PaActUbiSegCond registro = paActUbiSegCondServiceRepo.obtener(idSegCond);
        return registro == null ? new PaActUbiSegCondDTO() : paActUbiSegCondMapper.paActUbiSegCondEntityToDTO(registro);
    }

    /**
     * Metodo que permite obtener Etario Grupo por Identificador Ubi Etario Seguimiento
     *
     * @param idUbiEtario Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEtarioGrupoPorIdUbiEtarioSeguimiento(Long idUbiEtario) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtaGrupoSeg> lista = paActUbiEtarioGrupoServiceRepo.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioSeguimiento(idUbiEtario);
        List<PaActUbiEtaGrupoSegDTO> listaDTO = paActUbiEtaGrupoSegMapper.paActUbiEtarioGrupoSegEntitiesToDTO(lista);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_PLAN_DESARROLLO,
                        PaqueteMensajeEnum.MENSAJES, null));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubi Seg Cond por Identificador Seg Pob y Identificador Etario Grupo
     *
     * @param idSegPob  Long que contiene el id SegPob para filtrar la consulta
     * @param idEtGrupo Long que representa el identificador del grupo etario
     * @return una lista de tipo PaActUbiSegCondDTO con la informacion correspondiente
     */
    public List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorIdSegPobYIdEtGrupo(Long idSegPob, Long idEtGrupo) {
        List<PaActUbiSegCond> list = paActUbiSegCondServiceRepo.consultarTodosPaActUbiSegCondPorIdSegPobYIdEtGrupo(idSegPob, idEtGrupo);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiSegCondMapper.paActUbiSegCondEntitiesToDTO(list);
    }

    /**
     * Metodo que permite actualizar Estado Actividad Asociada
     *
     * @param idEstado      Long que representa el identificador del estado
     * @param idPaActividad Long que representa el identificador de la actividad
     */
    public void actualizarEstadoActividadAsociada(Long idEstado, Long idPaActividad) {
        paActividadAsociadaServiceRepo.actualizarEstadoActividadAsociada(idEstado, idPaActividad);

    }

    /**
     * Metodo que permite obtener Todos Geo Ubicacion Pg Act Tx por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return una lista de tipo GeoUbicacionPgActTxDTO con la informacion correspondiente
     */
    public List<GeoUbicacionPgActTxDTO> obtenerTodosGeoUbicacionPgActTxPorIdPaUbicacion(Long idPaUbicacion) {
        return geoUbicacionPgActTxMapper.geoUbicacionPgActTxEntitiesToDTO(
                geoUbicacionPgActTxRepo.obtenerPorIdubicacion(idPaUbicacion));
    }

    /**
     * Metodo que permite obtener Todos Geo Ubicacion Pt Act Tx por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return una lista de tipo GeoUbicacionPtActTxDTO con la informacion correspondiente
     */
    public List<GeoUbicacionPtActTxDTO> obtenerTodosGeoUbicacionPtActTxPorIdPaUbicacion(Long idPaUbicacion) {
        return geoUbicacionPtActTxMapper.geoUbicacionPtActTxEntitiesToDTO(
                geoUbicacionPtActTxRepo.obtenerPorIdubicacion(idPaUbicacion));
    }

    /**
     * Metodo que permite obtener Todos Geo Ubicacion Pl Act Tx por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return una lista de tipo GeoUbicacionPlActTxDTO con la informacion correspondiente
     */
    public List<GeoUbicacionPlActTxDTO> obtenerTodosGeoUbicacionPlActTxPorIdPaUbicacion(Long idPaUbicacion) {
        return geoUbicacionPlActTxMapper.geoUbicacionPlActTxEntitiesToDTO(
                geoUbicacionPlActTxRepo.obtenerPorIdubicacion(idPaUbicacion));
    }

    /**
     * Metodo que permite consultar los seguimientos de un indicador por vigencia y el identificador de PA
     *
     * @param idPaIndicador Long que representa el identificador un PaIndicador
     * @param vigencia      Long que representa la vigencia por la cual se quiere buscar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaIndSeguimientoDTO> obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions {

        List<PaIndSeguimientoDTO> lista = paIndSeguimientoMapper
                .paIndSeguimientoEntitiesToDTO(iPaIndSeguimientoServiceRepo
                        .obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(idPaIndicador, vigencia));
        return lista;
    }

    /**
     * Metodo que permite consultar los seguimientos de un indicador por vigencia y el identificador de PA HISTORICO
     *
     * @param idPaIndicador            Long que representa el identificador un PaIndicador
     * @param vigencia                 Long que representa la vigencia por la cual se quiere buscar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de tipo PaIndSeguimientoHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaIndSeguimientoHisDTO> obtenePaIndSeguimientoPorIdPaIndicadoryVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paIndSeguimientoHisMapper
                .paIndSeguimientoEntitiesToDTO(iPaIndSeguimientoHisServiceRepo
                        .obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(idPaIndicador, vigencia, idPlanValidacionAnterior));
    }

    /**
     * Metodo que obtiene todos los seguimientos de indicadores por indicador menores o iguales al año a consultar
     *
     * @param idPaIndicador Long de ID del indicador
     * @param vigencia      Long que representa la vigencia
     * @return lista de seguimientos de indicadores
     * @throws SpddExceptions excepción general de Segplan
     */
    public List<PaIndSeguimientoDTO> obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions {
        return paIndSeguimientoMapper
                .paIndSeguimientoEntitiesToDTO(iPaIndSeguimientoServiceRepo
                        .obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(idPaIndicador, vigencia));
    }

    /**
     * Metodo que permite consultar las planificacione de un idPlanDesarrollo y vigencia
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia por la cual se quiere buscar
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaAfsPlanificacionDTO> consultarTodosPlanificacionPorIdPlanDesarrolloYVigencia(Long idPlanDesarrollo, Long vigencia, Long idLsProceso)
            throws SpddExceptions {
        List<PaAfsPlanificacionDTO> lista = paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(
                iPaAfsPlanificacionServiceRepo.consultarTodosPlanificacionPorIdPlanDesarrolloYVigencia(idPlanDesarrollo, vigencia, idLsProceso));
        return lista;
    }

    /**
     * Metodo que permite consultar Todos Plan Vigencia Planificacion
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia por la cual se quiere buscar
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPlanVigenciaPlanificacion(Long idPlanDesarrollo, Long vigencia, Long idLsProceso) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanificacionDTO> lista = paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(
                iPaAfsPlanificacionServiceRepo.consultarTodosPlanificacionPorIdPlanDesarrolloYVigencia(idPlanDesarrollo, vigencia, idLsProceso));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite dar Fecha Reporte Todos
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO fechaReporteTodos(Long idPlanDesarrollo, Long idLsProceso) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanificacionDTO> lista = paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(
                iPaAfsPlanificacionServiceRepo.fechaReporteTodos(idPlanDesarrollo, idLsProceso));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener la magnitud entregada
     *
     * @param idMetaPlan Long que contiene el id del Meta Plan para filtrar la consulta
     * @param vigencia   Long que representa la vigencia por la cual se quiere buscar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerSeguimientoUbicacionMagnitugEntregada(Long idMetaPlan, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegMagVigDTO> lista = paActUbiSegMagVigMapper
                .paActUbiSegMagVigEntitiesToDTO(paActUbiSegMagVigServiceRepo
                        .obtenerSeguimientoUbicacionMagnitugEntregada(idMetaPlan, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite consultar Pa Act Ubicacion por Cod Limit
     *
     * @param codLimit Long que representa el Codigo limite a validar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarPaActUbicacionPorCodLimit(Long codLimit) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionDTO> lista = new ArrayList<PaActUbicacionDTO>();
        List<GeoLimitTx> lstGeoLimitTx = iGeoLimitTxServiceRepo.obtenerGeoLimitTxPorIdGeoLimit(codLimit);
        for (GeoLimitTx geoLimit : lstGeoLimitTx) {
            lista.addAll(paActUbicacionMapper.paActUbicacionEntitiesToDTO(paActUbicacionServiceRepo
                    .consultarPaActUbicacionPorCodLimit(geoLimit.getIdGeoLimit())));
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Plan Validacion por Planificacion
     *
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarTodosPlanValidacionPorPlanificacion(Long idPlanificacion) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanValidacion> listaPlanValidacion = iPaAfsPlanValidacionServiceRepo.obtenerPorIdPlanificacion(idPlanificacion);
        respuesta.setLstObjectsDTO(
                new ArrayList<>(paAfsPlanValidacionMapper.paAfsPlanValidacionEntitiesToDTO(listaPlanValidacion)));
        return respuesta;
    }

    /**
     * Metodo que permite obtener por Identificador Actividad Filtro Ubicacion Inversion
     *
     * @param peticion objeto de tipo PaActividadAsociadaDTO con la informacion a filtrar
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     */
    public PaActividadAsociadaDTO obtenerPorIdActividadFiltroUbicacionInversion(PaActividadAsociadaDTO peticion) {
        PaActividadAsociadaDTO respuesta = paActividadAsociadaMapper
                .paActividadAsociadaEntityToDTO(paActividadAsociadaServiceRepo
                        .obtenerPorIdActividadFiltroUbicacionInversion(peticion.getIdActividad(), peticion.getDescripcion()));
        return respuesta != null ? respuesta : new PaActividadAsociadaDTO();
    }

    //********************* Junior Bonilla - Savne SAS - Reportes PA CRP*********************

    /**
     * Metodo que obtiene lista de todos los planes de desarrollo
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getCRPSelectPdd_Ss() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getCRPSelectPdd();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de entidades alcaldias
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPACRPSelectEntidad_Ss() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPACRPSelectEntidad();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene parametros para validacion de historico, actual por plan de desarrollo
     *
     * @param param String de uso general para enviar multiples valores separados por - tiene plan de desarrollo y
     *              entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPACRPGetParameters_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPACRPGetParameters(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de proyectos por entidad
     *
     * @param param de uso general para enviar multiples valores separados por - aunque actualmente solo se recibe el
     *              codigo de entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPACRPSelectProject_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPACRPSelectProject(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    //*********************Junior Bonilla - Savne SAS - Reportes PA POAI*********************

    /**
     * Metodo que obtiene lista de anios por plan de desarrollo
     *
     * @param pdd String de plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPAPOAISelectAnio_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectAnio(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene validacion de entidades si es alcaldia o no
     *
     * @param entidad String de entidad para validar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectValidarEntidad_Ss(String entidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectValidarEntidad(entidad);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de entidades
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectEntidad_Ss() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectEntidad();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de localidades
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectLocalidad_Ss() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectLocalidad();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de ubicaciones UPZ por localidad
     *
     * @param localidad String de localidad para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectUpz_Ss(String localidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectUpz(localidad);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de ubicaciones UPR por localidad
     *
     * @param localidad String de localidad para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectUpr_Ss(String localidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectUpr(localidad);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de departamentos
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectDepartamento_Ss() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectDepartamento();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de municipios por departamento
     *
     * @param departamento String de departamento para filtrar los municipios
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectMunicipio_Ss(String departamento) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectMunicipio(departamento);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de ubicaciones por municipio y departamento
     *
     * @param param String que contiene la informacion del departamento y municipio
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectUbicaciones_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectUbicaciones(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Proyectos dependiendo de anio de vigencia, id_entidad, anio y plan de desarrollo
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene id_entidad, anio, plan
     *              de desarrollo y anio de vigencia
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectProyecto_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectProyecto(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de sectores
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectSector_Ss() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectSector();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de entidades por sector
     *
     * @param sector String de sector para filtrar las entidades
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectEntidadSec_Ss(String sector) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectEntidadSec(sector);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de nombres de los niveles del plan de desarrollo de cod_nivel 1
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectNivel1_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectNivel1(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de nombres de los niveles del plan de desarrollo de cod_nivel 2
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaPOAISelectNivel2_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaPOAISelectNivel2(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }
    //*********************Junior Bonilla - Savne SAS - Reportes PA IA*********************

    /**
     * Metodo que obtiene lista Procesos que se realiza a las planificacionesde del modulo de reportes Inconsistencias y
     * alertas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaIaSelectVersion_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaIaSelectVersion(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Fecha de reporte por proceso del modulo de reportes Inconsistencias y alertas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaIaSelectFecha_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaIaSelectFecha(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de entidades por reporte del modulo de reportes Inconsistencias y alertas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaIaSelectEntidad_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaIaSelectEntidad(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de proyectos del modulo de reportes Inconsistencias y alertas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              anio, version, planificacion y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaIaSelectProyecto_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaIaSelectProyecto(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de tipos de inconsistencias y alertas del modulo de reportes Inconsistencias y alertas
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaIaSelectTipo_Ss() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaIaSelectTipo();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene fecha inicio y final de una planificacion del modulo de reportes Inconsistencias y alertas
     *
     * @param plan String de planificacion para obtener valores
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaIaDateByPlan_Ss(String plan) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaIaDateByPlan(plan);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    //*********************Junior Bonilla - Savne SAS - Reportes PA Componente de gestion*********************

    /**
     * Metodo que obtiene lista Proceso que se realiza a las planificaciones del modulo de reportes Componente de
     * gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCgSelectVersion_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCgSelectVersion(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Fechas de reporte de proceso del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio y version
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCgSelectFecha_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCgSelectFecha(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de entidades del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio y version
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCgSelectEntidad_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCgSelectEntidad(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Nombres de los niveles del plan de desarrollo del modulo de reportes Componente de
     * gestion nivel 1
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version y planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCgSelectNivel1_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCgSelectNivel1(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Nombres de los niveles del plan de desarrollo del modulo de reportes Componente de
     * gestion nivel 2
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version, planificacion y nivel 1
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCgSelectNivel2_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCgSelectNivel2(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Sectores de clasificación de las entidades del modulo de reportes Componente de
     * gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version, planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCgSelectSector_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCgSelectSector(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de entidades alcaldias del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version, planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCgSelectAlcaldia_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCgSelectAlcaldia(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de lineas de inversion del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version, alcaldia y planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCgSelectLineaInversion_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCgSelectLineaInversion(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de equipamientos del modulo de reportes Ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              entidad y proyecto
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectEquipamiento_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectEquipamiento(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene estado de planificacion del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el version,
     *              planificacion y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCgSelectValidatePLanificaion_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCgSelectValidatePLanificaion(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }
    //*********************Junior Bonilla - Savne SAS - Reportes PA CT*********************

    /**
     * Metodo que obtiene lista de Proyectos de inversión del modulo de reportes cronograma de tareas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCtSelectProyecto_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCtSelectProyecto(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de
     * tareas nivel 1
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCtSelectNivel1_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCtSelectNivel1(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de
     * tareas nivel 2
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, y nivel 1
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCtSelectNivel2_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCtSelectNivel2(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de
     * tareas nivel 3
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, nivel 1 y nivel 2
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCtSelectNivel3_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCtSelectNivel3(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene cantidad de niveles de un plan de desarrollo de nivel 3 del modulo de reportes cronograma de
     * tareas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte y plan de
     *              desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCtSelectnivelsPdd_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCtSelectnivelsPdd(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }
    //*********************Junior Bonilla - Savne SAS - Reportes PA Ubicacion de inversion*********************

    /**
     * Metodo que obtiene lista entidades del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUISelectEntidad_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUISelectEntidad(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista proyectos del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUISelectProyecto_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUISelectProyecto(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista Metas del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUISelectMetas_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUISelectMetas(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de
     * inversion nivel 3
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              nivel 1 y nivel 2
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUISelectNivel3_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUISelectNivel3(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de
     * inversion nivel 4
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              nivel 3
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUISelectNivel4_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUISelectNivel4(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de
     * inversion nivel 5
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              nivel 4
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUISelectNivel5_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUISelectNivel5(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de
     * inversion nivel 6
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              nivel 5
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUISelectNivel6_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUISelectNivel6(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de
     * inversion nivel 7
     *
     * @param param Striing de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              nivel 6
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUISelectNivel7_Ss(String param) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUISelectNivel7(param);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    //*********************Fernando Manjarres Reportes PA Corpodesarrollo*********************

    /**
     * Metodo que permite obtener Pa Ci Selecionar Pdd_Ss
     *
     * @param reporte String que contiene el reporte para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCiSelectPdd_Ss(String reporte) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCiSelectPdd(reporte);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Todos Seleccionar Pdd
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaAllSelectPdd() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        ReglaNegocioLsDTO reglaVigente = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE);
        ReglaNegocioLsDTO reglaFinalizado = sessionConsultarAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO);
        List<PddDTO> lista = pddMapper.pddEntitiesToDTO(pddServiceRepo.obtenerPorEstadoVigenteyFinalizado(reglaVigente.getValor(), reglaFinalizado.getValor()));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Seleccionar Version
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaSelectVersion() throws SpddExceptions {
        GenericoDTO listaSimple = new GenericoDTO();
        listaSimple = sessionConsultarAFS.obtenerArgumentoSinPoai(NHSPDDConstantes.NOMBRE_LISTA_SIMPLE_SEGUIMIENTO, NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);
        return listaSimple;
    }

    /**
     * Metodo que permite obtener Pa Seleccionar Entidad
     *
     * @param idArgumento     Long que contiene el id del arguemento para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaSelectEntidad(Long idArgumento, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        ReglaNegocioLsDTO reglaNegocioPlanificacionSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        if (idArgumento.equals(reglaNegocioPlanificacionSeguimiento.getValor())) {
            respuesta = sessionFacadePA.consultarTodosPlanValidacionPorPlanificacion(idPlanificacion);
        } else {
            respuesta = sessionFacadePA.obtenerPlanAperturaPorPlanificacion(idPlanificacion);
        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Anio_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCiSelectAnio_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCiSelectAnio(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Version_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCiSelectVersion_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCiSelectVersion(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Fecha_Ss
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaCiSelectFecha_Ss(String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCiSelectFecha(para);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Entidad_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectEntidad_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCiSelectEntidad(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Sector_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectSector_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCiSelectSector(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Nivel1_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectNivel1_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCiSelectNivel1(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Nivel2_Ss
     *
     * @param nivel1 String que representa el nivel 1
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectNivel2_Ss(String nivel1) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaCiSelectNivel2(nivel1);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Act Unicacion por Identificador Actividad y Denominacion y Direccion
     *
     * @param idPaActividad Long que representa el identificador de la actividad de PA
     * @param direccion     String que representa la dirección por la cual se va a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(Long idPaActividad, String direccion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionDTO> lista = paActUbicacionMapper.paActUbicacionEntitiesToDTO(
                paActUbicacionServiceRepo.obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(idPaActividad, direccion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Planificacion por Identificadion Planificacion
     *
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanificacionDTO consultarTodosPlanificacionPorIdPlanificacion(Long idPlanificacion) throws SpddExceptions {
        return paAfsPlanificacionMapper.paAfsPlanificacionEntityToDTO(iPaAfsPlanificacionServiceRepo.obtener(idPlanificacion));
    }

    /**
     * Metodo que permite consultar Pa Actividad Asociada Programada por Identificador Actividad
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @param anioVigente Long que contiene el año Vigente para filtrar la consulta
     * @return un objeto de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     */
    public PaActividadAsociadaDTO consultarPaActividadAsociadaProgramadaPorIdActividad(Long idActividad, Long anioVigente) {
        PaActividadAsociada paActividadAsociada = paActividadAsociadaServiceRepo.obtenerProgramadaPorIdActividad(idActividad, anioVigente);

        return paActividadAsociada != null
                ? paActividadAsociadaMapper.paActividadAsociadaEntityToDTO(paActividadAsociada)
                : new PaActividadAsociadaDTO();
    }

    /**
     * Metodo que permite consultar Pa Actividad Asociada Programada por Identificador Actividad Historico
     *
     * @param idActividad              Long que representa el identificador de la actividad
     * @param anioVigente              Long que contiene el año Vigente para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaHisDTO consultarPaActividadAsociadaProgramadaPorIdActividadHis(Long idActividad, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions {
        PaActividadAsociadaHis paActividadAsociada = paActividadAsociadaHisServiceRepo.obtenerProgramadaPorIdActividadHis(idActividad, anioVigente, idPlanValidacionAnterior);
        return paActividadAsociada != null
                ? paActividadAsociadaHisMapper.paActividadAsociadaHisEntityToDTO(paActividadAsociada)
                : new PaActividadAsociadaHisDTO();
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Programada por Identificador Pa Actividad
     *
     * @param idPaActividad Long que contiene el id del Pa Actividad para filtrar la consulta
     * @param anioVigente   Long que contiene el año Vigente para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarTodosPaActUbicacionProgramadaPorIdPaActividad(Long idPaActividad, Long anioVigente) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionDTO> listaPaActUbicacionDTO = paActUbicacionMapper
                .paActUbicacionEntitiesToDTO(paActUbicacionServiceRepo.obtenerTodosProgramadasPorIdPaActividadYAnioVigente(idPaActividad, anioVigente));
        listaPaActUbicacionDTO.forEach(p -> p.setTieneProgramacionMagnitudRecursos(true));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Programada por Identificador Pa Actividad Historico
     *
     * @param idPaActividad            Long que contiene el id del Pa Actividad para filtrar la consulta
     * @param anioVigente              Long que contiene el año Vigente para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbicacionProgramadaPorIdPaActividadHis(Long idPaActividad, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionHisDTO> listaPaActUbicacionDTO = paActUbicacionHisMapper
                .paActUbicacionHisEntitiesToDTO(paActUbicacionHisServiceRepo.obtenerTodosProgramadasPorIdPaActividadYAnioVigenteHis(idPaActividad, anioVigente, idPlanValidacionAnterior));
        listaPaActUbicacionDTO.forEach(p -> p.setTieneProgramacionMagnitudRecursos(true));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacionDTO));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Programada por Identificador Pa Actividad Not In Programada
     * Magnitud
     *
     * @param idPaActividad             Long que contiene el id del Pa Actividad para filtrar la consulta
     * @param idsUbicacionesDescartadas Lista de ids de las ubicaciones Descartadas
     * @return una lista de tipo PaActUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbicacionDTO> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitud(
            Long idPaActividad, List<Long> idsUbicacionesDescartadas) throws SpddExceptions {
        return paActUbicacionMapper
                .paActUbicacionEntitiesToDTO(
                        paActUbicacionServiceRepo.consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitud(
                                idPaActividad, idsUbicacionesDescartadas));
    }

    /**
     * Metodo que permite consular Todos Pa Act Ubicacion Programada Por Identificador Pa Actividad Not In Programada
     * Magnitud Historico
     *
     * @param idPaActividad             Long que contiene el id del Pa Actividad para filtrar la consulta
     * @param idsUbicacionesDescartadas Lista de ids de las ubicaciones Descartadas
     * @param idPlanValidacionAnterior  Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaActUbicacionHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbicacionHisDTO> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitudHis(Long idPaActividad, List<Long> idsUbicacionesDescartadas, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paActUbicacionHisMapper
                .paActUbicacionHisEntitiesToDTO(
                        paActUbicacionHisServiceRepo.consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitudHis(
                                idPaActividad, idsUbicacionesDescartadas, idPlanValidacionAnterior));
    }

    /**
     * Metodo que me permite obtener ids de ubicacion por idPlanDesarrollo, idMeta,idProyecto, nivel1, nivel2, nivel3,
     * nivel4, nivel5, nivel6,nivel7 y equipamiento
     *
     * @param param String de paramentro de uso general que contiene varios valores separados por -, incluye
     *              idPlanDesarrollo, idMeta,idProyecto, nivel1, nivel2, nivel3, nivel4, nivel5, nivel6,nivel7 y
     *              equipamiento
     * @return Lista de PaActUbicacion
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO consultarPaUiIdUbicacion(String param) throws SpddExceptions {
        return paActUbicacionHisServiceRepo.consultarPaUiIdUbicacion(param);
    }

    /**
     * Metodo que me permite obtener codigos, tipos y ids de ubicacion por idUbicacion
     *
     * @param idUbicacion lista de ids de ubicaciones para filtrar
     * @return objeto GenericoDTO con informacion filtrada
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO consultarPaUiCodUbicacion(List<Long> idUbicacion) throws SpddExceptions {
        return paActUbicacionHisServiceRepo.consultarPaUiCodUbicacion(idUbicacion);
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Programada por Identificador Pa Actividad y Direccion y Not
     * In Programada Magnitud
     *
     * @param idPaActividad             Long que contiene el id del Pa Actividad para filtrar la consulta
     * @param direccion                 String que representa la dirección por la cual se va a filtrar
     * @param idsUbicacionesDescartadas Lista de ids de las ubicaciones Descartadas
     * @return una lista de tipo PaActUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbicacionDTO> consultarTodosPaActUbicacionProgramadaPorIdPaActividadYDireccionYNotInProgramadaMagnitud(Long idPaActividad, String direccion, List<Long> idsUbicacionesDescartadas) throws SpddExceptions {
        return paActUbicacionMapper
                .paActUbicacionEntitiesToDTO(
                        paActUbicacionServiceRepo.consultarTodosPaActUbicacionProgramadaPorIdPaActividadYDireccionYNotInProgramadaMagnitud(
                                idPaActividad, direccion, idsUbicacionesDescartadas));
    }

    /**
     * Metodo que permite obtener por Identificador Actividad Filtro Ubicacion Inversion Programada
     *
     * @param peticion    objeto de tipo BpProyInvActividadDTO que contiene la informacion necesaria
     * @param anioVigente Long que representa el año vigente
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     */
    public PaActividadAsociadaDTO obtenerPorIdActividadFiltroUbicacionInversionProgramada(BpProyInvActividadDTO peticion, Long anioVigente) {
        PaActividadAsociadaDTO respuesta = paActividadAsociadaMapper
                .paActividadAsociadaEntityToDTO(paActividadAsociadaServiceRepo
                        .obtenerPorIdActividadFiltroUbicacionInversionProgramada(peticion.getIdActividad(), peticion.getDescripcion(), anioVigente));
        return respuesta != null ? respuesta : new PaActividadAsociadaDTO();
    }

    /**
     * Metodo que permite obtener por Identificador Actividad Filtro ubicacion Inversion Programada poblacion
     *
     * @param peticion    objeto de tipo BpProyInvActividadDTO que contiene la informacion necesaria
     * @param anioVigente Long que contiene el año Vigente para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaDTO obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(BpProyInvActividadDTO peticion, Long anioVigente) throws SpddExceptions {
        PaActividadAsociadaDTO respuesta = paActividadAsociadaMapper
                .paActividadAsociadaEntityToDTO(paActividadAsociadaServiceRepo
                        .obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(peticion.getIdActividad(), peticion.getDescripcion(), anioVigente));
        return respuesta != null ? respuesta : new PaActividadAsociadaDTO();
    }

    /**
     * Metodo que permite obtener por Identificador Actividad Filtro Ubicacion Inversion Programada Poblacion Hisotrico
     *
     * @param peticion                 objeto de tipo BpProyInvActividadDTO que contiene la informacion necesaria
     * @param anioVigente              Long que contiene el año Vigente para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaHisDTO obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacionHis(BpProyInvActividadDTO peticion, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions {
        PaActividadAsociadaHisDTO respuesta = paActividadAsociadaHisMapper
                .paActividadAsociadaHisEntityToDTO(paActividadAsociadaHisServiceRepo
                        .obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacionHis(peticion.getIdActividad(), peticion.getDescripcion(), anioVigente, idPlanValidacionAnterior));
        return respuesta != null ? respuesta : new PaActividadAsociadaHisDTO();
    }

    /**
     * Metodo que permite obtener Pa Act Ubicacion por Identificador Actividad y Direccion Programadas
     *
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @param direccion     String que representa la dirección por la cual se va a filtrar
     * @param anioVigente   Long que representa el año vigente
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerPaActUbicacionPorIdActividadYDenominacionYDireccionProgramadas(Long idPaActividad, String direccion, Long anioVigente) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbicacionDTO> lista = paActUbicacionMapper.paActUbicacionEntitiesToDTO(
                paActUbicacionServiceRepo.obtenerPorIdActividadyDireccionProgramadaAnioVigente(idPaActividad, direccion, anioVigente));
        lista.forEach(p -> p.setTieneProgramacionMagnitudRecursos(true));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }


    //*********************Fernando Manjarres Reportes PA Corpodesarrollo UI*********************

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Tema T_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectTemaT_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectTemaT(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Politica_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectPolitica_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectPolitica(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Proyecto_Ss
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectProyecto_Ss(String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectProyecto(para);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Etario_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectEtario_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectEtario(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Condiciones_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectCondiciones_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectCondiciones(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Localizacion_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectLocalizacion_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectLocalizacion(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Localidad
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectLocalidad_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectLocalidad(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar UPZ_Ss
     *
     * @param localidad String de localidad para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectUPZ_Ss(String localidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectUPZ(localidad);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar UPR_Ss
     *
     * @param localidad String de localidad para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectUPR_Ss(String localidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectUPR(localidad);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Departamento
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectDepartamento_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectDepartamento(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seccionar Municipio_Ss
     *
     * @param depa String que contiene el departamento para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectMunicipio_Ss(String depa) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectMunicipio(depa);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Nivel_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectNivel_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectNivel(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Nivel_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectNivelV_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectNivelV(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ui Seleccionar MetaP_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO getPaUiSelectMetaP_Ss(String pdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = iPaReportes.getPaUiSelectMetaP(pdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Ind Seguimiento por Identificador Indicador
     *
     * @param idIndicador Long que representa el id del indicador
     * @return una lista de tipo PaIndSeguimientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaIndSeguimientoDTO> obtenerPaIndSeguimientoPorIdIndicador(Long idIndicador) throws SpddExceptions {
        List<PaIndSeguimientoDTO> listPaIndSeguimiento = paIndSeguimientoMapper.paIndSeguimientoEntitiesToDTO(iPaIndSeguimientoServiceRepo.obtenerPaIndSeguimientoPorIdIndicador(idIndicador));
        return listPaIndSeguimiento;
    }

    /**
     * Metodo que permite obtener Observacion por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion   Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPlanificacion Long que contiene el id Planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegMagDTO> obtenerObservacionPorIdPaUbicacion(Long idPaUbicacion, Long idPlanificacion) throws SpddExceptions {
        List<PaActUbiSegMagDTO> listIdPaUbicacion = paActUbiSegMagMapper.paActUbiSegMagEntitiesToDTO(paActUbiSegMagServiceRepo.obtenerPaActUbiSegMagPorIdPaUbicacionYPlanificacion(idPaUbicacion, idPlanificacion));
        return listIdPaUbicacion;
    }

    /**
     * Metodo que permite obtener Seguimiento por Identificador Pa Ubicacion y Vigencia
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @return una lista de tipo PaActUbiSegMagDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegMagDTO> obtenerSeguimientoPorIdPaUbicacionyVigencia(Long idPaUbicacion, Long vigencia) throws SpddExceptions {
        return paActUbiSegMagMapper.paActUbiSegMagEntitiesToDTO(
                paActUbiSegMagServiceRepo.obtenerSeguimientoPorIdPaUbicacionyVigencia(idPaUbicacion, vigencia));
    }

    /**
     * Obtiene la anualizacion del indicador por año e indicador
     *
     * @param idPaIndicador Long de ID del indicador
     * @param vigencia      Long que representa la vigencia
     * @return Unico registro encontrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorAnualizaDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions {
        PaIndicadorAnualiza registro = ipaIndicadorAnualizaServiceRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(idPaIndicador, vigencia);
        if (registro == null || registro.getIdAnualizaInd() == null) {
            return null;
        } else {
            return paIndicadorAnualizaMapper.paIndicadorAnualizaEntityToDTO(registro);
        }
    }

    /**
     * Metodo que permite obtener Actividad Asociada por Ids Proy Ind
     *
     * @param idsProyInvInd Lista Long que contiene los ID del proyecto de inversión
     * @return una lista de tipo PaActividadAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActividadAsociadaDTO> obtenerActividadAsociadaPorIdsProyInd(List<Long> idsProyInvInd) throws SpddExceptions {
        return paActividadAsociadaMapper.paActividadAsociadaEntitiesToDTO(
                paActividadAsociadaServiceRepo.obtenerActividadAsociadaPorIdsProyInd(idsProyInvInd));
    }

    /**
     * Metodo que permite obtener Actividad Asociada por Ids Proy Ind Historico Validacion
     *
     * @param idsProyInvInd            Lista Long que contiene los ID del proyecto de inversión
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de tipo PaActividadAsociadaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActividadAsociadaHisDTO> obtenerActividadAsociadaPorIdsProyIndHisValidacion(List<Long> idsProyInvInd, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paActividadAsociadaHisMapper.paActividadAsociadaHisEntitiesToDTO(
                paActividadAsociadaHisServiceRepo.obtenerActividadAsociadaPorIdsProyIndHisValidacion(idsProyInvInd, idPlanValidacionAnterior));
    }

    /**
     * Metodo que permite obtener Todos Pa Indicador Anualizar Por Identificador Pa Indicador Seguimiento y Vigencia
     *
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorAnualizaSegDTO> lista = paIndicadorAnualizaSegMapper.paIndicadorAnualizaSegEntitiesToDTO(
                ipaIndicadorAnualizaServiceRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigencia(idPaIndicador, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que consulta el seguimiento por indicador y plan validacion
     *
     * @param idPaIndicador Long que contiene el id del pa indicador para filtrar la consulta
     * @param version       Long de ID plan validacion a filtrar
     * @return una lista de tipo PaIndSeguimientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaIndSeguimientoDTO> obtenerPaIndSeguimientoPorIdIndicadorYVersion(Long idPaIndicador, Long version) throws SpddExceptions {
        return paIndSeguimientoMapper.paIndSeguimientoEntitiesToDTO(
                ipaIndicadorAnualizaServiceRepo.obtenerPaIndSeguimientoPorIdIndicadorYVersion(idPaIndicador, version));
    }

    /**
     * Metodo que permite Consultar todas las actividades de PA asociadas al proyecto de inversión.
     *
     * @param idProyInversion Long de ID del proyecto de inversión
     * @return Lista de actividades de PA encontradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActividadAsociadaDTO> consultarPaActividadAsociadaPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return paActividadAsociadaMapper.paActividadAsociadaEntitiesToDTO(
                paActividadAsociadaServiceRepo.consultarPaActividadAsociadaPorIdProyInversion(idProyInversion));
    }

    /**
     * Metodo que permite Consultar todas las actividades de PA asociadas al proyecto de inversión HISTORICO.
     *
     * @param idProyInversion          Long de ID del proyecto de inversión
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaActividadAsociadaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActividadAsociadaHisDTO> consultarPaActividadAsociadaPorIdProyInversionHis(Long idProyInversion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paActividadAsociadaHisMapper.paActividadAsociadaHisEntitiesToDTO(
                paActividadAsociadaHisServiceRepo.consultarPaActividadAsociadaPorIdProyInversionHis(idProyInversion, idPlanValidacionAnterior));
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubi Seg Mag Vig por Identificador Pa Ubicacion y Planificacion
     *
     * @param idUbicacion     Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que representa el id de la planificacion
     * @return una lista de tipo PaActUbiSegMagVigDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegMagVigDTO> consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) throws SpddExceptions {
        return paActUbiSegMagVigMapper.paActUbiSegMagVigEntitiesToDTO(
                paActUbiSegMagVigServiceRepo.obtenerTodosPorIdPaUbicacionYPlanificacion(idUbicacion, idPlanificacion));
    }

    /**
     * Metodo que Obtiene todos los seguimientos de Grupos/situaciones/condiciones/sectores asociados a la ubicación,
     * planificación y grupo etario
     *
     * @param idUbicacion     Long de ID de la ubicación asociada
     * @param idPlanificacion Long de ID de la planificacion asociada
     * @param idUbiEtario     Long de ID ubi etario asociado
     * @return registros encontrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegCondDTO> consultarPaActUbiSegCondPorUbicacionPlanificacionYUbiEtario(
            Long idUbicacion, Long idPlanificacion, Long idUbiEtario) throws SpddExceptions {
        return paActUbiSegCondMapper.paActUbiSegCondEntitiesToDTO(
                paActUbiSegCondServiceRepo.obtenerTodosPorUbicacionPlanificacionYUbiEtario(
                        idUbicacion, idPlanificacion, idUbiEtario));
    }

    /**
     * Metodo que permite consultar Consolidado de Magnitud Entregada Pa Act Ubi Seg Mag por Identificador Actividad y
     * Year Financiacion y Ubicaciones Seguimiento Alcaldia
     *
     * @param idPaActividad             Long que contiene el id del Pa Actividad para filtrar la consulta
     * @param vigencia                  Long que representa la vigencia a consultar
     * @param idPlanificacion           Long que contiene el id de la planificacion para filtrar la consulta
     * @param idsUbicacionesSeguimiento Lista de tipo Long que representa lista de identificadores de ubicación a
     *                                  consultar
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldia(
            Long idPaActividad, Long vigencia, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento) throws SpddExceptions {
        return paActUbiSegMagServiceRepo
                .consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldia(
                        idPaActividad, vigencia, idPlanificacion, idsUbicacionesSeguimiento);
    }

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entregadas por actividad especificado
     * PARA ALCALDIA
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param vigencia      Long que representa el year de financiacion
     * @return un objeto de tipo BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorIgualYearFinanciacion(
            Long idPaActividad, Long vigencia) throws SpddExceptions {
        return paActUbiSegMagServiceRepo
                .consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorIgualYearFinanciacion(idPaActividad, vigencia);
    }

    /**
     * Metodo que permite obtener Todos Geo Ubicacion Pg Act Tx por Objeto Identificador  y Not In Identificador Pa
     * Ubicacion
     *
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return un objeto de tipo Long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public Long obtenerTodosGeoUbicacionPgActTxPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) throws SpddExceptions {
        return geoUbicacionPgActTxRepo.obtenerTodosPorObjectIdYNotInIdPaUbicacion(objectId, idPaUbicacion);
    }

    /**
     * Metodo que permite obtener Todos Geo Ubicacion Pt Act Tx por Objeto identificador y Not In Identificador Pa
     * Ubicacion
     *
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return un objeto de tipo Long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public Long obtenerTodosGeoUbicacionPtActTxPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) throws SpddExceptions {
        return geoUbicacionPtActTxRepo.obtenerTodosPorObjectIdYNotInIdPaUbicacion(objectId, idPaUbicacion);
    }

    /**
     * Metodo que permite obtener Todos Geo Ubicacion Pl Act Tx por Objeto Identificador y Not In Identificador Pa
     * Ubicacion
     *
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return un objeto de tipo Long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public Long obtenerTodosGeoUbicacionPlActTxPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) throws SpddExceptions {
        return geoUbicacionPlActTxRepo.obtenerTodosPorObjectIdYNotInIdPaUbicacion(objectId, idPaUbicacion);
    }


    //***********************************HISTORICAS*******************************************//

    /**
     * Metodo que permite obtener todos los PaActUbiEquipamento por idUbicación
     *
     * @param idUbicacion            Long que representa el identificador de la ubicacion
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEquipamentoPorIdUbicacionHis(Long idUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEquipamentHisDTO> lista = paActUbiEquipamentHisMapper.paActUbiEquipamentHisEntitiesToDTO(
                iPaActUbiEquipamentHisServiceRepo.obtenerTodosPaActUbiEquipamentoPorIdUbicacionHis(idUbicacion, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaActUbiEquipamento, la relación entre equipamento y ubicación, por su id
     *
     * @param idUbiEquip Long que representa el identificador del equipamento
     * @return un objeto de tipo PaActUbiEquipamentHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEquipamentHisDTO obtenerPaActUbiEquipamentoPorIdHis(Long idUbiEquip) throws SpddExceptions {
        return paActUbiEquipamentHisMapper
                .paActUbiEquipamentHisEntityToDTO(iPaActUbiEquipamentHisServiceRepo.obtener(idUbiEquip));
    }

    /**
     * Metodo que permite consultar un PaActUbiEquipamentoDTO por medio del identificador del equipamento y el
     * identificador de la ubicación
     *
     * @param idUbicacion   Long que representa el id de la ubicación
     * @param idEquipamento Long que representa el id del equipamento
     * @return un objeto de tipo PaActUbiEquipamentoDTO con la información correspondiente o un objeto vacío en caso
     * contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEquipamentHisDTO obtenerPaActUbiEquipamentoDTOPorIdEquipamentoEIdUbicacionHis(
            Long idUbicacion, Long idEquipamento) throws SpddExceptions {
        PaActUbiEquipamentHisDTO respuesta = paActUbiEquipamentHisMapper.paActUbiEquipamentHisEntityToDTO(
                iPaActUbiEquipamentHisServiceRepo.consultarPorIdEquipamentoEIdUbicacionHis(idUbicacion, idEquipamento));
        return respuesta != null ? respuesta : new PaActUbiEquipamentHisDTO();
    }

    /**
     * Metodo que permite obtener todos los PaActUbiEquipamento
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEquipamentoHis() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEquipamentHisDTO> lista = paActUbiEquipamentHisMapper
                .paActUbiEquipamentHisEntitiesToDTO(iPaActUbiEquipamentHisServiceRepo.obtenerTodos());
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros de PaActUbiEtarioAnual por idPaUbicacion
     *
     * @param idPaUbicacion Long de identificador de la ubicación
     * @return una lista de tipo PaActUbiEtarioAnuHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtarioAnuHisDTO> obtenerAnualizacionPoblacionPorUbicacionHis(Long idPaUbicacion)
            throws SpddExceptions {
        return paActUbiEtarioAnuHisMapper.paActUbiEtarioAnuHisEntitiesToDTO(
                iPaActUbiEtarioAnuHisServiceRepo.obtenerAnualizacionPoblacionPorUbicacionHis(idPaUbicacion));
    }

    /**
     * Metodo que permite obtener Anualizacion Grupo Etario por Identificador Historico
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PaActUbiEtarioAnuHisDT con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnuHisDTO obtenerAnualizacionGrupoEtarioPorIdHis(Long id) throws SpddExceptions {
        return paActUbiEtarioAnuHisMapper
                .paActUbiEtarioAnuHisEntityToDTO(iPaActUbiEtarioAnuHisServiceRepo.obtenerPorIdUbiEtarioHis(id));
    }

    /**
     * Metodo que permite consultar Grupo Etario Anualizacion por Vigencia y Identificador Ubi Etario Historico
     *
     * @param vigencia    Short que representa la Vigencia
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioAnuHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnuHisDTO consultarGrupoEtarioAnualizacionPorVigenciaYIdUbiEtarioHis(Short vigencia,
                                                                                              Long idUbiEtario) throws SpddExceptions {
        PaActUbiEtarioAnuHis PaActUbiEtarioAnuHisDTO = iPaActUbiEtarioAnuHisServiceRepo
                .obtenerPorVigenciaYIdUbiEtarioHis(vigencia, idUbiEtario);
        return PaActUbiEtarioAnuHisDTO != null
                ? paActUbiEtarioAnuHisMapper.paActUbiEtarioAnuHisEntityToDTO(PaActUbiEtarioAnuHisDTO)
                : new PaActUbiEtarioAnuHisDTO();
    }

    /**
     * Metodo que permite obtener todos los PaActUbiEtarioAnual por idUbiEtario
     *
     * @param idUbiEtario            Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtarioHis(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtarioAnuHisDTO> lista = paActUbiEtarioAnuHisMapper.paActUbiEtarioAnuHisEntitiesToDTO(
                iPaActUbiEtarioAnuHisServiceRepo.obtenerPaActUbiEtarioAnualPorIdUbiEtarioHis(idUbiEtario, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaActUbiEtarioAnual por id
     *
     * @param idEtAnual Long que representa el identificador Et Anual
     * @return un objeto de tipo PaActUbiEtarioAnuHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnuHisDTO obtenerPaActUbiEtarioAnualPorIdHis(Long idEtAnual) throws SpddExceptions {
        return paActUbiEtarioAnuHisMapper
                .paActUbiEtarioAnuHisEntityToDTO(iPaActUbiEtarioAnuHisServiceRepo.obtener(idEtAnual));
    }

    /**
     * Metodo que permite obtener todos los registros de PaActUbiEtario por idPaUbicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiEtarioHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtarioHisDTO> obtenerGrupoEtarioPorIdUbicacionHis(Long idPaUbicacion) throws SpddExceptions {
        return paActUbiEtarioHisMapper
                .paActUbiEtarioHisEntitiesToDTO(iPaActUbiEtarioHisServiceRepo.obtenerGrupoEtarioPorIdUbicacionHis(idPaUbicacion));
    }

    /**
     * Metodo que permite obtener una PaActUbiEtarioHisDTO por su identificador
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioHisDTO con la informacion correspondiente
     */
    public PaActUbiEtarioHisDTO obtenerGrupoEtarioUbicacionHis(Long idUbiEtario) {
        PaActUbiEtarioHis paActUbiEtario = iPaActUbiEtarioHisServiceRepo.obtener(idUbiEtario);

        return paActUbiEtario != null ? paActUbiEtarioHisMapper.PaActUbiEtarioHisEntityToDTO(paActUbiEtario)
                : new PaActUbiEtarioHisDTO();
    }

    /**
     * Metodo que permite obtener Grupo Etario por Identificador Ubi Etario Historico Validacion
     *
     * @param idUbiEtario              Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioHisDTO con la informacion correspondiente
     */
    public PaActUbiEtarioHisDTO obtenerGrupoEtarioPorIdUbiEtarioHisValidacion(Long idUbiEtario, Long idPlanValidacionAnterior) {
        PaActUbiEtarioHisDTO respuesta = paActUbiEtarioHisMapper
                .PaActUbiEtarioHisEntityToDTO(iPaActUbiEtarioHisServiceRepo.obtenerPorIdUbiEtarioYValidacion(idUbiEtario, idPlanValidacionAnterior));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los PaActUbiEtario por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtarioHisDTO> lista = paActUbiEtarioHisMapper.paActUbiEtarioHisEntitiesToDTO(
                iPaActUbiEtarioHisServiceRepo.obtenerGrupoEtarioPorIdPaActividadHis(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar la sumatoria de las magnitudes de grupo etario por actividad
     *
     * @param idPaActividad          Long que representa el identificador de la actividad
     * @param idPoblacion            Long que representa el identificador del grupo etario
     * @param idPlanAperturaAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con el resultado de las sumatorias
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioHis(Long idPaActividad, Long idPoblacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        return iPaActUbiEtarioHisServiceRepo.obtenerTotalPorActividadYGrupoEtarioHis(idPaActividad, idPoblacion, idPlanAperturaAnterior);
    }

    /**
     * Metodo que permite consultar la sumatoria de las magnitudes de grupo etario por actividad con la nueva tabla de
     * seguimiento
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un objeto de tipo BigDecimal con el resultado de las sumatorias
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioSegHis(Long idPaActividad, Long idPoblacion) throws SpddExceptions {
        return iPaActUbiEtarioHisServiceRepo.obtenerTotalPorActividadYGrupoEtarioSegHis(idPaActividad, idPoblacion);
    }

    /**
     * Metodo que permite obtener Grupo Etario por Actividad Historico
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerGrupoEtarioPorActividadHis(Long idActividad) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtarioHisDTO> lista = paActUbiEtarioHisMapper.paActUbiEtarioHisEntitiesToDTO(
                iPaActUbiEtarioHisServiceRepo.obtenerGrupoEtarioPorActividadHis(idActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Etario Grupo por Identificador Ubi Etario y Identificador Grupo Proy
     * Historico
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @param idGrupoProy Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo PaActUbiEtariGrpoHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtariGrpoHisDTO obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProyHis(Long idUbiEtario,
                                                                                           Long idGrupoProy) throws SpddExceptions {

        PaActUbiEtariGrpoHis paActUbiEtarioGrupo = iPaActUbiEtariGrpoHisServiceRepo
                .obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProyHis(idUbiEtario, idGrupoProy);

        return paActUbiEtarioGrupo != null
                ? paActUbiEtariGrpoHisMapper.paActUbiEtarioGrupoEntityToDTO(paActUbiEtarioGrupo)
                : new PaActUbiEtariGrpoHisDTO();

    }

    /**
     * Metodo que permite obtener Pa Act Ubi Etario Grupo por Identificador Historico
     *
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtariGrpoHisDTO con la informacion correspondiente
     */
    public PaActUbiEtariGrpoHisDTO obtenerPaActUbiEtarioGrupoPorIdHis(Long idEtGrupo) {
        PaActUbiEtariGrpoHis respuesta = iPaActUbiEtariGrpoHisServiceRepo.obtener(idEtGrupo);

        return respuesta != null ? paActUbiEtariGrpoHisMapper.paActUbiEtarioGrupoEntityToDTO(respuesta)
                : new PaActUbiEtariGrpoHisDTO();
    }

    /**
     * Metodo que permite obtener PaActUbiEtarioGrupo por idUbiEtario
     *
     * @param idUbiEtario            Long que contiene el id de la Ubicacion Etario para filtrar
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioHis(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtariGrpoHisDTO> lista = paActUbiEtariGrpoHisMapper.paActUbiEtariGrpoHisEntitiesToDTO(
                iPaActUbiEtariGrpoHisServiceRepo.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioHis(idUbiEtario, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultor los sPaActUbiEtarioGrupo por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtariGrpoHisDTO> lista = paActUbiEtariGrpoHisMapper.paActUbiEtariGrpoHisEntitiesToDTO(
                iPaActUbiEtariGrpoHisServiceRepo.obetenerTodosPorIdActividadHis(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Ubi Etarios por Bp Identificador Poblacion Historico
     *
     * @param idPoblacion Long que representa el identificador de la Poblacion
     * @return una lista de tipo PaActUbiEtarioHisDTO con la informacion correspondiente
     */
    public List<PaActUbiEtarioHisDTO> consultarUbiEtariosPorBpIdPoblacionHis(Long idPoblacion) {
        List<PaActUbiEtarioHis> list = iPaActUbiEtariGrpoHisServiceRepo.consultarUbiEtariosPorBpIdPoblacionHis(idPoblacion);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiEtarioHisMapper.paActUbiEtarioHisEntitiesToDTO(list);
    }

    /**
     * Metodo que permite consultar Todos Ubi Etario Grupo por Bp Identificador Etnico Historico
     *
     * @param idEtnico Long que representa el identificador de Etnico
     * @return una lista de tipo PaActUbiEtariGrpoHisDTO con la informacion correspondiente
     */
    public List<PaActUbiEtariGrpoHisDTO> consultarTodosUbiEtarioGrupoPorBpIdEtnicoHis(Long idEtnico) {
        List<PaActUbiEtariGrpoHis> list = iPaActUbiEtariGrpoHisServiceRepo.consultarTodosUbiEtarioGrupoPorBpIdEtnicoHis(idEtnico);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiEtariGrpoHisMapper.paActUbiEtariGrpoHisEntitiesToDTO(list);
    }

    /**
     * Metodo que permite obtener Grupo Etario por Identificador Ubicacion y Identificador Pa Actividad Historico
     *
     * @param idPaUbicacion          Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPaActividad          Long que contiene el id del Pa Actividad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiEtariGrpoHisDTO con la informacion correspondiente
     */
    public List<PaActUbiEtarioHisDTO> obtenerGrupoEtarioPorIdUbicacionYIdPaActividadHis(Long idPaUbicacion, Long idPaActividad, Long idPlanAperturaAnterior) {
        List<PaActUbiEtarioHis> list = iPaActUbiEtariGrpoHisServiceRepo.obtenerGrupoEtarioPorIdUbicacionYIdPaActividadHis(idPaUbicacion, idPaActividad, idPlanAperturaAnterior);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiEtarioHisMapper.paActUbiEtarioHisEntitiesToDTO(list);
    }

    /**
     * Metodo que permite obtener Grupo Etario seg por Identificador Ubicacion y Identificador Pa Actividad Historico
     *
     * @param idPaUbicacion            Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPaActividad            Long que contiene el id del Pa Actividad para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @param idProyInv                Id proyecto inversion relacionado
     * @return una lista de tipo PaActUbiEtarioHisDTO con la informacion correspondiente
     */
    public List<PaActUbiEtarioHisDTO> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividadHis(Long idPaUbicacion, Long idPaActividad, Long idPlanValidacionAnterior, Long idProyInv) {
        List<PaActUbiEtarioHis> list = iPaActUbiEtariGrpoHisServiceRepo.obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividadHis(idPaUbicacion, idPaActividad, idPlanValidacionAnterior, idProyInv);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiEtarioHisMapper.paActUbiEtarioHisEntitiesToDTO(list);
    }

    /**
     * Metodo que permite obtener Etario Grupo por Identificador Ubi Etario Seguimiento Historico
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo GenericoDTO  con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEtarioGrupoPorIdUbiEtarioSeguimientoHis(Long idUbiEtario) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtaGrupoSeg> lista = iPaActUbiEtariGrpoHisServiceRepo.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioSeguimientoHis(idUbiEtario);
        List<PaActUbiEtaGrupoSegDTO> listaDTO = paActUbiEtaGrupoSegMapper.paActUbiEtarioGrupoSegEntitiesToDTO(lista);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_PLAN_DESARROLLO,
                        PaqueteMensajeEnum.MENSAJES, null));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros de PaActUbiEtGrAnualDTO por idPaUbicacion
     *
     * @param idPaUbicacion Long de identificador de la ubicación
     * @return una lista de tipo PaActUbiEtGrAnuaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtGrAnuaHisDTO> obtenerAnualidadGrupoPorUbicaciónHis(Long idPaUbicacion) throws SpddExceptions {
        return paActUbiEtGrAnuaHisMapper.paActUbiEtGrAnuaHisEntitiesToDTO(
                iPaActUbiEtGrAnuaHisServiceRepo.obtenerAnualidadGrupoPorUbicaciónHis(idPaUbicacion));
    }

    /**
     * Metodo que permite validar Pa Act Ubi Etario Gr Anual por Identificador Etario Grupo y Vigencia Historico
     *
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @param vigencia  Long que contiene la vigencia para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtGrAnuaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtGrAnuaHisDTO validarPaActUbiEtGrAnualPorIdEtGrupoYVigenciaHis(Long idEtGrupo, Long vigencia)
            throws SpddExceptions {
        PaActUbiEtGrAnuaHis paActUbiEtGrAnual = iPaActUbiEtGrAnuaHisServiceRepo.obtenerPorIdEtGrupoYVigenciaHis(idEtGrupo,
                vigencia);

        return paActUbiEtGrAnual != null ? paActUbiEtGrAnuaHisMapper.paActUbiEtGrAnuaHisEntityToDTO(paActUbiEtGrAnual)
                : new PaActUbiEtGrAnuaHisDTO();
    }

    /**
     * Metodo que permite obtener PaActUbiEtGrAnual por idEtGrupo
     *
     * @param idEtGrupo              Long que contiene el id etario del grupo para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtGrAnualPorIdEtGrupoHis(Long idEtGrupo, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiEtGrAnuaHisDTO> lista = paActUbiEtGrAnuaHisMapper.paActUbiEtGrAnuaHisEntitiesToDTO(
                iPaActUbiEtGrAnuaHisServiceRepo.obtenerTodosPaActUbiEtGrAnualPorIdEtGrupoHis(idEtGrupo, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiPoliticaHis por idUbicación
     *
     * @param idUbicacion            Long que representa el identificador de la ubicacion
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerTodosPaActUbiPoliticaPorIdUbicacionHis(Long idUbicacion, Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPoliticaHisDTO> lista = paActUbiPoliticaHisMapper.paActUbiPoliticaHisEntitiesToDTO(
                iPaActUbiPoliticaHisServiceRepo.obtenerTodosPaActUbiPoliticaPorIdUbicacionHis(idUbicacion, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Politica por Identificador Proy Politica y Identificador Pa Ubicacion
     * Historico
     *
     * @param idProyPolitica Long que representa el identificador del proyecto
     * @param idPaUbicacion  Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return un objeto de tipo PaActUbiPoliticaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoliticaHisDTO consultarPaActUbiPoliticaPorIdProyPoliticaYIdPaUbicacionHis(Long idProyPolitica,
                                                                                              Long idPaUbicacion) throws SpddExceptions {
        PaActUbiPoliticaHis paActUbiPolitica = iPaActUbiPoliticaHisServiceRepo
                .obtenerPorIdProyPoliticaYIdPaUbicacionHis(idProyPolitica, idPaUbicacion);

        return paActUbiPolitica != null ? paActUbiPoliticaHisMapper.paActUbiPoliticaHisEntityToDTO(paActUbiPolitica)
                : new PaActUbiPoliticaHisDTO();
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Politica Historico
     *
     * @param idPaActUbiPolitica Long que representa el identificador de la politica pública
     * @return un objeto de tipo PaActUbiPoliticaHisDTO con la informacion correspondiente
     */
    public PaActUbiPoliticaHisDTO obtenerPaActUbiPoliticaHis(Long idPaActUbiPolitica) {
        PaActUbiPoliticaHis politica = iPaActUbiPoliticaHisServiceRepo.obtener(idPaActUbiPolitica);

        return politica != null ? paActUbiPoliticaHisMapper.paActUbiPoliticaHisEntityToDTO(politica)
                : new PaActUbiPoliticaHisDTO();
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Politica por Politica Historico
     *
     * @param idProyPolitica Long que representa el identificador de la relacion entre proyecto de inversion y politica
     *                       publica
     * @return una lista de tipo PaActUbiPoliticaHisDTO con la informacion correspondiente
     */
    public List<PaActUbiPoliticaHisDTO> consultarPaActUbiPoliticaPorPoliticaHis(Long idProyPolitica) {
        List<PaActUbiPoliticaHis> list = iPaActUbiPoliticaHisServiceRepo.consultarPaActUbiPoliticaPorPoliticaHis(idProyPolitica);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiPoliticaHisMapper.paActUbiPoliticaHisEntitiesToDTO(list);
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Pot Obtra por Identificador Nivel Historico
     *
     * @param idNivel Long que contiene el id Nivel para filtrar la consulta
     * @return un onjeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaActUbiPotObraPorIdNivelHis(Long idNivel) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        List<PaActUbiPotObraHis> lista = (List<PaActUbiPotObraHis>) iPaActUbiPotObraHisServiceRepo.obtenerPorIdNivelHis(idNivel);

        List<PaActUbiPotObraHisDTO> listaPaActUbiPotObraDTO = paActUbiPotObraHisMapper.paActUbiPotObraHisEntitiesToDTO(lista);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiPotObraDTO));

        return respuesta;
    }

    /**
     * Metodo que permite obtener los PaActUbiPotObraHis por idPaUbicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPiObraPot   Long que representa el primary key de la relación
     * @return un objeto de tipo PaActUbiPotObraHisDTO con la informacion correspondiente
     */
    public PaActUbiPotObraHisDTO otenerPorUbicacionPotHis(Long idPaUbicacion, Long idPiObraPot) {

        PaActUbiPotObraHis respuesta = iPaActUbiPotObraHisServiceRepo.obtenerPorIdPaUbicacionHis(idPaUbicacion, idPiObraPot);

        return respuesta != null ? paActUbiPotObraHisMapper.paActUbiPotObraHisEntityToDTO(respuesta)
                : new PaActUbiPotObraHisDTO();
    }

    /**
     * Metodo que permite obtener el PaActUbiPotObraHisDTO por idPaUbicacion
     *
     * @param idPaUbicacion          Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPotObraHisDTO> consulta = paActUbiPotObraHisMapper
                .paActUbiPotObraHisEntitiesToDTO(iPaActUbiPotObraHisServiceRepo.obtenerPorIdPaActUbicacionHis(idPaUbicacion, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(consulta));

        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Pot Obra por Identificador Historico
     *
     * @param idUbiObra Long que representa la identificacion de la ubicacion de la obra
     * @return un objeto de tipo PaActUbiPotObraHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraHisDTO obtenerPaActUbiPotObraPorIdHis(Long idUbiObra) throws SpddExceptions {
        PaActUbiPotObraHisDTO respuesta = paActUbiPotObraHisMapper
                .paActUbiPotObraHisEntityToDTO(iPaActUbiPotObraHisServiceRepo.obtener(idUbiObra));

        return respuesta != null ? respuesta : new PaActUbiPotObraHisDTO();
    }

    /**
     * Metodo que permite consultar las PaActUbiObraPot por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiObraPotPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPotObraHisDTO> lista = paActUbiPotObraHisMapper
                .paActUbiPotObraHisEntitiesToDTO(iPaActUbiPotObraHisServiceRepo.obtenerTodosPorIdPaActividadHis(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Obra Pot por Identificador Pi obra Pot Hitorico
     *
     * @param idPiObraPot Long que representa el primary key de la relación
     * @return una lista de tipo PaActUbiPotObraHisDTO con la informacion correspondiente
     */
    public List<PaActUbiPotObraHisDTO> consultarPaActUbiObraPotPoridPiObraPotHis(Long idPiObraPot) {
        List<PaActUbiPotObraHis> list = iPaActUbiPotObraHisServiceRepo.consultarPaActUbiPotObraPorIdPiObraPotHis(idPiObraPot);
        return list == null || list.isEmpty() ? new ArrayList<>() : paActUbiPotObraHisMapper.paActUbiPotObraHisEntitiesToDTO(list);
    }

    /**
     * Metodo que permite obtener por Proyecto Pot Instr Historico
     *
     * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
     * @return un objeto de tipo PaActUbiPoObrInsHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoObrInsHisDTO otenerPorProyectoPotInstrHis(Long idProyectoInstrumento) throws SpddExceptions {

        PaActUbiPoObrInsHis respuesta = iPaActUbiPoObrInsHisServiceRepo
                .obtenerPorIdProyectoInstrumentoHis(idProyectoInstrumento);

        return respuesta != null ? paActUbiPoObrInsHisMapper.paActUbiPoObrInsHisEntityToDTO(respuesta)
                : new PaActUbiPoObrInsHisDTO();

    }

    /**
     * Metodo que permite obtener todos los PaActUbiPoObrIns por idProyectoInstrumento
     *
     * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
     * @return registro asociado al id del proyecto instrumento
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrPorIdProyectoInstrumentoHis(Long idProyectoInstrumento)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPoObrInsHisDTO> lista = paActUbiPoObrInsHisMapper.paActUbiPoObrInsHisEntitiesToDTO(
                iPaActUbiPoObrInsHisServiceRepo.obtenerTodosPorIdProyectoInstrumentoHis(idProyectoInstrumento));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaActUbiPoObrIns filtrados
     *
     * @param peticion objeto de tipo PaActUbiPoObrInsDTO con la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con los resultados
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrFiltradoHis(PaActUbiPotObraInstrDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = iPaActUbiPoObrInsHisServiceRepo.filtrarPorCampoHis(peticion, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaActUbiPoObrInsHis> listaPage = new PageImpl<>(
                (List<PaActUbiPoObrInsHis>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(paActUbiPoObrInsHisMapper.paActUbiPoObrInsHisEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaActUbiPoObrIns por idUbiObra y por idProyectoInstrumento
     *
     * @param idUbiObra             Long de identificacion de la ubicacion de la obra
     * @param idProyectoInstrumento Long de identificador del proyecto instrumento
     * @return un objeto de tipo PaActUbiPoObrInsHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoObrInsHisDTO obtenerPaActUbiPotObraInstrPorIdUbiObraYidProyInstrumentoHis(Long idUbiObra,
                                                                                               Long idProyectoInstrumento) throws SpddExceptions {
        PaActUbiPoObrInsHisDTO respuesta = paActUbiPoObrInsHisMapper
                .paActUbiPoObrInsHisEntityToDTO(iPaActUbiPoObrInsHisServiceRepo
                        .obtenerPorIdUbiObraYidProyInstrumentoHis(idUbiObra, idProyectoInstrumento));

        return respuesta != null ? respuesta : new PaActUbiPoObrInsHisDTO();
    }

    /**
     * Metodo que permite obtener obtener Pa Act Ubi Pot Obra Instr por Identificador Historico
     *
     * @param idPotInstr Long que representa el identificador del PotProyectoInstrumento
     * @return un objeto de tipo PaActUbiPoObrInsHisDTO con la informacion correspondiente
     */
    public PaActUbiPoObrInsHisDTO obtenerPaActUbiPotObraInstrPorIdHis(Long idPotInstr) {
        return paActUbiPoObrInsHisMapper
                .paActUbiPoObrInsHisEntityToDTO(iPaActUbiPoObrInsHisServiceRepo.obtener(idPotInstr));
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubi Seg Cond por Identificador Seg Pob Historico
     *
     * @param idSegPob                 Long que contiene el id SegPob para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarTodosPaActUbiSegCondPorIdSegPobHis(Long idSegPob, Long idPlanValidacionAnterior) {
        return iPaActUbiSegCondHisServiceRepo.consultarTodosPaActUbiSegCondPorIdSegPobHis(idSegPob, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite consulltar Pa Act Ubi Seg Cond por Identificador Historico
     *
     * @param idSegCond Long que representa el identificador Seg Cond
     * @return un objeto de tipo PaActUbiSegCondHisDTO con la informacion correspondiente
     */
    public PaActUbiSegCondHisDTO consultarPaActUbiSegCondPorIdHis(Long idSegCond) {
        PaActUbiSegCondHis registro = iPaActUbiSegCondHisServiceRepo.obtener(idSegCond);
        return registro == null ? new PaActUbiSegCondHisDTO() : paActUbiSegCondHisMapper.paActUbiSegCondHisEntityToDTO(registro);
    }

    /**
     * Metodo que permite obtener todos los PaActUbiSegMagHis por ubicación
     *
     * @param idPaUbicacion            Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegMagPorUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegMagHisDTO> lista = paActUbiSegMagHisMapper.paActUbiSegMagHisEntitiesToDTO(
                iPaActUbiSegMagHisServiceRepo.obtenerPaActUbiSegMagPorIdPaUbicacionHis(idPaUbicacion, idPlanValidacionAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtente un registro de PaActUbiSegMagHis por su llave de unicidad.
     *
     * @param idPaUbicacion   Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que representa la planificación a filtrar
     * @return un objeto de tipo PaActUbiSegMagHis con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagHisDTO obtenerPaActUbiSegMagPorIdPaUbicacionYPlanificacionHis(
            Long idPaUbicacion, Long idPlanificacion)
            throws SpddExceptions {
        PaActUbiSegMagHis paActUbiSegMag = iPaActUbiSegMagHisServiceRepo.obtenerPorIdPaUbicacionYPlanificacionHis(idPaUbicacion, idPlanificacion);

        return paActUbiSegMag != null ? paActUbiSegMagHisMapper.paActUbiSegMagHisEntityToDTO(paActUbiSegMag)
                : new PaActUbiSegMagHisDTO();
    }

    /**
     * Metodo que permite obtener un registro de PaActUbiMag por su identificador
     *
     * @param idUbiSeg Long que representa el identificador del registro
     * @return un objeto de tipo PaActUbiSegMagHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagHisDTO obtenerPaActUbiSegMagPorIdHis(Long idUbiSeg) throws SpddExceptions {
        PaActUbiSegMagHis paActUbiSegMag = iPaActUbiSegMagHisServiceRepo.obtener(idUbiSeg);

        return paActUbiSegMag != null ? paActUbiSegMagHisMapper.paActUbiSegMagHisEntityToDTO(paActUbiSegMag)
                : new PaActUbiSegMagHisDTO();
    }

    /**
     * Metodo que permite obtener todos los registros por medio del identificador de la ubicacion y el año de
     * financiacion
     *
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion
     * @param yearFinanciacion         Long que representa el año de financiacion
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de PaActUbiSegMagHis con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacionHis(
            Long idPaUbicacion, Long yearFinanciacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegMagHisDTO> lista = paActUbiSegMagHisMapper.paActUbiSegMagHisEntitiesToDTO(iPaActUbiSegMagHisServiceRepo
                .obtenerTodosPorIdPaUbicacionYYearFinanciacionHis(idPaUbicacion, yearFinanciacion, idPlanValidacionAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun el proyecto de inversion especificado
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el
     * consolidado de giro
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdProyInversionHis(
            Long idProyInversion) throws SpddExceptions {
        return iPaActUbiSegMagHisServiceRepo.consultarConsolidadoDeCompromisosYGirosPorIdProyInversionHis(idProyInversion);
    }

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun la actividad de pa indicada
     *
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @return una lista de tipo BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el
     * consolidado de giro
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdPaActividadHis(Long idPaActividad)
            throws SpddExceptions {
        return iPaActUbiSegMagHisServiceRepo.consultarConsolidadoDeCompromisosYGirosPorIdPaActividadHis(idPaActividad);
    }

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes contratadas por todas las ubicaciones de
     * la actividad pasada como parametro y por el yearFinanciacion especificado
     *
     * @param idPaActividad            Long que representa el identificador de la actividad
     * @param yearFinanciacion         Long que representa el year de financiacion
     * @param idPlanificacion          Long que representa el id de la planificacion
     * @param ubicacionesSeguimiento   Lista tipo Long de identificadores de seguimiento de ubicaciones para filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionHis(
            Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions {
        return iPaActUbiSegMagHisServiceRepo
                .consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCortePorIdActividadYYearFinanciacionHis(
                        idPaActividad, yearFinanciacion, idPlanificacion, ubicacionesSeguimiento, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Seg Mag por Identificador Pa Ubicacion Historico
     *
     * @param idPaUbicacion            Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagHis con la informacion correspondiente
     */
    public List<PaActUbiSegMagHis> obtenerPaActUbiSegMagPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) {
        return iPaActUbiSegMagHisServiceRepo.obtenerPaActUbiSegMagPorIdPaUbicacionHis(idPaUbicacion, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite obtener Observacion por Identificador Pa Ubicacion Historico
     *
     * @param idPaUbicacion            Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegMagHisDTO> obtenerObservacionPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        List<PaActUbiSegMagHisDTO> listIdPaUbicacion =
                paActUbiSegMagHisMapper.paActUbiSegMagHisEntitiesToDTO(
                        iPaActUbiSegMagHisServiceRepo.obtenerPaActUbiSegMagPorIdPaUbicacionHis(idPaUbicacion, idPlanValidacionAnterior));
        return listIdPaUbicacion;
    }

    /**
     * Metodo que permite obtener Seguimiento por Identificador Pa Ubicacion y Vigencia Historico
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @return una lista de tipo PaActUbiSegMagHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegMagHisDTO> obtenerSeguimientoPorIdPaUbicacionyVigenciaHis(Long idPaUbicacion, Long vigencia) throws SpddExceptions {
        return paActUbiSegMagHisMapper.paActUbiSegMagHisEntitiesToDTO(
                iPaActUbiSegMagHisServiceRepo.obtenerSeguimientoPorIdPaUbicacionyVigenciaHis(idPaUbicacion, vigencia));
    }

    /**
     * Metodo que permite consultar Consolidado de Magnitud Entregada Pa Act Ubi Seg Mag Por Identificador Actividad y
     * Año Financiacion y Ubicaciones Seguieminto Alcaldia Historico
     *
     * @param idPaActividad             Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigencia                  Long que representa la vigencia
     * @param idPlanificacion           Long que contiene el id de la planificacion para filtrar la consulta
     * @param idsUbicacionesSeguimiento Lista Tipo Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior  Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldiaHis(
            Long idPaActividad, Long vigencia, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions {
        return iPaActUbiSegMagHisServiceRepo
                .consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldiaHis(
                        idPaActividad, vigencia, idPlanificacion, idsUbicacionesSeguimiento, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagViHis por medio del identificador de ubiSeg
     *
     * @param idUbiSeg                 Long que representa el identificador de ubiSeg
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de PaActUbiSegMagViHis con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiSegMagVigPorIdUbiSegHis(Long idUbiSeg, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegMagViHisDTO> lista = paActUbiSegMagViHisMapper
                .paActUbiSegMagViHisEntitiesToDTO(iPaActUbiSegMagViHisServiceRepo.obtenerTodosPorIdUbiSegHis(idUbiSeg, idPlanValidacionAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos el registro por su llave de unicidad
     *
     * @param idUbiSeg     Long que representa el identificador de la ubiSeg
     * @param vigencia     Long que representa la vigencia
     * @param idValidacion Long que contiene el id de la validacion para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMagViHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagViHisDTO obtenerPaActUbiSegMagVigPorIdUbiSegYVigenciaHis(Long idUbiSeg, Long vigencia, Long idValidacion)
            throws SpddExceptions {
        PaActUbiSegMagViHis paActUbiSegMagVig = iPaActUbiSegMagViHisServiceRepo.obtenerPorIdUbiSegYVigenciaHis(idUbiSeg,
                vigencia, idValidacion);

        return paActUbiSegMagVig != null ? paActUbiSegMagViHisMapper.paActUbiSegMagViHisEntityToDTO(paActUbiSegMagVig)
                : new PaActUbiSegMagViHisDTO();
    }

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagViHis por medio del identificador de pa ubicacion
     * y el año de financiacion de PaActUbiSegMagViHis
     *
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion
     * @param yearFinanciacion         Long que representa el año de financiacion por el cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de PaActUbiSegMagViHis con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionHis(Long idPaUbicacion,
                                                                                           Long yearFinanciacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegMagViHisDTO> lista = paActUbiSegMagViHisMapper
                .paActUbiSegMagViHisEntitiesToDTO(iPaActUbiSegMagViHisServiceRepo
                        .obtenerTodosPorIdPaUbicacionYAnioFinanciacionHis(idPaUbicacion, yearFinanciacion, idPlanValidacionAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes contratadas y magnitudes Entregadas de
     * todas las ubicaciones de una actividad segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion         Long que representa el año de financiacion por el cual se quiere filtrar
     * @param idPaActividad            Long que representa el identificador de la actividad de PA
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de tipo String con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(
            Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return iPaActUbiSegMagViHisServiceRepo
                .obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaPorYearFinanciacionYIdPaActividadYVigenciaHis(
                        yearFinanciacion, idPaActividad, vigencia, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de una
     * actividad segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el
     *                                 filtro principal
     * @param idPaActividad            Long que representa el identificador de la actividad de PA
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(
            Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return iPaActUbiSegMagViHisServiceRepo
                .obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdPaActividadYVigenciaHis(yearFinanciacion,
                        idPaActividad, vigencia, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas las ubicaciones de una actividad
     * segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el
     *                                 filtro principal
     * @param idPaActividad            Long que representa el identificador de la actividad de PA
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(
            Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return iPaActUbiSegMagViHisServiceRepo.obtenerConsolidadoDeGirosPorYearFinanciacionYIdPaActividadYVigenciaHis(
                yearFinanciacion, idPaActividad, vigencia, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de todas
     * las actividad del proyecto de inversion segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el
     *                                 filtro principal
     * @param idProyInversion          Long que representa el identificador del proyecto de inversion
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(
            Long yearFinanciacion, Long idProyInversion, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return iPaActUbiSegMagViHisServiceRepo
                .obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdProyInversionYVigenciaHis(yearFinanciacion,
                        idProyInversion, vigencia, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas todas las ubicaciones de todas las
     * actividad del proyecto de inversion segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el
     *                                 filtro principal
     * @param idProyInversion          Long que representa el identificador del proyecto de inversion
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(
            Long yearFinanciacion, Long idProyInversion, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return iPaActUbiSegMagViHisServiceRepo
                .obtenerConsolidadoDeGirosPorYearFinanciacionYIdProyInversionYVigenciaHis(yearFinanciacion,
                        idProyInversion, vigencia, idPlanValidacionAnterior);
    }

    /**
     * Metodo que permite obtener la magnitud entregada
     *
     * @param idMetaPlan Long que representa el identificador de la metaplan a filtrar
     * @param vigencia   Long que representa el año de financiacion por el cual se quiere filtrar
     * @return una lista de PaActUbiSegMagViHis con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerSeguimientoUbicacionMagnitugEntregadaHis(Long idMetaPlan, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegMagViHisDTO> lista = paActUbiSegMagViHisMapper
                .paActUbiSegMagViHisEntitiesToDTO(iPaActUbiSegMagViHisServiceRepo
                        .obtenerSeguimientoUbicacionMagnitugEntregadaHis(idMetaPlan, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubi Seg Mag Vig por Identificador Pa Ubicacion y Planificacion
     * Historico
     *
     * @param idUbicacion     Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagViHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegMagViHisDTO> consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYPlanificacionHis(Long idUbicacion, Long idPlanificacion) throws SpddExceptions {
        return paActUbiSegMagViHisMapper.paActUbiSegMagViHisEntitiesToDTO(
                iPaActUbiSegMagViHisServiceRepo.obtenerTodosPorIdPaUbicacionYPlanificacionHis(idUbicacion, idPlanificacion));
    }

    /**
     * Metodo que permite filtrar por algun campo en especifico
     *
     * @param paActUbiSegPobDTO objeto de tipo paActUbiSegPobDTO con la informacion para filtrar u ordenar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegPobPorFiltroHis(PaActUbiSegPobDTO paActUbiSegPobDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (paActUbiSegPobDTO.getTamanioPagina() == null || paActUbiSegPobDTO.getPagina() == null) {
            paActUbiSegPobDTO.setPagina(0);
            paActUbiSegPobDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(paActUbiSegPobDTO.getPagina(), paActUbiSegPobDTO.getTamanioPagina());

        FiltroDTO filtro = iPaActUbiSegPobHisServiceRepo.obtenerPorFiltroHis(paActUbiSegPobDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaActUbiSegPobHis> listaPage = new PageImpl<>((List<PaActUbiSegPobHis>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(paActUbiSegPobHisMapper.paActUbiSegPobHisEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob por Identificador Pa Ubicacion Historico
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaActUbiSegPobPorIdPaUbicacionHis(Long idPaUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegPobHisDTO> lista = paActUbiSegPobHisMapper.paActUbiSegPobHisEntitiesToDTO(
                iPaActUbiSegPobHisServiceRepo.consultarPaActUbiSegPobPorIdPaUbicacionHis(idPaUbicacion));
        respuesta.setLstObjectsDTO(new ArrayList(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaActUbiSegPobHis por su identificador
     *
     * @param idSegPob Long que representa el identificador de PaActUbiSegPobHis
     * @return un objeto de tipo PaActUbiSegPobHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegPobHisDTO consultarPaActUbiSegPobPorIdHis(Long idSegPob) throws SpddExceptions {
        PaActUbiSegPobHis respuesta = iPaActUbiSegPobHisServiceRepo.obtener(idSegPob);

        return respuesta != null ? paActUbiSegPobHisMapper.paActUbiSegPobHisEntityToDTO(respuesta) : new PaActUbiSegPobHisDTO();
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob por Pa Ubicacion Ubi Etario Fecha Reporte Historico
     *
     * @param idPaUbicacion   Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idUbiEtario     Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPobHis con la informacion correspondiente
     */
    public List<PaActUbiSegPobHis> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporteHis(Long idPaUbicacion, Long idUbiEtario, Long idPlanificacion) {
        return iPaActUbiSegPobHisServiceRepo.consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporteHis(idPaUbicacion, idUbiEtario, idPlanificacion);
    }

    /**
     * Metodo que permite obtener todos los registos PaActUbiTransvHis por idSubtema
     *
     * @param idSubtema Long que representa el identificador de el subtema transversal
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiTransvPorIdSubtemaHis(Long idSubtema) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiTransvHisDTO> listaPaActUbiTransvDTO = paActUbiTransvHisMapper
                .paActUbiTransvHisEntitiesToDTO(iPaActUbiTransvHisServiceRepo.obtenerTodosPorIdSubtemaHis(idSubtema));

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiTransvDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registos PaActUbiTransvHis por idUbicacion
     *
     * @param idUbicacion Long que representa el identificador de el ubicacion transversal
     * @return un objeto de tipo GenericoDTO que contiene la lista
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiTransvPorIdUbicacionHis(Long idUbicacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        List<PaActUbiTransvHis> lista = iPaActUbiTransvHisServiceRepo.obtenerTodosPorIdUbicacionHis(idUbicacion);

        List<PaActUbiTransvHisDTO> listaPaActUbiTransvDTO = paActUbiTransvHisMapper.paActUbiTransvHisEntitiesToDTO(lista);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbiTransvDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener por Identificador Subtema y Identificador Ubi Trans Historico
     *
     * @param idSubtema   Long que contiene el id del Subtema para filtrar la consulta
     * @param idUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo PaActUbiTransvHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiTransvHisDTO obtenerPorIdSubtemaYIdUbiTransHis(Long idSubtema, Long idUbicacion) throws SpddExceptions {

        PaActUbiTransvHis respuesta = iPaActUbiTransvHisServiceRepo.obtenerPorIdSubtemaYIdUbiTransHis(idSubtema, idUbicacion);

        return respuesta != null ? paActUbiTransvHisMapper.paActUbiTransvHisEntityToDTO(respuesta) : new PaActUbiTransvHisDTO();

    }

    /**
     * Metodo que permite obtener Pa Act Ubi Transversal por Identificador Historico
     *
     * @param idUbiTransv long que que representa el identificador de la ubicacion transversal
     * @return un objeto de tipo PaActUbiTransvHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiTransvHisDTO obtenerPaActUbiTransvPorIdHis(Long idUbiTransv) throws SpddExceptions {
        PaActUbiTransvHis respuesta = iPaActUbiTransvHisServiceRepo.obtenerPorIdHis(idUbiTransv);

        return respuesta != null ? paActUbiTransvHisMapper.paActUbiTransvHisEntityToDTO(respuesta) : new PaActUbiTransvHisDTO();
    }

    /**
     * Metodo que permite consultar Pa Ubi Trans por Filtro Historico
     *
     * @param peticion Objeto de tipo PaActUbiTransvDTO que contiene la informaciona filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaUbiTransPorFiltroHis(PaActUbiTransvDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = iPaActUbiTransvHisServiceRepo.filtrarPorCampoHis(peticion, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaActUbiTransvHis> listaPage = new PageImpl<>((List<PaActUbiTransvHis>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(paActUbiTransvHisMapper.paActUbiTransvHisEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite  obtener Temas Transversales Actividad Historico
     *
     * @param idPaActividad          Long que contiene un idPa de actividad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerTemasTransversalesActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiTransvHisDTO> lista = paActUbiTransvHisMapper.paActUbiTransvHisEntitiesToDTO(
                iPaActUbiTransvHisServiceRepo.obtenerTemasTransversalesActividadHis(idPaActividad, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(Long.parseLong(String.valueOf(lista.size())));
        return respuesta;
    }

    /**
     * Metodo que permite consultar un cronograma por proyecto de inversion y vigencia
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia            Long que representa la vigencia
     * @return un objeto de tipo PaCronogramaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaHisDTO ConsultarCronogramaPorProyectoInversionHis(Long idProyectoInversion, Long vigencia)
            throws SpddExceptions {
        return paCronogramaHisMapper.paCronogramaHisEntityToDto(
                iPaCronogramaHisServiceRepo.ConsultarCronogramaPorProyectoInversionHis(idProyectoInversion, vigencia));
    }

    /**
     * Metodo que permite obtener Cronogramas por Vigencia Historico
     *
     * @param vigencia Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerCronogramasPorVigenciaHis(Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaHisDTO> lista = paCronogramaHisMapper
                .paCronogramaHisEntitiesToDto(iPaCronogramaHisServiceRepo.findByVigenciaHis(vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<Object>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaProgramaHis por el identificador de la tarea y
     * ordenados por la vigencia y por el mes
     *
     * @param idTarea Long que representa el identificador de la tarea
     * @return un objeto de GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTareahIS(Long idTarea) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaProgramaHisDTO> lista = paCronogramaProgramaHisMapper
                .paCronogramaProgramaHisEntitiesToDto(iPaCronogramaProgramaHisServiceRepo.obtenerTodosPorIdTareaHis(idTarea));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaProgramaHis por el identificador de la tarea y la
     * vigencia y ordenados por la por el mes
     *
     * @param idTarea                Long que representa el identificador de la tarea
     * @param vigencia               Long que representa la vigencia
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return una lista de PaCronogramaProgramaHis con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHis(Long idTarea, Long vigencia, Long idPlanAperturaAnterior)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaProgramaHisDTO> lista = paCronogramaProgramaHisMapper.paCronogramaProgramaHisEntitiesToDto(
                iPaCronogramaProgramaHisServiceRepo.obtenerTodosPorIdTareaYVigenciaHis(idTarea, vigencia, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaProgramaHis por el identificador de la tarea y la
     * vigencia y ordenados por la por el mes y validacion
     *
     * @param idTarea                  Long que representa el identificador de la tarea
     * @param vigencia                 Long que representa la vigencia
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de PaCronogramaProgramaHis con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaCronogramaProgramaHisDTO> consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHisValidacion(
            Long idTarea, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paCronogramaProgramaHisMapper.paCronogramaProgramaHisEntitiesToDto(
                iPaCronogramaProgramaHisServiceRepo.obtenerTodosPorIdTareaYVigenciaHisValidacion(idTarea, vigencia, idPlanValidacionAnterior));
    }

    /**
     * Metodo que consulta las tareas programadas por ID tarea y vigencia
     *
     * @param idTarea  Long de id de la tarea a consultar
     * @param vigencia Long de vigencia a consultar
     * @return lista de programaciones de la tarea si existen
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaCronogramaProgramSegDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaHis(Long idTarea, Long vigencia)
            throws SpddExceptions {
        return paCronogramaProgramSegMapper.paCronogramaProgramSegEntitiesToDto(
                iPaCronogramaProgramaHisServiceRepo.obtenerTodosSegPorIdTareaYVigenciaHis(idTarea, vigencia));
    }

    /**
     * Metodo que permite obtener todos el registro PaCronogramaProgramaHis por la llave de unicidad la cual es el
     * identificador de la tarea, la vigencia y el mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @param mes      Long que representa el mes
     * @return un objeto de PaCronogramaProgramaHis con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaHisDTO consultarPaCronogramaProgramaPorIdTareaYVigenciaYMesHis(Long idTarea, Long vigencia,
                                                                                              Long mes) throws SpddExceptions {
        PaCronogramaProgramaHis paCronogramaPrograma = iPaCronogramaProgramaHisServiceRepo
                .obtenerPorIdTareaYVigenciaYMesHis(idTarea, vigencia, mes);
        return paCronogramaPrograma != null
                ? paCronogramaProgramaHisMapper.paCronogramaProgramaHisEntityToDto(paCronogramaPrograma)
                : new PaCronogramaProgramaHisDTO();
    }

    /**
     * Metodo que obtiene un objeto PaCronogramaProgramaHis por su id
     *
     * @param idProgramacion Long de identificador programacion
     * @return un objeto de tipo PaCronogramaProgramaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaHisDTO obtenerPaCronogramaProgramaPorIdProgramacionHis(Long idProgramacion)
            throws SpddExceptions {
        PaCronogramaProgramaHisDTO respuesta = new PaCronogramaProgramaHisDTO();
        respuesta = paCronogramaProgramaHisMapper
                .paCronogramaProgramaHisEntityToDto(iPaCronogramaProgramaHisServiceRepo.obtener(idProgramacion));
        return respuesta;
    }

    /**
     * Metodo que permite consultar las tareas historicas por proyecto de inversion y plan apertura
     *
     * @param idProyInversion        Long que representa el identificador del proyecto de inversion
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionHis(Long idProyInversion, Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaHisDTO> lista = paCronogramaTareaHisMapper.paCronogramaTareaHisEntitiesToDTO(
                iPaCronogramaTareaHisServiceRepo.obtenerPonderacionDeTareasPorProyectoInversionHis(idProyInversion, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar la ponderacion de tareas de un proyecto de inversion con la nueva tabla de
     * seguimiento
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionSeguimientoHis(Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaSegDTO> lista = paCronogramaTareaSegMapper.paCronogramaTareaSegEntitiesToDTO(
                iPaCronogramaTareaHisServiceRepo.obtenerPonderacionDeTareasPorProyectoInversionSeguimientoHis(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo para obtener ponderacion de tareas por proyecto de inversion y vigencia
     *
     * @param idProyInversion        Long que representa el identificador del proyecto de inversion
     * @param vigencia               Long que representa la vigencia
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaHis(
            Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaHisDTO> lista = paCronogramaTareaHisMapper
                .paCronogramaTareaHisEntitiesToDTO(iPaCronogramaTareaHisServiceRepo
                        .obtenerPonderacionDeTareasPorProyectoInversionVigenciaHis(idProyInversion, vigencia, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo para obtener ponderacion de tareas por poryecto de inversion y vigencia con la nueva tabla de seguimiento
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimientoHis(Long idProyInversion, Long vigencia) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaSegDTO> lista = paCronogramaTareaSegMapper
                .paCronogramaTareaSegEntitiesToDTO(iPaCronogramaTareaHisServiceRepo
                        .obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimientoHis(idProyInversion, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo para obtener la ponderacion de tareas no desagregar
     *
     * @param idProyInversion        Long que representa el identificador del proyecto de inversion
     * @param vigencia               Long que representa la vigencia
     * @param idTipoTarea            Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea        Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasDesagregarHis(Long idProyInversion, Long vigencia, Long idTipoTarea,
                                                               Long idLsEstadoTarea, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaHisDTO> lista = paCronogramaTareaHisMapper
                .paCronogramaTareaHisEntitiesToDTO(iPaCronogramaTareaHisServiceRepo
                        .obtenerPonderacionDeTareasDesagregarHis(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite la consulta de todas las tareas cuyo tipo sea desagregar en las nuevas tablas de Seguimiento
     *
     * @param idProyInversion          Long que representa el identificador del proyecto de inversion
     * @param vigencia                 Long que representa la vigencia
     * @param idTipoTarea              Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea          Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerPonderacionDeTareasDesagregarSeguimientoHis(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaHisDTO> lista = paCronogramaTareaHisMapper
                .paCronogramaTareaHisEntitiesToDTO(iPaCronogramaTareaHisServiceRepo
                        .obtenerPonderacionDeTareasDesagregarSeguimientoHis(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea, idPlanValidacionAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar el las actividades relacionadas a un cronograma de tarea
     *
     * @param idPaCronogramaTarea    Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronograTareaActHisDTO con la informacion correspondiente
     */
    public List<PaCronograTareaActHisDTO> consultarCronogramaTareaActividadPorTareaHis(Long idPaCronogramaTarea, Long idPlanAperturaAnterior) {
        List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto = paCronograTareaActHisMapper
                .paCronogramaTareaActividadHisEntitiesToDto(
                        iPaCronograTareaActHisServiceRepo.consultarCronogramaTareaActividadPorTareaHis(idPaCronogramaTarea, idPlanAperturaAnterior));
        return listaPaCronogramaTareaActDto;
    }

    /**
     * Metodo que permite consultar el las actividades relacionadas a un cronograma tarea con la nueva tabla para
     * Seguimientos
     *
     * @param idPaCronogramaTarea      Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de tipo PaCronograTareaActHisDTO con la informacion correspondiente
     */
    public List<PaCronograTareaActHisDTO> consultarCronogramaTareaActividadPorTareaSeguimientoHis(Long idPaCronogramaTarea, Long idPlanValidacionAnterior) {
        List<PaCronograTareaActHisDTO> listaPaCronoTareaActSegDTO = paCronograTareaActHisMapper
                .paCronogramaTareaActividadHisEntitiesToDto(
                        iPaCronogramaTareaHisServiceRepo.consultarCronogramaTareaActividadPorTareaSeguimientoHis(idPaCronogramaTarea, idPlanValidacionAnterior));
        return listaPaCronoTareaActSegDTO;
    }

    /**
     * Metodo que permite consultar la lista de tareas de diferentes niveles por medio de la tarea padre
     *
     * @param idTareaPadre           Long que contiene el id de la tarea padre para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarTareaPorTareaPadreHis(Long idTareaPadre, Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaHisDTO> lista = paCronogramaTareaHisMapper.paCronogramaTareaHisEntitiesToDTO(
                iPaCronogramaTareaHisServiceRepo.consultarTareaPorTareaPadreHis(idTareaPadre, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    /**
     * Metodo para consultar un cronograma tarea por Id
     *
     * @param idPaCronogramaTarea    Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaHisDTO con la informacion correspondiente
     */
    public PaCronogramaTareaHisDTO consultarCronogramaTareaPorIdHis(Long idPaCronogramaTarea, Long idPlanAperturaAnterior) {
        PaCronogramaTareaHisDTO respuesta = paCronogramaTareaHisMapper.paCronogramaTareaHisEntityToDTO(
                (iPaCronogramaTareaHisServiceRepo.consultarCronogramaTareaPorIdHis(idPaCronogramaTarea, idPlanAperturaAnterior)));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Cronograma Tarea por Identificador Historico Validacion
     *
     * @param idTarea                  Long que representa el identificador de la tarea
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaTareaHisDTO consultarCronogramaTareaPorIdHisValidacion(Long idTarea, Long idPlanValidacionAnterior) throws SpddExceptions {
        PaCronogramaTareaHisDTO respuesta = paCronogramaTareaHisMapper.paCronogramaTareaHisEntityToDTO(
                (iPaCronogramaTareaHisServiceRepo.consultarCronogramaTareaPorIdHisValidacion(idTarea, idPlanValidacionAnterior)));
        return respuesta;
    }

    /**
     * Metodo para consultar un cronograma de tarea nueva tabla de seguimiento por Id
     *
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaSegDTO con la informacion correspondiente
     */
    public PaCronogramaTareaSegDTO consultarCronogramaTareaSegPorIdHis(Long idPaCronogramaTarea) {
        PaCronogramaTareaSegDTO respuesta = paCronogramaTareaSegMapper.paCronogramaTareaSegEntityToDTO(
                (iPaCronogramaTareaHisServiceRepo.consultarCronogramaTareaSegPorIdHis(idPaCronogramaTarea)));
        return respuesta;
    }

    /**
     * Metodo que permite listar Tareas de Primer Nivel por Proyecto de Inversion Historico
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO listarTareasDePrimerNivelPorProyectoDeInversionHis(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaHisDTO> lista = paCronogramaTareaHisMapper.paCronogramaTareaHisEntitiesToDTO(
                iPaCronogramaTareaHisServiceRepo.listarTareasDePrimerNivelHis(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<Object>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaCrpActividadSegHis por idCrpSeg
     *
     * @param idCrpSeg                 Long de indentificador Crp Seg
     * @param idActividad              Long que representa el identificador de la actividad
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo PaCrpActividadSegHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCrpActividadSegHisDTO obtenerPaCrpActividadSegPorIdCrpSegHis(Long idCrpSeg, Long idActividad, Long idPlanValidacionAnterior) throws SpddExceptions {
        PaCrpActividadSegHis respuesta = iPaCrpActividadSegHisServiceRepo.obtenerTodosPorIdPaCrpActividadIdCrpHis(idActividad, idCrpSeg, idPlanValidacionAnterior);

        return respuesta != null ? paCrpActividadSegHisMapper.paCrpActividadSegHisEntityToDTO(respuesta)
                : new PaCrpActividadSegHisDTO();
    }

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualizaHis por idPaIndicador
     *
     * @param idPaIndicador          Long que contiene el id del pa indicador para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorHis(Long idPaIndicador, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorAnualizaHisDTO> lista = paIndicadorAnualizaHisMapper.paIndicadorAnualizaHisEntitiesToDTO(
                iPaIndicadorAnualizaHisServiceRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorHis(idPaIndicador, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualizaHis por idPaIndicador con base en la nueva tabla para
     * Seguimiento
     *
     * @param idPaIndicador            Long que contiene el id del pa indicador para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(Long idPaIndicador, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorAnualizaHisDTO> lista = paIndicadorAnualizaHisMapper.paIndicadorAnualizaHisEntitiesToDTO(
                iPaIndicadorAnualizaHisServiceRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(idPaIndicador, idPlanValidacionAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtiener la anualizacion del indicador por año e indicador
     *
     * @param idPaIndicador Long que contiene el id del pa indicador para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @return Unico registro encontrado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorAnualizaHisDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaHis(Long idPaIndicador, Long vigencia) throws SpddExceptions {
        PaIndicadorAnualizaHis registro = iPaIndicadorAnualizaHisServiceRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaHis(idPaIndicador, vigencia);
        if (registro == null || registro.getIdAnualizaInd() == null) {
            return null;
        } else {
            return paIndicadorAnualizaHisMapper.paIndicadorAnualizaHisEntityToDTO(registro);
        }
    }

    /**
     * Metodo que permite obtener Todos Pa Indicador Anualiza por Identificador Pa Indicador Seguimiento y Vigencia
     * Historico
     *
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia                 Long que representa la vigencia
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorAnualizaHisDTO> lista = paIndicadorAnualizaHisMapper.paIndicadorAnualizaHisEntitiesToDTO(
                iPaIndicadorAnualizaHisServiceRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigenciaHis(idPaIndicador, vigencia, idPlanValidacionAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que consulta el seguimiento de un indicador por ID, historico y validacion planificacion
     *
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param idValidacion             Long que contiene el id de la validacion para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return Lista de resultados obtenidos con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaIndSeguimientoHisDTO> obtenerPaIndSeguimientoPorIdIndicadorYFechaReporteHis(Long idPaIndicador, Long idValidacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paIndSeguimientoHisMapper.paIndSeguimientoEntitiesToDTO(
                iPaIndicadorAnualizaHisServiceRepo.obtenerPaIndSeguimientoPorIdIndicadorYFechaReporteHis(idPaIndicador, idValidacion, idPlanValidacionAnterior));
    }

    /**
     * Metodo que permite obtener un paIndicador por su id
     *
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return un objeto de tipo PaIndicadorHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorHisDTO obtenerPaIndicadorPorIdHis(Long idPaIndicador) throws SpddExceptions {
        return paIndicadorHisMapper.paIndicadorHisEntityToDTO(iPaIndicadorHisServiceRepo.obtener(idPaIndicador));

    }

    /**
     * Metodo que permite obtener un paIndicador por su id y planValidacion
     *
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo PaIndicadorHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorHisDTO obtenerPaIndicadorPorIdHisValidacion(Long idPaIndicador, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paIndicadorHisMapper.paIndicadorHisEntityToDTO(iPaIndicadorHisServiceRepo.obtenerPorIdYValidacion(idPaIndicador, idPlanValidacionAnterior));
    }

    /**
     * Metodo que permite obtener Todos Pa Indicador por Identificador Mp Ind Entidad Historico
     *
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdMpIndEntidadHis(Long IdMpIndEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorHisDTO> lista = paIndicadorHisMapper.paIndicadorHisEntitiesToDTO(
                iPaIndicadorHisServiceRepo.obtenerTodosPaIndicadorPorIdMpIndEntidadHis(IdMpIndEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaIndicadorHis por idPdd, vigencia y codigoEntidad
     *
     * @param idPlanDesarrollo       Long que representa el identificador del plan de desarrollo
     * @param vigencia               Long que representa la vigencia
     * @param codigoEntidad          String que representa el codigo de la entidad
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadHis(Long idPlanDesarrollo, Long vigencia,
                                                                          String codigoEntidad, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorHisDTO> lista = paIndicadorHisMapper.paIndicadorHisEntitiesToDTO(iPaIndicadorHisServiceRepo
                .obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadHis(idPlanDesarrollo, vigencia, codigoEntidad, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaIndicadorHis por idPdd,
     * vigencia y codigoEntidad con la nueva tabla para Seguimiento
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimientoHis(
            Long idPlanDesarrollo, Long vigencia, String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorSegDTO> lista = paIndicadorSegMapper.paIndicadorSegEntitiesToDTO(iPaIndicadorHisServiceRepo
                .obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimientoHis(idPlanDesarrollo, vigencia, codigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaIndicadorHis por idPdd,
     * vigencia, codigoEntidad y idValidacion
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idValidacion     Long que representa el id de la validacion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorHIsPorIdPddYVigenciaYEntidadYIdValidacion(
            Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idValidacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorHisDTO> lista = paIndicadorHisMapper.paIndicadorHisEntitiesToDTO(iPaIndicadorHisServiceRepo
                .obtenerTodosPaIndicadorHIsPorIdPddYVigenciaYEntidadYIdValidacion(idPlanDesarrollo, vigencia, codigoEntidad, idValidacion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Peticion que permite obtener un PaIndicadorHis por su unicidad (idMpIndicadorEntidad y vigencia)
     *
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @param vigencia       Long que representa la vigencia o año
     * @return un objeto de tipo PaIndicadorHis con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorHisDTO consultarPaIndicadorPorIdMpIndEntidadYVigenciaHis(Long IdMpIndEntidad, Long vigencia)
            throws SpddExceptions {
        PaIndicadorHis paIndicador = iPaIndicadorHisServiceRepo.obtenerPorIdMpIndEntidadYVigenciaHis(IdMpIndEntidad, vigencia);

        return paIndicador != null ? paIndicadorHisMapper.paIndicadorHisEntityToDTO(paIndicador) : new PaIndicadorHisDTO();
    }

    /**
     * Metodo que permite filtrar por algun campo en especifico
     *
     * @param paIndicadorDTO objeto de tipo PaIndicadorHisDTO con la informacion para filtrar u ordenar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaIndicadorfiltradosPorCampoHis(PaIndicadorDTO paIndicadorDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (paIndicadorDTO.getTamanioPagina() == null || paIndicadorDTO.getPagina() == null) {
            paIndicadorDTO.setPagina(0);
            paIndicadorDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(paIndicadorDTO.getPagina(), paIndicadorDTO.getTamanioPagina());

        FiltroDTO filtro = iPaIndicadorHisServiceRepo.filtrarPorCampoHis(paIndicadorDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaIndicadorHis> listaPage = new PageImpl<>((List<PaIndicadorHis>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());

        respuesta.setLstObjectsDTO(new ArrayList<>(paIndicadorHisMapper.paIndicadorHisEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaIndicadorHis por su id
     *
     * @param idPaIndicador Long que contiene el id del pa indicador para filtrar la consulta
     * @return un objeto de tipo PaIndicadorHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorHisDTO obtenerPaIndicadorHis(Long idPaIndicador) throws SpddExceptions {
        PaIndicadorHis paIndicador = iPaIndicadorHisServiceRepo.obtener(idPaIndicador);

        return paIndicador != null ? paIndicadorHisMapper.paIndicadorHisEntityToDTO(paIndicador) : new PaIndicadorHisDTO();
    }

    /**
     * Metodo que obtiene una lista de PaTareaSegHisDTO por tarea.
     *
     * @param idTarea                  Long que representa el identificador de la tarea
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaHis(Long idTarea, Long idPlanValidacionAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaTareaSegHisDTO> lista = paTareaSegHisMapper
                .paPaTareaSegHisEntitiesToDTO(iPaTareaSegHisServiceRepo.obtenerTodosTareaSegPorIdTareaHis(idTarea, idPlanValidacionAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que obtiene un objeto de tipo TareaSegDTO por idtarea, vigencia y mes.
     *
     * @param paTareaSegDTO Objeto de tipo PaTareaSegHisDTO con la infromacion correspondiente
     * @return un objeto de tipo PaTareaSegHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegHisDTO obtenerPaTareaSegPorIdTareaYVigenciaYMesHis(PaTareaSegHisDTO paTareaSegDTO) throws SpddExceptions {
        PaTareaSegHisDTO respuesta = new PaTareaSegHisDTO();
        respuesta = paTareaSegHisMapper.paTareaSegHisEntityToDTO(iPaTareaSegHisServiceRepo.obtenerTareaSegPorIdTareaVigenciaYMesHis(
                paTareaSegDTO.getIdTarea(), paTareaSegDTO.getVigencia(), paTareaSegDTO.getMes()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros de PaTareaSegHis por el identificador de la tarea y la vigencia y
     * ordenados por el mes
     *
     * @param paTareaSegDTO Objeto de tipo PaTareaSegHisDTO con la infromacion correspondiente
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosTareaSegPorIdTareaYVigenciaHis(PaTareaSegHisDTO paTareaSegDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaTareaSegHisDTO> lista = paTareaSegHisMapper.paPaTareaSegHisEntitiesToDTO(iPaTareaSegHisServiceRepo
                .obtenerTodosTareaSegPorIdTareaYVigenciaHis(paTareaSegDTO.getIdTarea(), paTareaSegDTO.getVigencia(), paTareaSegDTO.getIdPlanAperturaAnterior()));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PaTareaSegHis y filtrarlo por mes y ejecutado
     *
     * @param peticion Objeto de tipo PaTareaSegDTO con los datos para modificar los archivos procesados
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutadoHis(PaTareaSegDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getTamanioPagina() == null || peticion.getPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = iPaTareaSegHisServiceRepo.obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutadoHis(peticion,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PaTareaSegHis> listaPage = new PageImpl<>((List<PaTareaSegHis>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());

        respuesta.setLstObjectsDTO(new ArrayList<>(paTareaSegHisMapper.paPaTareaSegHisEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite obtener un PaTareaSegHis por idTarea, vigencia y mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @param mes      Long que representa el mes
     * @return un objeto de tipo PaTareaSegHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegHisDTO obtenerPaTareaSegPorIdTareaVigenciaYMesHis(Long idTarea, Long vigencia, Long mes)
            throws SpddExceptions {
        PaTareaSegHisDTO respuesta = new PaTareaSegHisDTO();
        respuesta = paTareaSegHisMapper.paTareaSegHisEntityToDTO(
                iPaTareaSegHisServiceRepo.obtenerTareaSegPorIdTareaVigenciaYMesHis(idTarea, vigencia, mes));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pa Tarea Seg por Identificador Historico
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PaTareaSegHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegHisDTO obtenerPaTareaSegPorIdHis(Long id) throws SpddExceptions {

        PaTareaSegHis respuesta = iPaTareaSegHisServiceRepo.obtener(id);

        return respuesta != null ? paTareaSegHisMapper.paTareaSegHisEntityToDTO(respuesta) : new PaTareaSegHisDTO();
    }

    /**
     * Metodo que permite consultar Pa Act Ubicacion por Identificador Pa Ubicacion Historico
     *
     * @param idPaUbicacion          Long que representa el identificador de la ubicacion
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbicacionHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbicacionHisDTO consultarPaActUbicacionPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        PaActUbicacionHisDTO paActUbicacionDTO = paActUbicacionHisMapper.paActUbicacionHisEntityToDTO(paActUbicacionHisServiceRepo.obtenerPorIdPaUbicacionYVersion(idPaUbicacion, idPlanAperturaAnterior));
        return paActUbicacionDTO;
    }

    /**
     * Metodo que permite consultar Pa Act Ubicacion por Identificador Pa Ubicacion Historico Validacion
     *
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbicacionHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbicacionHisDTO consultarPaActUbicacionPorIdPaUbicacionHisValidacion(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        PaActUbicacionHisDTO paActUbicacionDTO = paActUbicacionHisMapper.paActUbicacionHisEntityToDTO(paActUbicacionHisServiceRepo.obtenerPorIdPaUbicacionYValidacion(idPaUbicacion, idPlanValidacionAnterior));
        return paActUbicacionDTO;
    }

    /**
     * Metodo que permite consultar Pa Actividad Asociada por Identificador Pa Actividad Historico
     *
     * @param idPaActividad          long que contiene un idPa de actividad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaHisDTO consultarPaActividadAsociadaPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions {
        return paActividadAsociadaHisMapper.paActividadAsociadaHisEntityToDTO(paActividadAsociadaHisServiceRepo.obtenerPorIdPaActividadYVersion(idPaActividad, idPlanAperturaAnterior));
    }

    /**
     * Metodo que permite consultar Pa Actividad Asociada por Identificador Pa Actividad Historico Validacion
     *
     * @param idPaActividad            long que contiene un idPa de actividad para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaHisDTO consultarPaActividadAsociadaPorIdPaActividadHisValidacion(Long idPaActividad, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paActividadAsociadaHisMapper.paActividadAsociadaHisEntityToDTO(paActividadAsociadaHisServiceRepo.obtenerPorIdPaActividadYValidacion(idPaActividad, idPlanValidacionAnterior));
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Mag por Identificador Historico
     *
     * @param idUbiSeg                 Long que representa el identificador de ubiSeg
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMagHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagHisDTO consultarPaActUbiSegMagPorIdHis(Long idUbiSeg, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paActUbiSegMagHisMapper.paActUbiSegMagHisEntityToDTO(iPaActUbiSegMagHisServiceRepo.obtenerPorIdYValidacion(idUbiSeg, idPlanValidacionAnterior));
    }

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar al histórico de tablas de Seguimiento
     *
     * @param idValidacion     Long de ID del plan validacion
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion
     * @param idPlanDesarrollo Long de ID plan de desarrollo para los indicadores
     * @param codigoEntidad    String de Codigo entidad para los indicadores
     * @param vigencia         Long que representa la vigencia
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void copiarHistoricoTablasSeguimiento(Long idValidacion, Long idProyInversion, Long idPlanDesarrollo, String codigoEntidad, Long vigencia) throws SpddExceptions {
        paActividadAsociadaHisServiceRepo.copiarHistoricoTablasSeguimiento(
                idValidacion, idProyInversion, idPlanDesarrollo, codigoEntidad, vigencia);
    }

    /**
     * Metodo que permite obtiener el valor distribuido para POAI consultando tablas historicas
     *
     * @param idProyInversion        Long que representa el identificador del proyecto de inversion
     * @param vigencia               Long que representa la vigencia
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigenciaHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacHisDTO> lista = paActUbiDesagregacHisMapper
                .paActUbiDesagregacHisEntitiesToDTO(paActUbiDesagregacHisServiceRepo
                        .obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigenciaHis(idProyInversion, vigencia, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Pa POAIV Actividad por Identificador Proy Inversion y Anio Historico
     *
     * @param idProyInversion        Long que representa el identificador del proyecto de inversion
     * @param vigencia               Long que representa la vigencia
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVActividadPorIdProyInversionYAnioHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIVActividadHisDTO> lista = paPOAIVActividadHisMapper.paPOAIVActividadEntitiesToDTO(
                paPOAIVActividadServiceRepo.obtenerTodosPaPOAIVActividadPorIdProyInversionYAnioHis(idProyInversion, vigencia, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que obtiene las ubicaciones de copia POAI relacionadas a la actividad y vigencia a consultar
     *
     * @param idPaActividad          Long de ID de la actividad asociada a PA
     * @param vigencia               Long que representa la vigencia
     * @param idPlanAperturaAnterior ID plan apertura anterior a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnioHis(
            Long idPaActividad, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaPOAIVUbicacionHisDTO> lista = paPOAIVUbicacionHisMapper.paPOAIVUbicacionEntitiesToDTO(
                paPOAIVActividadServiceRepo.obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnioHis(idPaActividad, vigencia, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Planificacion Reciente por Entidad y Desagregacion
     *
     * @param codigoEntidad String que indica el codigo de la entidad
     * @return un objeto de tipo PaAfsPlanificacionDT con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanificacionDTO obtenerPlanificacionRecientePorEntidadYDesagregacion(String codigoEntidad) throws SpddExceptions {
        return paAfsPlanificacionMapper.paAfsPlanificacionEntityToDTO(
                iPaAfsPlanificacionServiceRepo.obtenerPlanificacionRecientePorEntidadYDesagregacion(codigoEntidad));
    }

    /**
     * Metodo que permite consultar Todos Pa POAI Inconsistencia por Filtro Historico
     *
     * @param peticion Objeto DTO con los datos para modificar los archivos procesados
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltroHis(PaPOAIInconsistenciaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getTamanioPagina() == null || peticion.getPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(),
                peticion.getTamanioPagina());

        FiltroDTO filtro = paPOAIInconsistenciaServiceRepo.obtenerPorFiltroHis(peticion,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PaPOAIInconsistenciaHis> listaPage = new PageImpl(
                (List<PaPOAIInconsistencia>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(paPOAIInconsistenciaHisMapper.paPOAIInconsistenciaEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que obtiene todas las actividades historicas por proyecto de inversion y las mas recientes
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion corespondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActividadAsociadaHisPorIdProyInversionSinVersion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActividadAsociadaHisDTO> lista = paActividadAsociadaHisMapper.paActividadAsociadaHisEntitiesToDTO(
                paActividadAsociadaHisServiceRepo.obtenerTodosPorIdProyInversionVersionMasReciente(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Pa Act Ubi Politica por Identificador Pa Actividad
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corespondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPoliticaPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPoliticaDTO> lista = paActUbiPoliticaMapper.paActUbiPoliticaEntitiesToDTO(
                iPaActUbiPoliticaServiceRepo.obtenerPoliticaPorIdPaActividad(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Pa Act Ubi Politica Historico por Identificador Pa Actividad
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corespondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPoliticaHisPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPoliticaHisDTO> lista = paActUbiPoliticaHisMapper.paActUbiPoliticaHisEntitiesToDTO(
                iPaActUbiPoliticaHisServiceRepo.obtenerTodosPaActUbiPoliticaHisPorIdPaActividad(idPaActividad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que obtiene las tareas desagregadas sin tener en cuenta la vigencia
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param idTipoTarea     Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corespondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasDesagregarSinVigencia(Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaDTO> lista = paCronogramaTareaMapper
                .paCronogramaTareaEntitiesToDTO(iPaCronogramaTareaServiceRepo
                        .obtenerPonderacionDeTareasDesagregarSinVigencia(idProyInversion, idTipoTarea, idLsEstadoTarea));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que obtiene las tareas desagregadas historicas sin tener en cuenta la vigencia
     *
     * @param idProyInversion        Long que representa el identificador del proyecto de inversion
     * @param idTipoTarea            Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea        Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corespondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasDesagregarSinVigenciaHis(
            Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaCronogramaTareaHisDTO> lista = paCronogramaTareaHisMapper
                .paCronogramaTareaHisEntitiesToDTO(iPaCronogramaTareaHisServiceRepo
                        .obtenerPonderacionDeTareasDesagregarSinVigenciaHis(idProyInversion, idTipoTarea, idLsEstadoTarea, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que obtiene las desagregaciones de una ubicación sin tener en cuenta la vigencia origen
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagregaAnuaDTO con la informacion corespondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiDesagregaAnuaDTO> obtenerTodosPaActUbiDesagregaAnuaDTOPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return paActUbiDesagregaAnuaMapper.paActUbiDesagregaAnuaEntitiesToDTO(
                paActUbiDesagregaAnuaServiceRepo.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(idPaUbicacion));
    }

    /**
     * Metodo que permite ejecutar el procedimiento de traspaso de información de suma seguimiento a reprogramacion
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia            Long que contiene la vigencia para filtrar la consulta
     * @param idValidacion        Long que contiene el id de la validacion para filtrar la consulta
     * @throws SpddExceptions excepción general
     */
    public void copiarSumaReprogramacionEntidad(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions {
        paActUbiDesagregaAnuaServiceRepo.copiarSumaReprogramacionEntidad(idProyectoInversion, vigencia, idValidacion);
    }

    /**
     * Metodo que permite ejecutar el procedimiento de traspaso de información de suma seguimiento a reprogramacion AL
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia            Long de Vigencia para los indicadores
     * @param idValidacion        Long que contiene la vigencia para filtrar la consulta
     * @throws SpddExceptions excepción general
     */
    public void copiarSumaReprogramacionAlcaldia(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions {
        paActUbiDesagregaAnuaServiceRepo.copiarSumaReprogramacionAlcaldia(idProyectoInversion, vigencia, idValidacion);
    }

    /**
     * Metodo que consulta una anualización de seguimiento especifica por su ID
     *
     * @param idAnualizaInd Long de ID a consultar
     * @return un objeto de tipo PaIndicadorAnualizaSegDTO con la informacion corespondiente
     * @throws SpddExceptions Excepcion general
     */
    public PaIndicadorAnualizaSegDTO obtenerIndicadorAnualizaSegPorIdAnualiza(Long idAnualizaInd) throws SpddExceptions {
        return paIndicadorAnualizaSegMapper.paIndicadorAnualizaSegEntityToDTO(
                ipaIndicadorAnualizaSegServiceRepo.obtenerTodosPaIndicadorAnualizaPorId(idAnualizaInd));
    }

    /**
     * Metodo que ejecuta procedimiento almacenado que hace el paso de la ejecución de un indicador a lo programado para
     * la vigencia solicitada
     *
     * @param vigencia Long que representa la vigencia solicitada
     * @throws SpddExceptions Excepcion general
     */
    public void copiarSeguimientoIndicadores(Long vigencia) throws SpddExceptions {
        iPaIndicadorServiceRepo.copiarSeguimientoIndicadores(vigencia);
    }

    /**
     * Metodo que realiza el traspaso de la información de lo ejecutado de un cronograma a lo programado
     *
     * @param idProyectoInversion Long que representa el indentificador del Proyecto de Inversion
     * @param vigencia            Long que representa la vigencia a consultar para la ejecución y la programación del
     *                            cronograma
     * @param idValidacion        Long que representa el ID plan validación
     * @throws SpddExceptions Excepcion general
     */
    public void copiarSeguimientoCronograma(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions {
        iPaCronogramaServiceRepo.copiarSeguimientoCronograma(idProyectoInversion, vigencia, idValidacion);
    }

    /**
     * Metodo que consulta las desagregaciones históricas por ID PAActividad y PlanificacionAnterior
     *
     * @param idPaActividad          Long que contiene el id del Pa Actividad para filtrar
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corespondiente
     * @throws SpddExceptions Excepcion general
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacHisDTO> lista = paActUbiDesagregacHisMapper.paActUbiDesagregacHisEntitiesToDTO(
                paActUbiDesagregacHisServiceRepo.obtenerTodosPaActUbiDesagregacionPorIdPaActividadHis(idPaActividad, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que consulta todos los puntos de ubicación asociados a una entidad
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return una lista de tipo PaActUbicacionDTO con lista de puntos de ubicación
     * @throws SpddExceptions Excepcion general
     */
    public List<PaActUbicacionDTO> consultarTodosPaActUbicacionPorCodigoEntidad(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        return paActUbicacionMapper.paActUbicacionEntitiesToDTO(
                paActUbicacionServiceRepo.consultarTodosPaActUbicacionPorCodigoEntidad(codigoEntidad, idPlanDesarrollo));
    }

    /**
     * Metodo que permite obtener Todas Upz Vista Ubicacion
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return una lista de tipo String que contiene la informacion correspondiente
     */
    public List<String> obtenerTodasUpzVistaUbicacion(String nombreLoc) {
        return geoUbicacionPtActTxRepo.obtenerTodasUpzVistaUbicacion(nombreLoc);
    }

    /**
     * Metodo que permite obtener Todas Upr Vista Ubicacion
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return una lista de tipo String que contiene la informacion correspondiente
     */
    public List<String> obtenerTodasUprVistaUbicacion(String nombreLoc) {
        return geoUbicacionPtActTxRepo.obtenerTodasUprVistaUbicacion(nombreLoc);
    }

    /**
     * Metodo que consulta las inconsistencias que van a cambiar en solicitud de cierre
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @param codigoEntidad    String que contiene el codigo de Entidad  para realizar la consulta
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion - cero si no hay filtro
     *                         por proyecto
     * @param modulo           String que contiene el modulo para  filtrar la consulta
     * @param consecutivo      String que representa el consecutivo
     * @param estadoActiva     Long de estado de inconsistencia activa
     * @return lista de IDs de inconsistencias que se van a actualizar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Long> consultarInconsistenciasAActualizar(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modulo, String consecutivo, Long estadoActiva) throws SpddExceptions {
        return paInconsistenciaServiceRepo.consultarInconsistenciasAActualizar(idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modulo, consecutivo, estadoActiva);
    }

    /**
     * Metodo que consulta las inconsistencias que van a cambiar en solicitud de cierre
     *
     * @param modulo        String que contiene el modulo para  filtrar la consulta
     * @param subModulo     String que contiene el submodulo a consultar
     * @param tipo          Long que contiene el tipo a consultar
     * @param bloqueante    Long que representa el si es bloqueante
     * @param consecutivo   Long que representa el consecutivoconsecutivo a consultar
     * @param descripcion   String que contiene la descripcion para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @param codigoEntidad String de codigo de entidad a consultar
     * @param estadoActiva  Long de estado de inconsistencia activa
     * @return lista de IDs de las inconsistencias que se van a actualizar
     */
    public List<Long> consultarInconsistenciasSegAActualizar(String modulo, String subModulo, Long tipo, Long bloqueante, Long consecutivo, String descripcion, Long vigencia, String codigoEntidad, Long estadoActiva) {
        return paSegInconsistenciaServiceRepo.consultarInconsistenciasSegAActualizar(modulo, subModulo, tipo, bloqueante, consecutivo, descripcion, vigencia, codigoEntidad, estadoActiva);
    }

    /**
     * Metodo que obtiene las desagregaciones por ubicacion y plan apertura sin importar vigencia origen
     *
     * @param idPaUbicacion          Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con lista de desagregaciones
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagAnuaHisDTO> lista = paActUbiDesagAnuaHisMapper
                .paActUbiDesagAnuaHisEntitiesToDTO(paActUbiDesagAnuaHisServiceRepo
                        .obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionHis(idPaUbicacion, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que obtiene la copia poai por proyecto y por plan apertura anterior
     *
     * @param idProyInversion        Long que representa el identificador del proyecto de inversion
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @param vigencia               Long que representa la vigencia
     * @return lista de POAIVProyecto encontrada con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaPOAIVProyectoHisDTO> obtenerTodosPAPOAIVProyectoPorIdProyInversionYPlanAperturaHis(Long idProyInversion, Long idPlanAperturaAnterior, Long vigencia) throws SpddExceptions {
        return paPOAIVProyectoHisMapper.paPOAIVProyectoEntitiesToDTO(
                paPOAIVProyectoServiceRepo.obtenerTodosPorIdProyInversionYPlanAperturaHis(idProyInversion, idPlanAperturaAnterior, vigencia));
    }

    /**
     * Metodo que obtiene todas las actividades de copia poai relacionadas a cada proyecto y plan apertura anterior
     *
     * @param idPaPOAIVProy          Long que representa el id POAI proyecto a consultar
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return Lista de PaPOAIVActividadHis obtenida con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaPOAIVActividadHisDTO> obtenerTodosPaPOAIVActividadPorIdPOAIVProyectoYPlanAperturaHis(Long idPaPOAIVProy, Long idPlanAperturaAnterior) throws SpddExceptions {
        return paPOAIVActividadHisMapper.paPOAIVActividadEntitiesToDTO(
                paPOAIVActividadServiceRepo.obtenerTodosPorIdPOAIVProyectoYPlanAperturaHis(idPaPOAIVProy, idPlanAperturaAnterior));
    }

    /**
     * Metodo que obtiene la sumatoria de magnitudes de desagregacion por vigencia e indicador sin tener en cuenta la
     * vigencia origen
     *
     * @param vigencia      Long que representa la vigencia
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaYIdMetaProdInd(Long vigencia, Long idMetaProdInd) throws SpddExceptions {
        return paActUbiDesagregacionServiceRepo.consultarSumatoriaDeMagnitudPorVigenciaYIdMetaProdInd(
                vigencia, idMetaProdInd);
    }

    /**
     * Metodo que permite obtiener VPlanificacion Entidad por Codigo Plan Version
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @return una lista de tipo VPlanificacionesEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VPlanificacionesEntidad> obtnerVPlanificacionEntidadPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions {
        List<VPlanificacionesEntidad> lista = iPaAfsPlanificacionServiceRepo.obtnerVPlanificacionEntidadPorCodigoPlanVersion(codigoEntidad, idPlanDesarrollo, vigencia);
        return lista;
    }

    /**
     * Metodo que permite obtener VTipo Validacion por Codigo Plan Version
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @return una lista de tipo VPlanificacionesEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VPlanificacionesEntidad> obtenerVTipoValidacionPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions {
        List<VPlanificacionesEntidad> lista = iPaAfsPlanificacionServiceRepo.obtenerVTipoValidacionPorCodigoPlanVersion(codigoEntidad, idPlanDesarrollo, vigencia);
        return lista;
    }

    /**
     * Metodo que permite obtener VPlanifiacion Apertura por Entidad PDD Anio
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param tipo             String que contiene el tipo para filtrar la consulta
     * @param vigencia         Long que representa la vigencia
     * @return una lista de tipo VPlanificacionesEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDDAnio(String codigoEntidad, Long idPlanDesarrollo, String tipo, Long vigencia) throws SpddExceptions {
        List<VPlanificacionesEntidad> lista = iPaAfsPlanificacionServiceRepo.obtenerVPlanificacionAperturaPorEntidadPDDAnio(codigoEntidad, idPlanDesarrollo, tipo, vigencia);
        return lista;
    }

    /**
     * Metodo que permite obtener VPlanificacion Apertura por Entidad PDD
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de tipo VPlanificacionesEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDD(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        List<VPlanificacionesEntidad> lista = iPaAfsPlanificacionServiceRepo.obtenerVPlanificacionAperturaPorEntidadPDD(codigoEntidad, idPlanDesarrollo);
        return lista;
    }

    /**
     * Metodo que permite obtener VPlanificacion Apertura
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param fecha            Date que contiene la fecha para filtrar la consulta
     * @param tipo             String que contiene el tipo para filtrar la consulta
     * @param vigencia         Long que representa la vigencia
     * @return una lista de tipo VPlanificacionesEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VPlanificacionesEntidad> obtnerVPlanificacionApertura(String codigoEntidad, Long idPlanDesarrollo, Date fecha, String tipo, Long vigencia) throws SpddExceptions {
        List<VPlanificacionesEntidad> lista = iPaAfsPlanificacionServiceRepo.obtnerVPlanificacionApertura(codigoEntidad, idPlanDesarrollo, fecha, tipo, vigencia);
        return lista;
    }

    /**
     * Metodo que permite obtener VPlanificaciones Entidad por Codigo Plan
     *
     * @param codigoEntidad    String que indica el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de tipo VPlanificacionesEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesEntidadPorCodigoPlan(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        List<VPlanificacionesEntidad> lista = iPaAfsPlanificacionServiceRepo.obtenerVPlanificacionesEntidadPorCodigoPlan(codigoEntidad, idPlanDesarrollo);
        return lista;
    }

    /**
     * Metodo que permite obtener Vplanifiaciones Version Validacion
     *
     * @param codigoEntidad    String que indica el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param idLsProceso      Long que contiene el id Ls Procesopara filtrar la consulta
     * @param vigencia         Long que representa la vigencia
     * @return una lista de tipo VPlanificacionesEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacion(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions {
        List<VPlanificacionesEntidad> lista = iPaAfsPlanificacionServiceRepo.obtenerVPlanificacionesVersionValidacion(codigoEntidad, idPlanDesarrollo, idLsProceso, vigencia);
        return lista;
    }

    /**
     * Metodo que permite obtener VPlanificacion Version Validacion Entidad Pdd
     *
     * @param codigoEntidad    String que indica el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param idPlanificacion  Long que contiene el id de Planificacion para filtrar la consulta
     * @return una lista de tipo VPlanificacionesEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPdd(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions {
        List<VPlanificacionesEntidad> lista = iPaAfsPlanificacionServiceRepo.obtenerVPlanificacionVersionValidacionEntidadPdd(codigoEntidad, idPlanDesarrollo, idPlanificacion);
        return lista;
    }

    /**
     * Metodo que permite obtener VPlanificacion Version Validacion Entidad Pdd Reprogramacion
     *
     * @param codigoEntidad    String que indica el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param idPlanificacion  Long que contiene el id de Planificacion para filtrar la consulta
     * @return una lista de tipo VPlanificacionesEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions {
        List<VPlanificacionesEntidad> lista = iPaAfsPlanificacionServiceRepo.obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(codigoEntidad, idPlanDesarrollo, idPlanificacion);
        return lista;
    }

    /**
     * Metodo que permite obtener VPlanifiaciones Version Validacion Seguimiento
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @param vigencia         Long que representa la vigencia
     * @return una lista de tipo VPlanificacionesEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacionSeguimiento(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions {
        List<VPlanificacionesEntidad> lista = iPaAfsPlanificacionServiceRepo.obtenerVPlanificacionesVersionValidacionSeguimiento(codigoEntidad, idPlanDesarrollo, idLsProceso, vigencia);
        return lista;
    }

    /**
     * Metodo que permite obtener Fecha Corte Seguimiento Distrital
     *
     * @param pdd            Long que contien el id del plan de desarrollo para filtrar la consulta
     * @param vigencia       Long que representa la vigencia
     * @param idLsProceso    Long que contiene el  id ls del proceso para filtrar la consulta
     * @param idSegDistrital Long que contiene el id del seguimiento distrital para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaAfsPlanificacionDTO> obtenerFechaCorteSeguimientoDistrital(Long pdd, Long vigencia, Long idLsProceso, Long idSegDistrital) throws SpddExceptions {
        List<PaAfsPlanificacion> lista = iPaAfsPlanificacionServiceRepo.obtenerFechaCorteSeguimientoDistrital(pdd, vigencia, idLsProceso, idSegDistrital);
        return paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(lista);
    }

    /**
     * Metodo que permite obtener Planificacion Seguimiento por PDD y Entidad
     *
     * @param pdd           Long que contien el id del plan de desarrollo para filtrar la consulta
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return una lista de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaAfsPlanificacionDTO> obtenerPlanificacionSeguimientoPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions {
        List<PaAfsPlanificacion> lista = iPaAfsPlanificacionServiceRepo.obtenerPlanificacionSeguimientoPorPDDYEntidad(pdd, codigoEntidad);
        return paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(lista);
    }

    /**
     * Metodo que obtiene las planificaciones de seguimiento por tipo de plan, PDD y entidad(opcional)
     *
     * @param pdd                  Long que contien el id del plan de desarrollo para filtrar la consulta
     * @param codigoEntidad        String que representa el codigo de la entidad codigo de entidad a filtrar, si no se
     *                             filtra se envia 0
     * @param reglaNegociotipoPlan Long que representa el ID regla negocio planificación Local o distrital
     * @return Lista de tipo PaAfsPlanificacionDTO con planificaciones obtenidas de la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaAfsPlanificacionDTO> obtenerPlanificacionSeguimientoPorPDDYEntidadYTipoPlan(Long pdd, String codigoEntidad, Long reglaNegociotipoPlan) throws SpddExceptions {
        List<PaAfsPlanificacion> lista = iPaAfsPlanificacionServiceRepo.obtenerPlanificacionSeguimientoPorTipoPlanPDDYEntidad(pdd, codigoEntidad, reglaNegociotipoPlan);
        return paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(lista);
    }

    /**
     * Metodo que consulta las planificaciones por PDD, año y que sean diferente a una planificación en especifico.
     * Ordenadas de la mas reciente a la mas antigua
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @param idPlanificacion  Long que representa el id de la planificacion
     * @param idLsTipoPlan     long que contien el id ls del tipo de plan
     * @return Lista de planificaciones encontradas con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaAfsPlanificacionDTO> obtenerPaAfsPlanificacionPorIdPddYVigenciaDiferenteIDDesc(Long idPlanDesarrollo, Long vigencia, Long idPlanificacion, Long idLsTipoPlan) throws SpddExceptions {
        return paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(
                iPaAfsPlanificacionServiceRepo.obtenerPaAfsPlanificacionPorIdPddYVigenciaDiferenteIDDesc(idPlanDesarrollo, vigencia, idPlanificacion, idLsTipoPlan));
    }

    /**
     * Metodo que obtiene el plan apertura por entidad, vigencia del plan y estado del plan por entidad
     *
     * @param idPdd               Long que representa el id del PDD
     * @param codigoEntidad       String que representa el codigo de la entidad codigo de entidad a filtrar
     * @param vigencia            Long que representa la vigencia
     * @param estado              Long de estado del plan a filtrar
     * @param planificacionActual Long de ID planificación ligada, en BD solo se llena con ACTUALIZACION
     * @return Lista de resultados obtenidos con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaAfsPlanAperturaDTO> obtenerPaAfsPlanAperturaPorCodigoEntidadVigenciaYEstado(Long idPdd, String codigoEntidad, Long vigencia, Long estado, Long planificacionActual) throws SpddExceptions {
        return paAfsPlanAperturaMapper.paAfsPlanAperturaEntitiesToDTO(
                iPaAfsPlanificacionServiceRepo.obtenerPaAfsPlanAperturaPorCodigoEntidadVigenciaYEstado(idPdd, codigoEntidad, vigencia, estado, planificacionActual));
    }

    /**
     * Metodo que ejecuta el SP_ACTUALIZA_V_PDD_NIVEL para actualizar los PDD y niveles para VC
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void actualizarVPlanDesarrolloNivel() throws SpddExceptions {
        pddServiceRepo.actualizarVPlanDesarrolloNivel();
    }

    /**
     * Metodo que obtiene el detalle de UbiDetalleLocalidadPG
     *
     * @param idUbicPgTx Long que representa el ID ubicacion PG a filtrar
     * @return lista de detalle obtenida con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<UbiDetalleLocalidadPg> obtenerListaUbiDetalleLocalidadByIdUbicPgTx(Long idUbicPgTx) throws SpddExceptions {
        return iUbiDetalleLocalidadPgRepo.obtenerListaUbiDetalleLocalidadPGByIdUbicPgTx(idUbicPgTx);
    }

    /**
     * Metodo que obtiene el detalle de departamentos de una ubicacion Pt
     *
     * @param idUbicPtTx Long que representa el ID a filtrar de la relación entre el detalle y la ubicacion
     * @return lista de departamentos obtenidos con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<UbiDetalleDepartamenPt> obtenerListaUbiDetalleDepartamentoByIdUbicPtTx(Long idUbicPtTx) throws SpddExceptions {
        return iUbiDetalleDepartamenPtRepo.obtenerListaUbiDetalleDepartamentoByIdUbicPtTx(idUbicPtTx);
    }

    /**
     * Metodo que obtiene el detalle de UbiDetalleLocalidadPt
     *
     * @param idUbicPtTx Long que representa el ID a filtrar de la relación entre el detalle y la ubicacion
     * @return lista de detalle obtenida con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<UbiDetalleLocalidadPt> obtenerListaUbiDetalleLocalidadByIdUbicPtTx(Long idUbicPtTx) throws SpddExceptions {
        return iUbiDetalleLocalidadPtRepo.obtenerListaUbiDetalleLocalidadPTByidUbicPtTx(idUbicPtTx);
    }

    /**
     * Metodo que obtiene el detalle de departamentos de una ubicacion Pl
     *
     * @param idUbicPlTx Long que represebta el ID a filtrar de la relación entre el detalle y la ubicacion
     * @return lista de departamentos obtenidos con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<UbiDetalleDepartamenPl> obtenerListaUbiDetalleDepartamentoByIdUbicPlTx(Long idUbicPlTx) throws SpddExceptions {
        return iUbiDetalleDepartamenPlRepo.obtenerListaUbiDetalleDepartamentoByIdUbicPlTx(idUbicPlTx);
    }

    /**
     * Metodo que obtiene el detalle de UbiDetalleLocalidadPl
     *
     * @param idUbicPlTx Long que represebta el ID a filtrar de la relación entre el detalle y la ubicacion
     * @return lista de detalle obtenida con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<UbiDetalleLocalidadPl> obtenerListaUbiDetalleLocalidadByIdUbicPlTx(Long idUbicPlTx) throws SpddExceptions {
        return iUbiDetalleLocalidadPlRepo.obtenerListaUbiDetalleLocalidadPLByidUbicPlTx(idUbicPlTx);
    }

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPg por lista de IDs y los transforma a DTO
     *
     * @param idGeoUbiPg Lista tipo Long de IDs a consultar
     * @return Lista de DTOs transformados con la informacion correspondiente
     */
    public List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPg(List<Long> idGeoUbiPg) {
        return iPaAvanceRecursoProyPgServiceRepo.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPg(idGeoUbiPg);
    }

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPt por lista de IDs y los transforma a DTO
     *
     * @param idGeoUbiPt Lista tipo Long de IDs a consultar
     * @return Lista de DTOs transformados con la informacion correspondiente
     */
    public List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPt(List<Long> idGeoUbiPt) {
        return iPaAvanceRecursoProyPtServiceRepo.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPt(idGeoUbiPt);
    }

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPl por lista de IDs y los transforma a DTO
     *
     * @param idGeoUbiPl Lista tipo Long de IDs a consultar
     * @return Lista de DTOs transformados con la informacion correspondiente
     */
    public List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPl(List<Long> idGeoUbiPl) {
        return iPaAvanceRecursoProyPlServiceRepo.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPl(idGeoUbiPl);
    }

    /**
     * Metodo que retorna consulta que indica si la actividad a modificar tiene ubicaciones con anualizaciones de
     * vigencia menor o igual a la actual
     *
     * @param vigenciaActual Long que representa el Parametro general de vigencia actual
     * @param idPaActividad  Long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo  GenericoDTO con booleano que indica si se cumple la verificacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(Long idPaActividad, Long vigenciaActual) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregacionDTO> listaDesagregaciones = paActUbiDesagregacionMapper
                .paActUbiDesagregacionEntitiesToDTO(paActUbiDesagregacionServiceRepo.obtenerPorVigenciaMenorIgualYPaActividad(idPaActividad, vigenciaActual));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDesagregaciones));
        respuesta.setBooleanGeneral(!listaDesagregaciones.isEmpty());
        return respuesta;
    }

    /**
     * Metodo que consulta los historicos de ponderacion de PA asociados al proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return Lista de resultados obtenidos con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaProyInvAsociadoHisDTO> obtenerTodosPaProyInvAsociadoHisPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return paProyInvAsociadoHisMapper.paProyInvAsociadoHisEntitiesToDTO(
                iPaProyInvAsociadoHisServiceRepo.obtenerPorProyectoInversion(idProyInversion));
    }

    /**
     * Metodo que permite filtrar por algun campo en especifico y paginar los registros de PaProyInvAsociadoHis
     *
     * @param paProyInvAsociadoDTO objeto DTO de tipo PaProyInvAsociadoDTO que contiene la informacion para filtrar y
     *                             paginar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan que puede ser lanzada
     */
    public GenericoDTO consultarTodosPaProyInvAsociadofiltrardoHis(PaProyInvAsociadoDTO paProyInvAsociadoDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (paProyInvAsociadoDTO.getTamanioPagina() == null || paProyInvAsociadoDTO.getPagina() == null) {
            paProyInvAsociadoDTO.setPagina(0);
            paProyInvAsociadoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(paProyInvAsociadoDTO.getPagina(),
                paProyInvAsociadoDTO.getTamanioPagina());
        FiltroDTO filtro = iPaProyInvAsociadoHisServiceRepo.filtrarPorCampo(paProyInvAsociadoDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PaProyInvAsociadoHis> listaPage = new PageImpl<>((List<PaProyInvAsociadoHis>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(paProyInvAsociadoHisMapper.paProyInvAsociadoHisEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener una asociacion de un proyecto de inversion a plan de accion por medio del codigo de
     * proyecto, codigo de entidad, identificador del plan de desarrollo y la vigencia o año de sociacion
     *
     * @param codigoProyecto   Long que representa el codigo del proyecto de inversion
     * @param codigoEntidad    string que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el idenficador del proyecto de inversion
     * @param idPlanApertura   Long que representa elID plan apertura a filtrar
     * @return un objeto de tipo PaProyInvAsociadoHisDTO con la iformacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoHisDTO consultarProyectoInversionAsociadoHis(Long codigoProyecto, String codigoEntidad, Long idPlanDesarrollo, Long idPlanApertura) throws SpddExceptions {
        PaProyInvAsociadoHis paProyInvAsociado = iPaProyInvAsociadoHisServiceRepo
                .obtenerProyectoInversionAsociado(codigoProyecto, codigoEntidad, idPlanDesarrollo, idPlanApertura);

        return paProyInvAsociado != null ? paProyInvAsociadoHisMapper.paProyInvAsociadoEntityHisToDTO(paProyInvAsociado)
                : new PaProyInvAsociadoHisDTO();
    }
    /**
     * Metodo que permite obtener una asociacion de un proyecto de inversion a plan de accion por medio del codigo de
     * proyecto, codigo de entidad, identificador del plan de desarrollo y la vigencia o año de sociacion
     *
     * @param codigoProyecto   Long que representa el codigo del proyecto de inversion
     * @param codigoEntidad    string que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el idenficador del proyecto de inversion
     * @param idPlanApertura   Long que representa elID plan apertura a filtrar
     * @return un objeto de tipo PaProyInvAsociadoHisDTO con la iformacion correspondiente
     */
    public PaProyInvAsociadoHisDTO consultarProyectoInversionAsociadoSeguimientoHis(Long codigoProyecto, String codigoEntidad, Long idPlanDesarrollo, Long idPlanApertura) {
        PaProyInvAsociadoHis paProyInvAsociado = iPaProyInvAsociadoHisServiceRepo
                .obtenerProyectoInversionAsociadoSeguimiento(codigoProyecto, codigoEntidad, idPlanDesarrollo, idPlanApertura);

        return paProyInvAsociado != null ? paProyInvAsociadoHisMapper.paProyInvAsociadoEntityHisToDTO(paProyInvAsociado)
                : new PaProyInvAsociadoHisDTO();
    }

    /**
     * Metodo que consulta la ponderacion historica por proyecto y plan apertura
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param idPlanApertura  Long que representa elID plan apertura a filtrar
     * @return un objeto de tipo PaProyInvAsociadoHisDTO con la iformacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoHisDTO obtenerProyectoInversionAsociadoPorIdProyInvHis(Long idProyInversion, Long idPlanApertura) throws SpddExceptions {
        PaProyInvAsociadoHisDTO respuesta = paProyInvAsociadoHisMapper.paProyInvAsociadoEntityHisToDTO(
                iPaProyInvAsociadoHisServiceRepo.obtenerProyectoInversionAsociadoPorIdProyInvHis(idProyInversion, idPlanApertura));
        return respuesta != null ? respuesta : new PaProyInvAsociadoHisDTO();
    }

    /**
     * Metodo que consulta los registros copia de seguimiento en poblacion asociados a una ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return una lsita de tipo PaActUbiEtarioSegDTO con la iformacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtarioSegDTO> obtenerGrupoEtarioSegPorIdUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return paActUbiEtarioSegMapper
                .paActUbiEtarioSegEntitiesToDTO(paActUbiEtarioServiceRepo.obtenerGrupoEtarioSegPorIdUbicacion(idPaUbicacion));
    }

    /**
     * Metodo que valida si una ubicación está ligada a uno de los limites aprobados del proyecto inversion destino
     *
     * @param codLimit        Long que representa el Codigo limite a validar
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return Si la ubicación pertenece al limite del proyecto, lo retornará generando la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbicacionDTO> consultarUbicacionAsociadaALimiteProyecto(Long codLimit, Long idProyInversion) throws SpddExceptions {
        return paActUbicacionMapper.paActUbicacionEntitiesToDTO(
                paActUbicacionServiceRepo.consultarUbicacionAsociadaALimiteProyecto(codLimit, idProyInversion));
    }

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entregadas por actividad con vigencia
     * menor a la parametrizada
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param vigencia      Long que representa el year de financiacion
     * @return un objeto de tipo BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorYearFinanciacion(Long idPaActividad, Long vigencia) throws SpddExceptions {
        return paActUbiSegMagServiceRepo
                .consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorYearFinanciacion(idPaActividad, vigencia);
    }

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes programadas por actividad con vigencia
     * igual a la parametrizada
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarSumatoriaDeMagnitudDesagregacionPorPaActividad(Long idPaActividad) throws SpddExceptions {
        return paActUbiDesagregacionServiceRepo
                .consultarSumatoriaDeMagnitudDesagregacionPorPaActividad(idPaActividad);
    }

    /**
     * Metodo que permite obtener el promedio de magnitudes programadas por actividad hasta la vigencia parametrizada
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BigDecimal> consultarPromedioProgramadoPorPaActividad(Long idPaActividad) throws SpddExceptions {
        return paActUbiDesagregacionServiceRepo
                .consultarPromedioProgramadoPorPaActividad(idPaActividad);
    }

    /**
     * Metodo que permite obtener el promedio de magnitudes entregadas por actividad hasta la vigencia parametrizada
     *
     * @param idPaActividad       long que contiene un idPa de actividad para filtrar la consulta
     * @param cantidadProgramados Integer que representa la cantidad de programados para calcular promedio
     * @return un objeto de tipo BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarPromedioMagEntregadaPorPaActividad(Long idPaActividad, int cantidadProgramados) throws SpddExceptions {
        return paActUbiDesagregacionServiceRepo
                .consultarPromedioMagEntregadaPorPaActividad(idPaActividad, cantidadProgramados);
    }

    /**
     * Metodo que obtiene la ultima magnitud entregada por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarUltimaMagnitudEntregadaPorPaActividad(Long idPaActividad) throws SpddExceptions {
        return paActUbiSegMagServiceRepo
                .consultarUltimaMagnitudEntregadaPorPaActividad(idPaActividad);
    }

    /**
     * Metodo que abre las inconsistencias que se cerraron a traves del funcionario de la SDP
     *
     * @param idPlanDesarrollo      Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad         String que representa el codigo de la entidad
     * @param vigenciaPlanificacion Long que representa la vigencia inconsistencia a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void restaurarInconsistenciasPorPDDYEntidad(Long idPlanDesarrollo, String codigoEntidad, Long vigenciaPlanificacion) throws SpddExceptions {
        paInconsistenciaServiceRepo.restaurarInconsistenciasPorPDDYEntidad(idPlanDesarrollo, codigoEntidad, vigenciaPlanificacion);
    }

    /**
     * Metodo que obtiene la cantidad de programaciones asociadas a una tarea de cronograma
     *
     * @param idTarea Long que contiene el id tarea a filtrar
     * @return un objeto de tipo GenericoDTO con total de registros obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerCantidadProgramacionesPorTarea(Long idTarea) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        Long cantidadProgramaciones = paCronogramaProgramaServiceRepo.obtenerCantidadProgramacionesPorTarea(idTarea);
        if (cantidadProgramaciones == null) {
            cantidadProgramaciones = 0L;
        }
        respuesta.setTotal(cantidadProgramaciones);
        return respuesta;
    }

    /**
     * Metodo que obtiene si la actividad de PA filtrada ha sido validada en POAI
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar la consulta
     * @return una lista de tipo PaPOAIVActividadDTO con registros obtenidos correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaPOAIVActividadDTO> obtenerTodosPaPOAIVActividadValidadoPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        return paPOAIVActividadMapper.paPOAIVActividadEntitiesToDTO(
                paPOAIVActividadServiceRepo.obtenerTodosPaPOAIVActividadValidadoPorIdPaActividad(idPaActividad));
    }

    /**
     * Metodo que consulta la ultima magnitud programada por la actividad de PA indicada
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarUltimaMagnitudProgramadaPorPaActividad(Long idPaActividad) throws SpddExceptions {
        return paActUbiDesagregacionServiceRepo.consultarUltimaMagnitudProgramadaPorPaActividad(idPaActividad);
    }

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob por Identificador Ubi Etario
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPobDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegPobDTO> consultarPaActUbiSegPobPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions {
        return paActUbiSegPobMapper.paActUbiSegPobEntitiesToDTO(paActUbiSegPobServiceRepo.consultarPaActUbiSegPobPorIdUbiEtario(idUbiEtario));
    }

    /**
     * Metodo que obtiene las ubicaciones de copiar version POAI si POAI está validado
     *
     * @param idPaUbicacion       Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigencia            Long que representa la vigencia a buscar
     * @param planificacionActual Long de ID planificación ligada, en BD solo se llena con ACTUALIZACION
     * @return una lista de tipo PaPOAIVUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaPOAIVUbicacionDTO> obtenerPoaiVUbicacionValidadoPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia, Long planificacionActual) throws SpddExceptions {
        return paPOAIVUbicacionMapper.paPOAIVUbicacionEntitiesToDTO(paPOAIVUbicacionServiceRepo.obtenerPoaiVUbicacionValidadoPorIdPaUbicacionYVigencia(idPaUbicacion, vigencia, planificacionActual));
    }

    /**
     * Metodo que permite consultar si la ubicación tiene solo programación de reservas para la vigencia actual
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigencia      Long que representa la vigencia a buscar
     * @return una lista de tipo PaActUbiDesagregacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiDesagregacionDTO> obtenerDesagregacionPorUbicacionVigenciaSoloReservas(Long idPaUbicacion, Long vigencia) throws SpddExceptions {
        return paActUbiDesagregacionMapper.paActUbiDesagregacionEntitiesToDTO(
                iPaActUbiDesagregacionServiceRepo.obtenerDesagregacionPorUbicacionVigenciaSoloReservas(idPaUbicacion, vigencia));
    }

    /**
     * Método que consulta la anualización relacionada al grupo etario por vigencia y versión de seguimiento
     *
     * @param idUbiEtario ID grupo etario a filtrar
     * @param version     ID version seguimiento a filtrar
     * @param vigencia    Vigencia a filtrar
     * @return Registro encontrado
     * @throws SpddExceptions excepción general
     */
    public PaActUbiEtarAnualSegDTO obtenerAnualizacionPoblacionPorUbiEtarioVersionVigencia(Long idUbiEtario, Long version, Long vigencia) throws SpddExceptions {
        return paActUbiEtarAnualSegMapper.paActUbiEtarioAnualSegEntityToDTO(
                iPaActUbiEtarAnualSegServiceRepo.obtenerAnualizacionPoblacionPorUbiEtarioVersionVigencia(idUbiEtario, version, vigencia));
    }

    /**
     * Método que consulta la planificación asociada a la entidad del PDL por vigencia
     *
     * @param pdd               ID plan distrital a filtrar con base en el PDL previo
     * @param vigencia          Vigencia a filtrar
     * @param reglaSeguimiento  ID proceso seguimiento
     * @param reglaProcesoLocal ID proceso local
     * @param codigoEntidad     Codigo entidad a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    public List<PaAfsPlanificacionDTO> obtenerFechaCorteSeguimientoLocal(
            Long pdd, Long vigencia, Long reglaSeguimiento, Long reglaProcesoLocal, String codigoEntidad) throws SpddExceptions {
        return paAfsPlanificacionMapper.paAfsPlanificacionEntitiesToDTO(
                iPaAfsPlanificacionServiceRepo.obtenerFechaCorteSeguimientoLocal(pdd, vigencia, reglaSeguimiento, reglaProcesoLocal, codigoEntidad));
    }

    /**
     * Método que consulta las versiones de proyectos asociadas a un plan de apertura y
     * que se encuentran entre ciertos proyectos de inversión
     *
     * @param idPlanApertura        id del plan de apertura
     * @param idsProyectosInversion ids de los proyectos de inversión
     * @return lista de versiones de proyectos
     */
    public List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdAperturaYProyectosInversion(Long idPlanApertura, List<Long> idsProyectosInversion) {
        return paVersionProyectoMapper.PaVersionProyectoEntitiesToDTO(
                iPaVersionProyectoServiceRepo.obtenerVersionesProyectoPorIdAperturaYProyectosInversion(idPlanApertura, idsProyectosInversion)
        );
    }

    /**
     * Método que consulta las versiones de proyectos asociadas a un plan de apertura
     *
     * @param idPlanApertura id del plan de apertura
     * @return lista de versiones de proyectos
     */
    public List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdApertura(Long idPlanApertura) {
        return paVersionProyectoMapper.PaVersionProyectoEntitiesToDTO(
                iPaVersionProyectoServiceRepo.obtenerVersionesProyectoPorIdApertura(idPlanApertura)
        );
    }

    /**
     * Método que consulta las versiones de proyectos asociadas a un plan de validacion y
     * que se encuentran entre ciertos proyectos de inversión
     *
     * @param idPlanValidacion      id del plan de validacion
     * @param idsProyectosInversion ids de los proyectos de inversión
     * @return lista de versiones de proyectos
     */
    public List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdValidacionYProyectosInversion(Long idPlanValidacion, List<Long> idsProyectosInversion) {
        return paVersionProyectoMapper.PaVersionProyectoEntitiesToDTO(
                iPaVersionProyectoServiceRepo.obtenerVersionesProyectoPorIdValidacionYProyectosInversion(idPlanValidacion, idsProyectosInversion)
        );
    }

    /**
     * Método que consulta las versiones de proyectos asociadas a un plan de validacion
     *
     * @param idPlanValidacion id del plan de validacion
     * @return lista de versiones de proyectos
     */
    public List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdValidacion(Long idPlanValidacion) {
        return paVersionProyectoMapper.PaVersionProyectoEntitiesToDTO(
                iPaVersionProyectoServiceRepo.obtenerVersionesProyectoPorIdValidacion(idPlanValidacion)
        );
    }

    /**
     * Método que consulta los proyectos asociadas a un plan de apertura
     *
     * @param idPlanApertura id del plan de apertura
     * @return lista de proyectos
     */
    public List<BpProyectoInversionDTO> obtenerProyectosHistoricosPorIdApertura(Long idPlanApertura) {
        return bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                iPaVersionProyectoServiceRepo.obtenerVersionesProyectoPorIdApertura(idPlanApertura).stream().map(
                        PaVersionProyecto::getIdProyInversion
                ).collect(Collectors.toList())
        );
    }

    /**
     * Método que consulta la version de proyecto de inversion asociada a tipo de plan, proceso, anio
     * y plan de desarrollo de una planificacion
     *
     * @param idLsTipoPlan     ID tipo de plan de la planificacion
     * @param idLsProceso      ID proceso de la planificacion
     * @param anio             Anio de la planificacion
     * @param idPlanDesarrollo ID plan de desarrollo de la planificacion
     * @return lista de identificadores de proyecto de inversion en la version encontrada
     */
    public List<Long> obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(Long idLsTipoPlan, Long idLsProceso, Long anio, Long idPlanDesarrollo) {
        return iPaVersionProyectoServiceRepo.obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(idLsTipoPlan, idLsProceso, anio, idPlanDesarrollo);
    }

    /**
     * Método que consulta la version de proyecto de inversion asociada a un proceso, anio
     * y plan de desarrollo de una planificacion y una lista de entidades
     *
     * @param idLsProceso      ID proceso de la planificacion
     * @param anio             Anio de la planificacion
     * @param idPlanDesarrollo ID plan de desarrollo de la planificacion
     * @param codigosEntidad   Lista de codigos de entidad
     * @return lista de identificadores de proyecto de inversion en la version encontrada
     */
    public List<Long> obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(Long idLsProceso, Long anio, Long idPlanDesarrollo, List<String> codigosEntidad) {
        return iPaVersionProyectoServiceRepo.obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(idLsProceso, anio, idPlanDesarrollo, codigosEntidad);
    }

    /**
     * Método que consulta la version de proyecto de inversion asociada a un proceso y anio de una planificacion
     * y una lista de proyectos
     *
     * @param idLsProceso ID proceso de la planificacion
     * @param anio        Anio de la planificacion
     * @param proyectos   Lista de proyectos
     * @return lista de identificadores de proyecto de inversion en la version encontrada
     */
    public List<Long> obtenerProyectosHistoricosPorProcesoYAnioYProyecto(Long idLsProceso, Long anio, List<Long> proyectos) {
        return iPaVersionProyectoServiceRepo.obtenerProyectosHistoricosPorProcesoYAnioYProyecto(idLsProceso, anio, proyectos);
    }

    /**
     * Método que consulta la version de proyecto de inversion asociada a la fase de seguimiento de una planificacion
     *
     * @param idPlanificacion id de la planificacion
     * @return lista de identificadores de proyecto de inversion en la version encontrada
     */
    public List<Long> obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(Long idPlanificacion) {
        return iPaVersionProyectoServiceRepo.obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(idPlanificacion);
    }

    /**
     * Método que consulta la version de proyecto de inversion asociada a la fase de seguimiento de una planificacion
     * y una lista de entidades
     *
     * @param idPlanificacion id de la planificacion
     * @param codigosEntidad  lista de codigos de entidad
     * @return lista de identificadores de proyecto de inversion en la version encontrada
     */
    public List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad) {
        return iPaVersionProyectoServiceRepo.obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(idPlanificacion, codigosEntidad);
    }

    /**
     * Metodo que consulta la version de proyecto de inversion asociada a la fase de seguimiento de una planificacion
     * y una lista de proyectos
     *
     * @param idPlanificacion id de la planificacion
     * @param proyectos       lista de proyectos
     * @return lista de identificadores de proyecto de inversion en la version encontrada
     */
    public List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos) {
        return iPaVersionProyectoServiceRepo.obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(idPlanificacion, proyectos);
    }

    /**
     * Método que consulta la version de proyecto de inversion asociada a una fase de apertura de una planificacion
     *
     * @param idPlanificacion id de la planificacion
     * @return lista de identificadores de proyecto de inversion en la version encontrada
     */
    public List<Long> obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(Long idPlanificacion) {
        return iPaVersionProyectoServiceRepo.obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(idPlanificacion);
    }

    /**
     * Método que consulta la version de proyecto de inversion asociada a una fase de apertura de una planificacion
     * y una lista de entidades
     *
     * @param idPlanificacion id de la planificacion
     * @param codigosEntidad  lista de codigos de entidad
     * @return lista de identificadores de proyecto de inversion en la version encontrada
     */
    public List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad) {
        return iPaVersionProyectoServiceRepo.obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(idPlanificacion, codigosEntidad);
    }

    /**
     * Metodo que consulta la version de proyecto de inversion asociada a una fase de apertura de una planificacion
     * y una lista de proyectos
     *
     * @param idPlanificacion id de la planificacion
     * @param proyectos       lista de proyectos
     * @return lista de identificadores de proyecto de inversion en la version encontrada
     */
    public List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos) {
        return iPaVersionProyectoServiceRepo.obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(idPlanificacion, proyectos);
    }

    /**
     * Método que consulta la anualización relacionada al grupo etario por vigencia y versión de seguimiento
     *
     * @param idUbiEtario            ID grupo etario a filtrar
     * @param version                ID version seguimiento a filtrar
     * @param vigencia               Vigencia a filtrar
     * @param idPlanAperturaAnterior ID plan validacion a filtrar
     * @return Registro encontrado
     * @throws SpddExceptions excepción general
     */
    public PaActUbiEtarioAnuHisDTO obtenerAnualizacionPoblacionPorUbiEtarioVersionVigenciaHis(
            Long idUbiEtario, Long version, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        return paActUbiEtarioAnuHisMapper.paActUbiEtarioAnuHisEntityToDTO(
                iPaActUbiEtarioAnuHisServiceRepo.obtenerAnualizacionPoblacionPorUbiEtarioVersionVigenciaHis(idUbiEtario, version, vigencia, idPlanAperturaAnterior));
    }

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaProyInvAsociado por plan de
     * desarrollo y entidad
     *
     * @param idPlanDesarrollo       Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad          String que representa el codigo de la entidad
     * @param idPlanAperturaAnterior ID plan apertura historico a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadHis(
            Long idPlanDesarrollo, String codigoEntidad, Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaProyInvAsociadoHisDTO> lista = paProyInvAsociadoHisMapper
                .paProyInvAsociadoHisEntitiesToDTO(iPaProyInvAsociadoHisServiceRepo
                        .obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadHis(idPlanDesarrollo, codigoEntidad, idPlanAperturaAnterior));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Obtiene los proyectos de inversion de POAI por plan apertura anterior
     *
     * @param idPlanAperturaAnterior ID plan apertura historico a filtrar
     * @param vigencia               Vigencia a filtrar
     * @return lista de proyectos obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaPOAIVProyectoHisDTO> obtenerTodosPaPOAIVProyectoHisPorIdPlanAperturaAnterior(
            Long idPlanAperturaAnterior, Long vigencia) throws SpddExceptions {
        return paPOAIVProyectoHisMapper.paPOAIVProyectoEntitiesToDTO(
                paPOAIVProyectoServiceRepo.obtenerTodosPaPOAIVProyectoHisPorIdPlanAperturaAnterior(idPlanAperturaAnterior, vigencia));
    }

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaPoaiVProyecto por
     * anio, plan de desarrollo y entidad
     *
     * @param anio             año de la vigencia
     * @param idPlanDesarrollo id del plan de desarrollo
     * @param codigosEntidad   lista de codigos de entidad
     * @return lista de los identificadores de los proyectos obtenidos
     */
    public List<Long> obtenerProyectosVaPoaiPorAnioYPlanDesarrolloYEntidad(Long anio, Long idPlanDesarrollo, List<String> codigosEntidad) {
        return paPOAIVProyectoServiceRepo.obtenerProyectosVaPoaiPorAnioYPlanDesarrolloYEntidad(anio, idPlanDesarrollo, codigosEntidad);
    }

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaPoaiVProyecto por
     * anio y lista de proyectos
     *
     * @param anio      año de la vigencia
     * @param proyectos lista de identificadores de proyectos
     * @return lista de los identificadores de los proyectos obtenidos
     */
    public List<Long> obtenerProyectosVaPoaiPorAnioYProyecto(Long anio, List<Long> proyectos) {
        return paPOAIVProyectoServiceRepo.obtenerProyectosVaPoaiPorAnioYProyecto(anio, proyectos);
    }

    /**
     * Consulta la lista de seguimientos de la población por proyecto de inversión ordenados del mas reciente al mas antiguo
     *
     * @param idPoblacion     ID poblacion BP a filtrar
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    public List<PaActUbiSegPobDTO> consultarSeguimientoPoblacionBP(Long idPoblacion, Long idProyInversion) throws SpddExceptions {
        return paActUbiSegPobMapper.paActUbiSegPobEntitiesToDTO(
                paActUbiSegPobServiceRepo.consultarSeguimientoPoblacionBP(idPoblacion, idProyInversion));
    }

    /**
     * Consulta la lista de seguimientos de la población por proyecto de inversión ordenados del mas reciente al mas antiguo
     *
     * @param idEtnico        ID etnico BP a filtrar
     * @param idProyInversion ID proyecto inversion a filtrar
     * @param idLsPoblacion   Long que representa el ID lista simple de poblacion asociada
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    public List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorBpIdEtnico(Long idEtnico, Long idProyInversion, Long idLsPoblacion) throws SpddExceptions {
        return paActUbiSegCondMapper
                .paActUbiSegCondEntitiesToDTO(
                        paActUbiSegCondServiceRepo.consultarTodosPaActUbiSegCondPorBpIdEtnico(idEtnico, idProyInversion, idLsPoblacion));
    }

    /**
     * Valida si una actividad en BP tiene seguimiento
     *
     * @param idActividad ID actividad BP a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    public boolean actividadBPTieneSeguimiento(Long idActividad) throws SpddExceptions {
        Integer existeSeguimiento = paActUbiSegMagServiceRepo.actividadBPTieneSeguimiento(idActividad);
        return existeSeguimiento != null && existeSeguimiento > 0;
    }

    /**
     * Obtiene el registro PA_INDICADOR por entidad y vigencia
     *
     * @param idMpIndEntidad ID mp indicador entidad a filtrar
     * @param vigencia       vigencia a filtrar
     * @return generico con lista de resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdMpIndEntidadYVigencia(Long idMpIndEntidad, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndicadorDTO> lista = paIndicadorMapper.paIndicadorEntitiesToDTO(
                iPaIndicadorServiceRepo.obtenerTodosPaIndicadorPorIdMpIndEntidadYVigencia(idMpIndEntidad, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Obtiene el ultimo PaIndSeguimiento de cada año por id pa indicador
     *
     * @param idPaIndicador  ID pa indicador a filtrar
     * @param idSegInd       id seguimiento a descartar en caso de edición
     * @param vigencia       Vigencia PA INDICADOR a filtrar
     * @param unicoResultado Indica si la consulta debe traer un unico resultado o todos los resultados
     * @return generico con lista de resultados obtenidos
     */
    public GenericoDTO obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(Long idPaIndicador, Long idSegInd, Long vigencia, boolean unicoResultado) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndSeguimientoDTO> lista = paIndSeguimientoMapper.paIndSeguimientoEntitiesToDTO(
                iPaIndSeguimientoServiceRepo.obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(idPaIndicador, idSegInd, vigencia, unicoResultado)
        );
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que obtiene la ultima magnitud contratada por ubicacion, vigencia y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    public BigDecimal obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionEnt(
            Long idPaUbicacion, Long yearFinanciacionAux, Long idUbiSeg) throws SpddExceptions {
        return paActUbiSegMagVigServiceRepo.obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionEnt(idPaUbicacion, yearFinanciacionAux, idUbiSeg);
    }

    /**
     * Metodo que obtiene la ultima magnitud entregada por ubicacion, vigencia y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    public BigDecimal obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionEnt(
            Long idPaUbicacion, Long yearFinanciacionAux, Long idUbiSeg) throws SpddExceptions {
        return paActUbiSegMagVigServiceRepo.obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionEnt(idPaUbicacion, yearFinanciacionAux, idUbiSeg);
    }

    /**
     * Metodo que obtiene la ultima magnitud contratada por ubicacion, vigencia y vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    public BigDecimal obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionYVigenciaEnt(
            Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) throws SpddExceptions {
        return paActUbiSegMagVigServiceRepo.obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionYVigenciaEnt(idPaUbicacion, yearFinanciacionAux, vigencia, idUbiSeg);
    }

    /**
     * Metodo que obtiene la ultima magnitud entregada por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    public BigDecimal obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionYVigenciaEnt(
            Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) throws SpddExceptions {
        return paActUbiSegMagVigServiceRepo.obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionYVigenciaEnt(idPaUbicacion, yearFinanciacionAux, vigencia, idUbiSeg);
    }

    /**
     * Metodo que obtiene los ultimos recursos ejecutados por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     */
    public BigDecimal obtenerUltimosRecursosEjecutadosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) {
        return paActUbiSegMagVigServiceRepo.obtenerUltimosRecursosEjecutadosPorUbicacionYYearFinanciacionYVigenciaEnt(idPaUbicacion, yearFinanciacionAux, vigencia, idUbiSeg);
    }

    /**
     * Metodo que obtiene los ultimos giros por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     */
    public BigDecimal obtenerUltimosGirosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) {
        return paActUbiSegMagVigServiceRepo.obtenerUltimosGirosPorUbicacionYYearFinanciacionYVigenciaEnt(idPaUbicacion, yearFinanciacionAux, vigencia, idUbiSeg);
    }

    /**
     * Obtiene el ultimo PaIndSeguimiento del año al cual se le está haciendo seguimiento
     *
     * @param idPaIndicador ID pa indicador a filtrar
     * @param idSegInd      ID seguimiento a descartar en caso de edición
     * @param vigencia      Vigencia a filtrar
     * @return generico con lista de resultados obtenidos
     */
    public GenericoDTO obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicadorYVigencia(Long idPaIndicador, Long idSegInd, Long vigencia) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaIndSeguimientoDTO> lista = paIndSeguimientoMapper.paIndSeguimientoEntitiesToDTO(
                iPaIndSeguimientoServiceRepo.obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicadorYVigencia(idPaIndicador, idSegInd, vigencia)
        );
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para obtener todos los PaActUbiDesagregaAnua por
     * idProyInversion
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param vigencia        Long que contiene vigencia de anualizacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiDesagregaAnuaDTO> lista = paActUbiDesagregaAnuaMapper.paActUbiDesagregaAnuaEntitiesToDTO(
                paActUbiDesagregaAnuaServiceRepo.obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(
                        idProyInversion, vigencia));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Invoca la función de BD FN_AVANCE_TRANSCURRIDO_INDICADOR para obtener el transcurrido del plan por indicador
     *
     * @param vigencia         vigencia del seguimiento
     * @param idPlanDesarrollo PDD asociado al seguimiento
     * @param idMetaProdInd    indicador a validar
     * @param version          ID_VALIDACION asociado
     * @param codigoEntidad    Codigo de entidad del indicador
     * @param tienePeso        Indica si se debe multiplicar por la ponderación del nivel (0 no, 1 si)
     * @return Resultado obtenido
     * @throws SpddExceptions excepcion general segplan
     */
    public BigDecimal obtenerTranscurridoPorMPIndicador(
            Long vigencia, Long idPlanDesarrollo, Long idMetaProdInd, Long version,
            String codigoEntidad, int tienePeso) throws SpddExceptions {
        return iPaIndSeguimientoServiceRepo.obtenerTranscurridoPorMPIndicador(vigencia, idPlanDesarrollo, idMetaProdInd,
                version, codigoEntidad, tienePeso);
    }

    /**
     * Metodo que permite consultar PaAfsPlanValidacionDTO a partir de una planificacion y un codigo entidad
     * y que tenga informacion en PA
     *
     * @param idPlanificacion Long que representa el id de la planificacion
     * @param codigoEntidad   String que representa el codigo de la entidad
     * @return un objeto de tipo PaAfsPlanValidacionDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanValidacionDTO obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(
            Long idPlanificacion, String codigoEntidad) throws SpddExceptions {
        PaAfsPlanValidacion paAfsPlanValidacion = iPaAfsPlanValidacionServiceRepo
                .obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(idPlanificacion, codigoEntidad);

        return paAfsPlanValidacion != null
                ? paAfsPlanValidacionMapper.paAfsPlanValidacionEntityToDTO(paAfsPlanValidacion)
                : new PaAfsPlanValidacionDTO();
    }

    /**
     * Obtiene la lista de plan apertura de POAI vigente de acuerdo a una entidad
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @param reglaProceso  regla de negocio del proceso a filtrar
     * @param anio          Vigencia a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general Segplan
     */
    public List<PaAfsPlanAperturaDTO> obtenerPaAfsPlanAperturaVigentePorCodigoEntidadVigenciaYProceso(
            String codigoEntidad, String reglaProceso, Long anio) throws SpddExceptions {
        return paAfsPlanAperturaMapper.paAfsPlanAperturaEntitiesToDTO(
                paAfsPlanAperturaServiceRepo.obtenerPaAfsPlanAperturaVigentePorCodigoEntidadVigenciaYProceso(
                        codigoEntidad, reglaProceso, anio));
    }

    /**
     * Metodo que permite obtener los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG por ubicación y planificación
     *
     * @param idUbicacion     Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegMagDTO> obtenerPaActUbiSegMagPorIdUbicacionYPlanificacion(
            Long idUbicacion, Long idPlanificacion) throws SpddExceptions {
        return paActUbiSegMagMapper.paActUbiSegMagEntitiesToDTO(
                paActUbiSegMagServiceRepo.obtenerPorIdUbicacionYPlanificacion(idUbicacion, idPlanificacion));
    }

    public List<IPaInconsistencia> consultarInconsistenciasPAGeneradas(
        Integer momento, Integer idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) throws SpddExceptions {
        return paInconsistenciaServiceRepo.consultarInconsistenciasPAGeneradas(
                Long.parseLong(""+momento), Long.parseLong(""+idPlanDesarrollo), vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
    }

    /**
     * Obtiene los proyectos de inversión de POAI asociados al idPlanApertura
     *
     * @param idPlanApertura Id apertura a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general segplan
     */
    public List<BpProyectoInversionDTO> obtenerProyectosPOAIHistoricosPorIdApertura(Long idPlanApertura) throws SpddExceptions {
        return bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                iBpProyectoInversionServiceRepo.obtenerProyectosPOAIHistoricosPorIdApertura(idPlanApertura));
    }

    public boolean existeSolicitudEnProcesoReporteBackground(
            String usuarioDestinatario, String filtrosUtilizados) throws SpddExceptions {
        return iReportesBackgroundServiceRepo.existeSolicitudEnProcesoReporteBackground(usuarioDestinatario, filtrosUtilizados);
    }

    /**
     * Obtiene la lista de copia POAI por id apertura
     *
     * @param idPlanApertura id plan apertura a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general segplan
     */
    public List<PaPOAIVProyectoDTO> obtenerTodosPaPOAIVProyectoPorIdApertura(Long idPlanApertura) throws SpddExceptions {
        return paPOAIVProyectoMapper.paPOAIVProyectoEntitiesToDTO(
                paPOAIVProyectoServiceRepo.obtenerTodosPaPOAIVProyectoPorIdApertura(idPlanApertura));
    }

    /**
     *
     * @param momento           Momento (fase de PA) donde se generó la inconsistencia
     * @param idPlanDesarrollo  Modulo de PA plan de desarrollo
     * @param vigencia          Modulo de PA vigencia
     * @param codigoEntidad     Modulo de PA codigo entidad
     * @param idProyInversion   Modulo de PA id Proyecto inversion
     * @param modUbicacion      Modulo de PA mod Ubicacion
     * @param modCronograma     Modulo de PA mod Cronograma
     * @param modIndicadores    Modulo de PA mod Indicadores
     * @param tipoIncosistencia Modulo de PA tipo Incosistencia
     * @param tipoAlerta        Modulo de PA tipoAlerta
     * @return                  retorno de datos
     * @throws SpddExceptions   Excepcion general segplan
     */
    public List<IPaInconsistencia> consultarInconsistenciasHisPAGeneradas(Integer momento, Integer idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) throws SpddExceptions{
        return paInconsistenciaServiceRepo.consultarInconsistenciasHisPAGeneradas(
                        momento, idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
    }

    /**
     *
     * @param idPlanDesarrollo
     * @param vigencia
     * @param codigoEntidad
     * @param idProyInversion
     * @param modUbicacion
     * @param modCronograma
     * @param modIndicadores
     * @param tipoIncosistencia
     * @param tipoAlerta
     * @return
     */
    public List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoPAGeneradas(Integer idPlanDesarrollo, long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) {
        return paInconsistenciaServiceRepo.consultarInconsistenciasSeguimientoPAGeneradas(
                idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
    }

    /**
     *
     * @param idPlanDesarrollo
     * @param vigencia
     * @param codigoEntidad
     * @param idProyInversion
     * @param modUbicacion
     * @param modCronograma
     * @param modIndicadores
     * @param tipoIncosistencia
     * @param tipoAlerta
     * @return
     */
    public List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoHisPAGeneradas(Integer idPlanDesarrollo, long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) {
        return paInconsistenciaServiceRepo.consultarInconsistenciasSeguimientoHisPAGeneradas(
                idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
    }
}
