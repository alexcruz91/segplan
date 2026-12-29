package co.gov.sdp.spdd.data.serviciofacade.ip;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.ReglaNegocioLs;
import co.gov.sdp.spdd.data.model.ip.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase que representa el Facade para el servicio Consultar del modulo IP
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@Component
public class SessionConsultaIP extends SessionIP implements Serializable {

    /**
     * Atributo de serialización
     */
    public SessionConsultaIP() {
        super();
    }

    /**
     * Metodo que permite consultar un compromiso y retornarlo segun el filtro aplicado para este
     *
     * @param peticion objeto de tipo HisVPddCompromisoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada del compromiso
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarCompromisoPorFiltro(HisVPddCompromisoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = hisVPddCompromisoServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<HisVPddCompromiso> listaPage = new PageImpl<>((List<HisVPddCompromiso>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(hisVPddCompromisoMapper.hisVPddCompromisoEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar los pddMetaResultado por proyectos estrategicos o proyectos locales
     *
     * @param peticion Objeto de tipo PddMetaResultadoDTO con datos a consultar
     * @return un Objeto tipo GenericoDTO con los resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddMetaResultadoPorProyecto(PddMetaResultadoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = pddMetaResultadoServiceRepo.consultarPorProyectoEstrategico(peticion,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PddMetaResultado> listaPage = new PageImpl<>((List<PddMetaResultado>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        List<PddMetaResultado> listaPddMetaResultado = pddMetaResultadoServiceRepo.obtenerTodosOrdenadosASC();
        if (listaPddMetaResultado != null && !listaPddMetaResultado.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaPddMetaResultado.get(listaPddMetaResultado.size() - 1)
                    .getIdMetaResultado() + 1;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        respuesta.setLstObjectsDTO(
                new ArrayList<>(pddMetaResultadoMapper.pddMetaResultadoEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        BigDecimal ponderacionTotal = pddMetaResultadoServiceRepo
                .sumarPonderacionesMetaResultado(peticion.getIdProyEstrategico());
        ponderacionTotal = appDataUtil.formatearDecimalesBigDecimal(ponderacionTotal, 2);
        respuesta.setTotalPonderacion(ponderacionTotal != null ? ponderacionTotal.floatValue() : 0.0F);
        return respuesta;
    }

    /**
     * Metodo que permite consultar un compromiso estrategico y retornarlo segun el filtro aplicado para este
     *
     * @param peticion objeto de tipo CompromisoEstrategicoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada del compromiso
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarCompromisoEstrategicoPorFiltro(CompromisoEstrategicoDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = compromisoEstrategicoServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<CompromisoEstrategico> listaPage = new PageImpl<>(
                (List<CompromisoEstrategico>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(new ArrayList<>(
                compromisoEstrategicoMapper.compromisoEstrategicoEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite buscar un compromiso estrategico por el identificador
     *
     * @param id Long que representa el identificador del compromiso estrategico
     * @return un objeto de tipo CompromisoEstrategicoDTO con la informacion del compromiso estrategico, o null en caso contrario
     */
    public CompromisoEstrategicoDTO consultarCompromisoEstrategicoPorId(Long id) {
        return compromisoEstrategicoMapper
                .compromisoEstrategicoEntityToDTO(compromisoEstrategicoServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite buscar un compromiso estrategico por los identificadores de tematica y compromisoEstrategico
     *
     * @param idTematica              Long que representa el identificador de la tematica
     * @param idCompromisoEstrategico Long que representa el identificador del compromiso estratetico
     * @return un objeto de tipo CompromisoEstrategicoDTO con la informacion del objeto encontrado, de lo contrario null.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public CompromisoEstrategicoDTO consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(Long idTematica,
                                                                                                        Long idCompromisoEstrategico) throws SpddExceptions {
        CompromisoEstrategico compromisoEstrategico = compromisoEstrategicoServiceRepo
                .buscarPorIdTematicaYIdCompromisoEstrategico(idTematica, idCompromisoEstrategico);
        if (compromisoEstrategico != null) {
            return compromisoEstrategicoMapper.compromisoEstrategicoEntityToDTO(compromisoEstrategico);
        }
        return new CompromisoEstrategicoDTO();
    }

    /**
     * Metodo que permite consultar las Metas Compromisos Estrategicos
     *
     * @param id Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion del objeto encontrado, de lo contrario null.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarMetasCompromisoEstrategico(Long id) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddMetaDTO> listaDTO = pddMetaMapper
                .pddMetaEntitiesToDTO(pddMetaServiceRepo.consultarMetasCompromistoEstrategico(id));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return genericoDTO;
    }

    /**
     * Metodo que trae todas las obras concretas por un id metas
     *
     * @param idMeta Long de la meta la cual se asocia con la obra
     * @return un generico dto con la lista de obras concretas
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarObrasConcretasPorMetas(Long idMeta) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddObraConcretaDTO> lista = pddObraConcretamapper
                .pddObraConcretaEntitiesToDTO(pddObraConcretaServiceRepo.buscarPorMeta(idMeta));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar un plan de desarrollo distrital y retornarlo segun el filtro aplicado para este
     *
     * @param peticion Objeto de tipo PddDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada del compromiso
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarPddPorFiltro(PddDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = pddServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(), pageRequest.getPageSize());
        Page<Pdd> listaPage = new PageImpl<>((List<Pdd>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());

        List<Pdd> listaPdd = pddServiceRepo.obtenerTodosOrdenadosASC();
        if (listaPdd != null && !listaPdd.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaPdd.get(listaPdd.size() - 1).getIdPlanDesarrollo() + 1;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(pddMapper.pddEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite buscar un plan de desarrollo distrital (pdd) por el identificador
     *
     * @param id Long que representa el identificador del pdd
     * @return un objeto de tipo PddDTO con la informacion del plan de desarrollo distrital, o null en caso contrario
     */
    public PddDTO consultarPddPorId(Long id) {
        return pddMapper.pddEntityToDTO(pddServiceRepo.obtenerPorId(id));
    }

    /**
     * Metodo que permite buscar los pdds por el identificador del estado
     *
     * @param idEstado Long que representa el identificador del estado
     * @return un objeto de tipo GenericoDTO con la informacion encontrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddsPorEstado(Long idEstado) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddDTO> listaPddDTO = pddMapper.pddEntitiesToDTO(pddServiceRepo.obtenerPddsPorEstado(idEstado));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaPddDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite buscar un nivel de plan de desarrollo distrital (pddNivel) por el identificador
     *
     * @param idPddNivel Long que representa el identificador del pddNivel
     * @return un objeto de tipo PddNivelDTO con la informacion del nivel de plan de desarrollo distrital,
     * o null en caso contrario
     */
    public PddNivelDTO consultarPddNivelPorId(Long idPddNivel) {
        return pddNivelMapper.pddNivelEntityToDTO(pddNivelServiceRepo.obtener(idPddNivel));
    }

    /**
     * Metodo que permite buscar los niveles de pdd por el identificador del pdd
     *
     * @param idPlan Long que representa el identificador del pdd del cual se quiere consultar los niveles
     * @return un objeto de tipo GenericoDTO con la informacion encontrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddNivelesPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddNivelDTO> listaPddNivelDTO = pddNivelMapper
                .pddNivelEntitiesToDTO(pddNivelServiceRepo.obtenerPorIdPlanDesarrollo(idPlan));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaPddNivelDTO));
        return genericoDTO;
    }

    /**
     * Metodo que premite buscar un nivel de un pdd por su codigo de nivel (1,2,3...) y su identificador de plan
     *
     * @param nivel  Long que representa el codigo del nivel (1,2,3...)
     * @param idPlan Long que representa el identificado del plan de desarrollo
     * @return un objeto de tipo PddNivelDTO con la informacion correspondiente o un objeto vacio
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelDTO consultarPddNivelPorNivelYIdPlanDesarrollo(Long nivel, Long idPlan) throws SpddExceptions {
        PddNivel pddNivel = pddNivelServiceRepo.obtenerPorNivelYIdPlanDesarrollo(nivel, idPlan);
        return pddNivel != null ? pddNivelMapper.pddNivelEntityToDTO(pddNivel) : new PddNivelDTO();
    }

    /**
     * Metodo que permite buscar la competencias asociadas a su identificador
     *
     * @param id Long que representa el identificador de la competencia que se desea buscar
     * @return un objeto de tipo PddCompetenciaAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddCompetenciaAsociadaDTO consultarPddCompetenciaAsociadaPorId(Long id) throws SpddExceptions {
        return pddCompetenciaAsociadaMapper
                .pddCompetenciaAsociadaEntityToDTO(pddCompetenciaAsociadaServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite buscar las competencias asociadas a un sector en especifico
     *
     * @param idSector Long que representa el identificador del sector por el cual se esta buscando
     * @return un objeto de tipo GenericoDTO con la informacion de los pddCompetenciasAsociadas
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddCompetenciaAsociadaPorIdSector(Long idSector) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddCompetenciaAsociadaDTO> listaCompetenciasDTO = pddCompetenciaAsociadaMapper
                .pddCompetenciasAsociadasEntitiesToDTO(pddCompetenciaAsociadaServiceRepo.obtenerPorIdSector(idSector));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaCompetenciasDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite buscar un PddCompetenciaAsociada que corresponda a los identificadores del secto
     * y LsCompetencia que se pasan como parametro
     *
     * @param idSector        Long que representa el identificador del sector por el cual se va a buscar o filtrar
     * @param idLsCompetencia Long que representa el identificador de LsCompetencia por el cual se va a buscar o filtrar
     * @return un objeto de tipo PddCompetenciaAsociada con la informacion correspodiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddCompetenciaAsociadaDTO consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(Long idSector,
                                                                                              Long idLsCompetencia) throws SpddExceptions {
        PddCompetenciaAsociada competenciaAsociada = pddCompetenciaAsociadaServiceRepo
                .obtenerPorIdSectorYIdCompetencia(idSector, idLsCompetencia);

        return competenciaAsociada != null
                ? pddCompetenciaAsociadaMapper.pddCompetenciaAsociadaEntityToDTO(competenciaAsociada)
                : new PddCompetenciaAsociadaDTO();
    }

    /**
     * Metodo que permite buscar un pdd compromiso especifico por el identificador
     *
     * @param id Long que representa el identificador del pdd comrpromiso especifico
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion del pdd compromiso especifico,
     * o null en caso contrario
     */
    public PddCompromisoEspecificoDTO consultarPddCompromisoEspecificoPorId(Long id) {
        return pddCompromisoEspecifocMapper
                .pddCompromisoEspecificoEntityToDTO(pddCompromisoEspecificoServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite buscar un pdd compromiso especifico por el identificador del compromiso al cual
     * esta relacionado y la descripcion
     *
     * @param idCompromiso Long que representa el identificador del pdd comrpromiso especifico
     * @param decripcion   String que representa la descripcion del compromiso especifico
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion del pdd compromiso especifico,
     * o null en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddCompromisoEspecificoDTO consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(Long idCompromiso,
                                                                                                  String decripcion) throws SpddExceptions {
        PddCompromisoEspecifico compromisoEspecifico = pddCompromisoEspecificoServiceRepo
                .obtenerPorIdCompromisoYDescripcion(idCompromiso, decripcion);

        return compromisoEspecifico != null
                ? pddCompromisoEspecifocMapper.pddCompromisoEspecificoEntityToDTO(compromisoEspecifico)
                : new PddCompromisoEspecificoDTO();
    }

    /**
     * Metodo que permite buscar los pddCompromisosEspecificos y las metas y obras correspondientes relacionados a un pddCompromiso
     *
     * @param idCompromiso Long que representa el identificador del pddCompromiso por el cual se quiere buscar o filtrar
     * @return un objeto de tipo ArbolCompromisoDTO con la informacion de los pddCompromisosEspecificos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ArbolCompromisoDTO consultarPddCompromisosEspecificosPorIdCompromiso(Long idCompromiso)
            throws SpddExceptions {
        Map<String, List<Object>> mapa = new HashMap<>();
        ArbolCompromisoDTO respuesta = new ArbolCompromisoDTO();
        List<PddCompromisoEspecificoDTO> listaPddCompromisosEspecificosDTO = pddCompromisoEspecifocMapper
                .pddCompromisoEspecificoEntitiesToDTO(
                        pddCompromisoEspecificoServiceRepo.obtenerPorIdCompromiso(idCompromiso));
        mapa.put(NHSPDDConstantes.MAPA_LLAVE_COMPROMISO, new ArrayList<>(listaPddCompromisosEspecificosDTO));
        List<PddMetaDTO> metas = new ArrayList<>();
        List<PddObraConcretaDTO> obra = new ArrayList<>();
        listaPddCompromisosEspecificosDTO.stream().forEach(esp -> {
            try {
                List<PddMetaDTO> listMeta = pddMetaMapper.pddMetaEntitiesToDTO(
                        pddMetaServiceRepo.consultarMetasCompromistoEstrategico(esp.getIdEspecifico()));
                metas.addAll(listMeta);

                listMeta.stream().forEach(meta -> {
                    obra.addAll(pddObraConcretamapper
                            .pddObraConcretaEntitiesToDTO(pddObraConcretaServiceRepo.buscarPorMeta(meta.getIdMeta())));

                });

            } catch (SpddExceptions e) {

            }
        });
        mapa.put(NHSPDDConstantes.MAPA_LLAVE_META, new ArrayList<>(metas));
        mapa.put(NHSPDDConstantes.MAPA_LLAVE_OBRA, new ArrayList<>(obra));
        respuesta.setMapObjetos(mapa);
        return respuesta;

    }

    /**
     * Metodo que permite consultar un plan de desarrollo local y retornarlo segun el filtro aplicado para este
     *
     * @param peticion Objeto de tipo PdlDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPdlPorFiltro(PdlDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getTamanioPagina() == null || peticion.getPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = pdlServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(), pageRequest.getPageSize());
        Page<Pdl> listaPage = new PageImpl<>((List<Pdl>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());
        respuesta.setLstObjectsDTO(new ArrayList<>(pdlMapper.pdlEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar un plan de desarrollo local
     *
     * @return un objeto de tipo GenericoDTO con la informacion del plan de desarrollo local
     */
    public GenericoDTO consultarTodosPlanDesarrolloLocal() {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PdlDTO> listaDTO = pdlMapper.pdlEntitiesToDTO(pdlServiceRepo.obtenerTodos());
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite consultar un Pdl por medio del identificador
     *
     * @param idPlanLocal Long que representa el identificador del plan de desarrollo local por el que se desea buscar
     * @return un objeto de tipo PdlDTO con la informacion correspondiente
     */
    public PdlDTO consultarPlanDesarrolloLocalPorId(Long idPlanLocal) {
        return pdlMapper.pdlEntityToDTO(pdlServiceRepo.obtener(idPlanLocal));
    }

    /**
     * Metodo que permite buscar los pdls por el identificador del estado
     *
     * @param idEstado Long que representa el identificador del estado
     * @return un objeto de tipo GenericoDTO con la informacion encontrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPdlsPorEstado(Long idEstado) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PdlDTO> listaPddDTO = pdlMapper.pdlEntitiesToDTO(pdlServiceRepo.obtenerPdlsPorEstado(idEstado));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaPddDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite buscar un nivel de plan de desarrollo local (pdlNivel) por el identificador
     *
     * @param idPdlNivel Long que representa el identificador del pdlNivel
     * @return un objeto de tipo PdlNivelDTO con la informacion del nivel de plan de desarrollo local, o null en caso contrario
     */
    public PdlNivelDTO consultarPdlNivelPorId(Long idPdlNivel) {
        return pdlNivelMapper.pdlNivelEntityToDTO(pdlNivelServiceRepo.obtener(idPdlNivel));
    }

    /**
     * Metodo que permite buscar los niveles de pdl por el identificador del pdl
     *
     * @param idPlanLocal Long que representa el identificador del pdl del cual se quiere consultar los niveles
     * @return un objeto de tipo GenericoDTO con la informacion encontrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPdlNivelesPorIdPlanLocal(Long idPlanLocal) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PdlNivelDTO> listaPdlNivelDTO = pdlNivelMapper
                .pdlNivelEntitiesToDTO(pdlNivelServiceRepo.obtenerPdlNivelPorIdPlanLocal(idPlanLocal));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaPdlNivelDTO));
        return genericoDTO;
    }

    /**
     * Metodo que premite buscar un nivel de un pdl por su codigo de nivel (1,2,3...) y su identificador de plan
     *
     * @param nivel  Long que representa el codigo del nivel (1,2,3...)
     * @param idPlan Long que representa el identificado del plan de desarrollo local
     * @return un objeto de tipo PdlNivelDTO con la informacion correspondiente o un objeto vacio
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PdlNivelDTO consultarPdlNivelPorNivelYIdPlanLocal(Long nivel, Long idPlan) throws SpddExceptions {
        PdlNivel pdlNivel = pdlNivelServiceRepo.obtenerPdlNivelPorNivelYIdPlanLocal(nivel, idPlan);
        return pdlNivel != null ? pdlNivelMapper.pdlNivelEntityToDTO(pdlNivel) : new PdlNivelDTO();
    }

    /**
     * Metodo que permite consultar los PDL de una entidad
     *
     * @param idLsEstadoPlan Long que contiene el id ls del estado del plan para filtrar la consulta
     * @param codigoEntidad  String que representa el codigo de la entidad por el cual se quiere hacer la busqueda
     * @return un objeto de tipo GenericoDTO con las entidades PDL correspondientes a la busqueda o null en caso contrario
     */
    public GenericoDTO consultarPdlPorIdLsEstadoPlanYCodigoEntidad(Long idLsEstadoPlan, String codigoEntidad) {
        GenericoDTO respuesa = new GenericoDTO();
        List<PdlDTO> lstPdlDTO = pdlMapper
                .pdlEntitiesToDTO(pdlServiceRepo.obtenerPorIdLsEstadoPlanYCodigoEntidad(idLsEstadoPlan, codigoEntidad));
        respuesa.setLstObjectsDTO(new ArrayList<>(lstPdlDTO));
        return respuesa;
    }

    /**
     * Metodo que permite consultar los PDL por una entidad y el argumento del estado del plan
     *
     * @param argumento     String que representa el argumento del estado del plan local
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion encontrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPdlPorArgumentoLsEstadoPlanYCodigoEntidad(String argumento, String codigoEntidad)
            throws SpddExceptions {
        GenericoDTO respuesa = new GenericoDTO();
        List<PdlDTO> lstPdlDTO = pdlMapper.pdlEntitiesToDTO(
                pdlServiceRepo.obtenerPorArgumentoLsEstadoPlanYCodigoEntidad(argumento, codigoEntidad));
        respuesa.setLstObjectsDTO(new ArrayList<>(lstPdlDTO));
        return respuesa;
    }

    /**
     * Metodo que permite consultar los PddCompromisos y retornarlo segun el filtro aplicado para este
     *
     * @param peticion Objeto de tipo PddCompromiso que tiene la informacion necesaria para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion de los PddCompromisos filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddCompromisosPorFiltro(PddCompromisoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        FiltroDTO filtro = pddCompromisoServiceRepo.filtrarPorCampo(peticion);
        respuesta.setLstObjectsDTO(new ArrayList<>(
                pddCompromisoMapper.pddCompromisosEntitiesToDTO((List<PddCompromiso>) filtro.getResultadoConsulta())));
        return respuesta;
    }

    /**
     * Metodo que permite buscar los pddCompromisos relacionados a un plan de desarrollo distrital
     *
     * @param idPlan Long que representa el identificador del plan por cual se piensa buscar o filtrar
     * @return un objeto tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddCompromisoPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddCompromisoDTO> listaPddCompromisoDTO = pddCompromisoMapper
                .pddCompromisosEntitiesToDTO(pddCompromisoServiceRepo.obtenerTodosPorIdPlanDesarrollo(idPlan));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaPddCompromisoDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite buscar un PddCompromiso relacionado a un compromisoEstrategico y un plan de desarrollo
     *
     * @param idEstrategico Long que representa el identificador del compromisoEstrategico por el cual se piensa buscar o filtrar
     * @param idPlan        Long que representa el identificador del plan de desarrollo por el cual se piensa buscar o filtrar
     * @return un objeto de tipo PddCompromisoDTO con la inforacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddCompromisoDTO consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(Long idEstrategico, Long idPlan)
            throws SpddExceptions {
        PddCompromiso pddCompromiso = pddCompromisoServiceRepo.obtenerPorIdEstrategicoYIdPlanDesarrollo(idEstrategico,
                idPlan);

        return pddCompromiso != null ? pddCompromisoMapper.pddCompromisoEntityToDTO(pddCompromiso)
                : new PddCompromisoDTO();

    }

    /**
     * Metodo que consultar un PddIndicador por medio del identificador
     *
     * @param id Long que representa el identificador del PddIndicador
     * @return un objeto de tipo PddIndicadorDTO con la informacion correspondiente
     */
    public PddIndicadorDTO consultarPddIndicadorPorId(Long id) {
        return pddIndicadorMapper.pddIndicadorEntityToDTO(pddIndicadorServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite consultar un PddPrbValoracion por medio del identificador
     *
     * @param id Long que representa el identificador de la problematica por la que se desea filtrar o buscar
     * @return un objeto de tipo PddPrbValoracionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddPrbValoracionDTO consultarPddPrbValoracionPorId(Long id) throws SpddExceptions {
        return pddPrbValoracionMapper.pddPrbValoracionEntityToDTO(pddPrbValoracionServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite consultar un PddPrbValoracion por medio del identificador de la problematica y el valor de momento
     *
     * @param idProblematica Long que representa el identificador de la problematica por la que se desea filtrar o buscar
     * @param momento        Long que representa el valor del momento (1-antes, 2-Durante, 3-Despues)
     * @return un objeto de tipo PddPrbValoracionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddPrbValoracionDTO consultarPddPrbValoracionPorIdProblematicaYMomento(Long idProblematica, Long momento)
            throws SpddExceptions {
        PddPrbValoracion pddPrbvaloracion = pddPrbValoracionServiceRepo.obtenerPorIdProblematicaYMomento(idProblematica,
                momento);

        return pddPrbvaloracion != null ? pddPrbValoracionMapper.pddPrbValoracionEntityToDTO(pddPrbvaloracion)
                : new PddPrbValoracionDTO();
    }

    /**
     * Metodo que retorna la problematica por Id
     *
     * @param id Long que representa el ID a filtrar
     * @return un objeto de tipo PddProblematicaDTO con la problematica que coincida con el Id
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddProblematicaDTO consultarPddProblematicaPorId(Long id) throws SpddExceptions {
        return pddProblematicaMapper.pddProblematicaEntityToDTO(pddProblematicaServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite consultar el plan de desarrollo por Id
     *
     * @param id Long que representa el ID a filtrar
     * @return un objeto de tipo PddMetaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMetaDTO consultarPddMetaPorId(Long id) throws SpddExceptions {
        return pddMetaMapper.pddMetaEntityToDTO(pddMetaServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite consultar una MetaResultado por medio de su identificador
     *
     * @param id Long que representa el identificador de la metaResultado
     * @return un objeto de tipo PddMetaResultadoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMetaResultadoDTO consultarPddMetaResultadoPorId(Long id) throws SpddExceptions {
        return pddMetaResultadoMapper.pddMetaResultadoEntityToDTO(pddMetaResultadoServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite consultar una ObraConcreta por medio de su identificador
     *
     * @param id Long que representa el identificador de la Obra Concreta
     * @return un objeto de tipo PddObraConcretaDTO con la informacion correspondiente
     */
    public PddObraConcretaDTO consultarObraConcretaPorId(Long id) {
        return pddObraConcretamapper.pddObraConcretaEntityToDTO(pddObraConcretaServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite consultar una PrbPolacion por medio de su identificador
     *
     * @param idPoblacion Long que representa el identificador de la Poblacion
     * @return un objeto de tipo PddPrbPoblacionDTO con la informacion correspondiente
     */
    public PddPrbPoblacionDTO consultarPrbPolacionPorId(Long idPoblacion) {
        return poblacionMapper.poblacionEntityToDTO(poblacionServiceRepo.obtener(idPoblacion));
    }

    /**
     * Metodo que permite consultar una PddPrbIndicador por medio de su Problematica
     *
     * @param idProblematica Long que representa el identificador de la Problematica
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddPrbIndicadorPorProblematica(Long idProblematica) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddPrbIndicadorDTO> lista = pddPrbIndicadorMapper.prbIndicadorEntititesToDTO(
                pddPrbIndicadorServiceRepo.obtenerPrbIndicadorPorProblematica(idProblematica));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(lista));
        return genericoDTO;
    }

    /**
     * Metodo que permite consultar una PddPrbIndicador por medio de su identificador
     *
     * @param idProbInd Long que representa el identificador de la PddPrbIndicador
     * @return un objeto de tipo PddPrbIndicadorDTO con la informacion correspondiente
     */
    public PddPrbIndicadorDTO consultarPddPrbIndicadorPorId(Long idProbInd) {
        return pddPrbIndicadorMapper.prbIndicadorEntityToDTO(pddPrbIndicadorServiceRepo.obtener(idProbInd));
    }

    /**
     * Metodo que permite consultar todos los PDD Indicador
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddIndicador() throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddIndicadorDTO> lista = pddIndicadorMapper
                .pddIndicadorEntitiesToDTO(pddIndicadorServiceRepo.obtenerTodos());
        genericoDTO.setLstObjectsDTO(new ArrayList<>(lista));
        return genericoDTO;

    }

    /**
     * Metodo que retorna las problematicas por compromiso
     *
     * @param peticion Objeto de tipo PddProblematicaDTO con los datos a filtrar
     * @return un objeto de tipo GenericoDTO con el listado de problematicas que coincidan con el filtro
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddProblematicaPorCompromiso(PddProblematicaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        FiltroDTO filtro = pddProblematicaServiceRepo.filtrarPorCampo(peticion);
        respuesta.setLstObjectsDTO(new ArrayList<>(pddProblematicaMapper
                .pddProblematicasEntitiesToDTO((List<PddProblematica>) filtro.getResultadoConsulta())));
        return respuesta;
    }

    /**
     * Metodo que permite validar la Meta
     *
     * @param meta       String que contiene la meta a validar
     * @param especifico long que contiene el especifico a validar
     * @param tipo       Long que contiene el tipo a validar
     * @return un objeto de tipo PddMetaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMetaDTO validarMeta(String meta, Long especifico, Long tipo) throws SpddExceptions {
        PddMeta metaEntidad = pddMetaServiceRepo.validarMetaTipoYEspecifico(meta, especifico, tipo);

        return metaEntidad != null ? pddMetaMapper.pddMetaEntityToDTO(metaEntidad) : new PddMetaDTO();
    }

    /**
     * Metodo que permite validar la Obra
     *
     * @param idMeta       Long que contiene el id de la meta para realizar la validacion
     * @param obraConcreta String que contiene la obra concreta para realizar la validacion
     * @return un objeto de tipo PddObraConcretaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddObraConcretaDTO validarObra(Long idMeta, String obraConcreta) throws SpddExceptions {
        PddObraConcreta respuesta = pddObraConcretaServiceRepo.validarCampos(idMeta, obraConcreta);
        return respuesta != null ? pddObraConcretamapper.pddObraConcretaEntityToDTO(respuesta)
                : new PddObraConcretaDTO();
    }

    /**
     * Metodo que valida las reglas de negocio a nivel de bd de una poblacion
     *
     * @param descripcion    String que contiene la descripcion de la regla
     * @param idProblematica Long que representa el identificador de la problematica para filtrar la consulta
     * @return un objeto de tipo PddPrbPoblacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddPrbPoblacionDTO validarPrbPoblacion(String descripcion, Long idProblematica) throws SpddExceptions {
        PddPrbPoblacion respuesta = poblacionServiceRepo.validarReglasPoblacion(descripcion, idProblematica);
        return respuesta != null ? poblacionMapper.poblacionEntityToDTO(respuesta) : new PddPrbPoblacionDTO();
    }

    /**
     * Metodo que permite consultar la lista de PddMetaResultado correspondiente a un identificador de problematicaIndicador
     *
     * @param idProblematicaIndicador Long que representa el idenficador de una relacion entre problematica e indicador
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddMetaResultadoPorIDProblematicaIndicador(Long idProblematicaIndicador)
            throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddMetaResultadoDTO> listaPddMetaResultadoDTO = pddMetaResultadoMapper.pddMetaResultadoEntitiesToDTO(
                pddMetaResultadoServiceRepo.consultarPorIDProblematicaIndicador(idProblematicaIndicador));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaPddMetaResultadoDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite consultar Mp Anualizar por id Meta resultado
     *
     * @param idMetaResultado Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarMpAnualizarPorIdMetaResultado(Long idMetaResultado) {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddMpAnualizar> lista;
        genericoDTO.setLstObjectsDTO(new ArrayList<>());
        return genericoDTO;
    }

    /**
     * Metodo que permite validar Por Indicidicador Y Problematica
     *
     * @param idIndicador    Long que contiene el id del Indicador para filtrar la consulta
     * @param idProblematica Long que representa el identificador de la problematica para filtrar la consulta
     * @return un objeto de tipo PddPrbIndicadorDTO que contiene la informacion filtrada
     */
    public PddPrbIndicadorDTO validarPrbIndicador(Long idIndicador, Long idProblematica) {
        PddPrbIndicador respuesta = pddPrbIndicadorServiceRepo.consultarPorIndicidicadorYProblematica(idIndicador,
                idProblematica);
        return respuesta != null ? pddPrbIndicadorMapper.prbIndicadorEntityToDTO(respuesta) : new PddPrbIndicadorDTO();
    }

    /**
     * Metodo que permite consultar el compromiso por identificador
     *
     * @param id Long que representa el identificador del compromiso
     * @return un objeto de tipo PddCompromisoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddCompromisoDTO consultarCompromisoPorId(Long id) throws SpddExceptions {
        return pddCompromisoMapper.pddCompromisoEntityToDTO(pddCompromisoServiceRepo.obtener(id));
    }

    /**
     * Metodo que valida la llave de negocio de la tabla PDD Problematica
     *
     * @param pddProblematicaDTO Objeto de tipo PddProblematicaDTO que se desea validar
     * @return un objeto de tipo PddProblematicaDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddProblematicaDTO validarProblematicaPorLlaveDeNegocio(PddProblematicaDTO pddProblematicaDTO)
            throws SpddExceptions {
        return pddProblematicaMapper.pddProblematicaEntityToDTO(pddProblematicaServiceRepo
                .validarLlaveDeNegocio(pddProblematicaDTO.getIdCompromiso(), pddProblematicaDTO.getProblematica()));
    }

    /**
     * Metodo que permite consultar el Pot por Filtro
     *
     * @param peticion Objeto de tipo PotDTO que contiene las observaciones a agregar
     * @return un objeto de tipo GenericoDTO que contiene las informacion agregada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarPotPorFiltro(PotDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = potServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(), pageRequest.getPageSize());
        Page<Pot> listaPage = new PageImpl<>((List<Pot>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());
        respuesta.setLstObjectsDTO(new ArrayList<>(potMapper.potEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener el Pot Por Codigo
     *
     * @param codigoPot Long que contiene el codigo pot por el cual se va a filtrar la consulta
     * @return un objeto de tipo PotDTO que contiene la informacion filtrada
     */
    public PotDTO obtenerPorCodigo(Long codigoPot) {
        return potMapper.potEntityToDTO(potServiceRepo.obtenerPorCodigo(codigoPot));
    }

    /**
     * Metodo que permite obtener todos ordenados por codigo Pot
     *
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    public GenericoDTO obtenerTodosOrdenadosPorCodigoPot() {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotDTO> lista = potMapper.potEntitiesToDTO(potServiceRepo.obtenerTodosOrdenadosPorCodigoPot());
        if (lista != null && !lista.isEmpty()) {
            Long numeroConsecutivoSiguiente = lista.get(lista.size() - 1).getCodigoPot() + 1L;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            PotDTO aux = new PotDTO();
            aux.setCodigoPot(0L);
            lista.add(aux);
            respuesta.setNumeroConsecutivo(1L);
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un nivel por medio del identificador
     *
     * @param idNivel Long identificador del nivel
     * @return un objeto de tipo PotNivelDTO con la información del nivel
     */
    public PotNivelDTO obtenerPotNivelPorId(Long idNivel) {
        return potNivelMapper.PotNivelEntityToDTO(potNivelServiceRepo.obtener(idNivel));
    }

    /**
     * Metodo que permite obetner un PddNivelAtributo por medio del numeoro y del identificador del nivel al que esta relacionado
     *
     * @param numero          Long que representa el numero del nivel atributo
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que contiene el identificador para filtrar la consulta
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroYIdPddNivel(Long numero, Long idPddNivel,
                                                                             Long idAtributoPadre) throws SpddExceptions {
        PddNivelAtributo pddNivelAtributoAux = pddNivelAtributoServiceRepo.obtenerPorNumeroYIdPddNivel(numero,
                idPddNivel, idAtributoPadre);
        return pddNivelAtributoAux != null ? pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(pddNivelAtributoAux)
                : new PddNivelAtributoDTO();
    }

    /**
     * Metodo que permite obtener todos los PddNivelAtributo de un nivel en especifico en orden ascendente
     *
     * @param pddNivelAtributoDTO Objeto de tipo PddNivelAtributoDTO del nivel que se quieren obtener los atributos
     * @param idsFiltroNivelDos   Lista de IDs en caso de que se necesite filtrar aquellos niveles que tengan relacion con nivel 2
     * @return un objeto de tipo genericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivelPaginado(PddNivelAtributoDTO pddNivelAtributoDTO, List<Long> idsFiltroNivelDos)
            throws SpddExceptions {
        if (pddNivelAtributoDTO.getTamanioPagina() == null || pddNivelAtributoDTO.getPagina() == null) {
            pddNivelAtributoDTO.setPagina(0);
            pddNivelAtributoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(pddNivelAtributoDTO.getPagina(), pddNivelAtributoDTO.getTamanioPagina(),
                Sort.by("numero").ascending());
        Page<PddNivelAtributo> pagePddNivelAtributo = pddNivelAtributoServiceRepo
                .obtenerTodosPorIdPddNivelPaginado(pddNivelAtributoDTO.getIdPddNivel(), pageRequest, idsFiltroNivelDos);

        List<PddNivelAtributo> listaPddNivelAtributo = pddNivelAtributoServiceRepo
                .obtenerTodosPorIdPddNivel(pddNivelAtributoDTO.getIdPddNivel(), idsFiltroNivelDos);

        GenericoDTO respuesta = new GenericoDTO();

        if (listaPddNivelAtributo != null && !listaPddNivelAtributo.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaPddNivelAtributo.get(listaPddNivelAtributo.size() - 1).getNumero()
                    + 1;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        Float ponderacionTotal = pddNivelAtributoServiceRepo
                .obtenerPonderacionTotalDeTodosPorIdPddNivel(pddNivelAtributoDTO.getIdPddNivel());
        ponderacionTotal = appDataUtil.formatearDecimales(ponderacionTotal, 2);
        respuesta.setTotalPonderacion(ponderacionTotal != null ? ponderacionTotal : new Float(0.0));

        List<PddNivelAtributoDTO> listaPddNivelAtributoDTO = pddNivelAtributoMapper
                .nivelAtributoEntitiesToDTO(pagePddNivelAtributo.getContent());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddNivelAtributoDTO));
        respuesta.setTotal(pagePddNivelAtributo.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite obetner un PddNivelAtributo por medio de la denominacion y del identificador del nivel al que esta relacionado
     *
     * @param denominacion    String que representa el numero del nivel atributo
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que contiene el identificador para filtrar la consulta
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelAtributoDTO consultarPddNivelAtributoPorDenominacionYIdPddNivelYIdAtributoPadre(String denominacion,
                                                                                                   Long idPddNivel, Long idAtributoPadre) throws SpddExceptions {
        PddNivelAtributo pddNivelAtributoAux = pddNivelAtributoServiceRepo
                .obtenerPorDenominacionYIdPddNivelYIdAtributoPadre(denominacion, idPddNivel, idAtributoPadre);
        return pddNivelAtributoAux != null ? pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(pddNivelAtributoAux)
                : new PddNivelAtributoDTO();
    }

    /**
     * Metodo que permite obetner un PddNivelAtributo por medio de la denominacion y del identificador del nivel al que esta relacionado
     *
     * @param denominacion String que representa el numero del nivel atributo
     * @param idPddNivel   Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelAtributoDTO consultarPddNivelAtributoPorDenominacionYIdPddNivel(String denominacion, Long idPddNivel)
            throws SpddExceptions {
        PddNivelAtributo pddNivelAtributoAux = pddNivelAtributoServiceRepo
                .obtenerPorDenominacionYIdPddNivel(denominacion, idPddNivel);
        return pddNivelAtributoAux != null ? pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(pddNivelAtributoAux)
                : new PddNivelAtributoDTO();
    }

    /**
     * Metodo que permite obtener todos los PddNivelAtributo que corresponden al nivel atributo padre
     *
     * @param pddNivelAtributoDTO Objeto de tipo PddNivelAtributoDTO del nivel atributo padre por el cual se va a buscar
     * @param idsFiltroNivelDos   Lista de IDs de nivel dos en caso de ser necesario (Null si no se necesita el filtro)
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddNivelAtributoPorIdAtributoPadre(PddNivelAtributoDTO pddNivelAtributoDTO,
                                                                        List<Long> idsFiltroNivelDos)
            throws SpddExceptions {
        if (pddNivelAtributoDTO.getTamanioPagina() == null || pddNivelAtributoDTO.getPagina() == null) {
            pddNivelAtributoDTO.setPagina(0);
            pddNivelAtributoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(pddNivelAtributoDTO.getPagina(), pddNivelAtributoDTO.getTamanioPagina(),
                Sort.by("numero").ascending());
        Page<PddNivelAtributo> pagePddNivelAtributo = pddNivelAtributoServiceRepo
                .obtenerTodosPorIAtributoPadrePaginado(pddNivelAtributoDTO.getIdAtributoPadre(), pageRequest, idsFiltroNivelDos);

        List<PddNivelAtributo> listaPddNivelAtributo = pddNivelAtributoServiceRepo
                .obtenerTodosPorIAtributoPadre(pddNivelAtributoDTO.getIdAtributoPadre(), idsFiltroNivelDos);

        GenericoDTO respuesta = new GenericoDTO();

        if (listaPddNivelAtributo != null && !listaPddNivelAtributo.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaPddNivelAtributo.get(listaPddNivelAtributo.size() - 1).getNumero()
                    + 1;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        Float ponderacionTotal = pddNivelAtributoServiceRepo
                .obtenerPonderacionTotalDeTodosPorIAtributoPadre(pddNivelAtributoDTO.getIdAtributoPadre());
        ponderacionTotal = appDataUtil.formatearDecimales(ponderacionTotal, 2);
        respuesta.setTotalPonderacion(ponderacionTotal != null ? ponderacionTotal : new Float(0.0));
        List<PddNivelAtributoDTO> listaPddNivelAtributoDTO = pddNivelAtributoMapper
                .nivelAtributoEntitiesToDTO(pagePddNivelAtributo.getContent());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddNivelAtributoDTO));
        respuesta.setTotal(pagePddNivelAtributo.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite la comunicación entre el appData y appcore para obtener un pot por el identificador
     *
     * @param idCodigo Long representa en identificador del Pot
     * @return un objeto de tipo PotDto con la información del pot o null en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotDTO consultarPotPorId(Long idCodigo) throws SpddExceptions {
        return potMapper.potEntityToDTO(potServiceRepo.obtener(idCodigo));
    }

    /**
     * Metodo que permite obtener todas las ramas de un pot por medio de un identificado del pot
     *
     * @param idPot Long que representa el identificador del Pot
     * @return un objeto de tipo GenericoDTO con la lista de todas las ramas de un pot
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarRamaPotPorIdPot(Long idPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotRamaDTO> lista = potRamaMapper.potRamaEntitiesToDTO(potRamaServiceRepo.obtenerRamaPotPorIdPot(idPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las ramas de un pot ordenadas de forma descendiente por el numero de rama
     *
     * @param idPot Long que representa el identificador del pot
     * @return un objeto de tipo GenericoDTO que obtiene todas las ramas de un pot ordenadas de forma descendiente por su número de rama
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPotRamaPorIdPotNumeroRamaDesc(Long idPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotRamaDTO> lista = potRamaMapper
                .potRamaEntitiesToDTO(potRamaServiceRepo.obtenerPotRamaPorIdPotNumeroRamaDesc(idPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar la Meta resultado Indicador por Filtro
     *
     * @param peticion Objeto de tipo PddMRIndicadorDTO que contiene las observaciones a agregar
     * @return un objeto de tipo GenericoDTO que contiene las informacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarMetaResultadoIndicador(PddMRIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getPagina() == null && peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = pddMRIndicadorServiceRepo.obtenerTodosIndicadoresPorMetaResultado(peticion,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PddMRIndicador> listaPage = new PageImpl<>((List<PddMRIndicador>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        List<PddMRIndicador> listaPddMRIndicador = pddMRIndicadorServiceRepo.obtenerTodosOrdenadosASC();
        if (listaPddMRIndicador != null && !listaPddMRIndicador.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaPddMRIndicador.get(listaPddMRIndicador.size() - 1).getIdIndProxy()
                    + 1;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        respuesta.setLstObjectsDTO(
                new ArrayList<Object>(pddMRIndicadorMapper.mRIndicadorEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite validar el Indicador Meta Resultado por Filtro
     *
     * @param peticion Objeto de tipo PddMRIndicadorDTO que contiene las observaciones a agregar
     * @return un objeto de tipo PddMRIndicadorDTO que contiene las informacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMRIndicadorDTO validarIndicadorMetaResultado(PddMRIndicadorDTO peticion) throws SpddExceptions {
        return pddMRIndicadorMapper.mRIndicadorEntityToDTO(pddMRIndicadorServiceRepo
                .validarIndicadorMetaResultado(peticion.getIdIndicador(), peticion.getIdMetaResultado()));
    }

    /**
     * Metodo que permite obtener el Pdd Indicador Meta Resultado
     *
     * @param peticion Objeto de tipo PddIndicadorDTO que contiene las observaciones a agregar
     * @return un objeto de tipo PddIndicadorDTO que contiene las informacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddIndicadorDTO obtenerPddIndicadorMetaResultado(PddIndicadorDTO peticion) throws SpddExceptions {
        List<PddIndicador> lista = pddIndicadorServiceRepo.obtenerPddIndicadorMetaResultado(peticion.getNombre(),
                peticion.getMagnitud(), peticion.getPeriodicidad(), peticion.getFuenteExterna(), peticion.getFuente(),
                peticion.getLineaBase(), peticion.getMagnitudLb(), peticion.getLineaBaseDesc());
        if (!lista.isEmpty()) {
            return pddIndicadorMapper.pddIndicadorEntityToDTO(lista.get(0));
        }

        return new PddIndicadorDTO();
    }

    /**
     * Metodo que permite obtener el Pdd Mr Indicador por id
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PddMRIndicadorDTO que contiene las informacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMRIndicadorDTO obtenerPddMRIndicadorPorId(Long id) throws SpddExceptions {
        return pddMRIndicadorMapper.mRIndicadorEntityToDTO(pddMRIndicadorServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite obtener todos los PotObra correspondientes a un nivel pot paginado
     *
     * @param potObraDTO Objeto de tipo PotObraDTO del NivelPot por el cual se quiere filtrar
     * @return un objeto de tipo GenericoDTO que contiene las informacion  correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPotObraPorIdNivelPotPaginado(PotObraDTO potObraDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (potObraDTO.getTamanioPagina() == null || potObraDTO.getPagina() == null) {
            potObraDTO.setPagina(0);
            potObraDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(potObraDTO.getPagina(), potObraDTO.getTamanioPagina(),
                Sort.by("codigo").ascending());
        Page<PotObra> pagePotObra = potObraServiceRepo.obtenerTodosPaginadoPorIdNivelPot(potObraDTO.getIdNivelPot(),
                pageRequest);

        List<PotObraDTO> listaPotObraDTO = potObraMapper.potObraEntitiesToDTO(pagePotObra.getContent());
        Long numeroConsecutivoSiguiente = potObraServiceRepo.consultarSiguienteConsecutivoPotObra(potObraDTO.getIdNivelPot());
        respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPotObraDTO));
        respuesta.setTotal(pagePotObra.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Pot Obra Por Pot
     *
     * @param potObraDTO objeto de tipo PotObraDTO que contiene la informacion para filtrar la consulta
     * @return objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPotObraPorPot(PotObraDTO potObraDTO) throws SpddExceptions {
        Pageable pageRequest = PageRequest.of(potObraDTO.getPagina(), potObraDTO.getTamanioPagina());
        Page<PotObra> pagePotObra = potObraServiceRepo.obtenerPotObraPorPot(potObraDTO.getIdPot(), pageRequest);
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(potObraMapper.potObraEntitiesToDTO(pagePotObra.getContent())));
        respuesta.setTotal(pagePotObra.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite buscar un pddCompromisos por el identificador
     *
     * @param id Long que representa el identificador del compromiso
     * @return un objeto tipo PddCompromisoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddCompromisoDTO consultarPddCompromisoPorId(Long id) throws SpddExceptions {
        return pddCompromisoMapper.pddCompromisoEntityToDTO(pddCompromisoServiceRepo.obtener(id));
    }

    /**
     * Metodo que permite obtener todos los elemenntos MetaProducto Por MR
     *
     * @param peticion Objeto de tipo PddMetaProductoDTO que contiene la informaciona filtrar
     * @return un objeto de tipo GenericoDTO que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosMetaProductoPorMR(PddMetaProductoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getTamanioPagina() == null || peticion.getPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = pddMetaProductoServiceRepo.obtenerTodosMetaProductos(peticion, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PddMetaProducto> listaPage = new PageImpl<>((List<PddMetaProducto>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        PddMetaProducto pddMetaProducto = pddMetaProductoServiceRepo.obtenerUltimoRegistro();
        if (pddMetaProducto != null) {
            Long numeroConsecutivoSiguiente = pddMetaProducto.getIdMetaProducto() + 1;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        respuesta.setLstObjectsDTO(
                new ArrayList<Object>(pddMetaProductoMapper.metaEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        Float ponderacionTotal = new Float(0.0);

        if (peticion.getIdMetaResultado() != null && peticion.getEsPdl() != null && peticion.getEsPdl().equals(0L)) {

            ponderacionTotal = pddMetaProductoServiceRepo.sumarPonderacionesMetaProducto(peticion.getIdMetaResultado());
        }

        if (peticion.getIdPddMrPdl() != null && peticion.getEsPdl() != null && peticion.getEsPdl().equals(1L)) {

            ponderacionTotal = pddMetaProductoServiceRepo
                    .sumarPonderacionesMetaProductoRelacionadasAPdl(peticion.getIdPddMrPdl());
        }

        ponderacionTotal = appDataUtil.formatearDecimales(ponderacionTotal, 2);

        respuesta.setTotalPonderacion(ponderacionTotal != null ? ponderacionTotal : new Float(0.0));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un meta producto por su id
     *
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @return un objeto de tipo PddMetaProductoDTO que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMetaProductoDTO obtenerMetaProductoPorId(Long idMetaProducto) throws SpddExceptions {
        return pddMetaProductoMapper.metaProductoEntityToDTO(pddMetaProductoServiceRepo.obtener(idMetaProducto));
    }

    /**
     * Metodo que permite obtener una rama de un pot por medio de un id
     *
     * @param idRamaPot Long que representa el identificador de la rama
     * @return un objeto de tipo PotRamaDTO que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotRamaDTO obtenerRamaPotPorId(Long idRamaPot) throws SpddExceptions {
        return potRamaMapper.potRamaEntityToDTO(potRamaServiceRepo.obtener(idRamaPot));
    }

    /**
     * Metodo que permite obtener los niveles de una rama de un pot
     *
     * @param idRamaPot Long que representa el identificador de la rama pot
     * @return un objeto de tipo GenericoDTO con la lista de todas los niveles de una rama de un pot
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosNivelPotPorIdRamaPot(Long idRamaPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotNivelDTO> lista = potNivelMapper
                .potNivelEntitiesToDTO(potNivelServiceRepo.obtenerPotNivelPorIdRamaPot(idRamaPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los niveles de una rama de un pot ordenados de forma descendiente
     *
     * @param idRamaPot Long que representa el identificador de la rama Pot
     * @return un objeto de tipo GenericoDTO con la lista de todas los niveles de una rama de un pot
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosNivelPotPorIdRamaPotDesc(Long idRamaPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotNivelDTO> lista = potNivelMapper
                .potNivelEntitiesToDTO(potNivelServiceRepo.obtenerPotNivelPorIdRamaPotDesc(idRamaPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los sub-niveles de una nivel de un pot ordenados de forma descendiente
     *
     * @param idNivelPot Long que representa el identificador del nivel
     * @return un objeto de tipo GenericoDTO con la lista de todos los sub-niveles de un nivel de un pot
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosNivelPotPorIdNivel(Long idNivelPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotNivelDTO> lista = potNivelMapper
                .potNivelEntitiesToDTO(potNivelServiceRepo.obtenerPotNivelPorIdNivelPadre(idNivelPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los sub-niveles de una nivel de un pot ordenados de forma descendiente
     *
     * @param idNivelPot Long que representa el identificador del nivel
     * @return un objeto de tipo GenericoDTO con la lista de todos los sub-niveles de un nivel de un pot
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosNivelPotPorIdNivelDesc(Long idNivelPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotNivelDTO> lista = potNivelMapper
                .potNivelEntitiesToDTO(potNivelServiceRepo.obtenerPotNivelPorIdNivelPadreDesc(idNivelPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Indicadores Meta Producto
     *
     * @param peticion Objeto de tipo PddMpIndicadorDTO que contiene la informaciona filtrar
     * @return un objeto de tipo GenericoDTO que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarIndicadoresMetaProducto(PddMpIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = pddMpIndicadorServiceRepo.obtenerTodosAsociadosAMetaProductoFiltrado(peticion,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PddMpIndicador> listaPage = new PageImpl<>((List<PddMpIndicador>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        PddMpIndicador pddMpIndicador = pddMpIndicadorServiceRepo.obtenerUltimoRegistro();
        if (pddMpIndicador != null) {
            Long numeroConsecutivoSiguiente = pddMpIndicador.getIdMetaProdInd() + 1L;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        respuesta.setLstObjectsDTO(
                new ArrayList<>(pddMpIndicadorMapper.mpIndicadorEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        Float ponderacionTotal = pddMpIndicadorServiceRepo.sumarPonderacionesMpIndicador(peticion.getIdMetaProducto());
        ponderacionTotal = appDataUtil.formatearDecimales(ponderacionTotal, 2);
        respuesta.setTotalPonderacion(ponderacionTotal != null ? ponderacionTotal : new Float(0.0));
        return respuesta;

    }

    /**
     * Metodo que permite validar Meta Producto Indicador
     *
     * @param peticion Objeto de tipo PddMpIndicadorDTO que contiene la informaciona filtrar
     * @return un objeto de tipo PddMpIndicadorDTO que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMpIndicadorDTO validarMetaProductoIndicador(PddMpIndicadorDTO peticion) throws SpddExceptions {

        return pddMpIndicadorMapper.mpIndicadorEntityToDTO(pddMpIndicadorServiceRepo
                .validarMetaProductoIndicador(peticion.getIdMetaProducto(), peticion.getIdIndicador()));
    }

    /**
     * Metodo que permite obtener IndicadorMetaProducto Por su identificador
     *
     * @param idIndicadorMp Long que representa el identificador del IndicadorMetaProducto
     * @return un objeto de tipo PddMpIndicadorDTO que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMpIndicadorDTO obtenerIndicadorMetaProductoPorId(Long idIndicadorMp) throws SpddExceptions {
        return pddMpIndicadorMapper.mpIndicadorEntityToDTO(pddMpIndicadorServiceRepo.obtener(idIndicadorMp));

    }

    /**
     * Metodo que permite obtener un PddNivelAtributoDTO por el identificador
     *
     * @param idAtributo Long que representa el identificador del PddNivelAtributoDTO
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelAtributoDTO consultarPddNivelAtributoPorId(Long idAtributo) throws SpddExceptions {
        return pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(pddNivelAtributoServiceRepo.obtener(idAtributo));
    }

    /**
     * Metodo que permite obtener un PotObra por medio de su codigo y id nivel
     *
     * @param codigo     Long que representa el codigo pro el cual se va a buscar
     * @param idNivelPot Long que representa el identificador del nivel por el cual se va a buscar
     * @return un objeto de tipo PotObra con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotObraDTO consultarPotObraPorCodigoYIdNivelPot(Long codigo, Long idNivelPot) throws SpddExceptions {
        PotObra potObra = potObraServiceRepo.obtenerPorCodigoYIdNivelPot(codigo, idNivelPot);
        return potObra != null ? potObraMapper.potObraEntityToDTO(potObra) : new PotObraDTO();
    }

    /**
     * Metodo que permite obtener una PotObra por medio del identificador
     *
     * @param idPotObra Long que representa el identificador de la PotObra
     * @return un objeto de tipo PotObraDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotObraDTO consultarPotObraPorId(Long idPotObra) throws SpddExceptions {
        return potObraMapper.potObraEntityToDTO(potObraServiceRepo.obtener(idPotObra));
    }

    /**
     * Metodo que pemite obtener todos los PotObraEntidad por medio del potObra
     *
     * @param idPotObra Long que representa el identificador del PotObra por el cual se va a buscar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPotObraEntidadPorIdPotObra(Long idPotObra) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotObraEntidadDTO> listaPotObraEntidadDTO = potObraEntidadMapper
                .potObraEntidadEntitiesToDTO(potObraEntidadServiceRepo.obtenerTodosPorIdPotObra(idPotObra));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPotObraEntidadDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener el PotObraEntidad correspondiente a la entidad y PotObra indicados
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param idPotObra     Long que representa el identificador de la potObra
     * @return un objeto de tipo PotObraEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotObraEntidadDTO obtenerPotObraEntidadPorCodigoEntidadYIdPotObra(String codigoEntidad, Long idPotObra)
            throws SpddExceptions {
        PotObraEntidad potObraEntidad = potObraEntidadServiceRepo.obtenerPotCodigoEntidadYIdPotObra(codigoEntidad,
                idPotObra);
        return potObraEntidad != null ? potObraEntidadMapper.potObraEntidadEntityToDTO(potObraEntidad)
                : new PotObraEntidadDTO();
    }

    /**
     * Metodo que pemite obtener todos los PotIntrumento filtrados y paginados
     *
     * @param potInstrumentoDTO Objeto de tipo PotInstrumentoDTO con la informacion para filtar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPotInstrumentoFiltrado(PotInstrumentoDTO potInstrumentoDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (potInstrumentoDTO.getPagina() == null || potInstrumentoDTO.getTamanioPagina() == null) {
            potInstrumentoDTO.setPagina(0);
            potInstrumentoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(potInstrumentoDTO.getPagina(), potInstrumentoDTO.getTamanioPagina());
        FiltroDTO filtro = potInstrumentoServiceRepo.obtenerTodosFiltrado(potInstrumentoDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PotInstrumento> listaPage = new PageImpl<>((List<PotInstrumento>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(potInstrumentoMapper.potInstrumentoEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener el PotInstrumento por el identificador
     *
     * @param idPotInstrumento Long que representa el identificador del potInstrumento
     * @return un objeto de tipo PotInstrumnetoDTO con la informacin correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotInstrumentoDTO consultarPotInstrumentoPorId(Long idPotInstrumento) throws SpddExceptions {
        return potInstrumentoMapper.potInstrumentoEntityToDTO(potInstrumentoServiceRepo.obtener(idPotInstrumento));
    }

    /**
     * Metodo que permite obtener un PotInstrumento por el codigo y por identificador del pot
     *
     * @param codigo Long que representa el codigo del PotInstrumento
     * @param idPot  Long que representa el identificador del pot
     * @return un objeto de tipo PotInstrumento con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotInstrumentoDTO consultarPotInstrumentoPorCodigoYIdPot(Long codigo, Long idPot) throws SpddExceptions {
        PotInstrumento potInstrumento = potInstrumentoServiceRepo.obtenerPorCodigoYIdPot(codigo, idPot);
        return potInstrumento != null ? potInstrumentoMapper.potInstrumentoEntityToDTO(potInstrumento)
                : new PotInstrumentoDTO();
    }

    /**
     * Metodo que permite obtener todos los PdlNivelAtributo de un nivel en especifico en orden ascendente
     *
     * @param pdlNivelAtributoDTO Objeto de tipo PdlNivelAtributoDTO con la informacion para filtar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPdlNivelAtributoPorIdPdlNivelPaginado(PdlNivelAtributoDTO pdlNivelAtributoDTO)
            throws SpddExceptions {
        if (pdlNivelAtributoDTO.getTamanioPagina() == null || pdlNivelAtributoDTO.getPagina() == null) {
            pdlNivelAtributoDTO.setPagina(0);
            pdlNivelAtributoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(pdlNivelAtributoDTO.getPagina(), pdlNivelAtributoDTO.getTamanioPagina(),
                Sort.by("numero").ascending());
        Page<PdlNivelAtributo> pagePdlNivelAtributo = pdlNivelAtributoServiceRepo
                .obtenerTodosPorIdPdlNivelAtributoPaginado(pdlNivelAtributoDTO.getIdPdlNivel(), pageRequest);

        GenericoDTO respuesta = new GenericoDTO();
        List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTO = pdlNivelAtributoMapper
                .nivelAtributoEntitiesToDTO(pagePdlNivelAtributo.getContent());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPdlNivelAtributoDTO));
        respuesta.setTotal(pagePdlNivelAtributo.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PdlNivelAtributo que corresponden al nivel atributo padre
     *
     * @param pdlNivelAtributoDTO Objeto de tipo PdlNivelAtributoDTO con la informacion para filtar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPdlNivelAtributoPorIdAtributoPadre(PdlNivelAtributoDTO pdlNivelAtributoDTO)
            throws SpddExceptions {
        if (pdlNivelAtributoDTO.getTamanioPagina() == null || pdlNivelAtributoDTO.getPagina() == null) {
            pdlNivelAtributoDTO.setPagina(0);
            pdlNivelAtributoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(pdlNivelAtributoDTO.getPagina(), pdlNivelAtributoDTO.getTamanioPagina(),
                Sort.by("numero").ascending());
        Page<PdlNivelAtributo> pagePdlNivelAtributo = pdlNivelAtributoServiceRepo
                .obtenerTodosPorIdAtributoPadrePaginado(pdlNivelAtributoDTO.getIdAtributoPadre(), pageRequest);

        GenericoDTO respuesta = new GenericoDTO();
        List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTO = pdlNivelAtributoMapper
                .nivelAtributoEntitiesToDTO(pagePdlNivelAtributo.getContent());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPdlNivelAtributoDTO));
        respuesta.setTotal(pagePdlNivelAtributo.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obetner un PdlNivelAtributo por medio de la denominacion y del identificador del nivel al que esta relacionado
     *
     * @param denominacion String que representa la denominacion del nivel atributo
     * @param idPdlNivel   Long que representa el identificador del pdlNivel al que esta asociado el atributo nivel
     * @return un objeto de tipo PdlNivelAtributo con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PdlNivelAtributoDTO consultarPdlNivelAtributoPorDenominacionYIdPdlNivel(String denominacion, Long idPdlNivel)
            throws SpddExceptions {
        PdlNivelAtributo pdlNivelAtributoAux = pdlNivelAtributoServiceRepo
                .obtenerPorDenominacionYIdPdlNivel(denominacion, idPdlNivel);
        return pdlNivelAtributoAux != null ? pdlNivelAtributoMapper.pdlNivelAtributoEntityToDTO(pdlNivelAtributoAux)
                : new PdlNivelAtributoDTO();
    }

    /**
     * Metodo que permite obtener entidades meta producto por id
     *
     * @param idMpEntidad Long que representa el identificador de la entidad meta producto
     * @return un objeto de tipo PddMpEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMpEntidadDTO obtenerMpEntidadPorId(Long idMpEntidad) throws SpddExceptions {
        return pddMpEntidadMapper.mPEntidadEntityToDTO(pddMpEntidadServiceRepo.obtener(idMpEntidad));
    }

    /**
     * Metodo que permite obtener todas Mp Entidades
     *
     * @param peticion Objeto de tipo PddMpEntidadDTO que contiene la informaciona filtrar
     * @return un objeto de tipo GenericoDTO que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodasMpEntidades(PddMpEntidadDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        respuesta.setLstObjectsDTO(new ArrayList<>(pddMpEntidadMapper.mPEntitiesToDTO(
                pddMpEntidadServiceRepo.obtenerTodasMpEntidadPorMetaProducto(peticion.getIdMetaProducto()))));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas Mp Entidades por Meta producto
     *
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @return una Lista de tipo PddMpEntidad que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PddMpEntidad> obtenerTodasMpEntidadesConId(Long idMetaProducto) throws SpddExceptions {
        return pddMpEntidadServiceRepo.obtenerTodasMpEntidadPorMetaProducto(idMetaProducto);
    }

    /**
     * Metodo que obtiene todos los Mp Entidades Por Id Meta Producto
     *
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @return una Lista de tipo PddMpEntidad que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PddMpEntidadDTO> obtenerTodasMpEntidadesPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        return pddMpEntidadMapper
                .mPEntitiesToDTO(pddMpEntidadServiceRepo.obtenerTodasMpEntidadPorMetaProducto(idMetaProducto));
    }

    /**
     * Metodo que permite valdiar el Mp Entidad por Meta Producto y Entidad
     *
     * @param codigoEntidad  String que identifica a la entidad
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @return un objeto de tipo PddMpEntidadDTO que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMpEntidadDTO validarMpEntidadPorMetaProductoYEntidad(String codigoEntidad, Long idMetaProducto)
            throws SpddExceptions {

        PddMpEntidad entidad = pddMpEntidadServiceRepo.validarMpEntidadPorMetaProductoYEntidad(codigoEntidad,
                idMetaProducto);

        return entidad != null ? pddMpEntidadMapper.mPEntidadEntityToDTO(entidad) : new PddMpEntidadDTO();
    }

    /**
     * Metodo que permite validar si hay solo una Mp techo haciendo Unicidad
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param vigencia         String que representa la Vigencia
     * @return un objeto de tipo PddTechoHaciendaDTO que contiene las informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddTechoHaciendaDTO validarMpTechoHaciendaUnicidad(Long idPlanDesarrollo, String codigoEntidad,
                                                              String vigencia) throws SpddExceptions {

        PddTechoHacienda techoHacienda = pddTechoHaciendaRepo
                .validarTechoHaciendaPorPddEntidadYVigencia(idPlanDesarrollo, codigoEntidad, vigencia);

        return techoHacienda != null ? pddTechoHaciendaMapper.pddTechoHaciendaEntityToDTO(techoHacienda)
                : new PddTechoHaciendaDTO();
    }

    /**
     * Metodo que permite construir el arbor con toda la informacion de los
     * componentes de niveles que estan desbalanceados.
     *
     * @param idPlanDesarrollo Long que representa el identificador al cual se le van a buscar todos los componentes de
     *                         niveles desbalanceados
     * @return un objeto de tipo ArbolCompromisoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ArbolCompromisoDTO consultarNivelesComponentesDesbalanceados(Long idPlanDesarrollo) throws SpddExceptions {
        Map<String, List<Object>> mapa = new HashMap<>();
        ArbolCompromisoDTO respuesta = new ArbolCompromisoDTO();

        StringBuilder cadenaAux = new StringBuilder();
        String separador = "";

        List<PddNivelDTO> listaPddNivelDTOAux = pddNivelMapper
                .pddNivelEntitiesToDTO(pddNivelServiceRepo.obtenerPorIdPlanDesarrollo(idPlanDesarrollo));

        // cantidad de niveles que existen despues del ultimo nivel o proyecto
        // estrategico (metaResultado,MetaProducto,MpIndicador y MpIndicadorEntidad)
        int cantidadNivelesDespuesDeProyectoEstrategico = 4;

        int cantidadNivelesDeEstructructaraBasicaPDD = listaPddNivelDTOAux.size();

        // Cantidad total de niveles, los del pdd mas los que hay despues del ultimo
        // nivel
        int cantidadTotalDeNivelesDeEstructura = cantidadNivelesDeEstructructaraBasicaPDD
                + cantidadNivelesDespuesDeProyectoEstrategico;

        for (int i = 1; i <= cantidadTotalDeNivelesDeEstructura; i++) {
            cadenaAux.append(String.format("%s%d", separador, i));
            separador = ",";
        }
        String sinNivelesGeneral = cadenaAux.toString();

        // ---------------------PddNivelDTO------------------//
        List<PddNivelDTO> listaPddNivelDTODesbalanceados = new ArrayList<PddNivelDTO>();
        List<PddNivelDTO> listaPddNivelDTO = pddNivelMapper.pddNivelEntitiesToDTO(
                pddNivelServiceRepo.obtenerPddNivelDesbalanceadosPorNivelYIdPlanDesarrollo(1L, idPlanDesarrollo));

        List<PddNivelDTO> listaPddNivelDTOFinal = new ArrayList<>();

        for (PddNivelDTO pddNivelDTOTemp : listaPddNivelDTO) {
            numeroDeNivelFaltantePDD = -1L;

            recorrerComponentesDeEstructuraPdd(pddNivelDTOTemp, (long) cantidadNivelesDeEstructructaraBasicaPDD);

            setNivelesFaltantesAComponentesPDD(pddNivelDTOTemp, sinNivelesGeneral, cantidadTotalDeNivelesDeEstructura);

            validarTodosComponentesHijosSinPonderacionPDD(pddNivelDTOTemp);

            List<PddNivelAtributoDTO> listaPddNivelAtributoDTO = pddNivelAtributoMapper
                    .nivelAtributoEntitiesToDTO(pddNivelAtributoServiceRepo.obtenerTodosPorIdPddNivel(pddNivelDTOTemp.getIdPddNivel(), null));
            pddNivelDTOTemp.setSumPond(listaPddNivelAtributoDTO.stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add));
            if (pddNivelDTOTemp.getSumPond().compareTo(new BigDecimal(100)) != 0) {
                listaPddNivelDTOFinal.add(pddNivelDTOTemp);
            }
        }

        listaPddNivelDTODesbalanceados.addAll(listaPddNivelDTOFinal);

        // ---------------------PddNivelAtributoDTO------------------//
        List<PddNivelAtributoDTO> listaPddNivelAtributoDTODesbalanceados = new ArrayList<PddNivelAtributoDTO>();
        List<PddNivelAtributoDTO> listaPddNivelAtributoDTO = pddNivelAtributoMapper
                .nivelAtributoEntitiesToDTO(pddNivelAtributoServiceRepo.obtenerTodosDesbalanceados(idPlanDesarrollo));
        List<PddNivelAtributoDTO> listaPddNivelAtributoDTOFinal = new ArrayList<>();
        for (PddNivelAtributoDTO pddNivelAtributoDTOTemp : listaPddNivelAtributoDTO) {
            numeroDeNivelFaltantePDD = -1L;
            recorrerComponentesDeEstructuraPdd(pddNivelAtributoDTOTemp,
                    (long) cantidadNivelesDeEstructructaraBasicaPDD);

            setNivelesFaltantesAComponentesPDD(pddNivelAtributoDTOTemp, sinNivelesGeneral,
                    cantidadTotalDeNivelesDeEstructura);

            validarTodosComponentesHijosSinPonderacionPDD(pddNivelAtributoDTOTemp);

            pddNivelAtributoDTOTemp.setSumPond(sumatoriaNivelesHijosPddAtributo(pddNivelAtributoDTOTemp));
            if (pddNivelAtributoDTOTemp.getSumPond().compareTo(new BigDecimal(100)) != 0) {
                listaPddNivelAtributoDTOFinal.add(pddNivelAtributoDTOTemp);
            }
        }
        listaPddNivelAtributoDTODesbalanceados.addAll(listaPddNivelAtributoDTOFinal);

        // ---------------------PddMetaResultadoDTO------------------//
        List<PddMetaResultadoDTO> listaPddMetaResultadoDTODesbalanceados = new ArrayList<PddMetaResultadoDTO>();
        List<PddMetaResultadoDTO> listaPddMetaResultadoDTO = pddMetaResultadoMapper.pddMetaResultadoEntitiesToDTO(
                pddMetaResultadoServiceRepo.obtenerTodosDesbalanceados(idPlanDesarrollo));

        List<PddMetaResultadoDTO> listaPddMetaResultadoDTOFinal = new ArrayList<>();

        for (PddMetaResultadoDTO pddMetaResultadoDTOTemp : listaPddMetaResultadoDTO) {
            recorrerComponentesDeEstructuraPdd(pddMetaResultadoDTOTemp,
                    new Long(cantidadNivelesDeEstructructaraBasicaPDD));

            setNivelesFaltantesAComponentesPDD(pddMetaResultadoDTOTemp, sinNivelesGeneral,
                    cantidadTotalDeNivelesDeEstructura);

            validarTodosComponentesHijosSinPonderacionPDD(pddMetaResultadoDTOTemp);

            List<PddMetaProductoDTO> listaDTO = pddMetaProductoMapper.metaEntitiesToDTO(
                    pddMetaProductoServiceRepo.obtenerTodosPddMetaProductoPorIdMetaResultado(pddMetaResultadoDTOTemp.getIdMetaResultado()));
            pddMetaResultadoDTOTemp.setSumPond(listaDTO.stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add));
            if (pddMetaResultadoDTOTemp.getSumPond().compareTo(new BigDecimal(0)) > 0
                    && pddMetaResultadoDTOTemp.getSumPond().compareTo(new BigDecimal(100)) != 0) {
                listaPddMetaResultadoDTOFinal.add(pddMetaResultadoDTOTemp);
            }

        }
        listaPddMetaResultadoDTODesbalanceados.addAll(listaPddMetaResultadoDTOFinal);

        // ---------------------PddMetaProductoDTO------------------//
        List<PddMetaProductoDTO> listaPddMetaProductoDTODesbalanceados = new ArrayList<PddMetaProductoDTO>();
        List<PddMetaProductoDTO> listaPddMetaProductoDTO = pddMetaProductoMapper
                .metaEntitiesToDTO(pddMetaProductoServiceRepo.obtenerTodosDesbalanceados(idPlanDesarrollo));
        List<PddMetaProductoDTO> listaPddMetaProductoDTOFinal = new ArrayList<>();
        for (PddMetaProductoDTO pddMetaProductoDTOTemp : listaPddMetaProductoDTO) {
            numeroDeNivelFaltantePDD = -1L;
            recorrerComponentesDeEstructuraPdd(pddMetaProductoDTOTemp,
                    new Long(cantidadNivelesDeEstructructaraBasicaPDD));

            setNivelesFaltantesAComponentesPDD(pddMetaProductoDTOTemp, sinNivelesGeneral,
                    cantidadTotalDeNivelesDeEstructura);

            validarTodosComponentesHijosSinPonderacionPDD(pddMetaProductoDTOTemp);

            List<PddMpIndicadorDTO> lista = pddMpIndicadorMapper
                    .mpIndicadorEntitiesToDTO(
                            pddMpIndicadorServiceRepo.obtenerTodosPorIdMetaProducto(pddMetaProductoDTOTemp.getIdMetaProducto()));
            pddMetaProductoDTOTemp.setSumPond(lista.stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add));
            if (pddMetaProductoDTOTemp.getSumPond().compareTo(new BigDecimal(0)) > 0
                    && pddMetaProductoDTOTemp.getSumPond().compareTo(new BigDecimal(100)) != 0) {
                listaPddMetaProductoDTOFinal.add(pddMetaProductoDTOTemp);
            }
        }
        listaPddMetaProductoDTODesbalanceados.addAll(listaPddMetaProductoDTOFinal);

        // ---------------------PddMpIndicadorDTO------------------//
        List<PddMpIndicadorDTO> listaPddMpIndicadorDTODesbalanceados = new ArrayList<PddMpIndicadorDTO>();
        List<PddMpIndicadorDTO> listaPddMpIndicadorDTO = pddMpIndicadorMapper
                .mpIndicadorEntitiesToDTO(pddMpIndicadorServiceRepo.obtenerTodosDesbalanceados(idPlanDesarrollo));
        List<PddMpIndicadorDTO> listaPddMpIndicadorDTOFinal = new ArrayList<>();
        ReglaNegocioLs reglaLsAgregacionIndicador = reglaNegocioLsServiceRepo.obtenerPorLlave(NHSPDDConstantes.REGLA_LS_MP_INDICADOR_AGREGACION_AGREGA);
        for (PddMpIndicadorDTO pddMpIndicadorDTOTemp : listaPddMpIndicadorDTO) {
            numeroDeNivelFaltantePDD = -1L;
            recorrerComponentesDeEstructuraPdd(pddMpIndicadorDTOTemp,
                    new Long(cantidadNivelesDeEstructructaraBasicaPDD));

            setNivelesFaltantesAComponentesPDD(pddMpIndicadorDTOTemp, sinNivelesGeneral,
                    cantidadTotalDeNivelesDeEstructura);

            validarTodosComponentesHijosSinPonderacionPDD(pddMpIndicadorDTOTemp);

            boolean esAgrega = pddMpIndicadorDTOTemp.getIdLsAgregacionMpIndicador().equals(reglaLsAgregacionIndicador.getValor().getIdArgumento());

            List<PddMpIndicadorEntidadDTO> entidades = consultarMpIndicadorEntidadPorMetaProdInd(pddMpIndicadorDTOTemp.getIdMetaProdInd());
            BigDecimal sumatoriaIndicadorEntidad = entidades.stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            if (esAgrega) {
                BigDecimal sumatoriaIndicadorEntidadRedondeo = sumatoriaIndicadorEntidad.setScale(1, RoundingMode.HALF_UP);
                if(sumatoriaIndicadorEntidadRedondeo.compareTo(new BigDecimal(100))==0){
                    pddMpIndicadorDTOTemp.setSumPond(new BigDecimal(100));
                }
            }else{
                pddMpIndicadorDTOTemp.setSumPond(sumatoriaIndicadorEntidad);
            }
            if (pddMpIndicadorDTOTemp.getSumPond().compareTo(new BigDecimal(100)) != 0) {
                listaPddMpIndicadorDTOFinal.add(pddMpIndicadorDTOTemp);
            }
        }
        listaPddMpIndicadorDTODesbalanceados.addAll(listaPddMpIndicadorDTOFinal);

        mapa.put(PddNivel.class.getSimpleName(), new ArrayList<>(listaPddNivelDTODesbalanceados));
        mapa.put(PddNivelAtributo.class.getSimpleName(), new ArrayList<>(listaPddNivelAtributoDTODesbalanceados));
        mapa.put(PddMetaResultado.class.getSimpleName(), new ArrayList<>(listaPddMetaResultadoDTODesbalanceados));
        mapa.put(PddMetaProducto.class.getSimpleName(), new ArrayList<>(listaPddMetaProductoDTODesbalanceados));
        mapa.put(PddMpIndicador.class.getSimpleName(), new ArrayList<>(listaPddMpIndicadorDTODesbalanceados));

        respuesta.setMapObjetos(mapa);
        return respuesta;
    }

    private Long numeroDeNivelFaltantePDD = -1L;

    /**
     * Metodo que permite realizar el recorrido de la estructura de los
     * NivelAtributo de un PDD para determinar cuales niveles son los que le hacen
     * falta a cada uno.
     *
     * @param pddNivelAtributo objeto de tipo PddNivelAtributo que se quiere
     *                         recorrer
     */
//	private void recorrerComponentesDeEstructuraPdd(PddNivelAtributoDTO pddNivelAtributo) {
//		List<PddNivelAtributoDTO> hijos = new ArrayList<PddNivelAtributoDTO>();
//
//		/*
//		 * Se valida que si el recorrido llego hasta un componente de ultimo nivel, si
//		 * es asi significa que tiene todos los niveles y por eso se asigna a la
//		 * variable "numeroDeNivelFaltante" el valor de ultimo nivel mas uno para
//		 * validarlo en la condicion de niveles faltantes
//		 */
//		if (pddNivelAtributo.getProyectoEstrategico().equals(1L)) {
//			numeroDeNivelFaltantePDD = pddNivelAtributo.getCodigoPddNivel() + 1;
//			return;
//		} else {
//			List<PddNivelAtributo> h = pddNivelAtributoServiceRepo
//					.obtenerTodosPorIAtributoPadre(pddNivelAtributo.getIdAtributo());
//			hijos = pddNivelAtributoMapper.nivelAtributoEntitiesToDTO(h);
//
//			if (hijos.isEmpty() && pddNivelAtributo.getCodigoPddNivel() > numeroDeNivelFaltantePDD) {
//				numeroDeNivelFaltantePDD = pddNivelAtributo.getCodigoPddNivel() + 1L;
//			}
//		}
//
//		boolean esTodosComponentesHijosSinPonderacion = true;
//
//		for (PddNivelAtributoDTO pddNivelAtributoDTOAux : hijos) {
//			recorrerComponentesDeEstructuraPdd(pddNivelAtributoDTOAux);
//			esTodosComponentesHijosSinPonderacion = esTodosComponentesHijosSinPonderacion
//					&& pddNivelAtributoDTOAux.getPonderacion() == null;
//		}
//
//		pddNivelAtributo.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
//	}

    /**
     * Metodo que permite realizar el recorrido de la estructura de los NivelAtributo de un PDD para determinar cuales
     * niveles son los que le hacen falta a cada uno.
     *
     * @param obj             objeto que se quiere regorrer
     * @param cantidadNiveles Long que representa la cantidad de niveles de la estructura basica en un pdd (sin MR,MP,
     *                        MpIndicador y MpIndicadorEntidad)
     */
    private void recorrerComponentesDeEstructuraPdd(Object obj, Long cantidadNiveles) {
        List<Object> hijos = new ArrayList<>();

        if (obj instanceof PddMpIndicadorEntidadDTO) {
            numeroDeNivelFaltantePDD = cantidadNiveles + 5L;
            return;
        }

        if (obj instanceof PddNivelDTO) {
            Long nivelPddNivel = 0L;

            PddNivelDTO pddNivelAux = (PddNivelDTO) obj;

            List<PddNivelAtributo> h = pddNivelAtributoServiceRepo
                    .obtenerTodosPorIdPddNivel(pddNivelAux.getIdPddNivel(), null);
            hijos = new ArrayList<>(pddNivelAtributoMapper.nivelAtributoEntitiesToDTO(h));

            if (hijos.isEmpty() && nivelPddNivel > numeroDeNivelFaltantePDD) {
                numeroDeNivelFaltantePDD = nivelPddNivel + 1L;
            }

        } else if (obj instanceof PddNivelAtributoDTO) {
            PddNivelAtributoDTO pddNivelAtributoDTOAux = (PddNivelAtributoDTO) obj;

            if (pddNivelAtributoDTOAux.getProyectoEstrategico().equals(0L)) {

                List<PddNivelAtributo> h = pddNivelAtributoServiceRepo
                        .obtenerTodosPorIAtributoPadre(pddNivelAtributoDTOAux.getIdAtributo(), null);
                hijos = new ArrayList<>(pddNivelAtributoMapper.nivelAtributoEntitiesToDTO(h));

                if (hijos.isEmpty() && pddNivelAtributoDTOAux.getCodigoPddNivel() > numeroDeNivelFaltantePDD) {
                    numeroDeNivelFaltantePDD = pddNivelAtributoDTOAux.getCodigoPddNivel() + 1L;
                }
            } else {
                List<PddMetaResultado> h = pddMetaResultadoServiceRepo
                        .obtenerTodosPorIdProyectoEstrategico(pddNivelAtributoDTOAux.getIdAtributo());
                hijos = new ArrayList<>(pddMetaResultadoMapper.pddMetaResultadoEntitiesToDTO(h));

                if (hijos.isEmpty() && pddNivelAtributoDTOAux.getCodigoPddNivel() > numeroDeNivelFaltantePDD) {
                    numeroDeNivelFaltantePDD = pddNivelAtributoDTOAux.getCodigoPddNivel() + 1L;
                }
            }
        } else if (obj instanceof PddMetaResultadoDTO) {
            Long nivelMetaResultado = cantidadNiveles + 1L;

            PddMetaResultadoDTO pddMetaResultadoDTOAux = (PddMetaResultadoDTO) obj;

            List<PddMetaProducto> h = pddMetaProductoServiceRepo
                    .obtenerTodosPorIdMetaResultadoParaFuncionBalanceo(pddMetaResultadoDTOAux.getIdMetaResultado());

            hijos = new ArrayList<>(pddMetaProductoMapper.metaEntitiesToDTO(h));

            if (hijos.isEmpty() && nivelMetaResultado > numeroDeNivelFaltantePDD) {
                numeroDeNivelFaltantePDD = nivelMetaResultado + 1L;
            }

        } else if (obj instanceof PddMetaProductoDTO) {
            Long nivelMetaProducto = cantidadNiveles + 2L;

            PddMetaProductoDTO pddMetaProductoDTOAux = (PddMetaProductoDTO) obj;

            List<PddMpIndicador> h = pddMpIndicadorServiceRepo
                    .obtenerTodosPorIdMetaProducto(pddMetaProductoDTOAux.getIdMetaProducto());
            hijos = new ArrayList<>(pddMpIndicadorMapper.mpIndicadorEntitiesToDTO(h));

            if (hijos.isEmpty() && nivelMetaProducto > numeroDeNivelFaltantePDD) {
                numeroDeNivelFaltantePDD = nivelMetaProducto + 1L;
            }
        } else if (obj instanceof PddMpIndicadorDTO) {
            Long nivelMpIndicador = cantidadNiveles + 3L;

            PddMpIndicadorDTO pddMpIndicadorDTOAux = (PddMpIndicadorDTO) obj;

            List<PddMpIndicadorEntidad> h = pddMpIndicadorEntidadServiceRepo
                    .obtenerTodosAsociadosAMPIndicador(pddMpIndicadorDTOAux.getIdMetaProdInd());
            hijos = new ArrayList<Object>(pddMpIndicadorEntidadMapper.indicadorEntidadEntitiesToDTO(h));

            if (hijos.isEmpty() && nivelMpIndicador > numeroDeNivelFaltantePDD) {
                numeroDeNivelFaltantePDD = nivelMpIndicador + 1L;
            }
        }

        for (Object objAux : hijos) {
            recorrerComponentesDeEstructuraPdd(objAux, cantidadNiveles);
        }
    }

    /**
     * Metodo que permite validar si todos los componentes hijos estan sin ponderacion
     *
     * @param obj objeto que se desea validar.
     */
    private void validarTodosComponentesHijosSinPonderacionPDD(Object obj) {
        Boolean esTodosComponentesHijosSinPonderacion = true;

        if (obj instanceof PddNivelDTO) {
            PddNivelDTO pddNivelTemp = (PddNivelDTO) obj;
            List<PddNivelAtributo> h = pddNivelAtributoServiceRepo
                    .obtenerTodosPorIdPddNivel(pddNivelTemp.getIdPddNivel(), null);
            List<PddNivelAtributoDTO> hijos = pddNivelAtributoMapper.nivelAtributoEntitiesToDTO(h);

            for (PddNivelAtributoDTO pddNivelAtributoDTOAux : hijos) {
                if (pddNivelAtributoDTOAux.getPonderacion() != null) {
                    esTodosComponentesHijosSinPonderacion = false;
                    break;
                }
            }

            pddNivelTemp.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
        } else if (obj instanceof PddNivelAtributoDTO) {
            PddNivelAtributoDTO pddNivelAtributoDTOTemp = (PddNivelAtributoDTO) obj;

            if (pddNivelAtributoDTOTemp.getProyectoEstrategico().equals(0L)) {
                List<PddNivelAtributoDTO> hijosPddNivelAtributoDTO = pddNivelAtributoMapper
                        .nivelAtributoEntitiesToDTO(pddNivelAtributoServiceRepo
                                .obtenerTodosPorIAtributoPadre(pddNivelAtributoDTOTemp.getIdAtributo(), null));

                for (PddNivelAtributoDTO pddNivelAtributoDTOHijoTemp : hijosPddNivelAtributoDTO) {
                    if (pddNivelAtributoDTOHijoTemp.getPonderacion() != null) {
                        esTodosComponentesHijosSinPonderacion = false;
                        break;
                    }
                }
            } else {
                List<PddMetaResultadoDTO> hijosMetasResultados = pddMetaResultadoMapper
                        .pddMetaResultadoEntitiesToDTO(pddMetaResultadoServiceRepo
                                .obtenerTodosPorIdProyectoEstrategico(pddNivelAtributoDTOTemp.getIdAtributo()));

                for (PddMetaResultadoDTO pddMetaResultadoDTOHijoTemp : hijosMetasResultados) {
                    if (pddMetaResultadoDTOHijoTemp.getPonderacion() != null) {
                        esTodosComponentesHijosSinPonderacion = false;
                        break;
                    }
                }
            }

            pddNivelAtributoDTOTemp.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
        } else if (obj instanceof PddMetaResultadoDTO) {
            PddMetaResultadoDTO pddMetaResultadoDTOTemp = (PddMetaResultadoDTO) obj;

            List<PddMetaProductoDTO> hijosMetaProductos = pddMetaProductoMapper
                    .metaEntitiesToDTO(pddMetaProductoServiceRepo.obtenerTodosPorIdMetaResultadoParaFuncionBalanceo(
                            pddMetaResultadoDTOTemp.getIdMetaResultado()));

            for (PddMetaProductoDTO pddMetaProductoDTOTemp : hijosMetaProductos) {
                if (pddMetaProductoDTOTemp.getPonderacion() != null) {
                    esTodosComponentesHijosSinPonderacion = false;
                    break;
                }
            }

            pddMetaResultadoDTOTemp.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);

        } else if (obj instanceof PddMetaProductoDTO) {
            PddMetaProductoDTO pddMetaProductoDTOTemp = (PddMetaProductoDTO) obj;

            List<PddMpIndicadorDTO> hijosMpIndicador = pddMpIndicadorMapper
                    .mpIndicadorEntitiesToDTO(pddMpIndicadorServiceRepo
                            .obtenerTodosPorIdMetaProducto(pddMetaProductoDTOTemp.getIdMetaProducto()));

            for (PddMpIndicadorDTO pddMpIndicadorDTOTemp : hijosMpIndicador) {
                if (pddMpIndicadorDTOTemp.getPonderacionMpIndicador() != null) {
                    esTodosComponentesHijosSinPonderacion = false;
                }
            }

            pddMetaProductoDTOTemp.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
        } else if (obj instanceof PddMpIndicadorDTO) {
            PddMpIndicadorDTO pddMpIndicadorDTOTemp = (PddMpIndicadorDTO) obj;

            List<PddMpIndicadorEntidadDTO> hijosMpIndicadorEntidad = pddMpIndicadorEntidadMapper
                    .indicadorEntidadEntitiesToDTO(pddMpIndicadorEntidadServiceRepo
                            .obtenerTodosAsociadosAMPIndicador(pddMpIndicadorDTOTemp.getIdMetaProdInd()));

            for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : hijosMpIndicadorEntidad) {
                if (pddMpIndicadorEntidadDTOTemp.getPonderacion() != null) {
                    esTodosComponentesHijosSinPonderacion = false;
                    break;
                }
            }
            pddMpIndicadorDTOTemp.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
        }
    }

    /**
     * Metodo que permite setiar los niveles faltantes segun el componente
     *
     * @param obj                                objeto que se le quiere setear la informacion
     * @param sinNivelesGeneral                  String que contiene la cadena de todos los niveles que puede tener la
     *                                           estructura, tanto los basicos de la estructura como los que existen
     *                                           despues del proyecto estrategico
     * @param cantidadTotalDeNivelesDeEstructura int que represneta la cantidad total de niveles que puede tener la
     *                                           estructura, tanto los basicos de la estructura como los que existen
     *                                           despues del proyecto estrategico
     */
    private void setNivelesFaltantesAComponentesPDD(Object obj, String sinNivelesGeneral,
                                                    int cantidadTotalDeNivelesDeEstructura) {
        if (obj instanceof PddNivelDTO) {
            PddNivelDTO pddNivelDTOTemp = (PddNivelDTO) obj;

            if (numeroDeNivelFaltantePDD > new Long(cantidadTotalDeNivelesDeEstructura)) {
                pddNivelDTOTemp.setSinNiveles("");
            } else {
                pddNivelDTOTemp.setSinNiveles(String.format("Sin nivel %s",
                        sinNivelesGeneral.substring(sinNivelesGeneral.indexOf(numeroDeNivelFaltantePDD.toString()))));
            }

        } else if (obj instanceof PddNivelAtributoDTO) {
            PddNivelAtributoDTO pddNivelAtributoDTOTemp = (PddNivelAtributoDTO) obj;

            if (numeroDeNivelFaltantePDD > new Long(cantidadTotalDeNivelesDeEstructura)) {
                pddNivelAtributoDTOTemp.setSinNiveles("");
            } else {
                pddNivelAtributoDTOTemp.setSinNiveles(String.format("Sin nivel %s",
                        sinNivelesGeneral.substring(sinNivelesGeneral.indexOf(numeroDeNivelFaltantePDD.toString()))));
            }
        } else if (obj instanceof PddMetaResultadoDTO) {
            PddMetaResultadoDTO pddMetaResultadoDTOTemp = (PddMetaResultadoDTO) obj;

            if (numeroDeNivelFaltantePDD > new Long(cantidadTotalDeNivelesDeEstructura)) {
                pddMetaResultadoDTOTemp.setSinNiveles("");
            } else {
                pddMetaResultadoDTOTemp.setSinNiveles(String.format("Sin nivel %s",
                        sinNivelesGeneral.substring(sinNivelesGeneral.indexOf(numeroDeNivelFaltantePDD.toString()))));
            }
        } else if (obj instanceof PddMetaProductoDTO) {
            PddMetaProductoDTO pddMetaProductoDTOTemp = (PddMetaProductoDTO) obj;

            if (numeroDeNivelFaltantePDD > new Long(cantidadTotalDeNivelesDeEstructura)) {
                pddMetaProductoDTOTemp.setSinNiveles("");
            } else {
                pddMetaProductoDTOTemp.setSinNiveles(String.format("Sin nivel %s",
                        sinNivelesGeneral.substring(sinNivelesGeneral.indexOf(numeroDeNivelFaltantePDD.toString()))));
            }
        } else if (obj instanceof PddMpIndicadorDTO) {
            PddMpIndicadorDTO pddMpIndicadorDTOTemp = (PddMpIndicadorDTO) obj;

            if (numeroDeNivelFaltantePDD > new Long(cantidadTotalDeNivelesDeEstructura)) {
                pddMpIndicadorDTOTemp.setSinNiveles("");
            } else {
                pddMpIndicadorDTOTemp.setSinNiveles(String.format("Sin nivel %s",
                        sinNivelesGeneral.substring(sinNivelesGeneral.indexOf(numeroDeNivelFaltantePDD.toString()))));
            }
        }
    }

//	private void recorrerComponentesDeEstructuraPdd(PddNivelAtributoDTO pddNivelAtributo) {
//		List<PddNivelAtributoDTO> hijos = new ArrayList<PddNivelAtributoDTO>();
//
//		/*
//		 * Se valida que si el recorrido llego hasta un componente de ultimo nivel, si
//		 * es asi significa que tiene todos los niveles y por eso se asigna a la
//		 * variable "numeroDeNivelFaltante" el valor de ultimo nivel mas uno para
//		 * validarlo en la condicion de niveles faltantes
//		 */
//		if (pddNivelAtributo.getProyectoEstrategico().equals(1L)) {
//			numeroDeNivelFaltantePDD = pddNivelAtributo.getCodigoPddNivel() + 1;
//			return;
//		} else {
//			List<PddNivelAtributo> h = pddNivelAtributoServiceRepo
//					.obtenerTodosPorIAtributoPadre(pddNivelAtributo.getIdAtributo());
//			hijos = pddNivelAtributoMapper.nivelAtributoEntitiesToDTO(h);
//
//			if (hijos.isEmpty() && pddNivelAtributo.getCodigoPddNivel() > numeroDeNivelFaltantePDD) {
//				numeroDeNivelFaltantePDD = pddNivelAtributo.getCodigoPddNivel() + 1L;
//			}
//		}
//
//		boolean esTodosComponentesHijosSinPonderacion = true;
//
//		for (PddNivelAtributoDTO pddNivelAtributoDTOAux : hijos) {
//			recorrerComponentesDeEstructuraPdd(pddNivelAtributoDTOAux);
//			esTodosComponentesHijosSinPonderacion = esTodosComponentesHijosSinPonderacion && pddNivelAtributoDTOAux.getPonderacion() == null;
//		}
//
//		pddNivelAtributo.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
//	}

    /**
     * Metodo que permite construir el arbor con toda la informacion de los componentes de niveles que estan
     * desbalanceados para el Pdl
     *
     * @param idPlanLocal Long que representa el identificador del plan local al cual se le van a buscar todos los
     *                    componentes de niveles desbalanceados
     * @return un objeto de tipo ArbolCompromisoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de segplan
     */
    public ArbolCompromisoDTO consultarNivelesComponentesDesbalanceadosParaPdl(Long idPlanLocal) throws SpddExceptions {
        Map<String, List<Object>> mapa = new HashMap<>();
        ArbolCompromisoDTO respuesta = new ArbolCompromisoDTO();

        StringBuilder cadenaAux = new StringBuilder();
        String separador = "";
        List<PdlNivelDTO> listaPdlNivelDTOAux = pdlNivelMapper
                .pdlNivelEntitiesToDTO(pdlNivelServiceRepo.obtenerPdlNivelPorIdPlanLocal(idPlanLocal));

        // cantidad de niveles que existen despues del ultimo nivel o proyecto
        // estrategico (metaResultado,MetaProducto,MpIndicador y MpIndicadorEntidad)
        int cantidadNivelesDespuesDeProyectoEstrategico = 4;

        int cantidadNivelesDeEstructructaraBasicaPDL = listaPdlNivelDTOAux.size();

        // Cantidad total de niveles, los del pdl mas los que hay despues del ultimo
        // nivel
        int cantidadTotalDeNivelesDeEstructura = cantidadNivelesDeEstructructaraBasicaPDL
                + cantidadNivelesDespuesDeProyectoEstrategico;

        for (int i = 1; i <= cantidadTotalDeNivelesDeEstructura; i++) {
            cadenaAux.append(String.format("%s%d", separador, i));
            separador = ",";
        }

        String sinNivelesGeneral = cadenaAux.toString();

        // ---------------------PddNivelDTO------------------//
        List<PdlNivelDTO> listaPdlNivelDTODesbalanceados = new ArrayList<PdlNivelDTO>();
        List<PdlNivelDTO> listaPdlNivelDTO = pdlNivelMapper.pdlNivelEntitiesToDTO(
                pdlNivelServiceRepo.obtenerPddNivelDesbalanceadosPorNivelYIdPlanDesarrollo(1L, idPlanLocal));
        List<PdlNivelDTO> listaPdlNivelDTOFinal = new ArrayList<>();
        for (PdlNivelDTO pdlNivelDTOTemp : listaPdlNivelDTO) {
            numeroDeNivelFaltantePDL = -1L;

            recorrerComponentesDeEstructuraPdl(pdlNivelDTOTemp, new Long(cantidadNivelesDeEstructructaraBasicaPDL));

            setNivelesFaltantesAComponentesPDL(pdlNivelDTOTemp, sinNivelesGeneral, cantidadTotalDeNivelesDeEstructura);

            validarTodosComponentesHijosSinPonderacionPDL(pdlNivelDTOTemp);

            Pageable pageRequest = PageRequest.of(0, Integer.MAX_VALUE,
                    Sort.by("numero").ascending());
            Page<PdlNivelAtributo> pagePdlNivelAtributo = pdlNivelAtributoServiceRepo
                    .obtenerTodosPorIdPdlNivelAtributoPaginado(pdlNivelDTOTemp.getIdPdlNivel(), pageRequest);

            List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTO = pdlNivelAtributoMapper
                    .nivelAtributoEntitiesToDTO(pagePdlNivelAtributo.getContent());
            pdlNivelDTOTemp.setSumPond(listaPdlNivelAtributoDTO.stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add));
            if (pdlNivelDTOTemp.getSumPond().compareTo(new BigDecimal(100)) != 0) {
                listaPdlNivelDTOFinal.add(pdlNivelDTOTemp);
            }

        }

        listaPdlNivelDTODesbalanceados.addAll(listaPdlNivelDTOFinal);

        // ---------------------PddNivelAtributoDTO------------------//
        List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTODesbalanceados = new ArrayList<PdlNivelAtributoDTO>();
        List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTO = pdlNivelAtributoMapper
                .nivelAtributoEntitiesToDTO(pdlNivelAtributoServiceRepo.obtenerTodosDesbalanceados(idPlanLocal));
        List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTOFinal = new ArrayList<>();
        listaPdlNivelAtributoDTO.forEach(pdlNivelAtributoDTOTemp -> {
            numeroDeNivelFaltantePDL = -1L;
            recorrerComponentesDeEstructuraPdl(pdlNivelAtributoDTOTemp,
                    (long) cantidadNivelesDeEstructructaraBasicaPDL);

            setNivelesFaltantesAComponentesPDL(pdlNivelAtributoDTOTemp, sinNivelesGeneral,
                    cantidadTotalDeNivelesDeEstructura);

            validarTodosComponentesHijosSinPonderacionPDL(pdlNivelAtributoDTOTemp);

            pdlNivelAtributoDTOTemp.setSumPond(sumatoriaNivelesHijosPdlAtributo(pdlNivelAtributoDTOTemp));
            if(pdlNivelAtributoDTOTemp.getSumPond() == null){
                pdlNivelAtributoDTOTemp.setSumPond(new BigDecimal(0));
            }
            if (pdlNivelAtributoDTOTemp.getSumPond().compareTo(new BigDecimal(100)) != 0) {
                listaPdlNivelAtributoDTOFinal.add(pdlNivelAtributoDTOTemp);
            }

        });
        listaPdlNivelAtributoDTODesbalanceados.addAll(listaPdlNivelAtributoDTOFinal);

        // ---------------------PddMrPdlDTO------------------//
        List<PddMrPdlDTO> listaPdlMetaResultadoDTODesbalanceados = new ArrayList<PddMrPdlDTO>();
        List<PddMrPdlDTO> listaPdlMetaResultadoDTO = pddMrPdlMapper
                .pddMrPdlEntitiesToDTO(pddMrPdlServiceRepo.obtenerTodosDesbalanceados(idPlanLocal));

        List<PddMrPdlDTO> listaPdlMetaResultadoDTOFinal = new ArrayList<>();

        for (PddMrPdlDTO pddMrPdlDTOTemp : listaPdlMetaResultadoDTO) {
            numeroDeNivelFaltantePDL = -1L;
            recorrerComponentesDeEstructuraPdl(pddMrPdlDTOTemp, new Long(cantidadNivelesDeEstructructaraBasicaPDL));

            setNivelesFaltantesAComponentesPDL(pddMrPdlDTOTemp, sinNivelesGeneral, cantidadTotalDeNivelesDeEstructura);

            validarTodosComponentesHijosSinPonderacionPDL(pddMrPdlDTOTemp);

            Pageable pageRequest = PageRequest.of(0, Integer.MAX_VALUE);
            PddMetaProductoDTO peticion = new PddMetaProductoDTO();
            peticion.setIdPddMrPdl(pddMrPdlDTOTemp.getIdPddMrPdl());
            FiltroDTO filtro = pddMetaProductoServiceRepo.obtenerTodosMetaProductos(peticion, pageRequest.getOffset(),
                    pageRequest.getPageSize());
            Page<PddMetaProducto> listaPage = new PageImpl<>((List<PddMetaProducto>) filtro.getResultadoConsulta(),
                    pageRequest, filtro.getContador());
            pddMrPdlDTOTemp.setSumPondPddMrPdl(pddMetaProductoMapper.metaEntitiesToDTO(listaPage.getContent()).stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add));

            if (pddMrPdlDTOTemp.getSumPondPddMrPdl().compareTo(new BigDecimal(0)) > 0
                    && pddMrPdlDTOTemp.getSumPondPddMrPdl().compareTo(new BigDecimal(100)) != 0) {
                listaPdlMetaResultadoDTOFinal.add(pddMrPdlDTOTemp);
            }

        }
        listaPdlMetaResultadoDTODesbalanceados.addAll(listaPdlMetaResultadoDTOFinal);

        // ---------------------PddMetaProductoDTO------------------//
        List<PddMetaProductoDTO> listaPddMetaProductoDTODesbalanceadosDePdl = new ArrayList<PddMetaProductoDTO>();
        List<PddMetaProductoDTO> listaPddMetaProductoDTODePdl = pddMetaProductoMapper
                .metaEntitiesToDTO(pddMetaProductoServiceRepo.obtenerTodosDesbalanceadosDePdl(idPlanLocal));
        List<PddMetaProductoDTO> listaPddMetaProductoDTODePdlFinal = new ArrayList<>();
        for (PddMetaProductoDTO pddMetaProductoDTODePdlTemp : listaPddMetaProductoDTODePdl) {
            numeroDeNivelFaltantePDL = -1L;
            recorrerComponentesDeEstructuraPdl(pddMetaProductoDTODePdlTemp,
                    new Long(cantidadNivelesDeEstructructaraBasicaPDL));

            setNivelesFaltantesAComponentesPDL(pddMetaProductoDTODePdlTemp, sinNivelesGeneral,
                    cantidadTotalDeNivelesDeEstructura);

            validarTodosComponentesHijosSinPonderacionPDL(pddMetaProductoDTODePdlTemp);

            List<PddMpIndicadorDTO> lista = pddMpIndicadorMapper
                    .mpIndicadorEntitiesToDTO(pddMpIndicadorServiceRepo.obtenerTodosPorIdMetaProducto(pddMetaProductoDTODePdlTemp.getIdMetaProducto()));
            pddMetaProductoDTODePdlTemp.setSumPond(lista.stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add));
            if (pddMetaProductoDTODePdlTemp.getSumPond().compareTo(new BigDecimal(0)) > 0
                    && pddMetaProductoDTODePdlTemp.getSumPond().compareTo(new BigDecimal(100)) != 0) {
                listaPddMetaProductoDTODePdlFinal.add(pddMetaProductoDTODePdlTemp);
            }
        }
        listaPddMetaProductoDTODesbalanceadosDePdl.addAll(listaPddMetaProductoDTODePdlFinal);

        // ---------------------PddMpIndicadorDTO------------------//
        List<PddMpIndicadorDTO> listaPddMpIndicadorDTODesbalanceadosDePdl = new ArrayList<PddMpIndicadorDTO>();
        List<PddMpIndicadorDTO> listaPddMpIndicadorDTODePdl = pddMpIndicadorMapper
                .mpIndicadorEntitiesToDTO(pddMpIndicadorServiceRepo.obtenerTodosDesbalanceadosDePdl(idPlanLocal));
        List<PddMpIndicadorDTO> listaPddMpIndicadorDTODePdlFinal = new ArrayList<>();
        for (PddMpIndicadorDTO pddMpIndicadorDTODePdlTemp : listaPddMpIndicadorDTODePdl) {
            numeroDeNivelFaltantePDL = -1L;
            recorrerComponentesDeEstructuraPdl(pddMpIndicadorDTODePdlTemp,
                    new Long(cantidadNivelesDeEstructructaraBasicaPDL));

            setNivelesFaltantesAComponentesPDL(pddMpIndicadorDTODePdlTemp, sinNivelesGeneral,
                    cantidadTotalDeNivelesDeEstructura);

            validarTodosComponentesHijosSinPonderacionPDL(pddMpIndicadorDTODePdlTemp);

            List<PddMpIndicadorEntidadDTO> entidades = consultarMpIndicadorEntidadPorMetaProdInd(pddMpIndicadorDTODePdlTemp.getIdMetaProdInd());
            pddMpIndicadorDTODePdlTemp.setSumPond(entidades.stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add));
            if (pddMpIndicadorDTODePdlTemp.getSumPond().compareTo(new BigDecimal(0)) > 0
                    && pddMpIndicadorDTODePdlTemp.getSumPond().compareTo(new BigDecimal(100)) != 0) {
                listaPddMpIndicadorDTODePdlFinal.add(pddMpIndicadorDTODePdlTemp);
            }


        }
        listaPddMpIndicadorDTODesbalanceadosDePdl.addAll(listaPddMpIndicadorDTODePdlFinal);

        mapa.put(PdlNivel.class.getSimpleName(), new ArrayList<>(listaPdlNivelDTODesbalanceados));
        mapa.put(PdlNivelAtributo.class.getSimpleName(), new ArrayList<>(listaPdlNivelAtributoDTODesbalanceados));
        mapa.put(PddMrPdl.class.getSimpleName(), new ArrayList<>(listaPdlMetaResultadoDTODesbalanceados));
        mapa.put(PddMetaProducto.class.getSimpleName(), new ArrayList<>(listaPddMetaProductoDTODesbalanceadosDePdl));
        mapa.put(PddMpIndicador.class.getSimpleName(), new ArrayList<>(listaPddMpIndicadorDTODesbalanceadosDePdl));

        respuesta.setMapObjetos(mapa);
        return respuesta;
    }

    /**
     * Calcula el total de ponderaciones de los hijos del pdl nivel atributo
     *
     * @param obj DTO a validar
     * @return resultado obtenido
     */
    private BigDecimal sumatoriaNivelesHijosPdlAtributo(PdlNivelAtributoDTO obj) {
        if (obj.getProyectoEstrategico() == 1) {
            return pddMrPdlServiceRepo.sumarPonderacionesMetaResultadoAsociadasAProyectoEstrategicoLocal(
                    obj.getIdAtributo());
        } else {
            Pageable pageRequest = PageRequest.of(0, Integer.MAX_VALUE,
                    Sort.by("numero").ascending());
            Page<PdlNivelAtributo> pagePdlNivelAtributo = pdlNivelAtributoServiceRepo
                    .obtenerTodosPorIdAtributoPadrePaginado(obj.getIdAtributo(), pageRequest);
            List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTO = pdlNivelAtributoMapper
                    .nivelAtributoEntitiesToDTO(pagePdlNivelAtributo.getContent());
            return listaPdlNivelAtributoDTO.stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
    }

    /**
     * Calcula el total de ponderaciones de los hijos del pdd nivel atributo
     *
     * @param obj DTO a validar
     * @return resultado obtenido
     */
    private BigDecimal sumatoriaNivelesHijosPddAtributo(PddNivelAtributoDTO obj) throws SpddExceptions {
        if (obj.getProyectoEstrategico() == 1) {
            Pageable pageRequest = PageRequest.of(0, Integer.MAX_VALUE);
            PddMetaResultadoDTO filtroMR = new PddMetaResultadoDTO();
            filtroMR.setIdProyEstrategico(obj.getIdAtributo());
            FiltroDTO filtro = pddMetaResultadoServiceRepo.consultarPorProyectoEstrategico(filtroMR,
                    pageRequest.getOffset(), pageRequest.getPageSize());
            Page<PddMetaResultado> listaPage = new PageImpl<>((List<PddMetaResultado>) filtro.getResultadoConsulta(),
                    pageRequest, filtro.getContador());
            List<PddMetaResultadoDTO> listaMr = new ArrayList<>(
                    pddMetaResultadoMapper.pddMetaResultadoEntitiesToDTO(listaPage.getContent()));
            return listaMr.stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        } else {
            Pageable pageRequest = PageRequest.of(0, Integer.MAX_VALUE,
                    Sort.by("numero").ascending());
            Page<PddNivelAtributo> pagePddNivelAtributo = pddNivelAtributoServiceRepo
                    .obtenerTodosPorIAtributoPadrePaginado(obj.getIdAtributo(), pageRequest, null);
            List<PddNivelAtributoDTO> listaPddNivelAtributoDTO = pddNivelAtributoMapper
                    .nivelAtributoEntitiesToDTO(pagePddNivelAtributo.getContent());
            return listaPddNivelAtributoDTO.stream().filter(
                            k -> k.getPonderacion() != null).map(f -> new BigDecimal(f.getPonderacion().toString()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
    }

    private Long numeroDeNivelFaltantePDL = -1L;

    /**
     * Metodo que permite realizar el recorrido de la estructura de los
     * NivelAtributo de un PDL para determinar cuales niveles son los que le hacen
     * falta a cada uno.
     *
     * @param pdlNivelAtributo objeto de tipo PddNivelAtributo que se quiere
     *                         recorrer
     */
//	private void recorrerComponentesDeEstructuraPdl(PdlNivelAtributoDTO pdlNivelAtributo) {
//		List<PdlNivelAtributoDTO> hijos = new ArrayList<PdlNivelAtributoDTO>();
//
//		/*
//		 * Se valida que si el recorrido llego hasta un componente de ultimo nivel, si
//		 * es asi significa que tiene todos los niveles y por eso se asigna a la
//		 * variable "numeroDeNivelFaltante" el valor de ultimo nivel mas uno para
//		 * validarlo en la condicion de niveles faltantes
//		 */
//		if (pdlNivelAtributo.getProyectoEstrategico().equals(1L)) {
//			numeroDeNivelFaltantePDL = pdlNivelAtributo.getCodigoPdlNivel() + 1;
//			return;
//		} else {
//			List<PdlNivelAtributo> h = pdlNivelAtributoServiceRepo
//					.obtenerTodosPorIdAtributoPadre(pdlNivelAtributo.getIdAtributo());
//			hijos = pdlNivelAtributoMapper.nivelAtributoEntitiesToDTO(h);
//
//			if (hijos.isEmpty() && pdlNivelAtributo.getCodigoPdlNivel() > numeroDeNivelFaltantePDL) {
//				numeroDeNivelFaltantePDL = pdlNivelAtributo.getCodigoPdlNivel() + 1L;
//			}
//		}
//
//		boolean esTodosComponentesHijosSinPonderacion = true;
//		for (PdlNivelAtributoDTO pdlNivelAtributoDTOAux : hijos) {
//			recorrerComponentesDeEstructuraPdl(pdlNivelAtributoDTOAux);
//			esTodosComponentesHijosSinPonderacion = esTodosComponentesHijosSinPonderacion
//					&& pdlNivelAtributoDTOAux.getPonderacion() == null;
//		}
//
//		pdlNivelAtributo.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
//
//	}

    /**
     * Metodo que permite realizar el recorrido de la estructura de los NivelAtributo de un PDL para determinar cuales
     * niveles son los que le hacen falta a cada uno.
     *
     * @param obj             objeto que se quiere regorrer
     * @param cantidadNiveles Long que representa la cantidad de niveles de la estructura basica en un pdl (sin MR,MP,
     *                        MpIndicador y MpIndicadorEntidad)
     */
    private void recorrerComponentesDeEstructuraPdl(Object obj, Long cantidadNiveles) {
        List<Object> hijos = new ArrayList<>();

        if (obj instanceof PddMpIndicadorEntidadDTO) {
            numeroDeNivelFaltantePDL = cantidadNiveles + 5L;
            return;
        }

        if (obj instanceof PdlNivelDTO) {
            Long nivelPdlNivel = 0L;

            PdlNivelDTO pdlNivelAux = (PdlNivelDTO) obj;

            List<PdlNivelAtributo> h = pdlNivelAtributoServiceRepo
                    .obtenerTodosPorIdPdlNivel(pdlNivelAux.getIdPdlNivel());
            hijos = new ArrayList<>(pdlNivelAtributoMapper.nivelAtributoEntitiesToDTO(h));

            if (hijos.isEmpty() && nivelPdlNivel > numeroDeNivelFaltantePDL) {
                numeroDeNivelFaltantePDL = nivelPdlNivel + 1L;
            }

        } else if (obj instanceof PdlNivelAtributoDTO) {
            PdlNivelAtributoDTO pdlNivelAtributoDTOAux = (PdlNivelAtributoDTO) obj;

            if (pdlNivelAtributoDTOAux.getProyectoEstrategico().equals(0L)) {

                List<PdlNivelAtributo> h = pdlNivelAtributoServiceRepo
                        .obtenerTodosPorIdAtributoPadre(pdlNivelAtributoDTOAux.getIdAtributo());
                hijos = new ArrayList<>(pdlNivelAtributoMapper.nivelAtributoEntitiesToDTO(h));

                if (hijos.isEmpty() && pdlNivelAtributoDTOAux.getCodigoPdlNivel() > numeroDeNivelFaltantePDL) {
                    numeroDeNivelFaltantePDL = pdlNivelAtributoDTOAux.getCodigoPdlNivel() + 1L;
                }
            } else {
                List<PddMrPdl> h = pddMrPdlServiceRepo
                        .obtenerTodosPorIdProyectoEstrategicoLocalParaFuncionalidadDeBalanceo(
                                pdlNivelAtributoDTOAux.getIdAtributo());
                hijos = new ArrayList<>(pddMrPdlMapper.pddMrPdlEntitiesToDTO(h));

                if (hijos.isEmpty() && pdlNivelAtributoDTOAux.getCodigoPdlNivel() > numeroDeNivelFaltantePDL) {
                    numeroDeNivelFaltantePDL = pdlNivelAtributoDTOAux.getCodigoPdlNivel() + 1L;
                }
            }
        } else if (obj instanceof PddMrPdlDTO) {
            Long nivelMetaResultadoPdl = cantidadNiveles + 1L;

            PddMrPdlDTO pddMrPdlDTOAux = (PddMrPdlDTO) obj;

            List<PddMetaProducto> h = pddMetaProductoServiceRepo
                    .obtenerTodosPorIdPddMrPdlParaFuncionBalanceo(pddMrPdlDTOAux.getIdPddMrPdl());

            hijos = new ArrayList<>(pddMetaProductoMapper.metaEntitiesToDTO(h));

            if (hijos.isEmpty() && nivelMetaResultadoPdl > numeroDeNivelFaltantePDL) {
                numeroDeNivelFaltantePDL = nivelMetaResultadoPdl + 1L;
            }

        } else if (obj instanceof PddMetaProductoDTO) {
            Long nivelMetaProducto = cantidadNiveles + 2L;

            PddMetaProductoDTO pddMetaProductoDTOAux = (PddMetaProductoDTO) obj;

            List<PddMpIndicador> h = pddMpIndicadorServiceRepo
                    .obtenerTodosPorIdMetaProducto(pddMetaProductoDTOAux.getIdMetaProducto());
            hijos = new ArrayList<>(pddMpIndicadorMapper.mpIndicadorEntitiesToDTO(h));

            if (hijos.isEmpty() && nivelMetaProducto > numeroDeNivelFaltantePDL) {
                numeroDeNivelFaltantePDL = nivelMetaProducto + 1L;
            }
        } else if (obj instanceof PddMpIndicadorDTO) {
            Long nivelMpIndicador = cantidadNiveles + 3L;

            PddMpIndicadorDTO pddMpIndicadorDTOAux = (PddMpIndicadorDTO) obj;

            List<PddMpIndicadorEntidad> h = pddMpIndicadorEntidadServiceRepo
                    .obtenerTodosAsociadosAMPIndicador(pddMpIndicadorDTOAux.getIdMetaProdInd());
            hijos = new ArrayList<Object>(pddMpIndicadorEntidadMapper.indicadorEntidadEntitiesToDTO(h));

            if (hijos.isEmpty() && nivelMpIndicador > numeroDeNivelFaltantePDL) {
                numeroDeNivelFaltantePDL = nivelMpIndicador + 1L;
            }
        }

        for (Object objAux : hijos) {
            recorrerComponentesDeEstructuraPdl(objAux, cantidadNiveles);
        }
    }

    /**
     * Metodo que permite validar si todos los componentes hijos estan sin ponderacion
     *
     * @param obj objeto que se desea validar.
     */
    private void validarTodosComponentesHijosSinPonderacionPDL(Object obj) {
        Boolean esTodosComponentesHijosSinPonderacion = true;

        if (obj instanceof PdlNivelDTO) {
            PdlNivelDTO pdlNivelTemp = (PdlNivelDTO) obj;
            List<PdlNivelAtributo> h = pdlNivelAtributoServiceRepo
                    .obtenerTodosPorIdPdlNivel(pdlNivelTemp.getIdPdlNivel());
            List<PdlNivelAtributoDTO> hijos = pdlNivelAtributoMapper.nivelAtributoEntitiesToDTO(h);

            for (PdlNivelAtributoDTO pdlNivelAtributoDTOAux : hijos) {
                if (pdlNivelAtributoDTOAux.getPonderacion() != null) {
                    esTodosComponentesHijosSinPonderacion = false;
                    break;
                }
            }

            pdlNivelTemp.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
        } else if (obj instanceof PdlNivelAtributoDTO) {
            PdlNivelAtributoDTO pdlNivelAtributoDTOTemp = (PdlNivelAtributoDTO) obj;

            if (pdlNivelAtributoDTOTemp.getProyectoEstrategico().equals(0L)) {
                List<PdlNivelAtributoDTO> hijosPdlNivelAtributoDTO = pdlNivelAtributoMapper
                        .nivelAtributoEntitiesToDTO(pdlNivelAtributoServiceRepo
                                .obtenerTodosPorIdAtributoPadre(pdlNivelAtributoDTOTemp.getIdAtributo()));

                for (PdlNivelAtributoDTO pdlNivelAtributoDTOHijoTemp : hijosPdlNivelAtributoDTO) {
                    if (pdlNivelAtributoDTOHijoTemp.getPonderacion() != null) {
                        esTodosComponentesHijosSinPonderacion = false;
                        break;
                    }
                }
            } else {
                List<PddMrPdlDTO> hijosMetasResultadosPdl = pddMrPdlMapper.pddMrPdlEntitiesToDTO(
                        pddMrPdlServiceRepo.obtenerTodosPorIdProyectoEstrategicoLocalParaFuncionalidadDeBalanceo(
                                pdlNivelAtributoDTOTemp.getIdAtributo()));

                for (PddMrPdlDTO pddMrPdlDTOHijoTemp : hijosMetasResultadosPdl) {
                    if (pddMrPdlDTOHijoTemp.getPonderacionPDL() != null) {
                        esTodosComponentesHijosSinPonderacion = false;
                        break;
                    }
                }
            }

            pdlNivelAtributoDTOTemp.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
        } else if (obj instanceof PddMrPdlDTO) {
            PddMrPdlDTO pddMrPdlDTOTemp = (PddMrPdlDTO) obj;

            List<PddMetaProductoDTO> hijosMetaProductos = pddMetaProductoMapper
                    .metaEntitiesToDTO(pddMetaProductoServiceRepo
                            .obtenerTodosPorIdPddMrPdlParaFuncionBalanceo(pddMrPdlDTOTemp.getIdPddMrPdl()));

            for (PddMetaProductoDTO pddMetaProductoDTOTemp : hijosMetaProductos) {
                if (pddMetaProductoDTOTemp.getPonderacion() != null) {
                    esTodosComponentesHijosSinPonderacion = false;
                    break;
                }
            }

            pddMrPdlDTOTemp.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);

        } else if (obj instanceof PddMetaProductoDTO) {
            PddMetaProductoDTO pddMetaProductoDTOTemp = (PddMetaProductoDTO) obj;

            List<PddMpIndicadorDTO> hijosMpIndicador = pddMpIndicadorMapper
                    .mpIndicadorEntitiesToDTO(pddMpIndicadorServiceRepo
                            .obtenerTodosPorIdMetaProducto(pddMetaProductoDTOTemp.getIdMetaProducto()));

            for (PddMpIndicadorDTO pddMpIndicadorDTOTemp : hijosMpIndicador) {
                if (pddMpIndicadorDTOTemp.getPonderacionMpIndicador() != null) {
                    esTodosComponentesHijosSinPonderacion = false;
                    break;
                }
            }

            pddMetaProductoDTOTemp.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
        } else if (obj instanceof PddMpIndicadorDTO) {
            PddMpIndicadorDTO pddMpIndicadorDTOTemp = (PddMpIndicadorDTO) obj;

            List<PddMpIndicadorEntidadDTO> hijosMpIndicadorEntidad = pddMpIndicadorEntidadMapper
                    .indicadorEntidadEntitiesToDTO(pddMpIndicadorEntidadServiceRepo
                            .obtenerTodosAsociadosAMPIndicador(pddMpIndicadorDTOTemp.getIdMetaProdInd()));

            for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : hijosMpIndicadorEntidad) {
                if (pddMpIndicadorEntidadDTOTemp.getPonderacion() != null) {
                    esTodosComponentesHijosSinPonderacion = false;
                    break;
                }
            }
            pddMpIndicadorDTOTemp.setTodosComponentesHijosSinPonderacion(esTodosComponentesHijosSinPonderacion);
        }
    }

    /**
     * Metodo que permite setiar los niveles faltantes segun el componente
     *
     * @param obj                                objeto que se le quiere setear la informacion
     * @param sinNivelesGeneral                  String que contiene la cadena de todos los niveles que puede tener la
     *                                           estructura, tanto los basicos de la estructura como los que existen
     *                                           despues del proyecto estrategico
     * @param cantidadTotalDeNivelesDeEstructura int que represneta la cantidad total de niveles que puede tener la
     *                                           estructura, tanto los basicos de la estructura como los que existen
     *                                           despues del proyecto estrategico
     */
    private void setNivelesFaltantesAComponentesPDL(Object obj, String sinNivelesGeneral,
                                                    int cantidadTotalDeNivelesDeEstructura) {
        if (obj instanceof PdlNivelDTO) {
            PdlNivelDTO pdlNivelDTOTemp = (PdlNivelDTO) obj;

            if (numeroDeNivelFaltantePDL > new Long(cantidadTotalDeNivelesDeEstructura)) {
                pdlNivelDTOTemp.setSinNiveles("");
            } else {
                pdlNivelDTOTemp.setSinNiveles(String.format("Sin nivel %s",
                        sinNivelesGeneral.substring(sinNivelesGeneral.indexOf(numeroDeNivelFaltantePDL.toString()))));
            }

        } else if (obj instanceof PdlNivelAtributoDTO) {
            PdlNivelAtributoDTO pdlNivelAtributoDTOTemp = (PdlNivelAtributoDTO) obj;

            if (numeroDeNivelFaltantePDL > new Long(cantidadTotalDeNivelesDeEstructura)) {
                pdlNivelAtributoDTOTemp.setSinNiveles("");
            } else {
                pdlNivelAtributoDTOTemp.setSinNiveles(String.format("Sin nivel %s",
                        sinNivelesGeneral.substring(sinNivelesGeneral.indexOf(numeroDeNivelFaltantePDL.toString()))));
            }
        } else if (obj instanceof PddMrPdlDTO) {
            PddMrPdlDTO pddMrPdlDTOTemp = (PddMrPdlDTO) obj;

            if (numeroDeNivelFaltantePDL > new Long(cantidadTotalDeNivelesDeEstructura)) {
                pddMrPdlDTOTemp.setSinNiveles("");
            } else {
                pddMrPdlDTOTemp.setSinNiveles(String.format("Sin nivel %s",
                        sinNivelesGeneral.substring(sinNivelesGeneral.indexOf(numeroDeNivelFaltantePDL.toString()))));
            }
        } else if (obj instanceof PddMetaProductoDTO) {
            PddMetaProductoDTO pddMetaProductoDTOTemp = (PddMetaProductoDTO) obj;

            if (numeroDeNivelFaltantePDL > new Long(cantidadTotalDeNivelesDeEstructura)) {
                pddMetaProductoDTOTemp.setSinNiveles("");
            } else {
                pddMetaProductoDTOTemp.setSinNiveles(String.format("Sin nivel %s",
                        sinNivelesGeneral.substring(sinNivelesGeneral.indexOf(numeroDeNivelFaltantePDL.toString()))));
            }
        } else if (obj instanceof PddMpIndicadorDTO) {
            PddMpIndicadorDTO pddMpIndicadorDTOTemp = (PddMpIndicadorDTO) obj;

            if (numeroDeNivelFaltantePDL > new Long(cantidadTotalDeNivelesDeEstructura)) {
                pddMpIndicadorDTOTemp.setSinNiveles("");
            } else {
                pddMpIndicadorDTOTemp.setSinNiveles(String.format("Sin nivel %s",
                        sinNivelesGeneral.substring(sinNivelesGeneral.indexOf(numeroDeNivelFaltantePDL.toString()))));
            }
        }
    }

    /**
     * Metodo que permite consultar los rangos de ponderacion
     *
     * @return un objeto de tipo GenericoDTO con la informacion de rango ponderacion.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    public GenericoDTO obtenerTodosRangoPonderacion() throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddRangoPonderacionDTO> lstDTO = pddRangoPonderacionMapper
                .pddRangoPonderacionEntitiesToDTO(pddRangoPonderacionServiceRepo.obtenerTodos());
        genericoDTO.setLstObjectsDTO(new ArrayList<>(lstDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite un objeto de tipo rango ponderacion
     *
     * @param idRango Long que representa el identificador del rango
     * @return un objeto de tipo  de tipo GenericoDTO con la informacion de rangoponderacion.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    public PddRangoPonderacionDTO obtenerPddRangoPonderacionPorId(Long idRango) throws SpddExceptions {
        return pddRangoPonderacionMapper
                .ppdRangoPonderacionEntityToDTO(pddRangoPonderacionServiceRepo.obtener(idRango));
    }

    /**
     * Metodo que permite consultar los PddRangoPonderacion de un plan de desarrollo en especifico
     *
     * @param idPdd Long que representa el identificador del plan de desarrollo por el cual se quiere hacer la busqueda
     * @return una lista de PddRangoPonderacion correspondiente a la busqueda o null
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPddRangoPonderacionPorIdPdd(Long idPdd) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddRangoPonderacionDTO> lstDTO = pddRangoPonderacionMapper.pddRangoPonderacionEntitiesToDTO(
                pddRangoPonderacionServiceRepo.obtenerPddRangoPonderacionPorIdPdd(idPdd));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(lstDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite consultar indicadores de entidades Mp
     *
     * @param peticion objeto de tipo PddMpIndicadorEntidadDTO con la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion pertinente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarIndicadoresEntidadesMetaProducto(PddMpIndicadorEntidadDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageable = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        Page<PddMpIndicadorEntidad> page = pddMpIndicadorEntidadServiceRepo
                .obtenerTodosIndicadoresMetaEntidad(peticion.getIdMetaProdInd(), pageable);
        respuesta.setLstObjectsDTO(
                new ArrayList<>(pddMpIndicadorEntidadMapper.indicadorEntidadEntitiesToDTO(page.getContent())));
        respuesta.setTotal(page.getTotalElements());
        Float ponderacionTotal = 0.0F;
        if (peticion.getIdMetaProdInd() != null) {
            ponderacionTotal = pddMpIndicadorEntidadServiceRepo
                    .sumarPonderacionesEntidadesMetaProducto(peticion.getIdMetaProdInd());
            PddMpIndicador indicador = pddMpIndicadorServiceRepo.obtener(peticion.getIdMetaProdInd());
            ReglaNegocioLs reglaNoAgrega = reglaNegocioLsServiceRepo.obtenerPorLlave("MP_INDICADOR_AGREGACION_NO_AGREGA");
            if (ponderacionTotal != null) {
                if (!indicador.getIdLsAgregacionMpIndicador().getIdArgumento().equals(reglaNoAgrega.getValor().getIdArgumento())) {
                    ponderacionTotal = 100f;
                }
                ponderacionTotal = appDataUtil.formatearDecimales(ponderacionTotal, 2);
            }
        }
        respuesta.setTotalPonderacion(ponderacionTotal != null ? ponderacionTotal : 0L);
        return respuesta;
    }

    /**
     * Metodo que permite obtener PddMp indicador de Entidad por Id
     *
     * @param idMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion pertinente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMpIndicadorEntidadDTO obtenerPddMpIndicadorEntidadPorId(Long idMpIndEntidad) throws SpddExceptions {

        return pddMpIndicadorEntidadMapper
                .indicadorEntidadEntityToDTO(pddMpIndicadorEntidadServiceRepo.obtener(idMpIndEntidad));
    }

    /**
     * Metodo que permite validar indicador de Entidad Mp
     *
     * @param codigoEntidad String que identifica a la entidad
     * @param idMetaProdInd Long que representa el ID de la meta prod indicador
     * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion pertinente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMpIndicadorEntidadDTO validarIndicadorEntidadMetaProducto(String codigoEntidad, Long idMetaProdInd)
            throws SpddExceptions {

        return pddMpIndicadorEntidadMapper.indicadorEntidadEntityToDTO(
                pddMpIndicadorEntidadServiceRepo.validarIndicadorEntidad(codigoEntidad, idMetaProdInd));

    }


    /**
     * Permite obtener un PddNivelAtributo por el numero del PddNivelAtributo del codigo de nivel 1 del PddNivel
     *
     * @param numero           Long que respresenta el numero del pddNivelAtributo de primer nivel que se quiere buscar
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return un objeto de tipo  PddNivelAtributo con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroDePrimerNivelDeIdPlanDesarrollo(Long numero,
                                                                                                 Long idPlanDesarrollo) throws SpddExceptions {
        PddNivelAtributo pddNivelAtributo = pddNivelAtributoServiceRepo
                .obtenerPorNumeroDePrimerNivelDeIdPlanDesarrollo(numero, idPlanDesarrollo);

        return pddNivelAtributo != null ? pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(pddNivelAtributo)
                : new PddNivelAtributoDTO();
    }

    /**
     * Metodo que permite obtener un PddNivelAtributo por el numero del PddNivelAtributo, el codigo_numero del PddNivel
     * y el identificador del pddnivelAtributo
     *
     * @param numero          Long que respresenta el numero del pddNivelAtributo de primer nivel que se quiere buscar
     * @param codigoNumero    Long que represnta el codigoNumero del PddNivel al que esta asociado el PddNivelAtributo
     * @param idAtributoPadre Long que representa el identificador del atributopadre al que esta relacionado
     * @return un objeto de tipo  PddNivelAtributo con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(Long numero,
                                                                                                          Long codigoNumero, Long idAtributoPadre) throws SpddExceptions {
        PddNivelAtributo pddNivelAtributo = pddNivelAtributoServiceRepo
                .obtenerPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(numero, codigoNumero, idAtributoPadre);

        return pddNivelAtributo != null ? pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(pddNivelAtributo)
                : new PddNivelAtributoDTO();
    }

    /**
     * Metodo que permite consultar todos de la tabla mpIndicador
     *
     * @return un objeto de tipo genericoDTO con la lista de indicadores mp
     */
    public GenericoDTO consultarIndicadorMetaPorductoTodos() {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpIndicadorDTO> lista = pddMpIndicadorMapper
                .mpIndicadorEntitiesToDTO(pddMpIndicadorServiceRepo.obtenerTodos());
        PddMpIndicadorDTO auxiliar = new PddMpIndicadorDTO();
        auxiliar.setIdIndicador(-1L);
        auxiliar.setIdMetaProdInd(-1L);
        auxiliar.setNombreIndicador("Otro Indicador");
        lista.add(auxiliar);
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;

    }

    /**
     * Metodo que permite consultar problematica por Id compromiso
     *
     * @param idCompromiso Long que representa el identificador del compromiso
     * @return un objeto de tipo  PddNivelAtributo con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarProblematicaPorIdCompromiso(Long idCompromiso) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(pddProblematicaMapper
                .pddProblematicasEntitiesToDTO(pddProblematicaServiceRepo.consultarPorIdCompromiso(idCompromiso))));
        return respuesta;
    }

    /**
     * Metodo que permite obtener el POT por estado
     *
     * @param estado estado del por por el cual se quiere filtar (Vigente | Finalizado)
     * @return una lista con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPOTPorEstado(String estado) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotDTO> listaPotDTO = potMapper.potEntitiesToDTO(potServiceRepo.obtenerTodosPorEstado(estado));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPotDTO));
        return respuesta;
    }

    /**
     * Metodo que permite  consultar PddPrb poblacion por IdProblematica
     *
     * @param peticion objeto de tipo PddPrbPoblacionDTO con la informacion a filtrar
     * @return un objeto de tipo  GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddPrbPoblacionPorIdProblematica(PddPrbPoblacionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = poblacionServiceRepo.obtenerPddPrbPoblacionPorIdProblematica(peticion,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PddPrbPoblacion> listaPage = new PageImpl<>((List<PddPrbPoblacion>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPage.getContent()));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener todas las competencias asociadas
     *
     * @return un objeto de tipo  generditoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodasPddCompetenciaAsociada() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddCompetenciaAsociadaDTO> listaPddCompetenciaAsociadaDTO = pddCompetenciaAsociadaMapper
                .pddCompetenciasAsociadasEntitiesToDTO(pddCompetenciaAsociadaServiceRepo.obtenerTodos());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddCompetenciaAsociadaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener la lista de PrbIndicador filtrado y paginados
     *
     * @param pddPrbIndicadorDTO objeto que contiene la informacion para filtrar y paginar
     * @return un objeto de tipo filtroDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPrbIndicadorFiltrado(PddPrbIndicadorDTO pddPrbIndicadorDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        Pageable pageRequest = PageRequest.of(pddPrbIndicadorDTO.getPagina(), pddPrbIndicadorDTO.getTamanioPagina());
        FiltroDTO filtro = pddPrbIndicadorServiceRepo.obtenerTodosFiltrado(pddPrbIndicadorDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PddPrbIndicador> listaPage = new PageImpl<>((List<PddPrbIndicador>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(pddPrbIndicadorMapper.prbIndicadorEntititesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos Prb problematica
     *
     * @return un objeto de tipo  GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarTodosPrbProblematica() {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddProblematicaDTO> lista = pddProblematicaMapper
                .pddProblematicasEntitiesToDTO(pddProblematicaServiceRepo.obtenerTodos());
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite conultar el Pdd compromiso especifico filtrado
     *
     * @param pddCompromisoEspecificoDTO objeto de tipo pddCompromisoEspecificoDTO a validar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddCompromisoEspecificoFiltrado(PddCompromisoEspecificoDTO pddCompromisoEspecificoDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddCompromisoEspecificoDTO.getPagina() == null || pddCompromisoEspecificoDTO.getTamanioPagina() == null) {
            pddCompromisoEspecificoDTO.setPagina(0);
            pddCompromisoEspecificoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddCompromisoEspecificoDTO.getPagina(),
                pddCompromisoEspecificoDTO.getTamanioPagina());
        FiltroDTO filtro = pddCompromisoEspecificoServiceRepo.filtrarCompromisoPorCampo(pddCompromisoEspecificoDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PddCompromisoEspecifico> listaPage = new PageImpl<>(
                (List<PddCompromisoEspecifico>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(new ArrayList<>(
                pddCompromisoEspecifocMapper.pddCompromisoEspecificoEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtenre todos las policitcas publicas filtradas por sus campos
     *
     * @param pddPoliticaPublicadDTO objeto de tipo PddPoliticaPublicaDTO que contiene la informacion para filtar
     * @return un objeto de tipo GenericoDTO con toda la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddPoliticaPublicaFiltrado(PddPoliticaPublicaDTO pddPoliticaPublicadDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddPoliticaPublicadDTO.getPagina() == null || pddPoliticaPublicadDTO.getTamanioPagina() == null) {
            pddPoliticaPublicadDTO.setPagina(0);
            pddPoliticaPublicadDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddPoliticaPublicadDTO.getPagina(),
                pddPoliticaPublicadDTO.getTamanioPagina());
        FiltroDTO filtro = pddPoliticaPublicaServiceRepo.obtenerTodosFiltrado(pddPoliticaPublicadDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PddPoliticaPublica> listaPage = new PageImpl<>((List<PddPoliticaPublica>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(pddPoliticaPublicaMapper.pddPoliticaPublicaEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar las politicas publicas que no estan relacionadas con el proyecto de inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion que esta relacionado con las politicas
     *                        publicas
     * @return una lista de PddPoliticaPublica con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddPoliticaPublicaSinRelacionConProyectoInversion(Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddPoliticaPublicaDTO> lista = pddPoliticaPublicaMapper.pddPoliticaPublicaEntitiesToDTO(
                pddPoliticaPublicaServiceRepo.obtenerTodosSinRelacionConProyectoInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todas las politicas publicas ordenadas por el campo Politca ascendentemente
     *
     * @return una lista de PddPoliticaPublica con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddPoliticaPublicaOrdenadosPorNombrePolitica() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddPoliticaPublicaDTO> lista = pddPoliticaPublicaMapper.pddPoliticaPublicaEntitiesToDTO(
                pddPoliticaPublicaServiceRepo.obtenerTodosOrdenadosPorNombrePolitica());
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PotObra de ultimo nivel del Pot vigente
     *
     * @return una lista de PotObra con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigente() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotObraDTO> lista = potObraMapper
                .potObraEntitiesToDTO(potObraServiceRepo.obtenerTodosDeUltimoNivelDePotVigente());
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar un PddMpAnualizar por idMetaProducto y por vigencia
     *
     * @param idMetaProducto id del meta producto asociado
     * @param vigencia       asociada al meta producto
     * @return un objeto de tipo PddMpAnualizar con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMpAnualizarDTO consultarPorIdMetaYVigencia(Long idMetaProducto, String vigencia) throws SpddExceptions {

        return pddMpAnualizarMapper.pddAnualizarEntityToDTO(
                pddMpAnualizarServiceRepoR.consultarPorIdMetaYVigencia(idMetaProducto, vigencia));

    }

    /**
     * Metodo que permite consultar toda la información de techo hacienda por plan de desarrollo
     *
     * @param idPlanDesarrollo ID pdd a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion pertinente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddTechoHaciendaPorIdProyecto(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddTechoHaciendaDTO> lista = pddTechoHaciendaMapper
                .mPTechoHaciendaEntitiesToDTO(pddTechoHaciendaRepo.obtenerTechoHaciendaPorPD(idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PdlNivelAtributoDTO por el identificador
     *
     * @param idAtributo Long que representa el identificador del PddNivelAtributoDTO
     * @return un objeto de tipo PdlNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PdlNivelAtributoDTO consultarPdlNivelAtributoPorId(Long idAtributo) throws SpddExceptions {
        return pdlNivelAtributoMapper.pdlNivelAtributoEntityToDTO(pdlNivelAtributoServiceRepo.obtener(idAtributo));
    }

    /**
     * Metodo que permite consultar todos PddMp de entidad anualizar por identificador Mp de entidad
     *
     * @param idMpEntidad Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplans
     */
    public GenericoDTO consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(Long idMpEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadAnualizarDTO> lista = pddMpEntidadAnualizarMapper.pddMpEntidadAnualizarEntitiesToDTO(
                pddMpEntidadAnualizarServiceRepo.obtenerTodosPorIdMpEntidad(idMpEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite validar Mp de entidad y vigencia
     *
     * @param idMpEntidad Long que representa el identificador de la entidad meta producto
     * @param vigencia    String que representa la Vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplans
     */
    public PddMpEntidadAnualizarDTO validarMpEntidadYVigencia(Long idMpEntidad, String vigencia) throws SpddExceptions {
        PddMpEntidadAnualizar entidadAnualizar = pddMpEntidadAnualizarServiceRepo
                .obtenerEntidadPorIdYVigencia(idMpEntidad, vigencia);

        return entidadAnualizar != null ? pddMpEntidadAnualizarMapper.pddMpEntidadAnualizarEntityToDTO(entidadAnualizar)
                : new PddMpEntidadAnualizarDTO();
    }

    /**
     * Metodo que permite obtener PddMp de entidad Anualizar por Id
     *
     * @param idMpEntidad Long que representa el identificador de la entidad meta producto
     * @return un objeto de tipo PddMpEntidadAnualizarDTO con la informacion correspondiente
     */
    public PddMpEntidadAnualizarDTO obtenerPddMpEntidadAnualizarPorId(Long idMpEntidad) {
        return pddMpEntidadAnualizarMapper
                .pddMpEntidadAnualizarEntityToDTO(pddMpEntidadAnualizarServiceRepo.obtener(idMpEntidad));
    }

    /**
     * Metodo que permite consultar todos PddMp de entidad Pot Anualizar por Identificador Mp Entidad Pot
     *
     * @param idMpEntPot long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplans
     */
    public GenericoDTO consultarTodosPddMpEntidadPotAnualizarPorIdMpEntidadPot(Long idMpEntPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadPotAnualizaDTO> lista = pddMpEntidadPotAnualizaMapper.pddMpEntidadPotAnualizarEntitiesToDTO(
                pddMpEntidadPotAnualizaServiceRepo.obtenerTodosPorIdMpEntPot(idMpEntPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos PddMp de entidad Pot por identificador MP entidad
     *
     * @param idMpEntidad Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarTodosPddMpEntidadPotPorIdMpEntidad(Long idMpEntidad) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadPotDTO> lista = pddMpEntidadPotMapper.pddMpEntidadPotEntitiesToDTO(
                pddMpEntidadPotServiceRepo.consultarTodosPddMpEntidadPotPorIdMpEntidad(idMpEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos PddMp EntPot Anualizar por Identificador MpEntPot
     *
     * @param idMpEntPot long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO consultarTodosPddMpEntPotAnualizaPorIdMpEntPot(Long idMpEntPot) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadPotAnualizaDTO> lista = pddMpEntidadPotAnualizaMapper.pddMpEntidadPotAnualizarEntitiesToDTO(
                pddMpEntidadPotAnualizaServiceRepo.obtenerTodosPorIdMpEntPot(idMpEntPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite validar por identificador Mpt Entidad y identificador ObraProyPOT
     *
     * @param idMpEntidad   Long que representa el identificador de la entidad meta producto
     * @param idObraProyPot Long que representa el identificador de la ObraProyPOT
     * @return un objeto de tipo PddMpEntidadPotDTO con la informacion correspondiente
     */
    public PddMpEntidadPotDTO validarIdMptEntYIdObraProyPot(Long idMpEntidad, Long idObraProyPot) {
        PddMpEntidadPot entidadPot = pddMpEntidadPotServiceRepo.obtenerEntidadPorIdMpEntidadYIdObraProyPot(idMpEntidad,
                idObraProyPot);

        return entidadPot != null ? pddMpEntidadPotMapper.pddMpEntidadPotEntityToDTO(entidadPot)
                : new PddMpEntidadPotDTO();
    }

    /**
     * Metodo que permite consultar PddMp EntidadPot por Id
     *
     * @param idMpEntPot long que contiene el id para filtrar la consulta
     * @return un objeto de tipo PddMpEntidadPotDTO con la informacion correspondiente
     */
    public PddMpEntidadPotDTO consultarPddMpEntidadPotPorId(Long idMpEntPot) {

        return pddMpEntidadPotMapper.pddMpEntidadPotEntityToDTO(pddMpEntidadPotServiceRepo.obtener(idMpEntPot));
    }

    /**
     * Metodo que permite consultar todos los Subniveles de un PotNivel, es decir los PotNiveles hijos de un
     * potNivelPadre. Si se envia el idNivelPotPadre null entonces buscara todos los PotNivel que tengan el
     * idPotNivelPadre null filtrados por la ramaPot, es decir los PotNivel mas superiores ya que un potNivel puede
     * tener n subniveles
     *
     * @param idNivelPotPadre Long o null que representa el identificador del potNivelPadre
     * @param idRamaPot       Long que representa el identificador de la ramaPot
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPotNivelPorIdNivelPadreYIdRamaPot(Long idNivelPotPadre, Long idRamaPot)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotNivel> listaPotNivel;
        if (idNivelPotPadre == null) {
            listaPotNivel = potNivelServiceRepo.obtenerTodosPotNivelYIdRamaPotConIdNivelPadreNULL(idRamaPot);
        } else {
            listaPotNivel = potNivelServiceRepo.obtenerPotNivelPorIdNivelPadre(idNivelPotPadre);
        }

        List<PotNivelDTO> listaPotNivelDTO = potNivelMapper.potNivelEntitiesToDTO(listaPotNivel);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPotNivelDTO));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos Pdd Meta Resultado por Identificador Problematica
     *
     * @param idProblematica long ID problematica a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMetaResultadoPorIdProblematica(Long idProblematica) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaResultadoDTO> lista = pddMetaResultadoMapper.pddMetaResultadoEntitiesToDTO(
                pddMetaResultadoServiceRepo.obtenerTodosPorIdProblematica(idProblematica));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos PddMp Entidad por Codigo Entidad
     *
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMpEntidadPorCodigoEntidad(String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadDTO> lista = pddMpEntidadMapper
                .mPEntitiesToDTO(pddMpEntidadServiceRepo.obtenerTodosPddMpEntidadPorCodigoEntidad(codigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Pdd Ajuste Concejo por Identificador Pdd
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddAjusteConcejoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddAjusteConcejoDTO> lista = pddAjusteConcejoMapper.pddAjusteConsejoEntitiesToDTO(
                pddAjusteConcejoServiceRepo.obtenerTodosPddAjusteConcejoPorIdPdd(idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Pdd Ajuste Consejo por Identificador
     *
     * @param idPddAjusteConcejo long de identificador Pdd Ajuste Concejo para consulta
     * @return un objeto de tipo PddAjusteConcejoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddAjusteConcejoDTO consultarPddAjusteConsejoPorId(Long idPddAjusteConcejo) throws SpddExceptions {
        return pddAjusteConcejoMapper
                .pddAjusteConsejoEntityToDTO(pddAjusteConcejoServiceRepo.obtener(idPddAjusteConcejo));

    }

    /**
     * Metodo que permite validar por Mp Entidad Pot y vigencia
     *
     * @param idMpEntPot long que contiene el id para filtrar
     * @param vigencia   String que representa la Vigencia
     * @return un objeto de tipo PddMpEntidadPotAnualizaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMpEntidadPotAnualizaDTO validarMpEntPotYVigencia(Long idMpEntPot, String vigencia) throws SpddExceptions {
        PddMpEntidadPotAnualiza entidadPotAnualiza = pddMpEntidadPotAnualizaServiceRepo
                .obtenerEntidadPorIdMpEntPotYVigencia(idMpEntPot, vigencia);

        return entidadPotAnualiza != null
                ? pddMpEntidadPotAnualizaMapper.pddMpEntidadPotAnualizarEntityToDTO(entidadPotAnualiza)
                : new PddMpEntidadPotAnualizaDTO();
    }

    /**
     * Metodo que permite consultar por PddMp Entidad Pot Anualiza DTO por vigencia
     *
     * @param vigencia String que representa la Vigencia
     * @return un objeto de tipo PddMpEntidadPotAnualizaDTO con la informacion correspondiente
     */
    public PddMpEntidadPotAnualizaDTO consultarPddMpEntidadPotAnualizaDTOPorVigencia(String vigencia) {
        return pddMpEntidadPotAnualizaMapper.pddMpEntidadPotAnualizarEntityToDTO(
                pddMpEntidadPotAnualizaServiceRepo.obtenerEntidadPorVigencia(vigencia));
    }

    /**
     * Metodo que permite obtener un techoHacienda por un id
     *
     * @param idTechoHacienda long de identificador Techo Hacienda
     * @return un objeto de tipo PddTechoHaciendaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddTechoHaciendaDTO obtenerPddTechoHacienda(Long idTechoHacienda) throws SpddExceptions {
        return pddTechoHaciendaMapper.pddTechoHaciendaEntityToDTO(pddTechoHaciendaRepo.obtener(idTechoHacienda));
    }

    /**
     * Metodo que permite obtener nivelAtributo por idNivel
     *
     * @param idPddNivel Long que representa el identificador del pddNivel
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPddNivelAtributoPorIdPddNivel(Long idPddNivel) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddNivelAtributoDTO> listaPddNivelAtributoDTO = pddNivelAtributoMapper
                .nivelAtributoEntitiesToDTO(pddNivelAtributoServiceRepo.obtenerTodosPorIdPddNivel(idPddNivel, null));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaPddNivelAtributoDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite obtener una lista de compromisoEspecifico por id de compromiso
     *
     * @param idPddCompromiso long de identificador Pdd compromiso
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPddCompromisoEspecificoPorIdPddCompromiso(Long idPddCompromiso) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PddCompromisoEspecificoDTO> listaPddCompromisoEspecificoDTO = pddCompromisoEspecifocMapper
                .pddCompromisoEspecificoEntitiesToDTO(
                        pddCompromisoEspecificoServiceRepo.obtenerPorIdCompromiso(idPddCompromiso));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaPddCompromisoEspecificoDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite obtener todas las PddMeta filtradas y paginadas
     *
     * @param pddMetaDTO Objeto de tipo PddMEtaDTO que contiene la informacion paginado
     * @return un objeto de GenericoDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMetaPorFiltro(PddMetaDTO pddMetaDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddMetaDTO.getPagina() == null || pddMetaDTO.getTamanioPagina() == null) {
            pddMetaDTO.setPagina(0);
            pddMetaDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(pddMetaDTO.getPagina(), pddMetaDTO.getTamanioPagina());
        FiltroDTO filtro = pddMetaServiceRepo.filtrarPorCampo(pddMetaDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PddMeta> listaPage = new PageImpl<>((List<PddMeta>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());

        List<PddMetaDTO> listaDTO = pddMetaMapper.pddMetaEntitiesToDTO(listaPage.getContent());

        for (PddMetaDTO pddMetaDTO2 : listaDTO) {
            pddMetaDTO2.setStringMagnitud(String.valueOf(pddMetaDTO2.getMagnitud()));
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener las PddObraConcreta filtradas y paginadas
     *
     * @param pddObraConcretaDTO Objeto de tipo PddObraConcretaDTO que contiene la informacion paginado
     * @return un objeto de GenericoDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddObraConcretaPorFiltro(PddObraConcretaDTO pddObraConcretaDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddObraConcretaDTO.getPagina() == null || pddObraConcretaDTO.getTamanioPagina() == null) {
            pddObraConcretaDTO.setPagina(0);
            pddObraConcretaDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddObraConcretaDTO.getPagina(), pddObraConcretaDTO.getTamanioPagina());
        FiltroDTO filtro = pddObraConcretaServiceRepo.filtrarPorCampo(pddObraConcretaDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PddObraConcreta> listaPage = new PageImpl<>((List<PddObraConcreta>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(pddObraConcretamapper.pddObraConcretaEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar todas Mp Entidad por Identificador Meta Producto
     *
     * @param idMetaProducto Long que contiene el id para filtrar la consulta
     * @return un objeto de GenericoDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodasMpEntidadPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadDTO> lista = pddMpEntidadMapper
                .mPEntitiesToDTO(pddMpEntidadServiceRepo.obtenerTodasMpEntidadPorMetaProducto(idMetaProducto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PddMpAnualizar asociados a un meta producto filtrados
     *
     * @param pddMpAnualizarDTO un DTO con la informacion requerida
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(PddMpAnualizarDTO pddMpAnualizarDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddMpAnualizarDTO.getPagina() == null || pddMpAnualizarDTO.getTamanioPagina() == null) {
            pddMpAnualizarDTO.setPagina(0);
            pddMpAnualizarDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddMpAnualizarDTO.getPagina(), pddMpAnualizarDTO.getTamanioPagina());
        FiltroDTO filtro = pddMpAnualizarServiceRepoR.obtenerTodosAsociadosAMetaProductoFiltrado(pddMpAnualizarDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());

        Page<PddMpAnualizar> listaPage = new PageImpl<>((List<PddMpAnualizar>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(pddMpAnualizarMapper.pddAnualizarEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;

    }

    /**
     * Metodo que permite obtener todos los MetaProductos Asociados a un Meta resultado filtrado
     *
     * @param pddMetaProductoDTO objeto de pdd Meta Producto DTO para consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosMetaProductosAsociadosAMetaRFiltrado(PddMetaProductoDTO pddMetaProductoDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddMetaProductoDTO.getPagina() == null || pddMetaProductoDTO.getTamanioPagina() == null) {
            pddMetaProductoDTO.setPagina(0);
            pddMetaProductoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddMetaProductoDTO.getPagina(), pddMetaProductoDTO.getTamanioPagina());
        FiltroDTO filtro = pddMetaProductoServiceRepo.obtenerTodosMetaProductosAsociadosAMetaRFiltrado(
                pddMetaProductoDTO, pageRequest.getOffset(), pageRequest.getPageSize());

        Page<PddMetaProducto> listaPage = new PageImpl<>((List<PddMetaProducto>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(new ArrayList<>(pddMetaProductoMapper.metaEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PddMpIndicadores asociados a un metaproducto
     *
     * @param pddMpIndicadorDTO objeto de pdd Mp Indicador DTO para consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(PddMpIndicadorDTO pddMpIndicadorDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddMpIndicadorDTO.getPagina() == null || pddMpIndicadorDTO.getTamanioPagina() == null) {
            pddMpIndicadorDTO.setPagina(0);
            pddMpIndicadorDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddMpIndicadorDTO.getPagina(), pddMpIndicadorDTO.getTamanioPagina());
        FiltroDTO filtro = pddMpIndicadorServiceRepo.obtenerTodosAsociadosAMetaProductoFiltrado(pddMpIndicadorDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());

        Page<PddMpIndicador> listaPage = new PageImpl<>((List<PddMpIndicador>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(pddMpIndicadorMapper.mpIndicadorEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PddMpIndicadorEntidad asociados a un MpIndicador
     *
     * @param idMetaProdInd Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(Long idMetaProdInd)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpIndicadorEntidadDTO> lista = pddMpIndicadorEntidadMapper.indicadorEntidadEntitiesToDTO(
                pddMpIndicadorEntidadServiceRepo.obtenerTodosAsociadosAMPIndicador(idMetaProdInd));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos Pdd Nivel Atributo por Identificador Pdd Nivel
     *
     * @param idPddNivel Long que representa el identificador del pddNivel
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     */
    public GenericoDTO obtenerTodosPddNivelAtributoPorIdPddNivel(Long idPddNivel) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddNivelAtributoDTO> lista = pddNivelAtributoMapper
                .nivelAtributoEntitiesToDTO(pddNivelAtributoServiceRepo.obtenerTodosPorIdPddNivel(idPddNivel, null));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos Pdd Nivel Atributo Ppi por Identificador Atributo
     *
     * @param idAtributo Long que contiene el id del Atributo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     */
    public GenericoDTO consultarTodosPddNivelAtribPpiPorIdAtributo(Long idAtributo) {
        GenericoDTO respuesta = new GenericoDTO();

        List<PddNivelAtribPpiDTO> lista = pddNivelAtribPpiMapper.pddNivelAtrPpiEntitiesToDTO(
                pddNivelAtribPpiServiceRepo.obtenerodosPddNivelAtribPpiPorIdAtributo(idAtributo));

        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar total Anualizacion
     *
     * @param idMpEntidad Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarTotalAnualizacion(Long idMpEntidad) throws SpddExceptions {

        return pddMpEntidadAnualizarServiceRepo.obtenerTotalAnualizacion(idMpEntidad);
    }

    /**
     * Metodo que permite consultar todos Pdd Ajuste Consejo por Filtro
     *
     * @param pddAjusteConcejoDTO objeto de tipo PddAjusteConcejoDTO que contiene la informacion necesaria para filtrar
     *                            la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddAjusteConsejoPorFiltro(PddAjusteConcejoDTO pddAjusteConcejoDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddAjusteConcejoDTO.getPagina() == null || pddAjusteConcejoDTO.getTamanioPagina() == null) {
            pddAjusteConcejoDTO.setPagina(0);
            pddAjusteConcejoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddAjusteConcejoDTO.getPagina(), pddAjusteConcejoDTO.getTamanioPagina());
        FiltroDTO filtro = pddAjusteConcejoServiceRepo.filtrarPorCampo(pddAjusteConcejoDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PddAjusteConcejo> listaPage = new PageImpl<>((List<PddAjusteConcejo>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        List<PddAjusteConcejo> lista = new ArrayList<PddAjusteConcejo>();

        // Se realiza este filtrado aqui en el consultar debido a que Justificacion es
        // un campo CLOB y no se
        // permite el ordenamiento por campos CLOB desde la BD
//		if(pddAjusteConcejoDTO.getColumnaOrdenar().equalsIgnoreCase("justificacion"))
//		{
//			if (pddAjusteConcejoDTO.getTipoOrden().equalsIgnoreCase("ASC"))
//			{
//				lista = listaPage.getContent().stream().sorted(Comparator.comparing(PddAjusteConcejo::getJustificacion)).collect(Collectors.toList());
//			}
//			else
//			{
//				lista = listaPage.getContent().stream().sorted(Comparator.comparing(PddAjusteConcejo::getJustificacion).reversed()).collect(Collectors.toList());;
//
//			}
//		}
//		else
//		{
//			lista = listaPage.getContent();
//		}

        respuesta.setLstObjectsDTO(new ArrayList<>(pddAjusteConcejoMapper.pddAjusteConsejoEntitiesToDTO(lista)));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos Pdd Tema Transversal por Filtro
     *
     * @param pddTemaTransversalDTO objeto de tipo PddTemaTransversalDTO que contiene la informacion para filtrar la
     *                              consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddTemaTransversalPorFiltro(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddTemaTransversalDTO.getPagina() == null || pddTemaTransversalDTO.getTamanioPagina() == null) {
            pddTemaTransversalDTO.setPagina(0);
            pddTemaTransversalDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddTemaTransversalDTO.getPagina(),
                pddTemaTransversalDTO.getTamanioPagina());
        FiltroDTO filtro = pddTemaTransversalServiceRepo.filtrarPorCampo(pddTemaTransversalDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PddTemaTransversal> listaPage = new PageImpl<>((List<PddTemaTransversal>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(pddTemaTransversalMapper.pddTemaTransversalEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos Pdd Subtema Transversal por Filtro
     *
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO que contiene la informacion para la
     *                                 consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddSubtemaTransversalPorFiltro(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddSubtemaTransversalDTO.getPagina() == null || pddSubtemaTransversalDTO.getTamanioPagina() == null) {
            pddSubtemaTransversalDTO.setPagina(0);
            pddSubtemaTransversalDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddSubtemaTransversalDTO.getPagina(),
                pddSubtemaTransversalDTO.getTamanioPagina());
        FiltroDTO filtro = pddSubtemaTransversalServiceRepo.filtrarPorCampo(pddSubtemaTransversalDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PddSubtemaTransversal> listaPage = new PageImpl<>(
                (List<PddSubtemaTransversal>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(new ArrayList<>(
                pddSubtemaTransversalMapper.pddSubtemaTransversalEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos Pdd Subtema Entidad por Identificador Subtema
     *
     * @param idSubtema Long que contiene el id del Subtema para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddSubtemaEntidadPorIdSubtema(Long idSubtema) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddSubtemaEntidadDTO> lista = pddSubtemaEntidadMapper
                .pddSubtemaEntidadEntitiesToDTO(pddSubtemaEntidadServiceRepo.obtenerPorIdSubtema(idSubtema));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obterner Entidad por Identificador tema
     *
     * @param idTema Long que contiene el id del tema para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEntidadPorIdTema(Long idTema) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddSubtemaEntidadDTO> lista = pddSubtemaEntidadMapper
                .pddSubtemaEntidadEntitiesToDTO(pddSubtemaEntidadServiceRepo.obtenerEntidadPorIdTema(idTema));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite validar Pdd Tema Transversal por Descripcion y Identificador Plan Desarrollo
     *
     * @param descripcion      String que representa la descripcion por la cual se va a validar
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo PddTemaTransversalDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddTemaTransversalDTO validarPddTemaTranversalPorDescripcionYIdPlanDesarrollo(String descripcion,
                                                                                         Long idPlanDesarrollo) throws SpddExceptions {
        PddTemaTransversal pddTemaTransversal = pddTemaTransversalServiceRepo
                .obtenerPorDescripcionYIdPlanDesarrollo(descripcion, idPlanDesarrollo);

        return pddTemaTransversal != null ? pddTemaTransversalMapper.pddTemaTransversalEntityToDTO(pddTemaTransversal)
                : new PddTemaTransversalDTO();
    }

    /**
     * Metodo que permite consultar Pdd Tema Transversal por Identificador
     *
     * @param idPddTemaTransversal long del identificador Pdd Tema Transversal para consulta
     * @return un objeto de tipo PddTemaTransversalDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddTemaTransversalDTO consultarPddTemaTransversalPorId(Long idPddTemaTransversal) throws SpddExceptions {

        return pddTemaTransversalMapper
                .pddTemaTransversalEntityToDTO(pddTemaTransversalServiceRepo.obtener(idPddTemaTransversal));

    }

    /**
     * Metodo que permite validar Pdd Subtema Tranversal por Descripcion y Identificador tema
     *
     * @param descripcion String que representa la descripcion por la cual se va a validar
     * @param idTema      Long que contiene el id del tema para filtrar la consulta
     * @return un objeto de tipo PddSubtemaTransversalDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddSubtemaTransversalDTO validarPddSubtemaTransversalPorDescripcionYIdTema(String descripcion, Long idTema)
            throws SpddExceptions {
        PddSubtemaTransversal pddSubtemaTransversal = pddSubtemaTransversalServiceRepo
                .obtenerPorDescripcionYIdTema(descripcion, idTema);

        return pddSubtemaTransversal != null
                ? pddSubtemaTransversalMapper.pddSubtemaTransversalEntityToDTO(pddSubtemaTransversal)
                : new PddSubtemaTransversalDTO();
    }

    /**
     * Metodo que permite consultar Pdd Subtema Transversal por Identificador
     *
     * @param idPddSubtemaTransversal long de identificador Pdd subtema Transversal para consulta
     * @return un objeto de tipo PddSubtemaTransversalDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddSubtemaTransversalDTO consultarPddSubtemaTransversalPorId(Long idPddSubtemaTransversal)
            throws SpddExceptions {
        return pddSubtemaTransversalMapper
                .pddSubtemaTransversalEntityToDTO(pddSubtemaTransversalServiceRepo.obtener(idPddSubtemaTransversal));
    }

    /**
     * Metodo que permite validar Pdd Subtema Entidad por Identificador Subtema y Codigo Entidad
     *
     * @param idSubtema     Long que contiene el id del Subtema para filtrar la consulta
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo PddSubtemaEntidadDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddSubtemaEntidadDTO validarPddSubtemaEntidadPorIdSubtemaYCodigoEntidad(Long idSubtema, String codigoEntidad)
            throws SpddExceptions {
        PddSubtemaEntidad pddSubtemaEntidad = pddSubtemaEntidadServiceRepo.obtenerPorIdSubtemaYCodigoEntidad(idSubtema,
                codigoEntidad);

        return pddSubtemaEntidad != null ? pddSubtemaEntidadMapper.pddSubtemaEntidadEntityToDTO(pddSubtemaEntidad)
                : new PddSubtemaEntidadDTO();
    }

    /**
     * Metodo que permite consultar Pdd Subtema Entidad por Identificador
     *
     * @param idPddSubtemaEntidad long de identificador Pdd Subtema Entidad para consulta
     * @return un objeto de tipo PddSubtemaEntidadDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddSubtemaEntidadDTO consultarPddSubtemaEntidadPorId(Long idPddSubtemaEntidad) throws SpddExceptions {
        return pddSubtemaEntidadMapper
                .pddSubtemaEntidadEntityToDTO(pddSubtemaEntidadServiceRepo.obtener(idPddSubtemaEntidad));
    }

    /**
     * Metodo que permite obtener una lista de PddMpAnualizarDTO asociados a un MP
     *
     * @param idMetaProducto Long que contiene el id para filtrar la consulta
     * @return una lista de tipo PddMpAnualizarDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PddMpAnualizarDTO> obtenerMpAnualizarPorMetaProducto(Long idMetaProducto) throws SpddExceptions {

        return pddMpAnualizarMapper.pddAnualizarEntitiesToDTO(
                pddMpAnualizarServiceRepoR.obtenerMpAnualizarPorMetaProducto(idMetaProducto));

    }

    /**
     * Metodo que permite consultar todos Pdd Mp Entidad
     *
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMpEntidad() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadDTO> lista = pddMpEntidadMapper.mPEntitiesToDTO(pddMpEntidadServiceRepo.obtenerTodos());
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos Pot Obra
     *
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPotObra() throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<PotObraDTO> listaDTO = potObraMapper.potObraEntitiesToDTO(potObraServiceRepo.obtenerTodos());
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite Obtener Bloqueo Carga
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo long con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public Long obtenerBloqueoCarga(Long id) throws SpddExceptions {
        return pddServiceRepo.obtenerBloqueoCarga(id);
    }

    /**
     * Metodo que permite obtener Pdd Mp Entidad por Obra Pot
     *
     * @param idObraProyPot Long que representa el identificador de la PotObra para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     */
    public GenericoDTO obtenerPddMpEntidadPorObraPot(Long idObraProyPot) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadPotDTO> listaDTO = pddMpEntidadPotMapper
                .pddMpEntidadPotEntitiesToDTO(pddMpEntidadPotServiceRepo.obtenerPddMpEntidadPorObraPot(idObraProyPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los pddNivelAtributo segun su padre y segun la entidad. (Esta consulta se
     * utiliza en el capitulo 16 de IP para traer los pddNivelAtributo filtrados por la entidad cuando esta es
     * seleccionada)
     *
     * @param idAtributoPadre Long que representa el identificador del atributo padre
     * @param codigoEntidad   String que representa el identificador de la entidad
     * @return una lista de tipo pddNivelAtributo con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddNivelAtributoPorIdAtributoPadreYCodigoEntidad(Long idAtributoPadre,
                                                                                      String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddNivelAtributoDTO> listaDTO = pddNivelAtributoMapper
                .nivelAtributoEntitiesToDTO(pddNivelAtributoServiceRepo
                        .obtenerTodosPorIdAtributoPadreYCodigoEntidad(idAtributoPadre, codigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los pddNivelAtributo segun su nivel y segun la entidad. (Esta consulta se
     * utiliza en el capitulo 16 de IP para traer los todos pddNivelAtributo filtrados por la entidad cuando esta es
     * seleccionada, para mostrar todos los Atributos que pueden ser seleccionados como padre)
     *
     * @param idPddNivel    Long que contiene el id del plan de desarrollo nivel para filtrar la consulta
     * @param codigoEntidad String que representa el identificador de la entidad
     * @return una lista de tipo pddNivelAtributo con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivelYCodigoEntidad(Long idPddNivel, String codigoEntidad)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddNivelAtributoDTO> listaDTO = pddNivelAtributoMapper.nivelAtributoEntitiesToDTO(
                pddNivelAtributoServiceRepo.obtenerTodosPorIdPddNivelYCodigoEntidad(idPddNivel, codigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todo los PddnivelAtributos filtrados por sus campos
     *
     * @param pddNivelAtributoDTO Objeto de tipo PddNivelAtributoDTO con la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddNivelAtributofiltrados(PddNivelAtributoDTO pddNivelAtributoDTO)
            throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        if (pddNivelAtributoDTO.getPagina() == null || pddNivelAtributoDTO.getTamanioPagina() == null) {
            pddNivelAtributoDTO.setPagina(0);
            pddNivelAtributoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddNivelAtributoDTO.getPagina(), pddNivelAtributoDTO.getTamanioPagina());
        FiltroDTO filtro = pddNivelAtributoServiceRepo.obtenerTodosfiltrados(pddNivelAtributoDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PddNivelAtributo> listaPage = new PageImpl<>((List<PddNivelAtributo>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        List<PddNivelAtributo> listaPddNivelAtributo = new ArrayList<PddNivelAtributo>();

        Float ponderacionTotal = new Float(0.0);

        if (pddNivelAtributoDTO.getIdAtributoPadre() != null) {

            PddNivelAtributoDTO pddNivelAtributoPadre = pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(pddNivelAtributoServiceRepo.obtener(pddNivelAtributoDTO.getIdAtributoPadre()));

            PddNivelDTO pddNivelDeAtributoPadre = pddNivelMapper.pddNivelEntityToDTO(pddNivelServiceRepo.obtener(pddNivelAtributoPadre.getIdPddNivel()));
            List<PddNivelDTO> listaPddNivelDTO = pddNivelMapper.pddNivelEntitiesToDTO(pddNivelServiceRepo.obtenerPorIdPlanDesarrollo(pddNivelAtributoPadre.getIdPlanDesarrollo()));

            if (pddNivelDeAtributoPadre.getCodNivel() < new Long(listaPddNivelDTO.size())) {
                PddNivelDTO pddNivelDTOAux = listaPddNivelDTO.get(Integer.parseInt(pddNivelDeAtributoPadre.getCodNivel().toString()));

                listaPddNivelAtributo = pddNivelAtributoServiceRepo
                        .obtenerTodosPorIdPddNivel(pddNivelDTOAux.getIdPddNivel(), null);

            }

            ponderacionTotal = pddNivelAtributoServiceRepo
                    .obtenerPonderacionTotalDeTodosPorIAtributoPadre(pddNivelAtributoDTO.getIdAtributoPadre());
        } else {

            listaPddNivelAtributo = pddNivelAtributoServiceRepo
                    .obtenerTodosPorIdPddNivel(pddNivelAtributoDTO.getIdPddNivel(), null);

            ponderacionTotal = pddNivelAtributoServiceRepo
                    .obtenerPonderacionTotalDeTodosPorIdPddNivel(pddNivelAtributoDTO.getIdPddNivel());
        }

        ponderacionTotal = appDataUtil.formatearDecimales(ponderacionTotal, 2);

        if (listaPddNivelAtributo != null && !listaPddNivelAtributo.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaPddNivelAtributo.get(listaPddNivelAtributo.size() - 1).getNumero()
                    + 1;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        respuesta.setTotalPonderacion(ponderacionTotal != null ? ponderacionTotal : new Float(0.0));
        respuesta.setLstObjectsDTO(
                new ArrayList<>(pddNivelAtributoMapper.nivelAtributoEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos Meta Resultado por Identificador Pdd
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return una lista de tipo PddMetaResultadoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PddMetaResultadoDTO> obtenerTodosMetaResultadoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {

        List<PddMetaResultadoDTO> listPddMetaResultadoDTO = pddMetaResultadoMapper
                .pddMetaResultadoEntitiesToDTO(pddMetaResultadoServiceRepo.obtenerTodosPorIdPdd(idPlanDesarrollo));

        return listPddMetaResultadoDTO;
    }

    /**
     * Metodo que permite obtener todos los MpEntidad por idPlanDesarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return una lista de tipo PddMpEntidadDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PddMpEntidadDTO> obtenerTodosMpEntidadPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {

        return pddMpEntidadMapper
                .mPEntitiesToDTO(pddMpEntidadServiceRepo.obtenerTodosMpEntidadPorPdd(idPlanDesarrollo));
    }

    /**
     * Metodo que permite obtener todos los PddMpEntidad filtrados por sus campos
     *
     * @param pddMpEntidadDTO objeto de tipo PddMpEntidadDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMpEntidadFiltrados(PddMpEntidadDTO pddMpEntidadDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddMpEntidadDTO.getPagina() == null || pddMpEntidadDTO.getTamanioPagina() == null) {
            pddMpEntidadDTO.setPagina(0);
            pddMpEntidadDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddMpEntidadDTO.getPagina(), pddMpEntidadDTO.getTamanioPagina());
        FiltroDTO filtro = pddMpEntidadServiceRepo.obtenerTodosFiltrados(pddMpEntidadDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PddMpEntidad> listaPage = new PageImpl<>((List<PddMpEntidad>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());
        respuesta.setLstObjectsDTO(new ArrayList<>(pddMpEntidadMapper.mPEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener las competencias asociadas filtradas
     *
     * @param peticion PddCompetenciaAsociadaDTO objeto de tipo PddCompetenciaAsociadaDTO que contiene la informacion
     *                 para filtrar
     * @return un objeto de tipo GenericoDTO con la lista de PddCompetenciaAsociadaDTO filtradas por campos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosCompentenciaAsociadaFiltrado(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions {
        GenericoDTO res = new GenericoDTO();
        if (peticion.getPagina() == null && peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = pddCompetenciaAsociadaServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PddCompetenciaAsociada> listaPage = new PageImpl<>(
                (List<PddCompetenciaAsociada>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
        res.setLstObjectsDTO(new ArrayList<>(
                pddCompetenciaAsociadaMapper.pddCompetenciasAsociadasEntitiesToDTO(listaPage.getContent())));
        res.setTotal(listaPage.getTotalElements());
        return res;
    }

    /**
     * Metodo que permite obtener todas las metas de producto asociadas a una meta de resultado
     *
     * @param idMetaResultado identificador de la meta de resultado
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMetaProductoPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaProductoDTO> listaDTO = pddMetaProductoMapper.metaEntitiesToDTO(
                pddMetaProductoServiceRepo.obtenerTodosPddMetaProductoPorIdMetaResultado(idMetaResultado));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los indicadores cargados de un archivo es decir los indicadores de la bateria
     *
     * @return una lista de indicadores
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddIndicadorCargadoDeArchivo() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddIndicadorDTO> listaDTO = pddIndicadorMapper
                .pddIndicadorEntitiesToDTO(pddIndicadorServiceRepo.obtenerTodosCargadoDeArchivo());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los indicadores cargados de un archivo es decir los indicadores de la bateria
     * mas la opcion de "Otro Indicador"
     *
     * @return una lista de indicadores de tipo PddIndicadorDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddIndicadorCargadoDeArchivoMasOtroIndicador() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddIndicadorDTO> listaDTO = pddIndicadorMapper
                .pddIndicadorEntitiesToDTO(pddIndicadorServiceRepo.obtenerTodosCargadoDeArchivo());
        PddIndicadorDTO auxiliar = new PddIndicadorDTO();
        auxiliar.setIdIndicador(-1L);
        auxiliar.setNombre("Otro Indicador");
        listaDTO.add(auxiliar);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite filtrar por algun campo en especifico de PdlNivelAtributo
     *
     * @param pdlNivelAtributoDTO objeto DTO de tipo PdlNivelAtributoDTO que contiene la informacion para filtrar.
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions Excepcion propia que puede ser lanzada
     */
    public GenericoDTO consultarTodospdlNivelAtributoFiltrado(PdlNivelAtributoDTO pdlNivelAtributoDTO)
            throws SpddExceptions {
        GenericoDTO res = new GenericoDTO();
        if (pdlNivelAtributoDTO.getPagina() == null && pdlNivelAtributoDTO.getTamanioPagina() == null) {
            pdlNivelAtributoDTO.setPagina(0);
            pdlNivelAtributoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pdlNivelAtributoDTO.getPagina(), pdlNivelAtributoDTO.getTamanioPagina());
        FiltroDTO filtro = pdlNivelAtributoServiceRepo.obtenerTodosFiltrado(pdlNivelAtributoDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<PdlNivelAtributo> listaPage = new PageImpl<>((List<PdlNivelAtributo>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        List<PdlNivelAtributo> lista = new ArrayList<PdlNivelAtributo>();

        Float ponderacionTotal = new Float(0.0);

        if (pdlNivelAtributoDTO.getIdAtributoPadre() != null) {

            PdlNivelAtributoDTO pdlNivelAtributoPadre = pdlNivelAtributoMapper.pdlNivelAtributoEntityToDTO(pdlNivelAtributoServiceRepo.obtener(pdlNivelAtributoDTO.getIdAtributoPadre()));

            PdlNivelDTO pdlNivelDeAtributoPadre = pdlNivelMapper.pdlNivelEntityToDTO(pdlNivelServiceRepo.obtener(pdlNivelAtributoPadre.getIdPdlNivel()));
            List<PdlNivelDTO> listaPdlNivelDTO = pdlNivelMapper.pdlNivelEntitiesToDTO(pdlNivelServiceRepo.obtenerPdlNivelPorIdPlanLocal(pdlNivelAtributoPadre.getIdPlanLocal()));

            if (pdlNivelAtributoPadre.getCodigoPdlNivel() < new Long(listaPdlNivelDTO.size())) {
                PdlNivelDTO pdlNivelDTOAux = listaPdlNivelDTO.get(Integer.parseInt(pdlNivelDeAtributoPadre.getCodNivel().toString()));

                lista = pdlNivelAtributoServiceRepo.obtenerTodosPorIdPdlNivel(pdlNivelDTOAux.getIdPdlNivel());
            }

            ponderacionTotal = pdlNivelAtributoServiceRepo
                    .obtenerPonderacionTotalDeTodosPorIAtributoPadre(pdlNivelAtributoDTO.getIdAtributoPadre());
        } else {

            lista = pdlNivelAtributoServiceRepo.obtenerTodosPorIdPdlNivel(pdlNivelAtributoDTO.getIdPdlNivel());

            ponderacionTotal = pdlNivelAtributoServiceRepo
                    .obtenerPonderacionTotalDeTodosPorIdPddNivel(pdlNivelAtributoDTO.getIdPdlNivel());
        }

        ponderacionTotal = appDataUtil.formatearDecimales(ponderacionTotal, 2);

        if (lista != null && !lista.isEmpty()) {
            Long numeroConsecutivoSiguiente = lista.get(lista.size() - 1).getNumero() + 1;
            res.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            res.setNumeroConsecutivo(1L);
        }

        res.setTotalPonderacion(ponderacionTotal != null ? ponderacionTotal : new Float(0.0));
        res.setLstObjectsDTO(
                new ArrayList<>(pdlNivelAtributoMapper.nivelAtributoEntitiesToDTO(listaPage.getContent())));
        res.setTotal(listaPage.getTotalElements());
        return res;
    }

    /**
     * Metodo que permite obetner un PdlNivelAtributo por medio del numero, el identificador del nivel y el
     * identificador del pdl atributo padre al que esta relacionado
     *
     * @param numero          string que representa el numero del nivel atributo
     * @param idPddNivel      Long que representa el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que representa el identificador del atributo padre
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PdlNivelAtributoDTO consultarPdlNivelAtributoPorNumeroYIdPddNivelYIdAtributoPadre(Long numero,
                                                                                             Long idPddNivel, Long idAtributoPadre) throws SpddExceptions {
        PdlNivelAtributo pdlNivelAtributo = pdlNivelAtributoServiceRepo
                .obtenerPorNumeroYIdPddNivelYIdAtributoPadre(numero, idPddNivel, idAtributoPadre);

        return pdlNivelAtributo != null ? pdlNivelAtributoMapper.pdlNivelAtributoEntityToDTO(pdlNivelAtributo)
                : new PdlNivelAtributoDTO();
    }

    /**
     * Metodo que permite obtener todas las anualizaciones techoHacienda asociadas a un pdd
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo para validar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO validarAsociacionesTechoHacienda(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddTechoHaciendaDTO> listaDTO = pddTechoHaciendaMapper
                .mPTechoHaciendaEntitiesToDTO(pddTechoHaciendaRepo.validarAsociacionesTechoHacienda(idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las anualizaciones mpmAnualizar asociadas a un pdd
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO validarAsociacionesMpAnualizar(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        List<PddMpAnualizarDTO> listaDTO = pddMpAnualizarMapper
                .pddAnualizarEntitiesToDTO(pddMpAnualizarServiceRepo.validarAsociacionesMpAnualizar(idPlanDesarrollo));

        List<PddMpAnualizarDTO> listaDTO2 = pddMpAnualizarMapper.pddAnualizarEntitiesToDTO(
                pddMpAnualizarServiceRepo.validarAsociacionesMpAnualizarDos(idPlanDesarrollo));

        List<PddMpAnualizarDTO> listaDTO3 = pddMpAnualizarMapper.pddAnualizarEntitiesToDTO(
                pddMpAnualizarServiceRepo.validarAsociacionesMpAnualizarTres(idPlanDesarrollo));

        List<PddMpAnualizarDTO> listaDTO4 = pddMpAnualizarMapper.pddAnualizarEntitiesToDTO(
                pddMpAnualizarServiceRepo.validarAsociacionesMpAnualizarCuatro(idPlanDesarrollo));

        List<PddMpAnualizarDTO> listaDTOFinal = new ArrayList<PddMpAnualizarDTO>();
        listaDTOFinal.addAll(listaDTO);
        listaDTOFinal.addAll(listaDTO2);
        listaDTOFinal.addAll(listaDTO3);
        listaDTOFinal.addAll(listaDTO4);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTOFinal));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las anualizaciones mpEntidadAnualizar asociadas a un pdd
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO validarAsociacionesMpEntidadAnualizar(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        List<PddMpEntidadAnualizarDTO> listaDTO = pddMpEntidadAnualizarMapper.pddMpEntidadAnualizarEntitiesToDTO(
                pddMpEntidadAnualizarServiceRepo.validarAsociacionesMpEntidadAnualizar(idPlanDesarrollo));

        List<PddMpEntidadAnualizarDTO> listaDTO2 = pddMpEntidadAnualizarMapper.pddMpEntidadAnualizarEntitiesToDTO(
                pddMpEntidadAnualizarServiceRepo.validarAsociacionesMpEntidadAnualizarDos(idPlanDesarrollo));

        List<PddMpEntidadAnualizarDTO> listaDTO3 = pddMpEntidadAnualizarMapper.pddMpEntidadAnualizarEntitiesToDTO(
                pddMpEntidadAnualizarServiceRepo.validarAsociacionesMpEntidadAnualizarTres(idPlanDesarrollo));

        List<PddMpEntidadAnualizarDTO> listaDTO4 = pddMpEntidadAnualizarMapper.pddMpEntidadAnualizarEntitiesToDTO(
                pddMpEntidadAnualizarServiceRepo.validarAsociacionesMpEntidadAnualizarCuatro(idPlanDesarrollo));

        List<PddMpEntidadAnualizarDTO> listaDTOFinal = new ArrayList<PddMpEntidadAnualizarDTO>();
        listaDTOFinal.addAll(listaDTO);
        listaDTOFinal.addAll(listaDTO2);
        listaDTOFinal.addAll(listaDTO3);
        listaDTOFinal.addAll(listaDTO4);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTOFinal));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las anualizaciones mpEntidadPotAnualizar asociadas a un pdd
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO validarAsociacionesMpEntidadPotAnualizar(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        List<PddMpEntidadPotAnualizaDTO> listaDTO = pddMpEntidadPotAnualizaMapper.pddMpEntidadPotAnualizarEntitiesToDTO(
                pddMpEntidadPotAnualizaServiceRepo.validarAsociacionesMpEntidadPotAnualizar(idPlanDesarrollo));

        List<PddMpEntidadPotAnualizaDTO> listaDTO2 = pddMpEntidadPotAnualizaMapper
                .pddMpEntidadPotAnualizarEntitiesToDTO(pddMpEntidadPotAnualizaServiceRepo
                        .validarAsociacionesMpEntidadPotAnualizarDos(idPlanDesarrollo));

        List<PddMpEntidadPotAnualizaDTO> listaDTO3 = pddMpEntidadPotAnualizaMapper
                .pddMpEntidadPotAnualizarEntitiesToDTO(pddMpEntidadPotAnualizaServiceRepo
                        .validarAsociacionesMpEntidadPotAnualizarTres(idPlanDesarrollo));

        List<PddMpEntidadPotAnualizaDTO> listaDTO4 = pddMpEntidadPotAnualizaMapper
                .pddMpEntidadPotAnualizarEntitiesToDTO(pddMpEntidadPotAnualizaServiceRepo
                        .validarAsociacionesMpEntidadPotAnualizarCuatro(idPlanDesarrollo));

        List<PddMpEntidadPotAnualizaDTO> listaDTOFinal = new ArrayList<PddMpEntidadPotAnualizaDTO>();
        listaDTOFinal.addAll(listaDTO);
        listaDTOFinal.addAll(listaDTO2);
        listaDTOFinal.addAll(listaDTO3);
        listaDTOFinal.addAll(listaDTO4);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTOFinal));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las anualizaciones mpIndicadorAnualizar asociadas a un pdd
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO validarAsociacionesMpIndicadorAnualizar(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        List<PddMpIndicadorAnualizarDTO> listaDTO = pddMpIndicadorAnualizarMapper.pddMpIndicadorAnualizarEntitiesToDTO(
                pddMpIndicadorAnualizarServiceRepo.validarAsociacionesMpIndicadorAnualizar(idPlanDesarrollo));

        List<PddMpIndicadorAnualizarDTO> listaDTO2 = pddMpIndicadorAnualizarMapper.pddMpIndicadorAnualizarEntitiesToDTO(
                pddMpIndicadorAnualizarServiceRepo.validarAsociacionesMpIndicadorAnualizarDos(idPlanDesarrollo));

        List<PddMpIndicadorAnualizarDTO> listaDTO3 = pddMpIndicadorAnualizarMapper.pddMpIndicadorAnualizarEntitiesToDTO(
                pddMpIndicadorAnualizarServiceRepo.validarAsociacionesMpIndicadorAnualizarTres(idPlanDesarrollo));

        List<PddMpIndicadorAnualizarDTO> listaDTO4 = pddMpIndicadorAnualizarMapper.pddMpIndicadorAnualizarEntitiesToDTO(
                pddMpIndicadorAnualizarServiceRepo.validarAsociacionesMpIndicadorAnualizarCuatro(idPlanDesarrollo));

        List<PddMpIndicadorAnualizarDTO> listaDTOFinal = new ArrayList<PddMpIndicadorAnualizarDTO>();
        listaDTOFinal.addAll(listaDTO);
        listaDTOFinal.addAll(listaDTO2);
        listaDTOFinal.addAll(listaDTO3);
        listaDTOFinal.addAll(listaDTO4);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTOFinal));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los metaProducto por pdd
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddMetaProductoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaProductoDTO> listaDTO = pddMetaProductoMapper
                .metaEntitiesToDTO(pddMetaProductoServiceRepo.obtenerTodosPddMetaProductoPorIdPdd(idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite Cargar Meta Plan
     *
     * @param id_pa_actividad Long que contiene el id pa actividad para realizar el cargue
     * @param id_pa_ubicacion Long que contiene el id pa ubicacion para realizar el cargue
     * @return un objeto de tipo String con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */

    public String cargarMetaPlan(Long id_pa_actividad, Long id_pa_ubicacion) throws SpddExceptions {
        String respuesta = pddMetaProductoServiceRepo.cargarMetaPlan(id_pa_actividad, id_pa_ubicacion);
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos Niveles Pot Vacios por Rama Pot
     *
     * @param idRamaPot Long que representa el identificador de la rama pot
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosNivelesPotVaciosPorRamaPot(Long idRamaPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotNivelDTO> listaNivelPot = potNivelMapper
                .potNivelEntitiesToDTO(potNivelServiceRepo.obtenerTodosNivelesVaciosPorRama(idRamaPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaNivelPot));
        return respuesta;
    }

    /**
     * Metodo que Obtiene la estructura con niveles del POT para poder mandejar los datos a nivel de reporte
     *
     * @param id Long que representa el identificador
     * @return el registro encontrado
     */
    public List<Object[]> estructuraNivelPOT(Long id) {
        return iReportsComponentServiceRepo.estructuraNivelPOT(id);
    }

    /**
     * Metodo que permite obtener Pdd Nivel Atributo Ppi por Identificador Atributo y Vigencia
     *
     * @param idAtributo Long que contiene el identificador del Atributo
     * @param vigencia   String que representa la Vigencia
     * @return un objeto de tipo PddNivelAtribPpiDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelAtribPpiDTO obtenerPddNivelAtribPpiPorIdAtributoYVigencia(Long idAtributo, String vigencia)
            throws SpddExceptions {
        PddNivelAtribPpiDTO respuesta = new PddNivelAtribPpiDTO();
        respuesta = pddNivelAtribPpiMapper.pddNivelAtrPpiEntityToDTO(
                pddNivelAtribPpiServiceRepo.obtenerPddNivelAtribPpiPorIdAtributoYVigencia(idAtributo, vigencia));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pdd Nivel Atributo Entidad Ppi por Identirficador Atributo Vigencia y Codigo Entidad
     *
     * @param idAtributo    Long que contiene el identificador del Atributo
     * @param vigencia      String que representa la Vigencia
     * @param codigoEntidad String que contiene el codigo de la entidad
     * @return un objeto de tipo PddNivelAtribEntPpiDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelAtribEntPpiDTO obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(Long idAtributo,
                                                                                                String vigencia, String codigoEntidad) throws SpddExceptions {
        PddNivelAtribEntPpiDTO respuesta = new PddNivelAtribEntPpiDTO();
        respuesta = pddNivelAtribEntPpiMapper.pddNivelAtribEntPpiEntityToDTO(pddNivelAtribEntPpiServiceRepo
                .obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(idAtributo, vigencia, codigoEntidad));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las versiones asociadas a un PDD
     *
     * @param idPlanDesarrollo identificador del plan de desarrollo
     * @return List de HisVPdd con la lista requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerVersionesAsociadasAPDDPorIdPDD(Long idPlanDesarrollo) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<HisVPddDTO> consultaHis = hisVPddMapper
                .hisPddEntitiesToDTO(iHisVPddServiceRepo.obtenerVersionesAsociadasAPDDPorIdPDD(idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(consultaHis));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todas las meta resultados que estan asociados al PDD al cual esta asociado el PDL y
     * que estan disponibles para ser asociadas a un PDL es decir no estan asociados a otro proyectoEstrategico
     * (pddNivelAtributo de ultimo nivel)
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo al cual se le quiere
     *                         consultar las meta resultados
     * @param idPlanLocal      Long que representa el identificador del plan de desarrollo local por el que se desea
     *                         buscar
     * @return una lista de tipo PddMetaResultado con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(Long idPlanDesarrollo,
                                                                                   Long idPlanLocal) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaResultadoDTO> listaDTO = pddMetaResultadoMapper.pddMetaResultadoEntitiesToDTO(
                pddMetaResultadoServiceRepo.obtenerTodosDisponiblesParaAsociarAPdl(idPlanDesarrollo, idPlanLocal));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todas las meta resultados que estan asociados al PDD, al cual esta asociado el PDL.
     * La diferencia entre este metodo y el de arriba es que este no tiene en cuenta las metas resultados que ya fueron
     * asociadas para descartarlas.
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo al cual se le quiere
     *                         consultar las meta resultados
     * @return una lista de tipo PddMetaResultado con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(Long idPlanDesarrollo)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaResultadoDTO> listaDTO = pddMetaResultadoMapper.pddMetaResultadoEntitiesToDTO(
                pddMetaResultadoServiceRepo.obtenerTodosDisponiblesParaAsociarAPdl(idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los metaResultados asociados a un PDL por medio del atributo de nivel, filtrados
     * y paginados
     *
     * @param pddMrPdlDTO objeto de tipo PddMrPdlDTO que contien la informacion a
     *                    consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosMetaResultadoParaPdlFiltrados(PddMrPdlDTO pddMrPdlDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddMrPdlDTO.getPagina() == null || pddMrPdlDTO.getTamanioPagina() == null) {
            pddMrPdlDTO.setPagina(0);
            pddMrPdlDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddMrPdlDTO.getPagina(), pddMrPdlDTO.getTamanioPagina());
        FiltroDTO filtro = pddMrPdlServiceRepo.obtenerTodosFiltrados(pddMrPdlDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PddMrPdl> listaPage = new PageImpl<>((List<PddMrPdl>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());

//		List<PddMetaResultado> listaPddMetaResultado = pddMetaResultadoServiceRepo.obtenerTodosOrdenadosASC();
//		if (listaPddMetaResultado != null && !listaPddMetaResultado.isEmpty()) {
//			Long numeroConsecutivoSiguiente = listaPddMetaResultado.get(listaPddMetaResultado.size() - 1)
//					.getIdMetaResultado() + 1;
//			respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
//		} else {
//			respuesta.setNumeroConsecutivo(1L);
//		}

        respuesta.setLstObjectsDTO(new ArrayList<>(pddMrPdlMapper.pddMrPdlEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        BigDecimal ponderacionTotal = pddMrPdlServiceRepo.sumarPonderacionesMetaResultadoAsociadasAProyectoEstrategicoLocal(
                pddMrPdlDTO.getIdProyEstrategicoLocal());
        ponderacionTotal = appDataUtil.formatearDecimalesBigDecimal(ponderacionTotal, 2);
        respuesta.setTotalPonderacion(ponderacionTotal != null ? ponderacionTotal.floatValue() : 0.0F);
        return respuesta;
    }

    /**
     * Metodo que permite obtener un meta resultado asociado a un proyecto estrategico local por medio de sus
     * identificadores
     *
     * @param idMetaResultado        Long que represente el identificador de la meta
     *                               resultado
     * @param idProyEstrategicoLocal Long que representa el identificador del
     *                               proyecto estrategico local
     * @return un objeto de tipo PddMrPdl  con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMrPdlDTO consultarPddMrPdlPorIdMetaResultadoYIdProyectoEstrategicoLocal(Long idMetaResultado,
                                                                                      Long idProyEstrategicoLocal) throws SpddExceptions {
        PddMrPdl pddMrPdl = pddMrPdlServiceRepo.obtenerPorIdMetaResultadoYIdProyectoEstrategicoLocal(idMetaResultado,
                idProyEstrategicoLocal);

        return pddMrPdl != null ? pddMrPdlMapper.pddMrPdlEntityToDTO(pddMrPdl) : new PddMrPdlDTO();
    }

    /**
     * Metodo que permite obtener un meta resultado asociado a un proyecto estrategico local por medio de su
     * identificador principal
     *
     * @param idPddMrPdl Long que reprenta el identificador principal
     * @return un objeto de tipo PddMrPdl con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddMrPdlDTO consultarPddMrPdlPorId(Long idPddMrPdl) throws SpddExceptions {
        PddMrPdl pddMrPdl = pddMrPdlServiceRepo.obtener(idPddMrPdl);

        return pddMrPdl != null ? pddMrPdlMapper.pddMrPdlEntityToDTO(pddMrPdl) : new PddMrPdlDTO();
    }

    /**
     * Metodo que permite obtener todos los metaProductos por dos rutas
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosMetaProductoPorDosRutas(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaProductoDTO> lista1 = pddMetaProductoMapper
                .metaEntitiesToDTO(pddMetaProductoServiceRepo.obtenerTodosMetaProductoPorDosRutas(idPlanDesarrollo));

        // Guarda la lista de meta productos pdd en el objeto de respuesta
        respuesta.setLstObjectsDTO(verificaPDDObjetos(lista1));
        return respuesta;
    }

    /**
     * Metodo que Filtra los meta productos que pertenecen a PDD y los guarda en la lista que retorna.
     *
     * @param listaPddMetaProductoDTO lista que se desea mapear a una lista de entidades
     * @return La lista con los meta productos que pertenecen a PDD
     */
    private ArrayList verificaPDDObjetos(List<PddMetaProductoDTO> listaPddMetaProductoDTO) {
        ArrayList pddMetaProductoDTOLista = new ArrayList<>();
        for (int i = 0; i < listaPddMetaProductoDTO.size(); i++) {
            PddMetaProductoDTO pddAux = listaPddMetaProductoDTO.get(i);
            // RCOSTA - 20210521 - 20210531 - 20210604 - 20210619
            if ((ConvertNullToLong(pddAux.getEsPdd()) == 1L || ConvertNullToLong(pddAux.getEsPdd()) == 0L) && ConvertNullToLong(pddAux.getEsPdl()) == 0L) {
                pddMetaProductoDTOLista.add(pddAux);
            }
        }
        return pddMetaProductoDTOLista;
    }

    /**
     * Metodo que convierte valor NULL a Long
     *
     * @param valor Objet para la variable valor
     * @return un objeto de tipo long con la informacion correspondiente.
     */
    private Long ConvertNullToLong(Object valor) {
        if (valor == null) {
            return 0L;
        }

        return ((Number) valor).longValue();
    }

    /**
     * Metodo que permite obtener la totalización de la magnitud por vigencia
     *
     * @param idMetaProducto Long identificador del metaProducto
     * @param vigencia       String vigencia a solicitar
     * @return un BigDecimal con el total de magnitud por la vigencia
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal totalizarMagnitudPorIdMpyVigencia(Long idMetaProducto, String vigencia) throws SpddExceptions {

        BigDecimal totalMagnitud = pddMpEntidadAnualizarServiceRepo.totalizarMagnitudPorIdMpyVigencia(idMetaProducto,
                vigencia);

        return totalMagnitud != null ? totalMagnitud : new BigDecimal(0);

    }

    /**
     * Metodo que permite obtener la totalización del valor por vigencia
     *
     * @param idMetaProducto Long identificador del metaProducto
     * @param vigencia       String vigencia a solicitar
     * @return un BigDecimal con el total del valor por la vigencia
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal totalizarValorPorIdMpyVigencia(Long idMetaProducto, String vigencia) throws SpddExceptions {

        BigDecimal totalValor = pddMpEntidadAnualizarServiceRepo.totalizarValorPorIdMpyVigencia(idMetaProducto,
                vigencia);

        return totalValor != null ? totalValor : new BigDecimal(0);

    }

    /**
     * Metodo que permite obtener todos los metaProductos por id del plan de desarrollo
     *
     * @param idPdd Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerMetaProductoPorIdPddRutaProblematica(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaProductoDTO> lista = pddMetaProductoMapper
                .metaEntitiesToDTO(pddMetaProductoServiceRepo.obtenerTodosMetaProductoPorIdPddRutaProblematica(idPdd));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los metaProductos por id del plan de desarrollo
     *
     * @param idPdd Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerMetaResultadoPorIdPdd(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaResultadoDTO> lista = pddMetaResultadoMapper
                .pddMetaResultadoEntitiesToDTO(pddMetaResultadoServiceRepo.obtenerTodosPorIdPdd(idPdd));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un pdlNivelAtributo por el numero o consecutivo que tiene, y por el numero o
     * consecutivo de su nivelAtributo padre.
     *
     * @param numeroNivelAtributo      Long que representa el numeor o consecutivo del nivel atributo
     * @param numeroNivelAtributoPadre Long que representa el numeor o consecutivo del nivel atributo padre
     * @param idPlanLocal              Long que represneta el identificador del plan local del cual se desea consultar el pdl nivel
     *                                 atributo
     * @return un objeto de tipo PdlNivelAtributo con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PdlNivelAtributoDTO consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(
            Long numeroNivelAtributo, Long numeroNivelAtributoPadre, Long idPlanLocal) throws SpddExceptions {
        PdlNivelAtributo pdlNivelAtributo = pdlNivelAtributoServiceRepo
                .obtenerPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(numeroNivelAtributo,
                        numeroNivelAtributoPadre, idPlanLocal);

        return pdlNivelAtributo != null ? pdlNivelAtributoMapper.pdlNivelAtributoEntityToDTO(pdlNivelAtributo)
                : new PdlNivelAtributoDTO();
    }

    /**
     * Metodo que permite obtener un pdlNivelAtributo por su numero y por su identificador de pdlNivel. Como el retorno
     * es un solo objeto este metodo esta construido para obtener solo pdlNivelAtributo de primer nivel pro su numero y
     * por su identificador PdlNivel de primer nivel.
     *
     * @param numeroNivelAtributo Long que representa el numero o consecutivo del nivel atributo
     * @param idPdlNivel          Long que represneta el identificador del pdl nivel de primer nivel del pdl que se
     *                            requiere
     * @return un objeto de tipo PdlNivelAtributoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PdlNivelAtributoDTO consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYIdPdlNivel(Long numeroNivelAtributo,
                                                                                               Long idPdlNivel) throws SpddExceptions {
        PdlNivelAtributo pdlNivelAtributo = pdlNivelAtributoServiceRepo
                .obtenerPorNumeroDePdlNivelAtributoYIdPdlNivel(numeroNivelAtributo, idPdlNivel);

        return pdlNivelAtributo != null ? pdlNivelAtributoMapper.pdlNivelAtributoEntityToDTO(pdlNivelAtributo)
                : new PdlNivelAtributoDTO();

    }

    /**
     * Metodo que permite obtener un pddNivelAtributo por su numero y por su identificador de pdlNivel. Como el retorno
     * es un solo objeto este metodo esta construido para obtener solo pddNivelAtributo de primer nivel pro su numero y
     * por su identificador PddNivel de primer nivel.
     *
     * @param numeroNivelAtributo Long que representa el numero o consecutivo del nivel atributo
     * @param idPddNivel          Long que represneta el identificador del pdd nivel de primer nivel del pdd que se
     *                            requiere
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroDePddNivelAtributoYIdPddNivel(Long numeroNivelAtributo,
                                                                                               Long idPddNivel) throws SpddExceptions {
        PddNivelAtributo pddNivelAtributo = pddNivelAtributoServiceRepo
                .obtenerPorNumeroDePddNivelAtributoYIdPddNivel(numeroNivelAtributo, idPddNivel);
        return pddNivelAtributo != null ? pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(pddNivelAtributo)
                : new PddNivelAtributoDTO();
    }

    /**
     * Metodo que permite consultar los niveles Obra proyecto de una rama pot
     *
     * @param idRamaPot Long que representa la rama pot
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarNivelesObraProyectoPorRamaPot(Long idRamaPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotNivelDTO> listaPotNivel = potNivelMapper
                .potNivelEntitiesToDTO(potNivelServiceRepo.obtenerTodosNivelesObraProyectoPorRama(idRamaPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPotNivel));
        return respuesta;
    }

    /**
     * Metodo que permite consultar hisPdd por id y versión
     *
     * @param id      Long que representa el identificador
     * @param version String que contiene la version para filtrar la consulta
     * @return un objeto de tipo HisVPddDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public HisVPddDTO consultarHisPddPorIdYversion(Long id, String version) throws SpddExceptions {
        HisVPddDTO respuesta = new HisVPddDTO();
        respuesta = hisVPddMapper.hisVPddEntityToDTO(iHisVPddServiceRepo.consultarHisPddPorIdYversion(id, version));
        return respuesta;
    }

    /**
     * Metodo que permite llamar al proceso almacenado en BD que calcula la ponderacion para todos los
     * MpIndicadorEntidad
     *
     * @param p_idMetaProdIndicador Long que representa el identificador del meta producto indicador al cual estan
     *                              asociados todos los registros
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void calcular_ponderacion_pddmpindicadorentidad(Long p_idMetaProdIndicador) throws SpddExceptions {
        pddMpIndicadorEntidadServiceRepo.calcular_ponderacion_pddmpindicadorentidad(p_idMetaProdIndicador);
    }

    /**
     * Permite consultar los recursos de un pdd por niveles
     *
     * @param idPdd    Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idSector String que representa el identificador del sector para filtrar la consulta
     * @param version  String que contiene la version para filtrar la consulta
     * @return lista de tipo Object con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Object[]> consultarPddRecursosNivel(Long idPdd, String idSector, String version) throws SpddExceptions {

        return iReportsComponentServiceRepo.obtenerPddRecursosNivel(idPdd, version);
    }

    /**
     * Metodo que permite consultar los pdd por version
     *
     * @param version          String que contiene la version para filtrar la consulta
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo PddDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddDTO obtenerPddPorVersionYId(String version, Long idPlanDesarrollo) throws SpddExceptions {
        PddDTO respuesta = pddMapper.pddEntityToDTO(pddServiceRepo.obtenertPorVersionYId(version, idPlanDesarrollo));
        return respuesta;
    }

    /**
     * Metodo que permite consultar los recursos por nivel de un pdd con versiones cerradas
     *
     * @param idPdd    Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idSector String que representa el identificador del sector para filtrar la consulta
     * @param version  String que contiene la version para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> consultarPddRecursosNivelHis(Long idPdd, String idSector, String version) {

        return iReportsComponentServiceRepo.obtenerPddRecursosNivelHis(idPdd, version);
    }

    /**
     * Metodo que permite obtener todos los MpIndicador por pdd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerMpIndicadorPorIdPdd(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpIndicadorDTO> lista = pddMpIndicadorMapper
                .mpIndicadorEntitiesToDTO(pddMpIndicadorServiceRepo.obtenerTodosPddMpIndicadorPorPdd(idPdd));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los pddMpEntidadPot por idPdd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddMpEntidadPotPorIdPdd(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadPotDTO> lista = pddMpEntidadPotMapper
                .pddMpEntidadPotEntitiesToDTO(pddMpEntidadPotServiceRepo.obtenerTodosPddMpEntidadPotPorIdPdd(idPdd));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros relacionados a un pddNivelAtributo
     *
     * @param idAtributo Long que representa el identificador del pddNivelAtributo
     * @return una lista con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddNivelAtribEntPpiPorIdAtributo(Long idAtributo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddNivelAtribEntPpiDTO> lista = pddNivelAtribEntPpiMapper
                .pddNivelAtribEntPpiEntitiesToDTO(pddNivelAtribEntPpiServiceRepo.obtenerTodosPorIdAtributo(idAtributo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar los recursos de un pdd por sector
     *
     * @param idPdd       Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idSector    String que representa el identificador del sector para filtrar la consulta
     * @param versionFnal String que contiene la version final para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> consultarPddRecursosSector(Long idPdd, String idSector, String versionFnal) {
        return iReportsComponentServiceRepo.obtenerPddRecursosSector(idPdd, versionFnal);
    }

    /**
     * Metodo que permite consultar los recursos de un pdd por sector con una version cerrada
     *
     * @param idPdd       Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idSector    String que representa el identificador del sector para filtrar la consulta
     * @param versionFnal String que contiene la version final para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> consultarPddRecursosSectorHis(Long idPdd, String idSector, String versionFnal) {
        return iReportsComponentServiceRepo.obtenerPddRecursosSectorHis(idPdd, versionFnal);
    }

    /**
     * Metodo que permite consultar los niveles de un pdd
     *
     * @param programaGobierno String que contiene el programa Gobierno para filtrar la consulta
     * @param idAtributo       Long que contiene el id del Atributo para filtrar la consulta
     * @param codigoNivel      Long que contiene el codigo del nivel para filtrar la consulta
     * @param versionFinal     String que contiene la version Final para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> consultarPddNivelesPorProgramaDeGobiernoPorVersionPorNivelYPorIdAtributo(
            String programaGobierno, Long idAtributo, Long codigoNivel, String versionFinal) {
        return iReportsComponentServiceRepo.obtenerPddNiveles(programaGobierno, idAtributo, codigoNivel, versionFinal);
    }

    /**
     * Metodo que permite consultar los meta resultados del ultimo nivel de un pdd
     *
     * @param idProyectoEstrategico Long que contiene el id para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> consultarMetaResultadoPorProyectoEstrategico(Long idProyectoEstrategico) {
        return iReportsComponentServiceRepo.obtenerMetaResultadoPorProyectoEstrategico(idProyectoEstrategico);
    }

    /**
     * Metodo que me trae toda la info que se utiliza en el método de etructura pdd-estructura pot Metodo que permite
     * obtener nivel por id
     *
     * @param idNivel Long que contiene el id Nivel para filtrar la consulta
     * @return un objeto de tipo PddNivelDTO con la informacion correspondiente.
     */
    public PddNivelDTO obtenerNivelPorId(Long idNivel) {
        return pddNivelMapper.pddNivelEntityToDTO(pddNivelServiceRepo.obtener(idNivel));
    }

    /**
     * Metodo que me trae toda la info que se utiliza en el método de etructura pdd-estructura Pot
     *
     * @param idPot identificador del port a consultar
     * @return Lista de tipo Object con la informacion obtenida
     */
    public List<Object[]> obtenerInfoEstructuraPddEstructuraPot(Long idPot) {
        return iReportsComponentServiceRepo.obtenerInfoEstructuraPddEstructuraPot(idPot);
    }

    /**
     * Metodo que permite consultar los niveles de un pdd de una version cerrada
     *
     * @param programaGobierno String que contiene el programa Gobierno para filtrar la consulta
     * @param idAtributo       Long que contiene el id del Atributo para filtrar la consulta
     * @param codigoNivel      Long que contiene el codigo del nivel para filtrar la consulta
     * @param versionFinal     String que contiene la version Final para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> consultarPddNivelesPorProgramaDeGobiernoPorVersionPorNivelYPorIdAtributoHis(
            String programaGobierno, Long idAtributo, Long codigoNivel, String versionFinal) {
        return iReportsComponentServiceRepo.obtenerPddNivelesHis(programaGobierno, idAtributo, codigoNivel,
                versionFinal);
    }

    /**
     * Metodo que permite consultar los meta resultados del ultimo nivel de un pdd con una version cerrada
     *
     * @param idProyectoEstrategico Long que contiene el id para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> consultarMetaResultadoPorProyectoEstrategicoHis(Long idProyectoEstrategico) {
        return iReportsComponentServiceRepo.obtenerMetaResultadoPorProyectoEstrategicoHis(idProyectoEstrategico);
    }

    /**
     * Metodo que permite obtener todos los temas transversales asociados a una entidad
     *
     * @param codigoEntidad String identificador de la entidad de la cual se quieren obtener los temas
     * @param idPdd         Long que representa el identificador del plan de desarrollo
     * @return una lista de temas transversales con la información correspondiente
     */
    public GenericoDTO obtenerTemasPorCodigoEntidadYPDD(String codigoEntidad, Long idPdd) {
        GenericoDTO res = new GenericoDTO();
        List<PddTemaTransversalDTO> lista = pddTemaTransversalMapper.pddTemaTransversalEntitiesToDTO(
                pddTemaTransversalServiceRepo.obtenerTemasPorCodigoEntidadYPDD(codigoEntidad, idPdd));
        res.setLstObjectsDTO(new ArrayList<>(lista));
        return res;

    }

    /**
     * Metodo que permite obtener Temas por Identificador Pdd
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     */
    public GenericoDTO obtenerTemasPorIdPdd(Long idPlanDesarrollo) {
        GenericoDTO res = new GenericoDTO();
        List<PddTemaTransversalDTO> lista = pddTemaTransversalMapper.pddTemaTransversalEntitiesToDTO(
                pddTemaTransversalServiceRepo.obtenerTemasPorIdPdd(idPlanDesarrollo));
        res.setLstObjectsDTO(new ArrayList<>(lista));
        return res;
    }

    /**
     * Metodo que permite obtener todos los registros relacionados a un pddNivelAtribEnt segun su entidad
     *
     * @param codigoEntidad String que representa el identificador de la entidad
     * @return una lista con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddNivelAtribEntPpiPorCodigoEntidad(String codigoEntidad) throws SpddExceptions {
        GenericoDTO res = new GenericoDTO();
        List<PddNivelAtribEntPpiDTO> lista = pddNivelAtribEntPpiMapper.pddNivelAtribEntPpiEntitiesToDTO(
                pddNivelAtribEntPpiServiceRepo.obtenerTodosPorCodigoEntidad(codigoEntidad));
        res.setLstObjectsDTO(new ArrayList<>(lista));
        return res;
    }

    /**
     * Metodo que permite obtener todos los registros de PddNivelAtribEntPpi segun la entidad e identificador de
     * pddAtributo
     *
     * @param idAtributo    Long que representa el identificador del pddAtributo
     * @param codigoEntidad String que representa el identificador de la entidad
     * @return una lista de tipo PddNivelAtribEntPpi con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddNivelAtribEntPpiPorIdAtributoYCodigoEntidad(Long idAtributo, String codigoEntidad)
            throws SpddExceptions {
        GenericoDTO res = new GenericoDTO();
        List<PddNivelAtribEntPpiDTO> lista = pddNivelAtribEntPpiMapper.pddNivelAtribEntPpiEntitiesToDTO(
                pddNivelAtribEntPpiServiceRepo.obtenerTodosPorIdAtributoYCodigoEntidad(idAtributo, codigoEntidad));
        res.setLstObjectsDTO(new ArrayList<>(lista));
        return res;
    }

    /**
     * Metodo que permite obtener todos los PddMpIndicadorEntidad por idMetaProducto
     *
     * @param idMetaProducto Long que representa el id Meta Producto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPddMpIndicadorEntidadPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpIndicadorEntidadDTO> lista = pddMpIndicadorEntidadMapper.indicadorEntidadEntitiesToDTO(
                pddMpIndicadorEntidadServiceRepo.obtenerPddMpIndicadorEntidadPorIdMetaProducto(idMetaProducto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Estructura Niveles PDL por Identificador PDL
     *
     * @param idPlanLocal Long que representa el identificado del plan de desarrollo local
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> obtenerEstructuraNivelesPDLPorIdPDL(Long idPlanLocal) {
        return iReportsComponentServiceRepo.obtenerEstructuraNivelesPDLPorIdPDL(idPlanLocal);
    }

    /**
     * Metodo que permite obtener Estructura MRA Entidad por Identificador Proyecto Estrategico Local
     *
     * @param idProyectoEstrategicoLocal Long que representa el identificador del plan local para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> obtenerEstructuraMRAEntidadPorIdProyectoEstrategicoLocal(Long idProyectoEstrategicoLocal) {
        return iReportsComponentServiceRepo
                .obtenerEstructuraMRAEntidadPorIdProyectoEstrategicoLocal(idProyectoEstrategicoLocal);
    }

    /**
     * Metodo que permite obtener Pdd Entidad Armonizacion con Estado Abierto por Codigo Entidad
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo PddEntArmonizacionDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddEntArmonizacionDTO obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(String codigoEntidad,
                                                                                           Long idPlanDesarrollo) throws SpddExceptions {
        return pddEntArmonizacionMapper.pddEntArmonizacionEntityToDTO(pddEntArmonizacionServiceRepo
                .obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(codigoEntidad, idPlanDesarrollo));
    }

    /**
     * permite obtener todos los PddArmonizacionProy por codigoEntidad
     *
     * @param idEntArmonizacion long que representa el identificador de Entidad Armonizacion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddArmonizacionProyPorIdEntArmonizacion(Long idEntArmonizacion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddArmonizacionProyDTO> lista = pddArmonizacionProyMapper.pddArmonizacionProyEntitiesToDTO(
                pddArmonizacionProyServiceRepo.obtenerTodosPorIdEntArmoniza(idEntArmonizacion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PddMetaResultadoSeg por idMetaResultado
     *
     * @param idMetaResultado Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddMetaResultadoSegPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaResultadoSegDTO> lista = pddMetaResultadoSegMapper.pddMetaResultadoSegEntitiesToDTO(
                iPddMetaResultadoSegServiceRepo.obtenerTodosPddMetaResultadoSegPorIdMetaResultado(idMetaResultado));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Pdd Mr indicador por Identificador Meta Resultado
     *
     * @param idMetaResultado Long que contiene el id para filtrar la consutla
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddMrindicadorPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMRIndicadorDTO> lista = pddMRIndicadorMapper
                .mRIndicadorEntitiesToDTO(pddMRIndicadorServiceRepo.obtenerTodosPorIdMetaResultado(idMetaResultado));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos PddProyectoSgr por idNivelAtributo
     *
     * @param idNivelAtributo Long que contiene el id del nivel atributo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddProyectoSgrPorIdNivelAtributo(Long idNivelAtributo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddProyectoSgrDTO> lista = pddProyectoSgrMapper.pddProyectoSgrEntitiesToDTO(
                iPddProyectoSgrServiceRepo.obtenerTodosPddProyectoSgrPorIdNivelAtributo(idNivelAtributo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PddProyectoSgrAvance por idProySgr
     *
     * @param idProySgr Long que representa el ID proyecto SGR a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddProyectoSgrAvancePorIdProySgr(Long idProySgr) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddProyectoSgrAvanceDTO> lista = pddProyectoSgrAvanceMapper.pddProyectoSgrAvanceEntitiesToDTO(
                iPddProyectoSgrAvanceServiceRepo.obtenerTodosPddProyectoSgrAvancePorIdProySgr(idProySgr));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un PddArmonizacionProy por id
     *
     * @param idArmonizaProy long que representa el identificador Armoniza Proy
     * @return un objeto de tipo PddArmonizacionProyDTO con la informacion correspondiente.
     */
    public PddArmonizacionProyDTO obtenerPddArmonizacionProyPorId(Long idArmonizaProy) {
        PddArmonizacionProyDTO respuesta = pddArmonizacionProyMapper
                .pddArmonizacionProyEntityToDTO(pddArmonizacionProyServiceRepo.obtener(idArmonizaProy));

        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos Pdd Armonizacion Proy por identificador Enr Armonizacion y Continua
     *
     * @param idEntArmonizacion long que representa el identificador de Entidad Armonizacion
     * @param continua          Short que contiene el filtro para la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddArmonizacionProyPorIdEnrArmonizacionYContinua(Long idEntArmonizacion,
                                                                                    Short continua) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddArmonizacionProyDTO> lista = pddArmonizacionProyMapper.pddArmonizacionProyEntitiesToDTO(
                pddArmonizacionProyServiceRepo.obtenerTodosPorIdEntArmonizaYContinua(idEntArmonizacion, continua));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Historico VPdd Nivel por Identificador Historico Plan Desarrollo
     *
     * @param idHisPlanDesarrollo long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerHisVPddNivelPorIdHisPlanDesarrollo(Long idHisPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<HisVPddNivelDTO> lista = hisVPddNivelMapper.hisVPddNivelEntitiesToDTO(
                iHisVPddNivelServiceRepo.obtenerHisVPddNivelPorIdPlanDesarrollo(idHisPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Permite obtener todas las entidades por medio del id meta producto
     *
     * @param idMetaProducto Long que contiene el id del meta producto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosMpEntidadPorIdMp(Long idMetaProducto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadDTO> lista = pddMpEntidadMapper
                .mPEntitiesToDTO(pddMpEntidadServiceRepo.obtenerTodasMpEntidadPorMetaProducto(idMetaProducto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;

    }

    /**
     * Metodo que permite obtener metaProductoSeg por idMetaProducto
     *
     * @param idMetaProducto Long que contiene el id del meta producto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddMetaProductoSegPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaProductoSegDTO> lista = pddMetaProductoSegMapper.pddMetaProductoSegEntitiesToDTO(
                iPddMetaProductoSegServiceRepo.obtenerTodosPddMetaProductoSegPorIdMetaProducto(idMetaProducto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PddMrIndicadorSeg por idIndMr
     *
     * @param idIndMr Long que representa el identificador de MrIndicador
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddMrIndicadorSegPorIdIndMr(Long idIndMr) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMrIndicadorSegDTO> lista = pddMrIndicadorSegMapper.pddMrIndicadorSegEntitiesToDTO(
                iPddMrIndicadorSegServiceRepo.obtenerTodosPddMrIndicadorSegPorIdIndMr(idIndMr));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Todos por Identificador Pdd Nivel y Version
     *
     * @param idPddNivel Long que contiene el id del plan de desarrollo nivel para filtrar la consulta
     * @param version    String que contiene la version para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     */
    public GenericoDTO obtenerTodosPorIdPddNivelYVersion(Long idPddNivel, String version) {
        GenericoDTO rrespuesta = new GenericoDTO();
        List<HisVPddNivelAtributoDTO> lista = hisVPddNivelAtributoMapper.hisVPddNivelAtributoEntitiesToDTO(
                iHisVPddNivelAtributoServiceRepo.obtenerTodosPorIdPddNivel(idPddNivel, version));
        return null;
    }

    /**
     * Metodo que permite obtener Estructura PDD Sector Entidadd
     *
     * @param idPdd      Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param codNivel   Long que contiene el codigo del Nivel  para filtrar la consulta
     * @param idAtributo Long que contiene el id del Atributo para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> obtenerEstructuraPDDSectorEntidadd(Long idPdd, Long codNivel, Long idAtributo) {
        return iReportsComponentServiceRepo.obtenerEstructuraPDDSectorEntidad(idPdd, codNivel, idAtributo);
    }

    /**
     * Metodo que permite obtener todos los metaProducto por Pdd, por la ruta nivel
     *
     * @param idPlanDesarrollo Long que contiene le id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddMetaProductoPorIdPddRutaNivel(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaProductoDTO> lista = pddMetaProductoMapper.metaEntitiesToDTO(
                pddMetaProductoServiceRepo.obtenerTodosPddMetaProductoPorIdPddRutaNivel(idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que me permite obtener el primer nivel de filtrado, para generar la estructura del pdd
     *
     * @param programaGobierno String que contiene el programa Gobierno para filtrar la consulta
     * @param idAtributo       long que contiene el id del atributo para filtrar la consulta
     * @param codigoNivel      Long que contiene el codigo del nivel para filtrar la consulta
     * @param versionFinal     String que contiene la version Final para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente.
     */
    public List<Object[]> obtenerPddEstructuraNiveles(String programaGobierno, Long idAtributo, Long codigoNivel,
                                                      String versionFinal) {
        return iReportsComponentServiceRepo.obtenerPddEstructuraNiveles(programaGobierno, idAtributo, codigoNivel,
                versionFinal);
    }

    /**
     * Metodo que permite obtener todos los PotInstrumento correspondientes al POT en el estado pasado como parametro
     *
     * @param estadoPot String que representa el estado del POT
     * @return una lista de tipo PotInstrumento con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPotInstrumentoDePotPorEstado(String estadoPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotInstrumentoDTO> lista = potInstrumentoMapper
                .potInstrumentoEntitiesToDTO(potInstrumentoServiceRepo.obtenerTodosDePotPorEstado(estadoPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pdd Entidad Armonizacion por Codigo Entidad y Identificador Plan Desarrollo
     *
     * @param codigoEntidad    String que contiene el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo PddEntArmonizacionDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddEntArmonizacionDTO obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(String codigoEntidad,
                                                                                            Long idPlanDesarrollo) throws SpddExceptions {
        return pddEntArmonizacionMapper.pddEntArmonizacionEntityToDTO(pddEntArmonizacionServiceRepo
                .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(codigoEntidad, idPlanDesarrollo));
    }

    /**
     * Metodo que permite consultar Pdd Armonizacion Proy por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PddArmonizacionProyDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddArmonizacionProyDTO consultarPddArmonizacionProyPorId(Long id) throws SpddExceptions {
        return pddArmonizacionProyMapper
                .pddArmonizacionProyEntityToDTO(pddArmonizacionProyServiceRepo.obtenerPorId(id));
    }

    /**
     * Metodo que permite obtener todos los nivelAtributo por id pdd y nivel especifico
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param idPddNivel       Long que representa el identificador del pddNivel
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddNivelAtributoPorIdPddYPorNivel(Long idPlanDesarrollo, Long idPddNivel)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddNivelAtributoDTO> lista = pddNivelAtributoMapper.nivelAtributoEntitiesToDTO(pddNivelAtributoServiceRepo
                .obtenerTodosPddNivelAtributoPorIdPddYPorNivel(idPlanDesarrollo, idPddNivel));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar un PotProyectoInstrumentoDTO y retornarlo segun el filtro aplicado para este
     *
     * @param peticion objeto de tipo PotProyectoInstrumentoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada del compromiso.
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarPotProyectoInstrumentoDTOPorFiltro(PotProyectoInstrumentoDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = potProyectoInstrumentoRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PotProyectoInstrumento> listaPage = new PageImpl<>(
                (List<PotProyectoInstrumento>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(new ArrayList<>(
                potProyectoInstrumentoMapper.potProyectoInstrumentoEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PddNivelAtributo por el idAtributo de su padre
     *
     * @param idAtributo Long que contiene el identificador del Atributo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddNivelAtributoPorIdAtributoPadre(Long idAtributo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddNivelAtributoDTO> lista = pddNivelAtributoMapper
                .nivelAtributoEntitiesToDTO(pddNivelAtributoServiceRepo.obtenerTodosPorIAtributoPadre(idAtributo, null));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener PddProyectoSgrAvance por idNivelAtributo
     *
     * @param idAtributo Long que contiene el identificador del Atributo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddProyectoSgrAvancePorIdNivelAtributo(Long idAtributo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddProyectoSgrAvanceDTO> lista = pddProyectoSgrAvanceMapper.pddProyectoSgrAvanceEntitiesToDTO(
                iPddProyectoSgrAvanceServiceRepo.obtenerTodosPddProyectoSgrAvancePorIdNivelAtributo(idAtributo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Consulta que permite obtener todas las anualizaciones de las entidades asociadas a un meta producto directamente
     * por el identificador del meta producto
     *
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @return una lista de Meta producto
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMpEntidadAnualizarPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpEntidadAnualizarDTO> lista = pddMpEntidadAnualizarMapper.pddMpEntidadAnualizarEntitiesToDTO(
                pddMpEntidadAnualizarServiceRepo.obtenerTodosPorIdMetaProducto(idMetaProducto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtenrerr todos los MPIndicador por idMetaProducto
     *
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosMPIndicadorPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpIndicadorDTO> lista = pddMpIndicadorMapper
                .mpIndicadorEntitiesToDTO(pddMpIndicadorServiceRepo.obtenerTodosPorIdMetaProducto(idMetaProducto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * permite obtener todos los registros asociados por idEntArmoniza y proyNuevo
     *
     * @param idEntArmonizacion long que representa el identificador de Entidad Armonizacion
     * @param proyNuevo         Short que contiene el nuevo proyecto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYProyNuevo(Long idEntArmonizacion, Short proyNuevo)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddArmonizacionProyDTO> lista = pddArmonizacionProyMapper.pddArmonizacionProyEntitiesToDTO(
                pddArmonizacionProyServiceRepo.obtenerTodosPorIdEntArmonizacionYProyNuevo(idEntArmonizacion, proyNuevo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas los registros de PddEntArmonizacion filtrados por plan de desarrollo
     *
     * @param idPlanDesarrollo Long que representa el plan de desarrollo por el cual se quiere filtrar
     * @return una lista de PddEntArmonizacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddEntArmonizacionPorIdPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddEntArmonizacionDTO> lista = pddEntArmonizacionMapper.pddEntArmonizacionEntitiesToDTO(pddEntArmonizacionServiceRepo.obtenerTodosPorIdPlanDesarrollo(idPlanDesarrollo));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PddMpInficadorEntidad filtrados por sus campos
     *
     * @param pddMpIndicadorEntidadDTO objeto de tipo pddMpIndicadorEntidadDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMpIndicadorEntidadFiltrados(PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (pddMpIndicadorEntidadDTO.getPagina() == null || pddMpIndicadorEntidadDTO.getTamanioPagina() == null) {
            pddMpIndicadorEntidadDTO.setPagina(0);
            pddMpIndicadorEntidadDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(pddMpIndicadorEntidadDTO.getPagina(), pddMpIndicadorEntidadDTO.getTamanioPagina());
        FiltroDTO filtro = pddMpIndicadorEntidadServiceRepo.obtenerTodosFiltrados(pddMpIndicadorEntidadDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<PddMpIndicadorEntidad> listaPage = new PageImpl<>((List<PddMpIndicadorEntidad>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());
        respuesta.setLstObjectsDTO(new ArrayList<>(pddMpIndicadorEntidadMapper.indicadorEntidadEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que pemite obtener todos los PotObraEntidad por medio del codigo de la entidad pero los los PotObra
     * relacionados son de ultimo nivel del POT en estado indicado en parametro
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param estadoPot     String que representa el estado del POT a consultar
     * @return una lista de PotObraEntidad
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPotObraEntidadConPotObraDeUltimoNivelDePotPorCodigoEntidad(String codigoEntidad, String estadoPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotObraEntidadDTO> lista = potObraEntidadMapper.potObraEntidadEntitiesToDTO(potObraEntidadServiceRepo.obtenerTodosConPotObraDeUltimoNivelDePotPorCodigoEntidad(codigoEntidad, estadoPot));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los registros de PddProblematicaSubLocal correspondientes a un identificador
     * de una problematica
     *
     * @param idProblematica Long que representa el identificador de la problematica
     * @return una lista de PddProblematicaSubLocal
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddProblematicaSubLocalPorIdProblematica(Long idProblematica) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddProblematicaSubLocalDTO> lista = pddProblematicaSubLocalMapper.pddProblematicaSubLocalEntitiesToDTO(pddProblematicaSubLocalServiceRepo.obtenerTodosPorIdProblematica(idProblematica));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las PddProblematiLzUpzUpr por el identificador de la problematica
     *
     * @param idProblematica Long que representa el identificador de la problematica
     * @return una lista de PddProblematiLzUpzUpr
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddProblematiLzUpzUprPorIdProblematica(Long idProblematica) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddProblematiLzUpzUprDTO> lista = pddProblematiLzUpzUprMapper.pddProblematiLzUpzUprEntitiesToDTO(pddProblematiLzUpzUprServiceRepo.obtenerTodosPorIdProblematica(idProblematica));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar el registro de PddProblematicaSubLocal correspondientes a un identificador de una
     * problematica y el identificador del argumento de lista simple de sublocalizacion
     *
     * @param idProblematica      Long que representa el identificador de la problematica
     * @param idLsSublocalizacion Long que representa el identificador del argumetno de lista simple
     * @return una lista de PddProblematicaSubLocal
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddProblematicaSubLocalDTO consultarPddProblematicaSubLocalPorIdProblematicaYidLsSublocalizacion(Long idProblematica, Long idLsSublocalizacion) throws SpddExceptions {
        PddProblematicaSubLocal pddProblematicaSubLocal = pddProblematicaSubLocalServiceRepo.obtenerPorIdProblematicaYidLsSublocalizacion(idProblematica, idLsSublocalizacion);

        return pddProblematicaSubLocal != null ? pddProblematicaSubLocalMapper.pddProblematicaSubLocalEntityToDTO(pddProblematicaSubLocal) : new PddProblematicaSubLocalDTO();
    }

    /**
     * Metodo que permite obtener el registro de PddProblematiLzUpzUpr por el identificador de la llave de unicidad
     *
     * @param idProblematicaSublocal Long que representa el identificador de la problematica Sublocal para filtrar la
     *                               consulta
     * @param idLsUprUpz             Long que contiene el id ls Upr Upz para filtrar la consulta
     * @return un objeto de tipo PddProblematiLzUpzUprDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddProblematiLzUpzUprDTO consultarPddProblematiLzUpzUprPorIdProblematicaSublocalYIdLsUprUpz(Long idProblematicaSublocal, Long idLsUprUpz) throws SpddExceptions {
        PddProblematiLzUpzUpr pddProblematiLzUpzUpr = pddProblematiLzUpzUprServiceRepo.obtenerPorIdProblematicaSublocalYIdLsUprUpz(idProblematicaSublocal, idLsUprUpz);

        return pddProblematiLzUpzUpr != null ? pddProblematiLzUpzUprMapper.pddProblematiLzUpzUprEntityToDTO(pddProblematiLzUpzUpr) : new PddProblematiLzUpzUprDTO();
    }


    /**
     * Metodo que permite obtener los registros de PddProblematiLzUpzUpr por el identificador de su foranea
     *
     * @param idProblematicaSubLocal Long que representa el identificador de la problematica Sublocal para filtrar la
     *                               consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPddProblematiLzUpzUprPorIdProblematicaSublocal(Long idProblematicaSubLocal) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddProblematiLzUpzUprDTO> lista = pddProblematiLzUpzUprMapper.pddProblematiLzUpzUprEntitiesToDTO(pddProblematiLzUpzUprServiceRepo.obtenerTodosPorIdProblematicaSublocal(idProblematicaSubLocal));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Pdl New1
     *
     * @param peticion Objeto de tipo PdlDTO con los datos necesarios para la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarPdlNew1(PdlDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<Pdl> listaPdd = pdlServiceRepo.obtenerTodosOrdenadosPorPdlASC();
        return respuesta;
    }

    /**
     * Metodo que permite consultar los planes de desarrollo distrital ordenados por activo
     *
     * @param peticion objeto de tipo PddDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada del compromiso.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarPddOrdenadoPorActivo(PddDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerTodosOrdenadosPorActivoASC();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Pdl New
     *
     * @param peticion Objeto de tipo PdlDTO con los datos necesarios para la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarPdlNew(PdlDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<Pdl> listaPdl = pdlServiceRepo.obtenerTodosOrdenadosPorPdlASC();
        if (listaPdl != null && !listaPdl.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaPdl.get(listaPdl.size() - 1).getIdPlanLocal() + 1;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(pdlMapper.pdlEntitiesToDTO(listaPdl)));
        respuesta.setTotal((long) listaPdl.size());
        return respuesta;
    }


    /**
     * Metodo que permite consultar los metas de resultado por plan de desarrollo
     *
     * @param idPlanDesarrollo Identificador del plan de desarrolo
     * @return un objeto de tipo GenericoSelectDTO con la informacion filtrada del compromiso.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarMetasResultadoxPdd(Long idPlanDesarrollo) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerMetasResultadoPdd(idPlanDesarrollo);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite consultar los metas de resultado producto por meta resultado
     *
     * @param idMetar Identificador de la meta resultado
     * @return un objeto de tipo GenericoSelectDTO con la informacion filtrada del compromiso.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarMetasResultadoProducto(Long idMetar) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerMetasResultadoProducto(idMetar);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite consultar las entidades por meta resultado producto
     *
     * @param idMetap Identificador de la meta resultado producto
     * @return un objeto de tipo GenericoSelectDTO con la informacion filtrada del compromiso.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarEntidadesMetaResultadoProducto(Long idMetap) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerEntidadesProducto(idMetap);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite consultar los sectores por meta resultado producto
     *
     * @param idMetap Identificador de la meta resultado producto
     * @return un objeto de tipo GenericoSelectDTO con la informacion filtrada del compromiso.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarSectoresMetaResultadoProducto(Long idMetap) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerSectoresProducto(idMetap);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @return Listado de Objetos select genéricos (Programas de gobierno)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerProgramasGobiernoF01Ss() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerProgramasGobiernoF01();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Id Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Versiones)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerVersionesF01Ss(Long idPdg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerVersionesF01(idPdg);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Id Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Niveles)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerNivelesF01Ss(Long idPdg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerNivelesF01(idPdg);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Id Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Niveles)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerNivelesF0101Ss(Long idPdg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerNivelesF0101(idPdg);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return Listado de Objetos select genéricos (Componentes)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerComponentesF01Ss(String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerComponentesF01(para);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Id Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Sectores)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerSectoresF01Ss(Long idPdg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerSectoresF01(idPdg);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Id Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Sectores)
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerSectores(Long idPdg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerSectores(idPdg);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @return Listado de Objetos select genéricos (Programas de gobierno)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerPots07Ss() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerPots07();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los PDDs dependientes del POT
     *
     * @param idPot Id Plan de ordenamiento territorial (id POT)
     * @return Listado de Objetos select genéricos (PDDs)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerPdd04Ss(Long idPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerPdd04(idPot);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las Entidades dependientes del POT
     *
     * @param idPot Id Plan de ordenamiento territorial (id POT)
     * @return Listado de Objetos select genéricos (Entidades)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerEntidad04Ss(Long idPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerEntidad04(idPot);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener las fechas de corte
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return Listado de Objetos select genéricos (fecha)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerFechaCorte09Ss(String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerFechaCorte09(para);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener el PDD entrante dependientes del PDD saliente
     *
     * @param idPddS Id PDD Saliente (idPddS)
     * @return Listado de Objetos select genéricos (PDD Entrante)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerPddE20Ss(Long idPddS) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerPddE20(idPddS);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerComponentes16Ss(String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerComponentes16(para);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Long que representa el identificador del plan de desarrollo
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerNivel1_19Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerNivel1_19(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idNivel2 Id Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerNivel2_19Ss(Long idNivel2) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerNivel2_19(idNivel2);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idNivel8 Id Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerNivel8_19Ss(Long idNivel8) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerNivel8_19(idNivel8);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerEntidades21Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerEntidades21(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener las entidades por id ppd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerEntidades23Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerEntidades23(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Temas por id ppd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerTemas21Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerTemas21(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Subtemas por id parametro
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerSubtemas21Ss(String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerSubtemas21(para);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Ubicaciones por id ppd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerUbicaciones21Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerUbicaciones21(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Vigencias por id ppd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerVigencias22Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerVigencias22(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Nivel por id ppd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerNivel2_23Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerNivel2_23(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Region por id ppd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerRegion23Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerRegion23(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Ocad por id pdd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerOcad23Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerOcad23(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Bpin por id pdd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerBpin23Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerBpin23(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Proyect por id pdd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerProyect23Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerProyect23(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Sector por id pdd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerSector23Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerSector23(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Indicadores por id pdd
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerIndicadores24Ss(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerIndicadores24(idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Vigencias por id pdl
     *
     * @param idPdl Long que contiene el id del Pdl para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerVigencias25Ss(Long idPdl) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerVigencias25(idPdl);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Nivel por id Nivel2
     *
     * @param idNivel2 Long que cotniene el id del nivel 2 para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerNivel3_26Ss(Long idNivel2) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerNivel3_26(idNivel2);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pdd Saliente
     *
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerPddSaliente20Ss() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerPddSaliente20();
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Pdd Entrante por id pdds
     *
     * @param idPddS Long que representa el PDD Saliente (idPddS) para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerPddEntrante20Ss(Long idPddS) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerPddEntrante20(idPddS);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Entidades por parametro
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO obtenerEntidades20Ss(String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerEntidades20(para);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite Insertar Entidades TempSs
     *
     * @param entidades Lista de entidades seguridad DTO a insertar
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO insertarEntidadesTempSs(List<EntidadSeguridadDTO> entidades) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.insertarEntidadesTemp(entidades);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite Eliminar Entidades TempSs
     *
     * @param tabla String que contiene el nombre de la tabla donde se alojan los elementos a eliminar
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO eliminarEntidadesTempSs(String tabla) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.eliminarEntidadesTemp(tabla);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }

    /**
     * Metodo que permite Eliminar Entidades TempSs
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     */
    public GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigentePorEntidad(String codigoEntidad) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotObraDTO> lista = potObraMapper
                .potObraEntitiesToDTO(potObraServiceRepo.obtenerTodosDeUltimoNivelDePotVigentePorCodigoEntidad(codigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite Eliminar Entidades TempSs
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     */
    public GenericoDTO consultarObrasPotPorEntidad(String codigoEntidad) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PotObraEntidadDTO> lista = potObraEntidadMapper
                .potObraEntidadEntitiesToDTO(potObraEntidadServiceRepo.obtenerObrasPotPorCodigoEntidad(codigoEntidad));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Mp Indicador Entidad por Meta Prod Ind y Entidad
     *
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @param codigoEntidad String que indica el codigo de la entidad
     * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion requerida
     */
    public PddMpIndicadorEntidadDTO consultarMpIndicadorEntidadPorMetaProdIndYEntidad(Long idMetaProdInd, String codigoEntidad) {
        return pddMpIndicadorEntidadMapper.indicadorEntidadEntityToDTO(pddMpIndicadorEntidadServiceRepo.consultarMpIndicadorEntidadPorMetaProdIndYEntidad(idMetaProdInd, codigoEntidad));
    }

    /**
     * Metodo que permite consultar Mp Indicador Entidad por Meta Prod Ind
     *
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion requerida
     */
    public List<PddMpIndicadorEntidadDTO> consultarMpIndicadorEntidadPorMetaProdInd(Long idMetaProdInd) {
        return pddMpIndicadorEntidadMapper.indicadorEntidadEntitiesToDTO(
                pddMpIndicadorEntidadServiceRepo.consultarMpIndicadorEntidadPorMetaProdInd(idMetaProdInd));
    }

    /**
     * Metodo que permite consultar Pdd Mp Indicador por Identificador
     *
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion requerida
     */
    public PddMpIndicadorDTO consultarPddMpIndicadorPorId(Long idMetaProdInd) {
        return pddMpIndicadorMapper.mpIndicadorEntityToDTO(pddMpIndicadorServiceRepo.obtener(idMetaProdInd));
    }

    /**
     * Metodo que permite consultar Metas Resultado Producto por Nivel Atributo Proposito
     *
     * @param idAtributo long que contiene el id del atributo para filtrar la consulta
     * @return una lista de tipo PddMetaProductoDTO con la informacion requerida
     */
    public List<PddMetaProductoDTO> consultarMetasResultadoProductoPorNivelAtributoProposito(Long idAtributo) {
        return pddMetaProductoMapper.metaEntitiesToDTO(pddMetaProductoServiceRepo.obtenerTodosMetaProductoPorProposito(idAtributo));
    }

    /**
     * Metodo que permite consultar Pdd Entidad Armonizacion por Identificador
     *
     * @param idEntArmoniza Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo PddEntArmonizacionDTO con la informacion requerida
     */
    public PddEntArmonizacionDTO consultarPddEntArmonizacionPorId(Long idEntArmoniza) {
        return pddEntArmonizacionMapper.pddEntArmonizacionEntityToDTO(pddEntArmonizacionServiceRepo.obtener(idEntArmoniza));
    }

    /**
     * Metodo que permite obtener Pdd Meta Producto Seg por Identificador Meta Pro Indicador y Planificacion
     *
     * @param idIndMetaProducto Long que contiene el id Ind Meta Producto para filtrar la consulta
     * @param idPlanificacion   Long que representa el id de la planificacion
     * @return una lista de tipo PddMetaProductoSegDTO con la informacion requerida
     */
    public List<PddMetaProductoSegDTO> obtenerPddMetaProductoSegPorIdMetaProIndicadorYPlanificacion(Long idIndMetaProducto, Long idPlanificacion) {
        return pddMetaProductoSegMapper.pddMetaProductoSegEntitiesToDTO(
                iPddMetaProductoSegServiceRepo.obtenerPorIdMetaProIndicadorYPlanificacion(idIndMetaProducto, idPlanificacion));
    }

    /**
     * Metodo que permite consultar Metas Resultado Producto por Nivel Atributo Proposito Dos Niveles
     *
     * @param idAtributo Long que contiene el identificador del Atributo
     * @return una lista de tipo PddMetaProductoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PddMetaProductoDTO> consultarMetasResultadoProductoPorNivelAtributoPropositoDosNiveles(Long idAtributo) throws SpddExceptions {
        return pddMetaProductoMapper.metaEntitiesToDTO(pddMetaProductoServiceRepo.obtenerTodosMetaProductoPorPropositoDosNiveles(idAtributo));
    }

    /**
     * Metodo que permite obtener Todos por Plan de Desarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de tipo PddPoliticaPublicaDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PddPoliticaPublicaDTO> obtenerTodosPorPlandeDesarrollo(Long idPlanDesarrollo) throws SpddExceptions {
        return pddPoliticaPublicaMapper.pddPoliticaPublicaEntitiesToDTO(
                pddPoliticaPublicaServiceRepo.obtenerTodosPorPlandeDesarrollo(idPlanDesarrollo));
    }

    /**
     * Metodo que consulta un nivel atributo por su ID y plan distrital para verificar que exista dicha relación
     *
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @param idNivel          ID nivel atributo a filtrar
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddNivelAtributoDTO consultarPddNivelAtributoPorIdYPDD(Long idPlanDesarrollo, Long idNivel) throws SpddExceptions {
        return pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(
                pddNivelAtributoServiceRepo.consultarPddNivelAtributoPorIdYPDD(idPlanDesarrollo, idNivel));
    }

    /**
     * Consulta los PDL existentes por estado, entidad y que sean diferentes a un PDL determinado
     *
     * @param idEstadoVigente ID ls estado vigente
     * @param codigoEntidad   codigo entidad a filtrar
     * @param idPlanLocal     ID PDL a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PdlDTO> consultarPdlPorIdLsEstadoPlanYCodigoEntidadDiferenteIdPdl(
            Long idEstadoVigente, String codigoEntidad, Long idPlanLocal) throws SpddExceptions {
        return pdlMapper.pdlEntitiesToDTO(
                pdlServiceRepo.consultarPdlPorIdLsEstadoPlanYCodigoEntidadDiferenteIdPdl(
                        idEstadoVigente, codigoEntidad, idPlanLocal));
    }

    /**
     * Consulta si el proyecto asociado al PDD saliente continuó en armonización
     *
     * @param idPddSaliente  ID pdd saliente a filtrar
     * @param codigoEntidad  codigo de entidad asociado al proyecto
     * @param codigoProyecto codigo del proyecto a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddArmonizacionProyDTO armonizacionContinuaPorProyectoEntidadYPDD(Long idPddSaliente, String codigoEntidad, Long codigoProyecto) throws SpddExceptions {
        return pddArmonizacionProyMapper
                .pddArmonizacionProyEntityToDTO(pddArmonizacionProyServiceRepo.armonizacionContinuaPorProyectoEntidadYPDD(
                        idPddSaliente, codigoEntidad, codigoProyecto));
    }

    /**
     * Consulta el PDL asociado a un nivel atributo de PDL
     *
     * @param idNivelAtributoPDL ID nivel atributo a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PdlDTO consultarPdlPorIdNivelAtributo(Long idNivelAtributoPDL) throws SpddExceptions {
        return pdlMapper.pdlEntityToDTO(pdlServiceRepo.consultarPdlPorIdNivelAtributo(idNivelAtributoPDL));
    }

    /**
     * Consulta las metas resultado creadas por el PDL asociado
     *
     * @param idPlanLocal ID PDL a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PddMetaResultadoDTO> consultarMRCreadasPDL(Long idPlanLocal) throws SpddExceptions {
        return pddMetaResultadoMapper.pddMetaResultadoEntitiesToDTO(pddMetaResultadoServiceRepo.consultarMRCreadasPDL(idPlanLocal));
    }

    /**
     * Consulta asociaciones de una meta resultado si fue creada en PDL
     *
     * @param idMetaResultado ID meta resultado a filtrar
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PddMrPdlDTO> consultarPddMrPdlCreadasPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        return pddMrPdlMapper.pddMrPdlEntitiesToDTO(
                pddMrPdlServiceRepo.consultarPddMrPdlCreadasPorIdMetaResultado(idMetaResultado));
    }

    /**
     * Indica si la estructura del PDD contiene una localidad asociada
     *
     * @param idPlanDesarrollo ID PDD a filtrar
     * @param codigoEntidad    Codigo localidad a filtrar
     * @return true si contiene localidad, false si no contiene localidad
     * @throws SpddExceptions excepcion general de Segplan
     */
    public boolean pddContieneLocalidad(Long idPlanDesarrollo, String codigoEntidad) throws SpddExceptions {
        return pddServiceRepo.pddContieneLocalidad(idPlanDesarrollo, codigoEntidad);
    }

    /**
     * Ejecuta el procedimiento almacenado encargado de pasar la estructura completa de PDD a PDL
     *
     * @param idPdd      ID plan desarrollo distrital a filtrar
     * @param idPdl      ID plan local destino
     * @param numNiveles Numero de niveles autorizados para copiar en PDL
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void pasarEstructuraCompletaPddAPdl(Long idPdd, Long idPdl, Long numNiveles) throws SpddExceptions {
        pdlServiceRepo.pasarEstructuraCompletaPddAPdl(idPdd, idPdl, numNiveles);
    }

    /**
     * Metodo que permite consultar Pdd al que pertenece un meta producto
     *
     * @param idMetaProducto ID meta producto
     * @return Plan de desarrollo asociado a la meta producto
     */
    public PddDTO consultarPddPorIdMetaProducto(Long idMetaProducto) {
        PddMetaProducto metaProducto = pddMetaProductoServiceRepo.obtener(idMetaProducto);
        if (metaProducto != null) {
            if (metaProducto.getEsPdl() == 1L) {
                return pddMapper.pddEntityToDTO(
                        metaProducto.getIdPddMrPdl().getIdProyEstrategicoLocal().getIdPdlNivel().getIdPlanLocal().getIdPlanDesarrollo()
                );
            } else {
                return pddMapper.pddEntityToDTO(
                        metaProducto.getIdMetaResultado().getIdProyEstrategico().getIdPddNivel().getIdPlanDesarrollo()
                );
            }
        }
        return null;
    }

    /**
     * Consulta el PDD asociado a un nivel atributo de PDL
     *
     * @param idAtributo Id del atributo
     * @return PddDTO asociado al atributo
     */
    public PddDTO consultarPddPoridAtributoPdl(Long idAtributo) {
        PdlNivelAtributo nivelAtributo = pdlNivelAtributoServiceRepo.obtener(idAtributo);
        if (nivelAtributo != null) {
            return pddMapper.pddEntityToDTO(nivelAtributo.getIdPdlNivel().getIdPlanLocal().getIdPlanDesarrollo());
        }
        return null;
    }

    /**
     * Consulta el PDD asociado a un nivel atributo de PDD
     *
     * @param idAtributo Id del atributo
     * @return PddDTO asociado al atributo
     */
    public PddDTO consultarPddPoridAtributoPdd(Long idAtributo) {
        PddNivelAtributo nivelAtributo = pddNivelAtributoServiceRepo.obtener(idAtributo);
        if (nivelAtributo != null) {
            return pddMapper.pddEntityToDTO(nivelAtributo.getIdPddNivel().getIdPlanDesarrollo());
        }
        return null;
    }

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Metas x Resultado filtrado por proyecto estrategico
     *
     * @param idAtributo id nivel 1, 2 o 3 a filtrar
     * @param idPdd      id pdd a filtrar
     * @return Dto para selects genéricos
     */
    public GenericoDTO consultarMetasResultadoxProyEstrategico(Long idAtributo, Long idPdd) {
        GenericoDTO respuesta = new GenericoDTO();
        List<GenericSelectDTO> listaGeneric = pddServiceRepo.obtenerMetasResultadoProyEstrategico(idAtributo, idPdd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaGeneric));
        return respuesta;
    }
}
