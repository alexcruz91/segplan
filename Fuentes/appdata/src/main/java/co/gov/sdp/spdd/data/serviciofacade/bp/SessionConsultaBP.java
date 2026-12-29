package co.gov.sdp.spdd.data.serviciofacade.bp;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitDTO;
import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitTxDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.*;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Clase que representa el Facade para el servicio Consultar del modulo BP
 *
 * @author Bryan Munoz
 * @version 1.0 01/04/20
 */
@Component
public class SessionConsultaBP extends SessionBP implements Serializable {

    /**
     * Atributo de serialización.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Metodo que permite construir un objeto para la inyección del servicio Consultar del módulo AFS
     */
    public SessionConsultaBP() {
        super();
    }

    /**
     * Metodo que permite consultar un BpProyectoInversion segun el filtro aplicado para este
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada.
     * @throws SpddExceptions excepcion general de Segplan
     */
    @SuppressWarnings("unchecked")
    public GenericoDTO consultarBpProyectoInversionPorFiltro(BpProyectoInversionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getTamanioPagina() == null || peticion.getPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = bpProyectoInversionServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<BpProyectoInversion> listaPage = new PageImpl<>((List<BpProyectoInversion>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consutar una lista de BpProyInvLine por medio del identificador del proyecto de inversion
     *
     * @return un objeto GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBpProyectoInversionTodos() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        // List<BpProyectoInversionDTO> listaProyectosInversion =
        // vistaBpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(vistaBpProyectoInversionServiceRepo.obtenerTodos());
        List<BpProyectoInversionDTO> listaProyectosInversion = bpProyectoInversionMapper
                .bpProyectosInversionEntitiesToDTO(bpProyectoInversionServiceRepo.obtenerTodos());

        respuesta.setLstObjectsDTO(new ArrayList<>(listaProyectosInversion));
        return respuesta;
    }

    /**
     * Metodo que permite consutar una lista de BpProyInvLine por medio del identificador del proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversion por el cual se quiere buscar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBpProyInvLineaPorIdProyectoInversion(Long idProyecto) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<BpProyInvLineaDTO> listaBpProyInvLineaDTO = bpProyInvLineaMapper
                .bpProyInvLineasEntitiesToDTO(bpProyInvLineaServiceRepo.obtenerPorIdProyectoInversion(idProyecto));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaBpProyInvLineaDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite consutar una lista de BpProyInvTipo por medio del identificador del proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversion por el cual se quiere buscar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBpProyInvTipoPorIdProyectoInversion(Long idProyecto) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<BpProyInvTipoDTO> listaBpProyInvTipoDTO = bpProyInvTipoMapper
                .bpProyInvTiposEntitiesToDTO(bpProyInvTipoServiceRepo.obtenerPorIdProyectoInversion(idProyecto));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaBpProyInvTipoDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite consultar un BpIniciativaCiudadana segun el filtro aplicado para este
     *
     * @param peticion objeto de tipo BpIniciativaCiudadanaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO filtroInciativaCiudadana(BpIniciativaCiudadanaDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = iniciativaCiudadanaServiceRepo.obtenerTodosIniciativaPorFiltro(peticion,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page listaPage = new PageImpl<>(filtro.getResultadoConsulta(), pageRequest, filtro.getContador());

//		List<VistaBpIniciativaCiudadana> lista = iniciativaCiudadanaServiceRepo.obtenerTodosDeVista();
//		
//		List<VistaBpIniciativaCiudadana> listaIniciativas = iniciativaCiudadanaServiceRepo.obtenerTodosRelacionados();
//		
//		respuesta.setLstObjectsDTO(new ArrayList<>(vistaBpIniciativaCiudadanaMapper.vistaIniciativaEntitiesToDTO(lista)));

        respuesta.setLstObjectsDTO(
                new ArrayList<>(vistaBpIniciativaCiudadanaMapper.vistaIniciativaEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las iniciativas ciudadanas de la tabla de iniciativas no de la vista.
     * Tener en cuenta que la vista puede generar registros repetidos debido a que se contruye la vista
     * entre iniciativas ciudadanas y proyecto de inversion
     *
     * @param peticion objeto de tipo BpIniciativaCiudadanaDTO con la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     * @throws ParseException excepcion de conversion de fecha
     */
    public GenericoDTO consultarTodosIniciativaDeTablaOriginalPorFiltro(BpIniciativaCiudadanaDTO peticion)
            throws SpddExceptions, ParseException {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getTamanioPagina() == null || peticion.getPagina() == null) {
            peticion.setPagina(0);
            peticion.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
        FiltroDTO filtro = iniciativaCiudadanaServiceRepo.obtenerTodosIniciativaDeTablaOriginalPorFiltro(peticion,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page listaPage = new PageImpl<>(filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
        respuesta.setLstObjectsDTO(
                new ArrayList<>(iniciativaCiudadanaMapper.bpIniciativaCiudadanaEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite buscar un BpProyInvTipo que corresponda a los identificadores del tipo y proyecto que se pasan como parametro
     *
     * @param idLsTipo        Long que representa el identificador del argumento de lista simple que representa el tipo
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvTipoDTO con la ifnromacin correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvTipoDTO consultarBpProyInvTipoPorIdLsTipoYIdProyInv(Long idLsTipo, Long idProyInversion)
            throws SpddExceptions {
        BpProyInvTipo bpProyInvTipo = bpProyInvTipoServiceRepo.obtenerPorIdLsTipoYIdProyInversion(idLsTipo,
                idProyInversion);

        return bpProyInvTipo != null ? bpProyInvTipoMapper.bpProyInvTipoEntityToDTO(bpProyInvTipo)
                : new BpProyInvTipoDTO();

    }

    /**
     * Metodo que se encarga de consultar todos los registros que hay en BD de la tabla BpAporteCiudadano.
     *
     * @return Una lista de BpAporteCiudadano con todos los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBpAporteCiudadanoTodos() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpAporteCiudadanoDTO> listaAportes = bpAporteCiudadanoMapper
                .bpAportesCiudadanoEntitiesToDTO(bpAporteCiudadanoServiceRepo.obtenerTodos());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaAportes));
        return respuesta;
    }

    /**
     * Metodo que se encarga de consultar todos los registros que hay en BD de la tabla BpAporteCiudadano
     * pero que aun no tienen una relacion con el proyecto BpProyectoInversion indicado en el parametro
     *
     * @param idProyecto Long que representa el identificador del BpProyectoInversion para restringir la consultar
     * @return Una lista de BpAporteCiudadano con todos los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(Long idProyecto)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpAporteCiudadanoDTO> listaAportes = bpAporteCiudadanoMapper.bpAportesCiudadanoEntitiesToDTO(
                bpAporteCiudadanoServiceRepo.obtenerTodosSinRelacionConProyectoInversion(idProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaAportes));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvAporte por el indentificador del aporte y el identificador del proyecto
     *
     * @param idAporte        Long que representa el identificador del aporte
     * @param idProyInversion Long que representa el identificador del proyecto
     * @return un objeto de tipo BpProyInvAporte con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvAporteDTO consultarBpProyInvAportePorIdAporteYIdProyInversion(Long idAporte, Long idProyInversion)
            throws SpddExceptions {
        BpProyInvAporte bpProyInvAporte = bpProyInvAporteServiceRepo.obtenerPorIdAporteYIdProyInversion(idAporte,
                idProyInversion);

        return bpProyInvAporte != null ? bpProyInvAporteMapper.bpProyInvAporteEntityToDTO(bpProyInvAporte)
                : new BpProyInvAporteDTO();
    }

    /**
     * Metodo que permite buscar un BpProyInv por medio del identificador del proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversion por el cual se quiere buscar
     * @return un objeto de tipo BpProyInversionDTO con la informacion correspondiente
     */
    public BpProyectoInversionDTO consultarProyInvPorId(Long idProyecto) {
        BpProyectoInversion auxBpProyectoInversion = bpProyectoInversionServiceRepo.obtener(idProyecto);
        return auxBpProyectoInversion != null
                ? bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(auxBpProyectoInversion)
                : new BpProyectoInversionDTO();
    }

    /**
     * Metodo que permite obtener todos los registros de las ubicaciones por Iniciativa
     *
     * @param idIniciativa Long que representa el indificador de la Iniciativa
     * @return una lista de elementos de BpIniciativaUbicacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BpIniciativaUbicacionDTO> obtenerUbicacionPorIniciativa(Long idIniciativa) throws SpddExceptions {
        return bpIniciativaUbicacionMapper.inciativaUbicacionEntitiesToDTO(
                bpIniciativaUbicacionServiceRepo.obtenerUbicacionPorIniciativa(idIniciativa));
    }

    /**
     * Metodo que permite obtener todos los registros de los grupos Etarios por Iniciativa
     *
     * @param idIniciativa Long que representa el indificador de la Iniciativa
     * @return una lista de elementos de BpIniciativaEtario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BpIniciativaEtarioDTO> obtenerGruposEtariosPorIniciativa(Long idIniciativa) throws SpddExceptions {
        return bpIniciativaEtarioMapper
                .etarioEntitiesToDTO(bpIniciativaEtarioServiceRepo.obtenerGrupoPorIniciativa(idIniciativa));
    }

    /**
     * Metodo que permite obtener todos BpProyInvAporte por el identificador del proyecto paginados
     *
     * @param bpProyInvAporteDTO Objeto de tipo BpProyInvAporteDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvAportePorIdProyInversionPaginado(BpProyInvAporteDTO bpProyInvAporteDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        if (bpProyInvAporteDTO.getTamanioPagina() == null || bpProyInvAporteDTO.getPagina() == null) {
            bpProyInvAporteDTO.setPagina(0);
            bpProyInvAporteDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(bpProyInvAporteDTO.getPagina(), bpProyInvAporteDTO.getTamanioPagina());
        Page<BpProyInvAporte> pageBpProyInvAporte = bpProyInvAporteServiceRepo
                .obtenerTodosPorIdProyInversionPaginado(bpProyInvAporteDTO.getIdProyInversion(), pageRequest);

//		List<BpAporteCiudadano> listaAportesCiudadanos = bpAporteCiudadanoServiceRepo
//				.obtenerTodosOrdenadorPorConsecutivoASC();
//		if (listaAportesCiudadanos != null && !listaAportesCiudadanos.isEmpty()) {
//			Long numeroConsecutivoSiguiente = listaAportesCiudadanos.get(listaAportesCiudadanos.size() - 1)
//					.getConsecutivo() + 1L;
//			respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
//		} else {
//			respuesta.setNumeroConsecutivo(1L);
//		}

        List<BpProyInvAporteDTO> listaBpProyInvAporteDTO = bpProyInvAporteMapper
                .bpProyInvAportesEntitiesToDTO(pageBpProyInvAporte.getContent());

        if (listaBpProyInvAporteDTO != null && !listaBpProyInvAporteDTO.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaBpProyInvAporteDTO.get(listaBpProyInvAporteDTO.size() - 1)
                    .getConsecutivoAporte() + 1L;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvAporteDTO));
        respuesta.setTotal(pageBpProyInvAporte.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite buscar un BpAporteCiudadano por medio del identificador
     *
     * @param idAporte Long que representa el identificador del Aporte ciudadano
     * @return un objeto de tipo BpAporteCiudadanoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpAporteCiudadanoDTO consultarBpAporteCiudadanoPorId(Long idAporte) throws SpddExceptions {
        return bpAporteCiudadanoMapper.bpAporteCiudadanoEntityToDTO(bpAporteCiudadanoServiceRepo.obtener(idAporte));
    }

    /**
     * Metodo que permite buscar un BpProyInvAporte por medio del identificador
     *
     * @param idProyInvAporte Long que representa el identificador BpProyInvAporte
     * @return un objeto de tipo BpProyInvAporteDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvAporteDTO consultarProyInvAportePorId(Long idProyInvAporte) throws SpddExceptions {
        return bpProyInvAporteMapper.bpProyInvAporteEntityToDTO(bpProyInvAporteServiceRepo.obtener(idProyInvAporte));
    }

    /**
     * Metodo que permite obtener un BpAporteCiudadano mediante la combinacion de campos pasados como parametros
     *
     * @param accion             String que representa la accion por la cual se va a buscar
     * @param fuente             String que representa la fuente por la cual se va a buscar
     * @param idPddNivelAtributo Long que representa el identificador del nivel atributo por el cual se va a buscar
     * @return Un objeto BpAporteCiudadano con la informacion correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpAporteCiudadanoDTO consultarBpAporteCiudadanoPorAccionYFuenteYIdNivelPdd(String accion, String fuente,
                                                                                      Long idPddNivelAtributo) throws SpddExceptions {
        BpAporteCiudadano bpAporteCiudadano = bpAporteCiudadanoServiceRepo.obtenrePorAccionYFuenteYIdNivelPdd(accion,
                fuente, idPddNivelAtributo);

        return bpAporteCiudadano != null ? bpAporteCiudadanoMapper.bpAporteCiudadanoEntityToDTO(bpAporteCiudadano)
                : new BpAporteCiudadanoDTO();
    }

    /**
     * Metodo que se encarga de obtener todos los registros que hay en BD de la tabla BpAporteCiudadano correspondiente
     * a los aportes cargados desde un archivo plano
     *
     * @param idProyecto Long que representa el identificador del proyecto
     * @return Una lista de BpAporteCiudadano con todos los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(
            Long idProyecto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpAporteCiudadanoDTO> listaBpAporteCiudadanoDTO = bpAporteCiudadanoMapper
                .bpAportesCiudadanoEntitiesToDTO(bpAporteCiudadanoServiceRepo
                        .obtenerTodosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(
                                idProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpAporteCiudadanoDTO));
        return respuesta;
    }

    /**
     * Metodo que se encarga de obtener todos los registros que hay en BD de la tabla BpAporteCiudadano correspondiente
     * a los aportes cargados desde un archivo plano y que estan relacionados con el proyecto de inversion pasado como parametro
     *
     * @param idProyecto Long que representa el identificador del BpProyectoInversion para restringir la consultar
     * @return Una lista de BpAporteCiudadano con todos los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(Long idProyecto)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpAporteCiudadanoDTO> listaBpAporteCiudadanoDTO = bpAporteCiudadanoMapper
                .bpAportesCiudadanoEntitiesToDTO(bpAporteCiudadanoServiceRepo
                        .obtenerTodosCargadosPorArchivosConRelacionConProyectoInversion(idProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpAporteCiudadanoDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los registros relacionados de la Iniciativa
     *
     * @param idIniciativa Long que representa el indificador de la Iniciativa
     * @return una lista de elementos de BpIniciativaCondicion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BpIniciativaCondicionDTO> obtenerCondicionesPorIniciativa(Long idIniciativa) throws SpddExceptions {
        return bpIniciativaCondicionMapper.iniciativaCondicionEntitiesToDTO(
                bpIniciativaCondicionServiceRepo.obtenerCondicionesPorIniciativa(idIniciativa));
    }

    /**
     * Metodo que permite obtener todos los registros relacionados de la Iniciativa
     *
     * @param idIniciativa Long que representa el indificador de la Iniciativa
     * @return una lista de elementos de BpIniciativaCiudadana
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpIniciativaCiudadanaDTO consultarBpIniciativaCiudadanaPorId(Long idIniciativa) throws SpddExceptions {
        return iniciativaCiudadanaMapper
                .bpIniciativaCiudadanaEntityToDTO(iniciativaCiudadanaServiceRepo.obtener(idIniciativa));
    }

    /**
     * Metodo que permite obtener todas las BpIniciativasCiudadanas que estan relacionadas con el proyecto de inversion especificado
     *
     * @param idProyecto Long que representa el identificador del proyecto por el cual se van a filtar o buscar las iniciativas
     * @return unas lista de objetos BpIniciativasCiudadanas
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(Long idProyecto)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpIniciativaCiudadanaDTO> listaBpIniciativaCiudadanaDTO = iniciativaCiudadanaMapper
                .bpIniciativaCiudadanaEntitiesToDTO(
                        iniciativaCiudadanaServiceRepo.obtenerTodosRelacionadasConProyectoInversion(idProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpIniciativaCiudadanaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las relaciones entre iniciativa ciudadana y proyecto de inversion segun el
     * identificador del proyecto de inversion pasado como parametro
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversion por el cual se va a filtra
     * @return un GenericoDTO con la lista de BpProyInvIniciativa
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvIniciativaPorIdProyInversion(Long idProyecto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvIniciativaDTO> listaBpProyInvIniciativaDTO = bpProyInvIniciativaMapper
                .bpProyInvIniciativaEntitiesToDTO(
                        bpProyInvIniciativaServiceRepo.obtenerTodosPorIdProyInversion(idProyecto));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvIniciativaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas una relacione entre iniciativa ciudadana y proyecto de inversion segun el
     * identificador del proyecto de inversion y el identificador de la iniciativa pasadas como parametro
     *
     * @param idIniciativa Long que representa el identificador de la iniciativa ciudadana por el cual se va a filtar
     * @param idProyecto   Long que representa el identificador del proyecto de inversion por el cual se va a filtra
     * @return un objeto de tipo sBpProyInvIniciativa
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvIniciativaDTO consultarBpProyInvIniciativaPorIdIniciativaYIdProyInversion(Long idIniciativa,
                                                                                              Long idProyecto) throws SpddExceptions {
        BpProyInvIniciativa bpProyInvIniciativa = bpProyInvIniciativaServiceRepo
                .obtenerPorIdIniciativaYIdProyInversion(idIniciativa, idProyecto);
        return bpProyInvIniciativa != null
                ? bpProyInvIniciativaMapper.bpProyInvIniciativaEntityToDTO(bpProyInvIniciativa)
                : new BpProyInvIniciativaDTO();
    }

    /**
     * Metodo que permite buscar un BpProyInvEspecif por medio del identificador
     *
     * @param idProyObjEspecif Long que representa el identificador BpProyInvEspecif
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvEspecifDTO consultarBpProyInvEspecifPorId(Long idProyObjEspecif) throws SpddExceptions {
        return bpProyInvEspecifMapper
                .bpProyInvEspecifEntityToDTO(bpProyInvEspecifServiceRepo.obtener(idProyObjEspecif));
    }

    /**
     * Metodo que permite buscar un BpProyInvProducto por medio del identificador
     *
     * @param idProducto Long que representa el identificador BpProyInvProducto
     * @return un objeto de tipo BpProyInvProductoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvProductoDTO consultarBpProyInvProductoPorId(Long idProducto) throws SpddExceptions {
        return bpProyInvProductoMapper.bpProyInvProductoEntityToDTO(bpProyInvProductoServiceRepo.obtener(idProducto));
    }

    /**
     * Metodo que permite buscar un BpProyInvActividad por medio del identificador
     *
     * @param idActividad Long que representa el identificador BpProyInvActividad
     * @return un objeto de tipo BpProyInvActividadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvActividadDTO consultarBpProyInvActividadPorId(Long idActividad) throws SpddExceptions {
        return bpProyInvActividadMapper
                .bpProyInvActividadEntityToDTO(bpProyInvActividadServiceRepo.obtener(idActividad));
    }

    /**
     * Metodo que permite buscar un BpProyInvMetaPlan por medio del identificador
     *
     * @param idProyObjEspecif Long que representa el identificador BpProyInvMetaPlan
     * @return un objeto de tipo BpProyInvMetaPlanDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(Long idProyObjEspecif) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO = bpProyInvMetaPlanMapper.bpProyInvMetaPlanEntitiesToDTO(
                bpProyInvMetaPlanServiceRepo.obtenerTodosPorIdProyObjEspecif(idProyObjEspecif));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvMetaPlanDTO));
        return respuesta;
    }

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos BpProyInvFinancia por
     * el identificador del proyecto paginados
     *
     * @param bpProyInvFinanciaDTO objeto de tipo dto de la entidad
     * @return un objeto de tipo BpProyInvFinancia con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosProyInvFianciaPorIdProyInversionPaginado(BpProyInvFinanciaDTO bpProyInvFinanciaDTO)
            throws SpddExceptions {
        if (bpProyInvFinanciaDTO.getTamanioPagina() == null || bpProyInvFinanciaDTO.getPagina() == null) {
            bpProyInvFinanciaDTO.setPagina(0);
            bpProyInvFinanciaDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(bpProyInvFinanciaDTO.getPagina(),
                bpProyInvFinanciaDTO.getTamanioPagina());
        Page<BpProyInvFinancia> pageBpProyInvFinancia = bpProyInvFinanciaServiceRepo
                .obtenerPorIdTodosProyInvFiancia(bpProyInvFinanciaDTO.getIdProyInversion(), pageRequest);

        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvFinanciaDTO> listaBpProyInvFinanciaDTO = bpProyInvFinanciaMapper
                .bpProyInvFinanciaEntitiesToDTO(pageBpProyInvFinancia.getContent());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvFinanciaDTO));
        respuesta.setTotal(pageBpProyInvFinancia.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos BpProyInvAnualiza por el
     * identificador de la fuente paginados
     *
     * @param bpProyInvAnualizaDTO Objeto de tipo dto de la entidad
     * @return un objeto de tipo BpProyInvAnualiza con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosProyInvAnualizaPorIdFuentePaginado(BpProyInvAnualizaDTO bpProyInvAnualizaDTO)
            throws SpddExceptions {
        if (bpProyInvAnualizaDTO.getTamanioPagina() == null || bpProyInvAnualizaDTO.getPagina() == null) {
            bpProyInvAnualizaDTO.setPagina(0);
            bpProyInvAnualizaDTO.setTamanioPagina(Integer.MAX_VALUE);
        }
        Pageable pageRequest = PageRequest.of(bpProyInvAnualizaDTO.getPagina(), bpProyInvAnualizaDTO.getTamanioPagina(),
                Sort.by("vigencia").ascending());
        Page<BpProyInvAnualiza> pageBpProyInvAnualiza = bpProyInvAnualizaServiceRepo
                .obtenerPorIdTodosProyInvAnualiza(bpProyInvAnualizaDTO.getIdFuente(), pageRequest);

        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvAnualizaDTO> listaBpProyInvAnualizaDTO = bpProyInvAnualizaMapper
                .bpProyInvAnualizaEntitiesToDTO(pageBpProyInvAnualiza.getContent());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvAnualizaDTO));
        respuesta.setTotal(pageBpProyInvAnualiza.getTotalElements());

        return respuesta;
    }

    /**
     * Metodo que permite obtener los ProyInvFinancia por el Id de proyecto de inversion y por idLsFuente
     *
     * @param idLsFUente    Long que representa el id del argumento ls asociado
     * @param idProyectoInv Long que representa el id del proyecto de inversion
     * @return un objeto de tipo BpProyInvFinanciaDTO con la informacion determinada
     */
    public BpProyInvFinanciaDTO consultarProyInvFinanciaPorIdLSFuYIdProy(Long idLsFUente, Long idProyectoInv) {

        BpProyInvFinancia AuxbpProyInvFinancia = bpProyInvFinanciaServiceRepo
                .consultarProyInvFinanciaPorIdLSFuYIdProy(idLsFUente, idProyectoInv);

        return AuxbpProyInvFinancia != null ? bpProyInvFinanciaMapper.bpProyInvFinanciaEntityToDTO(AuxbpProyInvFinancia)
                : new BpProyInvFinanciaDTO();
    }

    /**
     * Metodo que permite obtener los ProyInvFinancia  por id Fuente
     *
     * @param idFuente Long que representa el id del argumento asociado
     * @return un objeto de tipo BpProyInvFinanciaDTO con la informacion determinada
     */
    public BpProyInvFinanciaDTO consultarProyInvFinanciaPorId(Long idFuente) {

        BpProyInvFinancia bpProyInvFinancia = bpProyInvFinanciaServiceRepo.consultarProyInvFinanciaPorId(idFuente);

        return bpProyInvFinancia != null ? bpProyInvFinanciaMapper.bpProyInvFinanciaEntityToDTO(bpProyInvFinancia)
                : new BpProyInvFinanciaDTO();
    }

    /**
     * Metodo que se encarga de consultar todos los registros que hay en BD de la tabla BpProyInvPoblacion
     * que estan asociados a un proyecto de inversion
     *
     * @param bpProyInvPoblacionDTO BpProyInvPoblacionDTO, representa el DTO correspondiente con la informacion
     *                              requerida en la consulta
     * @return Una lista de bpProyInvPoblacionDTO con todos los registros correspondientes a un proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarGruposEtarios(BpProyInvPoblacionDTO bpProyInvPoblacionDTO) throws SpddExceptions {
        if (bpProyInvPoblacionDTO.getTamanioPagina() == null || bpProyInvPoblacionDTO.getPagina() == null) {
            bpProyInvPoblacionDTO.setPagina(0);
            bpProyInvPoblacionDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(bpProyInvPoblacionDTO.getPagina(),
                bpProyInvPoblacionDTO.getTamanioPagina());

        GenericoDTO respuesta = new GenericoDTO();
        Page<BpProyInvPoblacion> listaBpProyInvPoblacion = bpProyInvPoblacionServiceRepo
                .obtenerTodosGruposEtarios(bpProyInvPoblacionDTO.getIdProyInversion(), pageRequest);
        List<BpProyInvPoblacionDTO> listaBpProyInvPoblacionDTO = bpProyInvPoblacionMapper
                .bpProyInvPoblacionEntitiesToDTO(listaBpProyInvPoblacion.getContent());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvPoblacionDTO));
        respuesta.setTotal(listaBpProyInvPoblacion.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion Long que representa el ID proyecto inversion a filtrar
     * @return un objeto de tipo DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerGrupoEtarioPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvPoblacionDTO> listaBpProyInvPoblacionDTO = bpProyInvPoblacionMapper
                .bpProyInvPoblacionEntitiesToDTO(
                        bpProyInvPoblacionServiceRepo.obtenerGrupoEtarioPorIdProyectoInversion(idProyectoInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvPoblacionDTO));
        return respuesta;
    }

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion Long que representa el ID proyecto inversion a filtrar
     * @param idLsEtario          Long que representa el ID proyecto inversion a filtrar
     * @return un objeto de tipo DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerGrupoEtarioPorIdProyectoInversionIdLsEtario(Long idProyectoInversion, Long idLsEtario) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        BpProyInvPoblacionDTO bpProyInvPoblacionDTO = bpProyInvPoblacionMapper.bpProyInvPoblacionEntityToDTO(
                bpProyInvPoblacionServiceRepo.obtenerPorIdLsEtarioYIdProyInv(idLsEtario, idProyectoInversion));
        List<BpProyInvPoblacionDTO> lista = new ArrayList<>();
        if (bpProyInvPoblacionDTO != null) {
            lista.add(bpProyInvPoblacionDTO);
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las realaciones filtradas por iniciativa ciudadana
     *
     * @param idIniciativa Long que representa el identificador de la iniciativa por la cual se quiere filtrar
     * @return una lista de BpProyInvIniciativa con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvIniciativaPorIdIniciativa(Long idIniciativa) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvIniciativaDTO> listaBpProyInvIniciativaDTO = bpProyInvIniciativaMapper
                .bpProyInvIniciativaEntitiesToDTO(
                        bpProyInvIniciativaServiceRepo.obtenerTodosPorIdIniciativa(idIniciativa));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvIniciativaDTO));
        return respuesta;
    }

    /**
     * Metodo que se encarga de consultar todos los registros que hay en BD de la tabla BpProyInvEtnico que estan
     * asociados a un proyecto de inversion
     *
     * @param bpProyInvEtnicoDTO BpProyInvEtnicoDTO, representa el DTO correspondiente con la informacion
     *                           requerida en la consulta
     * @return Una lista de bpProyInvEtnicoDTO con todos los registros correspondientes a un proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosProyInvEtnicoAsociadosAProyectoInversion(BpProyInvEtnicoDTO bpProyInvEtnicoDTO)
            throws SpddExceptions {
        if (bpProyInvEtnicoDTO.getTamanioPagina() == null || bpProyInvEtnicoDTO.getPagina() == null) {
            bpProyInvEtnicoDTO.setPagina(0);
            bpProyInvEtnicoDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(bpProyInvEtnicoDTO.getPagina(), bpProyInvEtnicoDTO.getTamanioPagina());

        GenericoDTO respuesta = new GenericoDTO();
        Page<BpProyInvEtnico> listaBpProyInvEtnico = bpProyInvEtnicoServiceRepo
                .obtenerTodosProyInvEtnicoAsociadosAProyectoInversion(bpProyInvEtnicoDTO.getIdPoblacion(), pageRequest);
        List<BpProyInvEtnicoDTO> listaBpProyInvEtnicoDTO = bpProyInvEtnicoMapper
                .bpProyInvEtnicoEntitiesToDTO(listaBpProyInvEtnico.getContent());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvEtnicoDTO));
        respuesta.setTotal(listaBpProyInvEtnico.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar un grupo etario por proyecto de inversion
     *
     * @param idLsEtario Long que representa el ID proyecto inversion a filtrar
     * @param idProyInv  Long que representa el ID proyecto inversion a filtrar
     * @return un objeto de tipo BpProyInvPoblacionDTO con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPoblacionDTO consultarBpProyInvPoblacionPorIdLsEtarioYIdProyInv(Long idLsEtario, Long idProyInv) throws SpddExceptions {

        BpProyInvPoblacion bpProyInvPoblacion = bpProyInvPoblacionServiceRepo.obtenerPorIdLsEtarioYIdProyInv(idLsEtario,
                idProyInv);
        return bpProyInvPoblacion != null ? bpProyInvPoblacionMapper.bpProyInvPoblacionEntityToDTO(bpProyInvPoblacion)
                : new BpProyInvPoblacionDTO();
    }

    /**
     * Metodo que permite consultar el Proyecto de Inversion Etnico Por Id Ls Etnico Y Id Poblacion
     *
     * @param idLsEtnico  Long que representa el identificador de Ls Etnico
     * @param idPoblacion Long que representa el identificador del proyecto de inversion poblacion asociado
     * @return un objeto de tipo BpProyInvEtnico con la informacion guardada
     */
    public BpProyInvEtnicoDTO consultarBpProyInvEtnicoPorIdLsEtnicoYIdPoblacion(Long idLsEtnico, Long idPoblacion) {

        BpProyInvEtnico bpProyInvEtnico = bpProyInvEtnicoServiceRepo.obtenerPorIdLsEtnicoYIdPoblacion(idLsEtnico,
                idPoblacion);
        return bpProyInvEtnico != null ? bpProyInvEtnicoMapper.bpProyInvEtnicoEntityToDTO(bpProyInvEtnico)
                : new BpProyInvEtnicoDTO();
    }

    /**
     * Metodo que permite consultar el Proyecto de Inversion Poblacion Por Id Poblacion
     *
     * @param idPoblacion Long que representa el identificador del proyecto de inversion poblacion asociado
     * @return un objeto de tipo BpProyInvPoblacion con la informacion guardada
     */
    public BpProyInvPoblacionDTO consultarBpProyInvPoblacionPorIdPoblacion(Long idPoblacion) {

        BpProyInvPoblacion bpProyInvPoblacion = bpProyInvPoblacionServiceRepo.obtener(idPoblacion);
        return bpProyInvPoblacion != null ? bpProyInvPoblacionMapper.bpProyInvPoblacionEntityToDTO(bpProyInvPoblacion)
                : new BpProyInvPoblacionDTO();
    }

    /**
     * Metodo que permite buscar un BpProyInv por medio del identificador del proyecto de inversion
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion por el cual se quiere buscar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion correspondiente
     */
    public BpProyectoInversionDTO consultarBpProyectoInversion(Long idProyectoInversion) {

        BpProyectoInversion bpProyectoInversion = bpProyectoInversionServiceRepo.obtener(idProyectoInversion);
        return bpProyectoInversion != null
                ? bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(bpProyectoInversion)
                : new BpProyectoInversionDTO();
    }

    /**
     * Metodo que permite consultar el Proyecto de Inversion Etnico Por Id Etnico
     *
     * @param idEtnico Long que representa el identificador de Etnico
     * @return un objeto de tipo BpProyInvEtnico con la informacion guardada
     */
    public BpProyInvEtnicoDTO consultarBpProyInvEtnicoPorId(Long idEtnico) {

        BpProyInvEtnico bpProyInvEtnico = bpProyInvEtnicoServiceRepo.obtener(idEtnico);
        return bpProyInvEtnico != null ? bpProyInvEtnicoMapper.bpProyInvEtnicoEntityToDTO(bpProyInvEtnico)
                : new BpProyInvEtnicoDTO();
    }

    /**
     * Obtiene las anualizaciones por id fuente financiacion
     *
     * @param idFuente ID fuente a filtrar
     * @return resultados obtenidos
     */
    public List<BpProyInvAnualizaDTO> obtenerTodosProyInvAnualizacionPorIdFuente(Long idFuente) {
        return bpProyInvAnualizaMapper.bpProyInvAnualizaEntitiesToDTO(bpProyInvAnualizaServiceRepo
                .obtenerPorIdTodosProyInvAnualizacion(idFuente));
    }

    /**
     * Metodo que permite obtener todas las relaciones entre proyecto de inversion y politica publica filtrados por sus campos
     *
     * @param bpProyInvPoliticaDTO objeto de tipo BpIniciativaCiudadanaDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con toda la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvPoliticaFiltrado(BpProyInvPoliticaDTO bpProyInvPoliticaDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (bpProyInvPoliticaDTO.getTamanioPagina() == null || bpProyInvPoliticaDTO.getPagina() == null) {
            bpProyInvPoliticaDTO.setPagina(0);
            bpProyInvPoliticaDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(bpProyInvPoliticaDTO.getPagina(),
                bpProyInvPoliticaDTO.getTamanioPagina());
        FiltroDTO filtro = bpProyInvPoliticaServiceRepo.obtenerTodosFiltrado(bpProyInvPoliticaDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<BpProyInvPolitica> listaPage = new PageImpl<>((List<BpProyInvPolitica>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(bpProyInvPoliticaMapper.bpProyInvPoliticaEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvPolitica por medio de la llave de unicidad entre el identificador de la
     * politica y el identificador del proyecto de inversion
     *
     * @param idPolPub        Long que representa el identificador de la politica publica porl a que se va filtrar
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @return Un objeto de tipo BpProyInvPolitica que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPoliticaDTO consultarBpProyInvPoliticaPorIdPolPubYIdProyInversion(Long idPolPub,
                                                                                      Long idProyInversion) throws SpddExceptions {
        BpProyInvPolitica bpProyInvPolitica = bpProyInvPoliticaServiceRepo.obtenerPorIdPolPubYIdProyInversion(idPolPub,
                idProyInversion);

        return bpProyInvPolitica != null ? bpProyInvPoliticaMapper.bpProyInvPoliticaEntityToDTO(bpProyInvPolitica)
                : new BpProyInvPoliticaDTO();
    }

    /**
     * Metodo que permite obtener un BpProyInvPolitica por medio de su identificador
     *
     * @param idProyPol Long que representa el identificador del BpProyInvPolitica
     * @return Un objeto de tipo BpProyInvPolitica que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPoliticaDTO consultarBpProyInvPoliticaPorId(Long idProyPol) throws SpddExceptions {
        return bpProyInvPoliticaMapper.bpProyInvPoliticaEntityToDTO(bpProyInvPoliticaServiceRepo.obtener(idProyPol));
    }

    /**
     * Metodo que permite obtener un BpProyInvLinea por medio de la unicidad entre el identificador de la linea de
     * inversion y el identificador del proyecto de inversion
     *
     * @param idLineaInversion Long que representa el identificador de la linea de inversion
     * @param idProyecto       Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvLinea con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvLineaDTO consultarBpProyInvLineaPorIdLineaInversionYIdProyInversion(Long idLineaInversion,
                                                                                        Long idProyecto) throws SpddExceptions {
        BpProyInvLinea bpProyInvLinea = bpProyInvLineaServiceRepo
                .obtenerPorIdLineaInversionYIdProyInversion(idLineaInversion, idProyecto);

        return bpProyInvLinea != null ? bpProyInvLineaMapper.bpProyInvLineaEntityToDTO(bpProyInvLinea)
                : new BpProyInvLineaDTO();
    }

    /**
     * Metodo que permite obtener un BpProyInvLinea por el identificador
     *
     * @param idProyLinea Long que representa el identificador de la relacion entre proyecto de inversion y la linea de inversion
     * @return un objeto de tipo BpProyInvLinea con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvLineaDTO consultarBpProyInvLineaPorId(Long idProyLinea) throws SpddExceptions {
        return bpProyInvLineaMapper.bpProyInvLineaEntityToDTO(bpProyInvLineaServiceRepo.obtener(idProyLinea));
    }

    /**
     * Metodo que permite obtener todas las territorializaciones de un proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversión
     * @return un objeto de tipo GenericoDTO que contiene la lista de territorializaciones asociadas a un BPproyInversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBpProyInvLocalizacionPorIdProyInv(Long idProyecto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(bpProyInvLocalizaMapper.bpProyInvLocalizaEntitiesToDTO(
                bpProyInvLocalizaServiceRepo.obtenerTodosPorIdProyInversion(idProyecto))));
        return respuesta;

    }

    /**
     * Metodo que permite obtener los archivos de un arbol asociados a un proyecto inversion
     *
     * @param idProyInv Long que representa el id del proyecto de inversion
     * @return un objeto de tipo GenericoDTO que contiene la lista
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerBpProyInvFileArbolPorIdProy(Long idProyInv) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(bpProyInvFileArbolMapper.bpProyInvFileArbolEntitiesToDTO(
                bpProyectoInvFileArbolServiceRepo.obtenerArchivosPorIdProyectoInversion(idProyInv))));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las relaciones entre proyecto de inversion y MRIndicador filtrados por sus campos
     *
     * @param bpProyInvPmrDTO objeto de tipo BpProyInvPmrDTO que contiene la informacion para filtrar
     * @return un GenericoDTO con toda la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvPmrDTOFiltrado(BpProyInvPmrDTO bpProyInvPmrDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (bpProyInvPmrDTO.getTamanioPagina() == null || bpProyInvPmrDTO.getPagina() == null) {
            bpProyInvPmrDTO.setPagina(0);
            bpProyInvPmrDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(bpProyInvPmrDTO.getPagina(), bpProyInvPmrDTO.getTamanioPagina());
        FiltroDTO filtro = bpProyInvPmrServiceRepo.obtenerTodosFiltrado(bpProyInvPmrDTO, pageRequest.getOffset(),
                pageRequest.getPageSize());
        Page<BpProyInvPmr> listaPage = new PageImpl<>((List<BpProyInvPmr>) filtro.getResultadoConsulta(), pageRequest,
                filtro.getContador());

        respuesta.setLstObjectsDTO(
                new ArrayList<>(bpProyInvPmrMapper.bpProyInvPmrEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvPmr por medio de los campos de unicidad de idIndMr e idProyInversion
     *
     * @param idIndMr         Long que representa el identificador de MrIndicador
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvPmr con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPmrDTO consultarBpProyInvPmrPorIdIndMrYIdProyInversion(Long idIndMr, Long idProyInversion)
            throws SpddExceptions {
        BpProyInvPmr bpProyInvPmr = bpProyInvPmrServiceRepo.obtenerPorIdIndMrYIdProyInversion(idIndMr, idProyInversion);

        return bpProyInvPmr != null ? bpProyInvPmrMapper.bpProyInvPmrEntityToDTO(bpProyInvPmr) : new BpProyInvPmrDTO();
    }

    /**
     * Metodo que permite obtener un BpProyInvPmr por medio del identificador
     *
     * @param idProyPmr Long que representa el identificador de BpProyInvPmr
     * @return un objeto de tipo BpProyInvPmr con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPmrDTO consultarBpProyInvPmrPorId(Long idProyPmr) throws SpddExceptions {
        return bpProyInvPmrMapper.bpProyInvPmrEntityToDTO(bpProyInvPmrServiceRepo.obtener(idProyPmr));
    }

    /**
     * Metodo que permite obtener todos los BpProyInvObraPot por el identificador del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BpProyInvObraPot con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvObraPotDTO> listaBpProyInvObraPotDTO = bpProyInvObraPotMapper.bpProyInvObraPotEntitiesToDTO(
                bpProyInvObraPotServiceRepo.obtenerTodosPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvObraPotDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener el BpProyInvObraPot por el identificador del proyecto de inversion
     * y el identificador de la PotObra
     *
     * @param idObraProyPot   Long que represnta el identifica de la PotObra
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una un objeto de tipo BpProyInvObraPot con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvObraPotDTO consultarBpProyInvObraPotPorIdObraProyPotYIdProyInversion(Long idObraProyPot,
                                                                                         Long idProyInversion) throws SpddExceptions {
        BpProyInvObraPot bpProyInvObraPot = bpProyInvObraPotServiceRepo
                .obtenerPorIdObraProyPotYIdProyInversion(idObraProyPot, idProyInversion);

        return bpProyInvObraPot != null ? bpProyInvObraPotMapper.bpProyInvObraPotEntityToDTO(bpProyInvObraPot)
                : new BpProyInvObraPotDTO();
    }

    /**
     * Metodo que permite obtener el BpProyInvObraPot por el identificador de la PotObra
     *
     * @param idPiObraPot Long que represnta el identifica de la PotObra
     * @return una un objeto de tipo BpProyInvObraPot con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvObraPotDTO consultarBpProyInvObraPotPorId(Long idPiObraPot) throws SpddExceptions {
        return bpProyInvObraPotMapper.bpProyInvObraPotEntityToDTO(bpProyInvObraPotServiceRepo.obtener(idPiObraPot));
    }

    /**
     * Metodo que permite obtener un BpProyInvEspecif por la unicidad del campo especifico y el idProyInversion
     *
     * @param especifico          String que representa la descripcion del objetivo especifico
     * @param idProyInversion     Long que representa el identificador del proyecto de inversion
     * @param idObjetivoDescartar Long que representa el identificador de objetivo a descartar
     * @return Un objeto de tipo BpProyInvEspecif con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvEspecifDTO obtenerBpProyInvEspecifPorEspecificoYIdProyInversion(String especifico,
                                                                                    Long idProyInversion, Long idObjetivoDescartar) throws SpddExceptions {
        return bpProyInvEspecifMapper.bpProyInvEspecifEntityToDTO(bpProyInvEspecifServiceRepo.obtenerPorEspecificoYIdProyInversion(especifico,
                idProyInversion, idObjetivoDescartar));

    }

    /**
     * Metodo que permite obtener todos los BpProyInvEspecif correspondientes a un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BpProyInvEspecif con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvEspecifPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvEspecifDTO> listabpProyInvEspecifDTO = bpProyInvEspecifMapper.bpProyInvEspecifEntitiesToDTO(
                bpProyInvEspecifServiceRepo.obtenerTodosPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(listabpProyInvEspecifDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvMetaPlan correspondiente a los identificadores del objetivo especifico
     * y meta producto
     *
     * @param idProyObjEspecif Long que representa el identificador del objetivo especifico
     * @param idMetaProducto   Long que representa el identificador del meta producto
     * @return un objeto de tipo BpProyInvMetaPlan con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvMetaPlanDTO obtenerBpProyInvMetaPlanPorIdProyObjEspecifYIdMetaProducto(Long idProyObjEspecif,
                                                                                           Long idMetaProducto) throws SpddExceptions {
        BpProyInvMetaPlan bpProyInvMetaPlan = bpProyInvMetaPlanServiceRepo
                .obtenerPorIdProyObjEspecifYIdMetaProducto(idProyObjEspecif, idMetaProducto);

        return bpProyInvMetaPlan != null ? bpProyInvMetaPlanMapper.bpProyInvMetaPlanEntityToDTO(bpProyInvMetaPlan)
                : new BpProyInvMetaPlanDTO();
    }

    /**
     * Metodo que permite obtener todos los BpProyInvProducto correspondientes a una metaplan
     *
     * @param idProyMetaPlan Long que representa el identificador de la meta plan por la que se piensa filtrar
     * @return una lista de BpProyInvProducto con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvProductoPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvProductoDTO> listaBpProyInvProductoDTO = bpProyInvProductoMapper.bpProyInvProductoEntitiesToDTO(
                bpProyInvProductoServiceRepo.obtenerTodosPorIdProyMetaPlan(idProyMetaPlan));
        if (listaBpProyInvProductoDTO != null && !listaBpProyInvProductoDTO.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaBpProyInvProductoDTO.get(listaBpProyInvProductoDTO.size() - 1)
                    .getIdProducto() + 1L;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvProductoDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvProducto por medio de la unicidad de los campos de denominacion, maginitud y metaplan
     *
     * @param idLsDenominacion Long que representa el identificador del argumento de lista simple de denominacion
     * @param magnitud         Long que representa la maginitud
     * @param idProyMetaPlan   Long que representa el identificador de la meta plan
     * @return un objeto de tipo BpProyInvProducto con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvProductoDTO consultarBpProyInvProductoPorIdLsDenominacionYMagnitudYIdProyMetaPlan(
            Long idLsDenominacion, Long magnitud, Long idProyMetaPlan) throws SpddExceptions {
        BpProyInvProducto bpProyInvProducto = bpProyInvProductoServiceRepo
                .obtenerPorIdLsDenominacionYMagnitudYIdProyMetaPlan(idLsDenominacion, magnitud, idProyMetaPlan);

        return bpProyInvProducto != null ? bpProyInvProductoMapper.bpProyInvProductoEntityToDTO(bpProyInvProducto)
                : new BpProyInvProductoDTO();
    }

    /**
     * Metodo que permite obtener un BpProyInvProducto por medio de la unicidad de los campos de denominacion, maginitud y metaplan
     *
     * @param idLsDenominacion Long que representa el identificador del argumento de lista simple de denominacion
     * @param idProyMetaPlan   Long que representa el identificador de la meta plan
     * @return un objeto de tipo BpProyInvProducto con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvProductoDTO consultarBpProyInvProductoPorIdLsDenominacionYIdProyMetaPlan(Long idLsDenominacion,
                                                                                             Long idProyMetaPlan) throws SpddExceptions {
        BpProyInvProducto bpProyInvProducto = bpProyInvProductoServiceRepo
                .obtenerPorIdLsDenominacionYIdProyMetaPlan(idLsDenominacion, idProyMetaPlan);

        return bpProyInvProducto != null ? bpProyInvProductoMapper.bpProyInvProductoEntityToDTO(bpProyInvProducto)
                : new BpProyInvProductoDTO();
    }

    /**
     * Metodo que permite obtener todas los BpProyInvActividad por medio del identificador del producto
     *
     * @param idProducto      Long que representa el identificador del prouducto
     * @param idProyInversion Long que representa el identificador del proyecto de inversion al cual esta relacionado
     *                        el produto, no es obligatorio, este parametro solo se utiliza para conocer el consecutivo
     *                        de la actividad siguiente en cadena de valor
     * @return una lista de BpProyInvActividad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvActividadPorIdProducto(Long idProducto, Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = bpProyInvActividadMapper
                .bpProyInvActividadEntitiesToDTO(bpProyInvActividadServiceRepo.obtenerTodosPorIdProducto(idProducto));

        if (idProyInversion != null) {
            List<BpProyInvActividad> listaBpProyInvActividadPorProyecto = bpProyInvActividadServiceRepo
                    .obtenerTodosPorIdProyInversion(idProyInversion);

            if (listaBpProyInvActividadPorProyecto != null && !listaBpProyInvActividadPorProyecto.isEmpty()) {
                Long numeroConsecutivoSiguiente = listaBpProyInvActividadPorProyecto
                        .get(listaBpProyInvActividadPorProyecto.size() - 1).getConsecutivo() + 1L;
                respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
            } else {
                respuesta.setNumeroConsecutivo(1L);
            }
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvActividadDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvActividad por medio de la unicidad de los campos de consecutivo, proceso,
     * magnitud, identificador de la unidad de medidad e identificador del producto
     *
     * @param consecutivo      Long que representa el consecutivo
     * @param proceso          String que representa el proceso
     * @param bigDecimal       BigDecimal que representa la magnitud
     * @param idLsUnidadMedida Long que representa el identificador de la unidad de medidad
     * @param idProducto       Long que representa el identificador del producto
     * @return un objeto de tipo BpProyInvActividad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvActividadDTO consultarBpProyInvActividadPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(
            Long consecutivo, String proceso, BigDecimal bigDecimal, Long idLsUnidadMedida, Long idProducto)
            throws SpddExceptions {
        BpProyInvActividad bpProyInvActividad = bpProyInvActividadServiceRepo
                .obtenerPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(consecutivo, proceso, bigDecimal,
                        idLsUnidadMedida, idProducto);

        return bpProyInvActividad != null ? bpProyInvActividadMapper.bpProyInvActividadEntityToDTO(bpProyInvActividad)
                : new BpProyInvActividadDTO();
    }

    /**
     * Metodo que permite obtener todos las relaciones de AtributoNivelPdl con BpProyectoInversion por medio del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BpProyInvAtribPdl con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consutarTodosBpProyInvAtribPdlPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvAtribPdlDTO> listaBpProyInvAtribPdlDTO = bpProyInvAtribPdlMapper.bpProyInvAtribPdlEntitiesToDTO(
                bpProyInvAtribPdlServiceRepo.obtenerTodosPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvAtribPdlDTO));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los BpProyInvFlujo asociados a un Proyecto de Inversion
     *
     * @param peticion objeto de tipo BpProyInvComponenteDTO que contiene la informacion a actualizar
     * @return un objeto de tipo GenericoDTO con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(BpProyInvComponenteDTO peticion)
            throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvComponente> listaBpProyInvComponente = bpProyInvComponenteServiceRepo
                .obtenerTodosPorIdProyectoInversion(peticion.getIdProyInversion());
        List<BpProyInvComponenteDTO> listaBpProyInvComponenteDTO = bpProyInvComponenteMapper
                .bpProyInvComponenteEntitiesToDTO(listaBpProyInvComponente);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvComponenteDTO));
        respuesta.setTotal(new Long(listaBpProyInvComponenteDTO.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos las relaciones de AtributoNivelPdd con BpProyectoInversion por medio del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BpProyInvAtribPdd con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consutarTodosBpProyInvAtribPddPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvAtribPddDTO> listaBpProyInvAtribPddDTO = bpProyInvAtribPddMapper.bpProyInvAtribPddEntitiesToDTO(
                bpProyInvAtribPddServiceRepo.obtenerTodosPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvAtribPddDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvAtribPdd por medio de su llave de unicidad entre el nivelAtributoPdd y el proyectoInversion
     *
     * @param idAtributoPdd   Long que represneta el identificador del nivel del atributo
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvAtribPdd con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvAtribPddDTO consultarBpProyInvAtribPddPorIdAtributoYIdProyInversion(Long idAtributoPdd,
                                                                                        Long idProyInversion) throws SpddExceptions {
        BpProyInvAtribPdd bpProyInvAtribPdd = bpProyInvAtribPddServiceRepo
                .obtenerPorIdAtributoYIdProyInversion(idAtributoPdd, idProyInversion);

        return bpProyInvAtribPdd != null ? bpProyInvAtribPddMapper.bpProyInvAtribPddEntityToDTO(bpProyInvAtribPdd)
                : new BpProyInvAtribPddDTO();
    }

    /**
     * Metodo que permite obtener un BpProyInvAtribPdd por medio de su llave de unicidad entre el nivelAtributoPdl y el proyectoInversion
     *
     * @param idAtributoPdl   Long que represneta el identificador del nivel del atributo
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvAtribPdd con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvAtribPdlDTO consultarBpProyInvAtribPdlPorIdAtributoYIdProyInversion(Long idAtributoPdl,
                                                                                        Long idProyInversion) throws SpddExceptions {
        BpProyInvAtribPdl bpProyInvAtribPdl = bpProyInvAtribPdlServiceRepo
                .obtenerPorIdAtributoYIdProyInversion(idAtributoPdl, idProyInversion);

        return bpProyInvAtribPdl != null ? bpProyInvAtribPdlMapper.bpProyInvAtribPdlEntityToDTO(bpProyInvAtribPdl)
                : new BpProyInvAtribPdlDTO();
    }

    /**
     * Metodo que permite consultar todos los BpProyInvFlujo asociados a un BpProyInvComponente
     *
     * @param idBpProyInvComponente Long que representa el proyecto de inversion componente
     * @return una objeto de tipo GenericoDTO con todos los archivos asociados a un proyecto de inversión
     * @throws SpddExceptions Excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvFlujoAsociadosABpProyInvComponente(Long idBpProyInvComponente)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvFlujo> listaBpProyInvFlujo = bpProyInvFlujoServiceRepo
                .obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(idBpProyInvComponente);
        List<BpProyInvFlujoDTO> listaBpProyInvFlujoDTO = bpProyInvFlujoMapper
                .bpProyInvFlujoEntitiesToDTO(listaBpProyInvFlujo);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvFlujoDTO));
        respuesta.setTotal(new Long(listaBpProyInvFlujoDTO.size()));
        return respuesta;
    }

    public BpProyInvTipoDTO obtenerBpProyInvTipoPorId(Long idBpProyInvTipo) throws SpddExceptions {
        return bpProyInvTipoMapper.bpProyInvTipoEntityToDTO(bpProyInvTipoServiceRepo.obtener(idBpProyInvTipo));
    }

    /**
     * Metodo que permite obtener un objeto de tipo BpProyInvTipo correspondiente al argumento y al proyecto de inversion correspondiente
     *
     * @param argumento       String que corresponde al argumento de LS asociado al tipo
     * @param idProyInversion Long que representa el id del proyecto de inversion
     * @return un objeto de tipo BpProyInvTipo con la informacion correspondiente
     */
    public BpProyInvTipoDTO obtenerPorIdProyInversionYArgumentoLs(String argumento, Long idProyInversion) {
        return bpProyInvTipoMapper.bpProyInvTipoEntityToDTO(
                bpProyInvTipoServiceRepo.obtenerPorIdProyInversionYArgumentoLs(argumento, idProyInversion));
    }

    /**
     * Metodo que permite obtener un objeto de tipo BpProyInvComponenteDTO asociado a un proyecto de inversion, un productoMGA y una actividad
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param idProducto      Long que representa el identificador del producto MGA
     * @param idActividad     Long que representa el identificador de la actividad MGA
     * @param idLsInsumo      Long que representa el identificador de Ls Insumo
     * @return un objeto de tipo BpProyInvComponente con la informacion determinada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvComponenteDTO obtenerPorIdProyectoPorIdProductoPorIdActividad(Long idProyInversion, Long idProducto,
                                                                                  Long idActividad, Long idLsInsumo) throws SpddExceptions {

        BpProyInvComponente bpProyInvComponente = bpProyInvComponenteServiceRepo
                .obtenerPorIdProyectoPorIdProductoPorIdActividad(idProyInversion, idProducto, idActividad, idLsInsumo);

        return bpProyInvComponente != null
                ? bpProyInvComponenteMapper.bpProyInvComponenteEntityToDTO(bpProyInvComponente)
                : new BpProyInvComponenteDTO();
    }

    /**
     * Metodo que permite obtener todos los BpProyInvProducto correspondientes a un proyecto de inversion especifico
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosProductoPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvProductoDTO> listaBpProyInvProductoDTO = bpProyInvProductoMapper.bpProyInvProductoEntitiesToDTO(
                bpProyInvProductoServiceRepo.obtenerTodosProductoPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvProductoDTO));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los BpProyInvPosterior asociados a un BpProyectoInversion
     *
     * @param peticion Objeto de tipo BpProyInvPosteriorDTO que contiene la informacion para guardar
     * @return un objeto de tipo GenericoDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(BpProyInvPosteriorDTO peticion)
            throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvPosterior> listaBpProyInvPosterior = bpProyInvPosteriorServiceRepo
                .obtenerTodosPorIdProyectoInversion(peticion.getIdProyInversion());
        List<BpProyInvPosteriorDTO> listaBpProyInvPosteriorDTO = bpProyInvPosteriorMapper
                .bpProyInvPosteriorEntitiesToDTO(listaBpProyInvPosterior);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvPosteriorDTO));
        respuesta.setTotal(new Long(listaBpProyInvPosteriorDTO.size()));

        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los BpProyInvPosterior asociados a un BpProyectoInversion
     *
     * @param peticion Objeto de tipo BpProyInvPosteriorDTO que contiene la informacion para guardar
     * @return un objeto de tipo GenericoDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvPosteriorAsociadosAProyectoInversionEdit(BpProyInvPosteriorDTO peticion)
            throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvPosterior> listaBpProyInvPosterior = bpProyInvPosteriorServiceRepo
                .obtenerTodosPorIdProyectoInversionExceptoInvPosterior(peticion.getIdProyInversion(), peticion.getIdPosterior());
        List<BpProyInvPosteriorDTO> listaBpProyInvPosteriorDTO = bpProyInvPosteriorMapper
                .bpProyInvPosteriorEntitiesToDTO(listaBpProyInvPosterior);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvPosteriorDTO));
        respuesta.setTotal(new Long(listaBpProyInvPosteriorDTO.size()));

        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los BpProyInvFutura asociados a un BpProyectoInversion
     *
     * @param peticion Objeto de tipo BpProyInvFuturaDTO que contiene la informacion para guardar
     * @return un objeto de tipo GenericoDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(BpProyInvFuturaDTO peticion)
            throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvFutura> listaBpProyInvFutura = bpProyInvFuturaServiceRepo
                .obtenerTodosPorIdProyectoInversion(peticion.getIdProyInversion());
        List<BpProyInvFuturaDTO> listaBpProyInvFuturaDTO = bpProyInvFuturaMapper
                .bpProyInvFuturaEntitiesToDTO(listaBpProyInvFutura);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvFuturaDTO));
        respuesta.setTotal(new Long(listaBpProyInvFuturaDTO.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvMpInd por medio del identificador de proyectoMetaPlan y el
     * identificador de MetaProductoIndicador
     *
     * @param idProyMetaPlan Long que representa el identificador de la relacion entre proyecto estrategico y meta plan (metaProducto)
     * @param idMetaProdInd  Long que representa el identificador de la relacion entre metaProducto e indicador
     * @return un objeto de tipo BpProyInvMpInd con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvMpIndDTO consultarBpProyInvMpIndPorIdProyMetaPlanYIdMetaProdInd(Long idProyMetaPlan,
                                                                                    Long idMetaProdInd) throws SpddExceptions {
        BpProyInvMpInd bpProyInvMpInd = bpProyInvMpIndServiceRepo.obtenerPorIdProyMetaPlanYIdMetaProdInd(idProyMetaPlan,
                idMetaProdInd);

        return bpProyInvMpInd != null ? bpProyInvMpIndMapper.bpProyInvMpIndEntityToDTO(bpProyInvMpInd)
                : new BpProyInvMpIndDTO();
    }

    /**
     * Metodo que permite consultar todos los BpProyInvFlujo asociados a un BpProyInvComponente
     *
     * @param idComponenteInv Long que representa el id del BpProyInvComponente
     * @return un objeto de tipo BpProyInvComponenteDTO con la informacion correspondiente
     */
    public BpProyInvComponenteDTO consultarBpProyInvComponentePorId(Long idComponenteInv) {
        BpProyInvComponente bpProyInvComponente = bpProyInvComponenteServiceRepo.obtener(idComponenteInv);

        return bpProyInvComponente != null
                ? bpProyInvComponenteMapper.bpProyInvComponenteEntityToDTO(bpProyInvComponente)
                : new BpProyInvComponenteDTO();
    }

    /**
     * Metodo que permite obtener todos los FLujos asociados a un componente
     *
     * @param idComponenteInv Long que representa el id del BpProyInvComponente
     * @return una lista de tipo BpProyInvFlujoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BpProyInvFlujoDTO> obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(Long idComponenteInv)
            throws SpddExceptions {
        return bpProyInvFlujoMapper.bpProyInvFlujoEntitiesToDTO(
                bpProyInvFlujoServiceRepo.obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(idComponenteInv));
    }

    /**
     * Metodo que permite obtener un BpProyInvPosteriorDTO por su id
     *
     * @param idPosterior Long que representa el id del BpProyInvPosteriorDTO
     * @return un objeto de tipo DTO con la informacion solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPosteriorDTO consultarBpProyInvPosteriorPorId(Long idPosterior) throws SpddExceptions {

        BpProyInvPosteriorDTO consulta = bpProyInvPosteriorMapper
                .bpProyInvPosteriorEntityToDTO(bpProyInvPosteriorServiceRepo.obtener(idPosterior));

        return consulta == null ? new BpProyInvPosteriorDTO() : consulta;
    }

    /**
     * Metodo que permite obtener un BpProyInvFuturaDTO por su id
     *
     * @param idFuturas Long que representa el id del BpProyInvFuturaDTO
     * @return un objeto de tipo BpProyInvFuturaDTO con la informacion solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFuturaDTO consultarBpProyInvFuturaPorId(Long idFuturas) throws SpddExceptions {
        return bpProyInvFuturaMapper.bpProyInvFuturaEntityToDTO(bpProyInvFuturaServiceRepo.obtener(idFuturas));
    }

    /**
     * Metodo que permite obtener por id meta producto los meta plan
     *
     * @param idMetaProducto Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerBpProyInvMetaPlanPorYIdMetaProducto(Long idMetaProducto) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvMetaPlan> listaBpProyInvMetaPlan = bpProyInvMetaPlanServiceRepo
                .obtenerTodosPorIdMetaProducto(idMetaProducto);
        List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO = bpProyInvMetaPlanMapper
                .bpProyInvMetaPlanEntitiesToDTO(listaBpProyInvMetaPlan);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvMetaPlanDTO));
        respuesta.setTotal(new Long(listaBpProyInvMetaPlanDTO.size()));
        return respuesta;

    }

    /**
     * Metodo que permite obtener todos los BpProyInvMpInd asociados a un MPIndicador
     *
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo GenericoDTO con la informacion solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvMpIndPorIdMetaProdInd(Long idMetaProdInd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvMpIndDTO> lista = bpProyInvMpIndMapper
                .bpProyInvMpIndEntitiesToDTO(bpProyInvMpIndServiceRepo.obtenerTodosPorIdMetaProdInd(idMetaProdInd));

        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los proyectos de inversion por estado
     *
     * @param resultado     String que corresponde al valor por el cual se piensa consultar
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion solicitada
     */
    public GenericoDTO consultarTodosBpProyectoInversionPorEstado(String resultado, String codigoEntidad) {
        GenericoDTO respuesa = new GenericoDTO();

        List<BpProyectoInversionDTO> lstPdlDTO = bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                bpProyectoInversionServiceRepo.consultarTodosBpProyectoInversionPorEstado(resultado, codigoEntidad));
        respuesa.setLstObjectsDTO(new ArrayList<>(lstPdlDTO));
        return respuesa;
    }

    /**
     * Metodo que permite consultar todos los proyectos de inversion actualizados
     *
     * @param idLsEstado1 Long que representa el estado inscrito que puede tener el proyecto de inversion
     * @param idLsEstado2 Long que representa el estado Registrado que puede tener el proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion solicitada
     */
    public GenericoDTO consultarTodosBpProyectoInversionActualizar(Long idLsEstado1, Long idLsEstado2) {
        GenericoDTO respuesa = new GenericoDTO();

        List<BpProyectoInversionDTO> lstPdlDTO = bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                bpProyectoInversionServiceRepo.consultarTodosBpProyectoInversionActualizar(idLsEstado1, idLsEstado2));
        respuesa.setLstObjectsDTO(new ArrayList<>(lstPdlDTO));
        return respuesa;
    }

    /**
     * Metodo que permite consultar todos los proyectos de inversion por entidad
     *
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion solicitada
     */
    public GenericoDTO consultarTodosBpProyectoInversionPorEntidad(String codigoEntidad) {
        GenericoDTO respuesa = new GenericoDTO();

        List<BpProyectoInversionDTO> lstPdlDTO = bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                bpProyectoInversionServiceRepo.consultarTodosBpProyectoInversionPorEntidad(codigoEntidad));
        respuesa.setLstObjectsDTO(new ArrayList<>(lstPdlDTO));
        return respuesa;
    }

    /**
     * Metodo que permite consultar todos los proyectos de inversion por entidad no actualizados
     *
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion solicitada
     */
    public GenericoDTO obtenerTodosBpProyectoInversionPorEntidadNoActualizados(String codigoEntidad) {
        GenericoDTO respuesa = new GenericoDTO();

        List<BpProyectoInversionDTO> lstPdlDTO = bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                bpProyectoInversionServiceRepo.obtenerTodosBpProyectoInversionPorEntidadNoActualizados(codigoEntidad));
        respuesa.setLstObjectsDTO(new ArrayList<>(lstPdlDTO));
        return respuesa;
    }

    /**
     * Metodo que permite obtener todos los los proyectos de estudio filtrado
     *
     * @param bpProyInvFileEstudioDTO objeto de tipo dto con la peticion
     * @return un objeto de tipo GenericoDTO con la informacion necesaria
     */
    public GenericoDTO obtenerTodosProyInvFileEstudioPorIdProyInv(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        if (bpProyInvFileEstudioDTO.getTamanioPagina() == null || bpProyInvFileEstudioDTO.getPagina() == null) {
            bpProyInvFileEstudioDTO.setPagina(0);
            bpProyInvFileEstudioDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(bpProyInvFileEstudioDTO.getPagina(),
                bpProyInvFileEstudioDTO.getTamanioPagina());
        FiltroDTO filtro = bpProyInvFileEstudioServiceRepo.obtenerTodosFiltrado(bpProyInvFileEstudioDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<BpProyInvFileEstudio> listaPage = new PageImpl<>(
                (List<BpProyInvFileEstudio>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
        List<BpProyInvFileEstudio> listaBpProyInvFileEstudio = bpProyInvFileEstudioServiceRepo
                .obtenerTodosPorIdProyInversion(bpProyInvFileEstudioDTO.getIdProyInversion());
        if (listaBpProyInvFileEstudio != null && !listaBpProyInvFileEstudio.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaBpProyInvFileEstudio.get(listaBpProyInvFileEstudio.size() - 1)
                    .getConsecutivo() + 1L;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        respuesta.setLstObjectsDTO(
                new ArrayList<>(bpProyInvFileEstudioMapper.bpProyInvFileEstudioEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite consultar el proyecto de inversion por id File Formula
     *
     * @param idArchFormul Long que representa el identificador de Arch Formul
     * @return un objeto de tipo BpProyInvFileFormulaDTO con la informacion necesaria
     */
    public BpProyInvFileFormulaDTO consultarProyInvFileFormulaPorId(Long idArchFormul) {

        BpProyInvFileFormula auxBpProyInvFormula = bpProyInvFileFormulaServiceRepo.obtener(idArchFormul);

        return auxBpProyInvFormula != null
                ? bpProyInvFileFormulaMapper.bpProyInvFileFormulaEntityToDTO(auxBpProyInvFormula)
                : new BpProyInvFileFormulaDTO();
    }

    /**
     * Metodo que permite obtener todos los BpProyInvMpInd por medio del identificodor del meta plan
     *
     * @param idProyMetaPlan Long que representa el identificador de la meta plan relacionada a un objetivo especifico
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvMpIndTodosPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvMpInd> listaBpProyInvMpInd = bpProyInvMpIndServiceRepo
                .obtenerTodosPorIdProyMetaPlan(idProyMetaPlan);
        List<BpProyInvMpIndDTO> listaBpProyInvMpIndDTO = bpProyInvMpIndMapper
                .bpProyInvMpIndEntitiesToDTO(listaBpProyInvMpInd);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvMpIndDTO));
        respuesta.setTotal(new Long(listaBpProyInvMpIndDTO.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvFutura por id del proyecto y por numero
     *
     * @param idProyInversion Long que representa el indentificador del Proyecto de Inversion
     * @param numero          Long que respresenta el numero del pddNivelAtributo de primer nivel que se quiere buscar
     * @return una objeto de tipo BpProyInvFutura con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFuturaDTO consultarBpProyInvFUturaPorNumeroYIDproyInv(Long idProyInversion, Long numero)
            throws SpddExceptions {
        return bpProyInvFuturaMapper.bpProyInvFuturaEntityToDTO(
                bpProyInvFuturaServiceRepo.consultarBpProyInvFUturaPorNumeroYIDproyInv(idProyInversion, numero));

    }

    /**
     * Metodo que permite obtener todos los metaPlan relacionados a un proyecto de inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion del cual se quieren obtener los meta plan
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvMetaPlanPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvMetaPlanDTO> lista = bpProyInvMetaPlanMapper.bpProyInvMetaPlanEntitiesToDTO(
                bpProyInvMetaPlanServiceRepo.obtenerTodosPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos las actividades de un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consutarTodosBpProyInvActividadPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvActividadDTO> lista = bpProyInvActividadMapper.bpProyInvActividadEntitiesToDTO(
                bpProyInvActividadServiceRepo.obtenerTodosPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener una meta plan por el identificador principal
     *
     * @param idProyMetaPlan Long que represneta el identificador de la meta plan
     * @return un objeto de tipo BpProyInvMetaPlanDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvMetaPlanDTO consultarBpProyInvMetaPlanPorId(Long idProyMetaPlan) throws SpddExceptions {
        BpProyInvMetaPlan auxBpProyInvMetaPlan = bpProyInvMetaPlanServiceRepo.obtener(idProyMetaPlan);
        return auxBpProyInvMetaPlan != null ? bpProyInvMetaPlanMapper.bpProyInvMetaPlanEntityToDTO(auxBpProyInvMetaPlan)
                : new BpProyInvMetaPlanDTO();
    }

    /**
     * Metodo que permite obtener la BpProyInvViabilidad por el identificador del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvViabilidadDTO consultarBpProyInvViabilidadPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {
        BpProyInvViabilidad bpProyInvViabilidadAux = bpProyInvViabilidadServiceRepo
                .obtenerPorIdProyInversion(idProyInversion);
        return bpProyInvViabilidadAux != null
                ? bpProyInvViabilidadMapper.bpProyInvViabilidadEntityToDTO(bpProyInvViabilidadAux)
                : new BpProyInvViabilidadDTO();
    }

    /**
     * Metodo que permite obtener la BpProyInvViabilidad por el identificador principal
     *
     * @param idViabilidad Long que representa el identificador del BpProyInvViabilidad
     * @return un objeto de tipo BpProyInvViabilidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvViabilidadDTO consultarBpProyInvViabilidadPorId(Long idViabilidad) throws SpddExceptions {
        BpProyInvViabilidad bpProyInvViabilidadAux = bpProyInvViabilidadServiceRepo.obtener(idViabilidad);
        return bpProyInvViabilidadAux != null
                ? bpProyInvViabilidadMapper.bpProyInvViabilidadEntityToDTO(bpProyInvViabilidadAux)
                : new BpProyInvViabilidadDTO();
    }

    /**
     * Metodo que permite consultar los proyectos de inversion por bpProyInvFileEstudio
     *
     * @param bpProyInvFileEstudio Long que representa el identificador del bpProyInvFileEstudio
     * @return un objeto de tipo BpProyInvFileEstudioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFileEstudioDTO consultarBpProyInvFileEstudioPorId(Long bpProyInvFileEstudio) throws SpddExceptions {
        BpProyInvFileEstudio respuesta = bpProyInvFileEstudioServiceRepo.obtener(bpProyInvFileEstudio);
        return respuesta != null ? bpProyInvFileEstudioMapper.bpProyInvFileEstudioEntityToDTO(respuesta)
                : new BpProyInvFileEstudioDTO();
    }

    /**
     * Metodo que permite obtener todos los BpProyInvFileResp de acuerdo a los filtros aplicados
     *
     * @param bpProyInvFileRespDTO objeto de tipot BpProyInvFileRespDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvFileResFiltrado(BpProyInvFileRespDTO bpProyInvFileRespDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (bpProyInvFileRespDTO.getTamanioPagina() == null || bpProyInvFileRespDTO.getPagina() == null) {
            bpProyInvFileRespDTO.setPagina(0);
            bpProyInvFileRespDTO.setTamanioPagina(Integer.MAX_VALUE);
        }

        Pageable pageRequest = PageRequest.of(bpProyInvFileRespDTO.getPagina(),
                bpProyInvFileRespDTO.getTamanioPagina());
        FiltroDTO filtro = bpProyInvFileRespServiceRepo.obtenerTodosFiltrado(bpProyInvFileRespDTO,
                pageRequest.getOffset(), pageRequest.getPageSize());
        Page<BpProyInvFileResp> listaPage = new PageImpl<>((List<BpProyInvFileResp>) filtro.getResultadoConsulta(),
                pageRequest, filtro.getContador());
        List<BpProyInvFileResp> listaBpProyInvFileResp = bpProyInvFileRespServiceRepo
                .obtenerTodosPorIdProyInversion(bpProyInvFileRespDTO.getIdProyInversion());
        if (listaBpProyInvFileResp != null && !listaBpProyInvFileResp.isEmpty()) {
            Long numeroConsecutivoSiguiente = listaBpProyInvFileResp.get(listaBpProyInvFileResp.size() - 1)
                    .getConsecutivo() + 1L;
            respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
        } else {
            respuesta.setNumeroConsecutivo(1L);
        }

        respuesta.setLstObjectsDTO(
                new ArrayList<>(bpProyInvFileRespMapper.bpProyInvFileRespEntitiesToDTO(listaPage.getContent())));
        respuesta.setTotal(listaPage.getTotalElements());
        return respuesta;
    }

    /**
     * Metodo que permite un BpProyInvFileResp de acuerdo al identificador principal
     *
     * @param idViabResp Long que representa el identificador principal del BpProyInvFileRes
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFileRespDTO consultarBpProyInvFileResPorId(Long idViabResp) throws SpddExceptions {
        BpProyInvFileResp respuesta = bpProyInvFileRespServiceRepo.obtener(idViabResp);
        return respuesta != null ? bpProyInvFileRespMapper.bpProyInvFileRespEntityToDTO(respuesta)
                : new BpProyInvFileRespDTO();
    }

    /**
     * Metodo que permite obtener todos los registros de tipo BpProyInvCompApp asociados a un id de proyecto de inversion
     *
     * @param idProyectoInversion Long que representa el indentificador del BpProyectoInversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosBpProyInvCompAppPorIdProyectoInversion(Long idProyectoInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvCompAppDTO> lista = bpProyInvCompAppMapper.bpProyInvCompAppEntitiesToDTO(
                bpProyInvCompAppServiceRepo.obtenerTodosBpProyInvCompAppPorIdProyectoInversion(idProyectoInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvCompAppDTO por id
     *
     * @param idProyectoInversion Long que representa el indentificador del BpProyectoInversion
     * @return un objeto de tipo BpProyInvCompAppDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvCompAppDTO obtenerBpProyInvCompAppPorId(Long idProyectoInversion) throws SpddExceptions {
        BpProyInvCompApp respuesta = bpProyInvCompAppServiceRepo.obtener(idProyectoInversion);

        return respuesta != null ? bpProyInvCompAppMapper.bpProyInvCompaPPEntityToDTO(respuesta)
                : new BpProyInvCompAppDTO();
    }

    /**
     * Metodo que permite obtener todas las pregunta de viabilidad relacionadas a un proyecto de inversion
     *
     * @param idProyInversion Long que represnte el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvPreguntaViaPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvPreguntaViaDTO> lista = bpProyInvPreguntaViaMapper.bpProyInvPreguntaViaEntitiesToDTO(
                bpProyInvPreguntaViaServiceRepo.obtenerTodosPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las pregunta de viabilidad por llave de unicidad
     *
     * @param idPregDirig     Long que represnta el identificador de la pregunta difig
     * @param idProyInversion Long que represnte el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvPreguntaViaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPreguntaViaDTO consultarBpProyInvPreguntaViaPorIdPregDirigYIdProyInversion(Long idPregDirig,
                                                                                               Long idProyInversion) throws SpddExceptions {
        BpProyInvPreguntaVia bpProyInvPreguntaVia = bpProyInvPreguntaViaServiceRepo
                .obtenerPorIdPregDirigYIdProyInversion(idPregDirig, idProyInversion);
        return bpProyInvPreguntaVia != null
                ? bpProyInvPreguntaViaMapper.bpProyInvPreguntaViaEntityToDTO(bpProyInvPreguntaVia)
                : new BpProyInvPreguntaViaDTO();
    }

    /**
     * Metodo que permite obtener el BpProyInvObraPot por el identificador de la obra pot
     *
     * @param idObraPot Long que representa el identificador de obraPot
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerBpProyInvObraPotPorIdObraPot(Long idObraPot) {
        List<BpProyInvObraPotDTO> lista = bpProyInvObraPotMapper
                .bpProyInvObraPotEntitiesToDTO(bpProyInvObraPotServiceRepo.obtenerPorIdObraPot(idObraPot));
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener el BpProyInvFileFormulaDTO asociado a un proyecto de inversion
     *
     * @param idProyInversion long que representa el id del proyecto de inversion a validar
     * @return un objeto de tipo BpProyInvFileFormula con la informacion solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFileFormulaDTO obtenerBpProyectoInversionPorIdProyInv(Long idProyInversion) throws SpddExceptions {

        BpProyInvFileFormula aux = bpProyInvFileFormulaServiceRepo
                .obtenerBpProyectoInversionPorIdProyInv(idProyInversion);

        return aux != null ? bpProyInvFileFormulaMapper.bpProyInvFileFormulaEntityToDTO(aux)
                : new BpProyInvFileFormulaDTO();
    }

    /**
     * Metodo que permite obtener el ProyInvFileFormula asociado a un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversión
     * @return un objeto de tipo BpProyInvFileFormulaDTO con la informacion filtrada
     */
    public BpProyInvFileFormulaDTO obtenerProyInvFileFormulaPorIdroyInv(Long idProyInversion) {
        BpProyInvFileFormula bpProyInvFileFormula = bpProyInvFileFormulaServiceRepo
                .obtenerProyInvFileFormulaPorIdroyInv(idProyInversion);
        return bpProyInvFileFormula != null
                ? bpProyInvFileFormulaMapper.bpProyInvFileFormulaEntityToDTO(bpProyInvFileFormula)
                : new BpProyInvFileFormulaDTO();
    }

    /**
     * Metodo que permite obtener el ProyInvFileResp asociado a un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversión
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion filtrada
     */
    public BpProyInvFileRespDTO obtenerProyInvFileRespPorIdProyInv(Long idProyInversion) {
        BpProyInvFileResp bpProyInvFileResp = bpProyInvFileRespServiceRepo
                .obtenerProyInvFileRespPorIdroyInv(idProyInversion);

        return bpProyInvFileResp != null ? bpProyInvFileRespMapper.bpProyInvFileRespEntityToDTO(bpProyInvFileResp)
                : new BpProyInvFileRespDTO();
    }

    /**
     * Metodo que permite obtener un proyecto de inversion por su nombre
     *
     * @param nombre String que representa el nombre del proyecto de inversion
     * @return un objeto de tipo BpProyectoInversion con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BpProyectoInversionDTO> consultarBpProyectoInversionPorNombre(String nombre) throws SpddExceptions {
        List<BpProyectoInversion> bpProyectoInversion = bpProyectoInversionServiceRepo.obtenerPorNombre(nombre);

        return bpProyectoInversion != null
                ? bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(bpProyectoInversion)
                : new ArrayList<>();
    }

    /**
     * Metodo que permite obtener todos los proyectos de inversión asociados a un pdd y por codigo utilizado para la ficha EBI
     *
     * @param codigo           Long con el codigo del PI
     * @param idPlanDesarrollo Long que representa el identificador del PDD
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyectoInversionPorCodigoyIdPdd(Long codigo, Long idPlanDesarrollo)
            throws SpddExceptions {
        List<BpProyectoInversionDTO> lista = bpProyectoInversionMapper
                .bpProyectosInversionEntitiesToDTO(bpProyectoInversionServiceRepo
                        .consultarTodosBpProyectoInversionPorCodigoyIdPdd(codigo, idPlanDesarrollo));
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los proyecto de inversion de version aprobadas y que aun no esten asociados
     * al proyecto de inversion
     *
     * @param nombreUsuario String que contiene el nombre del Usuario que esta realizando la consulta
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(String nombreUsuario) throws SpddExceptions {
        List<BpProyectoInversionDTO> lista = bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                bpProyectoInversionServiceRepo.obtenerTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(nombreUsuario));
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal((long) lista.size());
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los grupos asociados al proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvGrupoPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        List<BpProyInvGrupoDTO> lista = bpProyInvGrupoMapper
                .bpProyInvGrupoEntitiesToDTO(bpProyInvGrupoServiceRepo.obtenerPorIdProyInversion(idProyInversion));
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyInvFileResp por el identificador principal
     *
     * @param idViabResp Long que representa el identificador principal
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFileRespDTO consultarBpProyInvFileRespPorId(Long idViabResp) throws SpddExceptions {
        BpProyInvFileResp bpProyInvFileResp = bpProyInvFileRespServiceRepo.obtener(idViabResp);

        return bpProyInvFileResp != null ? bpProyInvFileRespMapper.bpProyInvFileRespEntityToDTO(bpProyInvFileResp)
                : new BpProyInvFileRespDTO();
    }

    /**
     * Metodo que permite ontener un BpProyInvFileArbolDTO por el identificador del PI con el consecutivo mas alto
     *
     * @param idProyInversion Long que representa el identificador del PI
     * @return un objeto de tipo BpProyInvFileArbolDTO con la informacion solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFileArbolDTO obtenerUltimoArchivoPorIdProyectoInversion(Long idProyInversion)
            throws SpddExceptions {

        BpProyInvFileArbol bpProyInvFileArbol = bpProyectoInvFileArbolServiceRepo
                .obtenerUltimoArchivoPorIdProyectoInversion(idProyInversion);

        return bpProyInvFileArbol != null ? bpProyInvFileArbolMapper.bpProyInvFileArbolEntityToDTO(bpProyInvFileArbol)
                : new BpProyInvFileArbolDTO();
    }

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en la BD que se encarga de consultar todos los
     * proyecto de inversión que esten en proceso de actualizacio o modificacion
     *
     * @param idLsEstado1   Long que representa el estado inscrito que puede tener el proyecto de inversion
     * @param idLsEstado2   Long que representa el estado Registrado que puede tener el proyecto de inversion
     * @param actualizado   Long que representa la Variable o bandera que me indica que el proyecto de inversion esta en estado de actualizacion o modificacion
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion solicitada
     */
    public GenericoDTO consultarTodosBpProyectoInversioPorActualizado(Long idLsEstado1, Long idLsEstado2,
                                                                      Long actualizado, String codigoEntidad) {
        GenericoDTO respuesa = new GenericoDTO();

        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = bpProyectoInversionMapper
                .bpProyectosInversionEntitiesToDTO(
                        bpProyectoInversionServiceRepo.consultarTodosBpProyectoInversioPorActualizado(idLsEstado1,
                                idLsEstado2, actualizado, codigoEntidad));
        respuesa.setLstObjectsDTO(new ArrayList<>(listaBpProyectoInversionDTO));
        return respuesa;
    }

    /**
     * Metodo que permite obtener algun proyecto de inversion que coincida con el nombre poai enviado como parametro
     *
     * @param peticion Objeto de tipo BpProyectoInversionDTO que contiene la informacion a actualizar
     * @return un objeto tipo BpProyectoInversionDTO con la informacion filtrada
     */
    public BpProyectoInversionDTO consultarBpProyectoInversionPorNombrePOAI(BpProyectoInversionDTO peticion) {
        BpProyectoInversion auxBpProyectoInversion = bpProyectoInversionServiceRepo
                .consultarBpProyectoInversionPorNombrePOAI(peticion.getNombrePoai(), peticion.getIdProyInversion());
        return auxBpProyectoInversion != null
                ? bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(auxBpProyectoInversion)
                : new BpProyectoInversionDTO();
    }

    /**
     * Metodo que permite obtener un BpProyInvAtribPdd relacion con el pddNivelAtributo
     *
     * @param idAtributoPdd Long que representa el identificador del nivel del atributo
     * @return un objeto tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosBpProyInvAtribPddPorIdAtributo(Long idAtributoPdd) throws SpddExceptions {
        GenericoDTO respuesa = new GenericoDTO();

        List<BpProyInvAtribPddDTO> lista = bpProyInvAtribPddMapper
                .bpProyInvAtribPddEntitiesToDTO(bpProyInvAtribPddServiceRepo.obtenerTodosPorIdAtributo(idAtributoPdd));
        respuesa.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesa;
    }

    /**
     * Metodo que permite obtener un BpProyInvAtribPdl por medio de su relacion con pdlNiveAtributo
     *
     * @param idAtributoPdl Long que represneta el identificador del nivel del atributo
     * @return un objeto tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosBpProyInvAtribPdlPorIdAtributo(Long idAtributoPdl) throws SpddExceptions {
        GenericoDTO respuesa = new GenericoDTO();

        List<BpProyInvAtribPdlDTO> lista = bpProyInvAtribPdlMapper
                .bpProyInvAtribPdlEntitiesToDTO(bpProyInvAtribPdlServiceRepo.obtenerTodosPorIdAtributo(idAtributoPdl));
        respuesa.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesa;
    }

    /**
     * Metodo que permite obtener un BpProyInvViabilidadDTO por medio de su relacion con proyecto de inversion
     * que fue realizado por su cabeza de sector
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de BpProyInvViabilidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvViabilidadDTO obtenerBpProyInvViabilidadDTOPorIdProyCabeza(Long idProyInversion)
            throws SpddExceptions {
        BpProyInvViabilidadDTO respuesta = bpProyInvViabilidadMapper.bpProyInvViabilidadEntityToDTO(
                bpProyInvViabilidadServiceRepo.obtenerPorIdProyInversionCabeza(idProyInversion));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las preguntas de viabilidad asociadas a un proyecto de inversión
     *
     * @param idProyInv    Long que representa el identificador del proyecto de inversion
     * @param idLsDirigido Long que representa el identificador de la lista simple
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(Long idProyInv, Long idLsDirigido)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvPreguntaViaDTO> lista = bpProyInvPreguntaViaMapper.bpProyInvPreguntaViaEntitiesToDTO(
                bpProyInvPreguntaViaServiceRepo.obtenerTodosPorIdProyInversionYIdLsDirigido(idProyInv, idLsDirigido));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los Aportes Ciudadanos relacionados a un pddNivelAtributo
     *
     * @param idAtributo Long que representa el identificador el pddNivelAtributo
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosBpAporteCiudadanoPorIdPddNivelAtributo(Long idAtributo) throws SpddExceptions {
        GenericoDTO respuesa = new GenericoDTO();

        List<BpAporteCiudadanoDTO> lista = bpAporteCiudadanoMapper.bpAportesCiudadanoEntitiesToDTO(
                bpAporteCiudadanoServiceRepo.obtenerTodosPorIdPddNivelAtributo(idAtributo));
        respuesa.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesa;
    }

    /**
     * Metoto que permite obtener los registros de BpProyInvMpInd por meta prod indicador
     *
     * @param idProyInvInd Long que representa el ID de del proyecto de inversion Ind
     * @return un objeto de tipo BpProyInvMpIndDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvMpIndDTO consultarBpProyInvMpIndPorId(Long idProyInvInd) throws SpddExceptions {
        BpProyInvMpInd respuesta = bpProyInvMpIndServiceRepo.obtener(idProyInvInd);

        return respuesta != null ? bpProyInvMpIndMapper.bpProyInvMpIndEntityToDTO(respuesta) : new BpProyInvMpIndDTO();
    }

    /**
     * Metodo que permite consultar todos los componentes sin guardar
     *
     * @param idProyInv Long que representa el ID de del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosComponentesSinGuardar(Long idProyInv) throws SpddExceptions {
        List<BpProyInvComponenteDTO> lista = bpProyInvComponenteMapper.bpProyInvComponenteEntitiesToDTO(
                bpProyInvComponenteServiceRepo.obtenerTodosPorIdProyectoInversionSinGuardar(idProyInv));
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar todos los posteriores sin guardar
     *
     * @param idProyInv Long que representa el ID de del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPosterioresSinGuardar(Long idProyInv) throws SpddExceptions {
        List<BpProyInvPosteriorDTO> lista = bpProyInvPosteriorMapper.bpProyInvPosteriorEntitiesToDTO(
                bpProyInvPosteriorServiceRepo.consultarTodosPosterioresSinGuardar(idProyInv));
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite traer todos los proyectos asociados a una entidad y a al pdd saliente
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param idPddSaliente Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO contultarTodosBpProyectoInversionParaArmonizacion(String codigoEntidad, Long idPddSaliente)
            throws SpddExceptions {
        List<BpProyectoInversionDTO> lista = bpProyectoInversionMapper
                .bpProyectosInversionEntitiesToDTO(bpProyectoInversionServiceRepo
                        .consultarTodosBpProyectoInversionParaArmonizacion(codigoEntidad, idPddSaliente));

        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los Proyecto de inversión para armonizacion por estado del proyecto
     *
     * @param codigoEntidad    String que contiene el codigo de la entidad para filtrar la consulta
     * @param pddId            Long que representa el id del plan de desarrollo
     * @param idEstadoProyecto Long que representa los id del estado del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyectoInversionParaArmonizacionPorEstadoProyecto(String codigoEntidad, Long pddId, List<Long> idEstadoProyecto) throws SpddExceptions {
        List<BpProyectoInversionDTO> lista = bpProyectoInversionMapper
                .bpProyectosInversionEntitiesToDTO(bpProyectoInversionServiceRepo
                        .consultarTodosBpProyectoInversionParaArmonizacionPorEstadoProyecto(codigoEntidad, pddId, idEstadoProyecto));

        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite buscar u obtener una actividad por el proceso y la descripcion pero dentro de los
     * registro relacionados a un poryecto de inversion en especifico
     *
     * @param proceso         String que representa el proceso por el cual se va a filtrar
     * @param descripcion     String que representa la descripcion por la cual se va a filtrar
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo BpProyInvActividadDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvActividadDTO consultarBpProyInvActividadPorProcesoYDescripcionDeProyectoInversion(String proceso,
                                                                                                      String descripcion, Long idProyInversion) throws SpddExceptions {
        BpProyInvActividad bpProyInvActividad = bpProyInvActividadServiceRepo
                .obtenerPorProcesoYDescripcionDeProyectoInversion(proceso, descripcion, idProyInversion);

        return bpProyInvActividad != null ? bpProyInvActividadMapper.bpProyInvActividadEntityToDTO(bpProyInvActividad)
                : new BpProyInvActividadDTO();
    }

    /**
     * Metodo que permite obtener una BpIniciativaEtario por medio de su llave de unicidad
     *
     * @param idLsEtario   Long que representa el identificador del argumento de lista simple de grupo etario
     * @param idIniciativa Long que representa el identificador de la iniciativa
     * @return un objeto de tipo BpIniciativaEtarioDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpIniciativaEtarioDTO consultarBpIniciativaEtarioPorIdLsEtarioYIdIniciativa(Long idLsEtario,
                                                                                       Long idIniciativa) throws SpddExceptions {
        BpIniciativaEtario bpIniciativaEtario = bpIniciativaEtarioServiceRepo
                .obtenerPorIdLsEtarioYIdIniciativa(idLsEtario, idIniciativa);

        return bpIniciativaEtario != null ? bpIniciativaEtarioMapper.etarioEntityToDTO(bpIniciativaEtario)
                : new BpIniciativaEtarioDTO();
    }

    /**
     * Metodo que permite obtener una BpIniciativaCondicion por medio de su llave de unicidad
     *
     * @param idLsCondicion Long que representa el identificador del argumetno de lista simple de condicion
     * @param idIniciativa  Long que rerepsenta el identificador de la iniciativa
     * @return un objeto de tipo BpIniciativaCondicionDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpIniciativaCondicionDTO consultarBpIniciativaCondicionPorIdLsCondicionYIdIniciativa(Long idLsCondicion,
                                                                                                Long idIniciativa) throws SpddExceptions {
        BpIniciativaCondicion bpIniciativaCondicion = bpIniciativaCondicionServiceRepo
                .obtenerPorIdLsCondicionYIdIniciativa(idLsCondicion, idIniciativa);

        return bpIniciativaCondicion != null
                ? bpIniciativaCondicionMapper.iniciativaCondicionEntityToDTO(bpIniciativaCondicion)
                : new BpIniciativaCondicionDTO();
    }

    /**
     * Metodo que permite obtener una BpIniciativaUbicacion por medio de su llave de unicidad
     *
     * @param idTerritorializacion Long que representa el identificador de la territorializacion
     * @param idIniciativa         Long que represneta el identificador de la iniciativa
     * @return un objeto de tipo BpIniciativaUbicacionDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpIniciativaUbicacionDTO consultarBpIniciativaUbicacionPorIdTerritorializacionYIdIniciativa(
            Long idTerritorializacion, Long idIniciativa) throws SpddExceptions {
        BpIniciativaUbicacion bpIniciativaUbicacion = bpIniciativaUbicacionServiceRepo
                .obtenerPorIdTerritorializacionYIdIniciativa(idTerritorializacion, idIniciativa);

        return bpIniciativaUbicacion != null
                ? bpIniciativaUbicacionMapper.iniciativaUbicacionEntityToDTO(bpIniciativaUbicacion)
                : new BpIniciativaUbicacionDTO();
    }

    /**
     * Metodo que permite obtener los registros de los proyectos de inversion filtrados por idPlanDesarrollo
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyectoInversionPorIdPlanDesarrollo(Long idPlanDesarrollo)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyectoInversionDTO> listaProyectosInversion = bpProyectoInversionMapper
                .bpProyectosInversionEntitiesToDTO(bpProyectoInversionServiceRepo
                        .consultarTodosBpProyectoInversionPorIdPlanDesarrollo(idPlanDesarrollo));

        respuesta.setLstObjectsDTO(new ArrayList<>(listaProyectosInversion));
        return respuesta;
    }

    /**
     * Metodo que permite obener los BpProyInvObraPotDTO por id proyecto de inversion que se pueden asignar a una ubicación en PA
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(Long idProyectoInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvObraPotDTO> listaBpProyInvObraPotDTO = bpProyInvObraPotMapper
                .bpProyInvObraPotEntitiesToDTO(bpProyInvObraPotServiceRepo
                        .obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(idProyectoInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvObraPotDTO));

        return respuesta;
    }

    /**
     * Metodo que permite obtener un BpProyectoInversionDTO por codigo y codigoEntidad
     *
     * @param codigoEntidad  String que contiene el codigo de Entidad  para realizar la consulta
     * @param codigoProyecto Long que representa el codigo del proyecto al cual esta relacionado la informacion presupuestal
     * @return un objeto de tipo BpProyectoInversionDTO con la información respectiva
     */
    public BpProyectoInversionDTO obtenerBpProyectoInversionPorCodigoEntidadYCodigo(String codigoEntidad,
                                                                                    Long codigoProyecto) {
        return bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(
                bpProyectoInversionServiceRepo.obtenerPorCodigoEntidadYCodigo(codigoEntidad, codigoProyecto));
    }

    /**
     * Metodo que permite obtener un BpProyectoInversionDTO por codigo y codigoEntidad
     *
     * @param codigoEntidad  String que contiene el codigo de Entidad  para realizar la consulta
     * @param codigoProyecto Long que representa el codigo del proyecto al cual esta relacionado la informacion presupuestal
     * @return una lista de tipo BpProyectoInversionDTO con la información respectiva
     */
    public List<BpProyectoInversionDTO> obtenerTodosBpProyectoInversionPorCodigoEntidadYCodigo(String codigoEntidad,
                                                                                               Long codigoProyecto) {
        return bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                bpProyectoInversionServiceRepo.obtenerTodosPorCodigoEntidadYCodigo(codigoEntidad, codigoProyecto));
    }

    /**
     * Metodo que permite obtener todos los BpProyInvAportes relacionados a un proyecto de inversion sin importar
     * si son aportes cargados por archivo plano o por pantalla
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvAporteDeArvhivosYPantallaPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvAporteDTO> lista = bpProyInvAporteMapper.bpProyInvAportesEntitiesToDTO(
                bpProyInvAporteServiceRepo.obtenerTodosDeArvhivosYPantallaPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los Aportes Ciudadanos que hayan sido cargados desde un archivo plano y que
     * esten relacionados con el proyecto de inversion pasado como parametro. Es decir los registros en la tabla
     * intermedia BpProyInvAporte
     *
     * @param idProyInversion Long que represente el identificado del proyecto al cual se le eliminaran todos lo aportes
     *                        ciudadanos cargados desde un archivo que esten relacionados
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvAporteCargadosPorArchivoPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvAporteDTO> lista = bpProyInvAporteMapper.bpProyInvAportesEntitiesToDTO(
                bpProyInvAporteServiceRepo.obtenerTodosCargadoArchivoPorIdProyInversion(idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los BpProyInvEtnico por idPoblacion
     *
     * @param idPoblacion Long que representa el identificador del grupo etario
     * @return un objeto de tipo GenericoDTO con la información respectiva
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosBpProyInvEtnicoPorIdPoblacion(Long idPoblacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvEtnicoDTO> lista = bpProyInvEtnicoMapper.bpProyInvEtnicoEntitiesToDTO(
                bpProyInvEtnicoServiceRepo.obtenerTodosBpProyInvEtnicoPorIdPoblacion(idPoblacion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite consultar los proyectos de inversión con las inconsistencia 4
     *
     * @return una lista de Long con los identificadores del proyecto de inversión
     */
    public List<Long> consultarInconsistenciaSinActividadesAsociadas() {
        return bpProyectoInversionServiceRepo.consultarInconsitenciaSinActividadesAsociadas();
    }

    /**
     * Metodo que permite consultar los proyectos de inversión que tienen la inconsistencia 14
     *
     * @return una lista de Long con los identificadores de los proyectos de inversión
     */
    public List<Long> consultarInconsistenciasGruposEtarios() {

        return bpProyectoInversionServiceRepo.consultarInconsistenciasGruposEtarios();
    }

    /**
     * Metodo que permite consultar los proyectos de inversión que tienen la inconsistencia 3
     *
     * @return una lista de Long con los identificadores de los proyectos de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Long> consultarInconsistenciasUbicacionesSinAsociacion() throws SpddExceptions {
        return bpProyectoInversionServiceRepo.consultarInconsistenciasUbicacionesSinAsociacion();
    }

    /**
     * Metodo que permite consultar los grupos etnicos asociados un proyecto de inversion
     *
     * @param idProyInv Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvEtnicoPorIdProyInv(Long idProyInv) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvEtnicoDTO> lista = bpProyInvEtnicoMapper.bpProyInvEtnicoEntitiesToDTO(
                bpProyInvEtnicoServiceRepo.obtenerTodosBpProInvEtnicoPorIdProyInv(idProyInv));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite obtener los proyectos de inversión que tienen la inconsistencia número 24
     *
     * @return una lista de identificadores de proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Long> consultarIncosistenciasPoliticasPublicas() throws SpddExceptions {
        return bpProyectoInversionServiceRepo.consultarIncosistenciasPoliticasPublicas();
    }

    /**
     * Metodo que permite obtener los proyectos de inversión que tienen la inconsistencia número 24
     *
     * @return una lista de identificadores de proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Long> consultarInconsistenciaGruposEtnicos() throws SpddExceptions {
        return bpProyectoInversionServiceRepo.consultarInconsistenciaGruposEtnicos();
    }

    /**
     * Metodo que permite obtener los proyectos de inversión que tienen la inconsistencia número 06Cus046
     *
     * @return una lista de identificadores de proyecto de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Long> consultarInconsistencias06Cus046() throws SpddExceptions {

        return bpProyectoInversionServiceRepo.consultarInconsistencias06Cus046();
    }

    /**
     * Metodo que permite obtener los proyectos de inversión que tienen la inconsistencia número 03Cus046
     *
     * @return una lista de identificadores de proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Long> consultarInconsistencia03Cus046() throws SpddExceptions {

        return bpProyectoInversionServiceRepo.consultarInconsistencia03Cus046();
    }

    /**
     * Metodo que permite obtener los proyectos de inversión que tienen la inconsistencia número 01Cus046
     *
     * @return una lista de identificadores de proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Long> consultarInconsistencia01Cus046() throws SpddExceptions {

        return bpProyectoInversionServiceRepo.consultarInconsistencia01Cus046();
    }

    /**
     * Metodo que permite consultar archivos UCM a enviar
     *
     * @param estados Lista String que indica los estados del archivo Ucm
     * @return un objeto tipo archivoUcmRepo
     */
    public Optional<List<ArchivoUcm>> consultarArchivoUcmFichaEbi(List<String> estados) {
        return iArchivoUcmServiceRepo.consultarArchivoUcmFichaEbi(estados);
    }

    /**
     * Metodo que permite obtener un BpProyInvFileResp por id estudio
     *
     * @param idEstudio Long que representa el identificador estudio
     * @return un objeto BpProyInvFileEstudio con la informacion filtrada
     */
    public BpProyInvFileEstudioDTO obtenerBpProyInvFileEstudio(Long idEstudio) {
        BpProyInvFileEstudio respuesta = bpProyInvFileEstudioServiceRepo.obtenerBpProyInvFileEstudio(idEstudio);
        return respuesta != null ? bpProyInvFileEstudioMapper.bpProyInvFileEstudioEntityToDTO(respuesta)
                : new BpProyInvFileEstudioDTO();
    }

    /**
     * Metodo que permite obtener los archivos de un arbol asociados a un proyecto inversion
     *
     * @param idArchivoArbol Long que representa el id del Archivo Arbol
     * @return un objeto de tipo BpProyInvFileArbolDTO que contiene la lista
     */
    public BpProyInvFileArbolDTO obtenerBpProyInvFileArbolPorID(Long idArchivoArbol) {
        BpProyInvFileArbol respuesta = bpProyectoInvFileArbolServiceRepo.obtener(idArchivoArbol);
        return respuesta != null ? bpProyInvFileArbolMapper.bpProyInvFileArbolEntityToDTO(respuesta)
                : new BpProyInvFileArbolDTO();
    }

    /**
     * Metodo que permite obtener los archivos de una formula asociados a un proyecto inversion
     *
     * @param idArchivoFormula Long que representa el id del Archivo Formula
     * @return un objeto de tipo BpProyInvFileFormulaDTO que contiene la lista
     */
    public BpProyInvFileFormulaDTO obtenerBpProyectoInvFileFormulaPorId(Long idArchivoFormula) {
        // TODO Auto-generated method stub
        return null;
    }

    /**
     * Metodo que permite obtener las ubicaciones de la inversion por proyecto de inversion
     *
     * @param geoLimitTxDTO objeto DTO de tipo GeoLimitTxDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     */
    public GenericoDTO consultarUbicacionesInversionPorIdProyectoInversion(GeoLimitTxDTO geoLimitTxDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        List<GeoLimitDTO> listaBpProyInvIniciativaDTO = geoLimitMapper
                .geoLimitTXEntitiesToDTO(
                        bpProyectoInversionServiceRepo.consultarUbicacionesInversionPorIdProyectoInversion(geoLimitTxDTO));
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvIniciativaDTO));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las actividades VIGENTES asociadas a un proyecto de inversión asociadas a PA
     *
     * @param idProyInversion   Long que representa el id del proyecto
     * @param idLsEstadoVigente Long que representa el id estado vigente
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     */
    public GenericoDTO consutarTodosBpProyInvActividadPorIdProyInversionVigentes(Long idProyInversion, Long idLsEstadoVigente) {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvActividadDTO> lista = bpProyInvActividadMapper.bpProyInvActividadEntitiesToDTO(
                bpProyInvActividadServiceRepo.obtenerTodosPorIdProyInversionVigentes(idProyInversion, idLsEstadoVigente));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las actividades VIGENTES asociadas a un proyecto de inversión asociadas a PA
     *
     * @param idProyInversion   Long que representa el id del proyecto
     * @param idLsEstadoVigente Long que representa el id estado vigente
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     */
    public GenericoDTO consutarTodosBpProyInvActividadPorIdProyInversionVigentesAsociadasPA(Long idProyInversion, Long idLsEstadoVigente) {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvActividadDTO> lista = bpProyInvActividadMapper.bpProyInvActividadEntitiesToDTO(
                bpProyInvActividadServiceRepo.consutarTodosBpProyInvActividadPorIdProyInversionVigentesAsociadasPA(idProyInversion, idLsEstadoVigente));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal(new Long(lista.size()));
        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los Proyecto de inversión por plan de desarrollo
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return una lista con los proyectos de inversion obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BpProyectoInversionDTO> consultarBpProyectoInversionConNombrePoai(Long idPlanDesarrollo) throws SpddExceptions {
        return bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                bpProyectoInversionServiceRepo.consultarBpProyectoInversionConNombrePoai(idPlanDesarrollo));
    }

    /**
     * Metodo que permite obtener los registros de BpProyInvMpInd por meta prod indicador
     *
     * @param idMetaProdInd Long que representa el ID de la meta prod indicador
     * @return una lista de tipo BpProyInvMpIndDTO de registros encontrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BpProyInvMpIndDTO> consultarBpProyInvMpIndPorIdMetaProdInd(Long idMetaProdInd) throws SpddExceptions {
        return bpProyInvMpIndMapper.bpProyInvMpIndEntitiesToDTO(
                bpProyInvMpIndServiceRepo.obtenerTodosPorIdMetaProdInd(idMetaProdInd));
    }

    /**
     * Metodo que obtiene el historico de ubicaciones de BP
     *
     * @param idProyInversion Long que representa el ID del proyecto de inversion a consultar
     * @return una lista de tipo BpUbicacionHisDTO con los datos encontrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BpUbicacionHisDTO> obtenerHistoricoUbicacionesPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return bpUbicacionHisMapper.bpUbicacionHisEntitiesToDTO(
                bpUbicacionHisServiceRepo.obtenerTodosPorProyectoInversion(idProyInversion));
    }

    /**
     * Metodo que obtiene las politicas publicas de BP asociadas a un proyecto de inversion
     *
     * @param idProyInversion Long que representa el ID del proyecto de inversion a buscar
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBpProyInvPoliticaPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<BpProyInvPoliticaDTO> listaBpProyInvLineaDTO = bpProyInvPoliticaMapper
                .bpProyInvPoliticaEntitiesToDTO(bpProyInvPoliticaServiceRepo.obtenerPorIdProyectoInversion(idProyInversion));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaBpProyInvLineaDTO));
        return genericoDTO;
    }

    /**
     * Metodo que obtiene las politicas en BP por proyecto y que no estén asociadas a la ubicación enviada
     *
     * @param peticion Objeto de tipo BpProyInvPoliticaDTO con los datos necesarios para la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBpProyInvPoliticaPorProyectoNotInUbicacion(BpProyInvPoliticaDTO peticion) throws SpddExceptions {
        GenericoDTO genericoDTO = new GenericoDTO();
        List<BpProyInvPoliticaDTO> listaBpProyInvLineaDTO = bpProyInvPoliticaMapper
                .bpProyInvPoliticaEntitiesToDTO(bpProyInvPoliticaServiceRepo.obtenerPorProyectoNotInUbicacion(peticion.getIdProyInversion(), peticion.getIdPaUbicacion()));
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaBpProyInvLineaDTO));
        return genericoDTO;
    }

    /**
     * Metodo que permite obtener un archivoUCM por idProyectoInversion
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de tipo ArchivoUcm
     */
    public List<ArchivoUcm> consultarArchivoUcmFichaEbiPorIdProy(long idProyectoInversion) {
        return iArchivoUcmServiceRepo.consultarArchivoUcmFichaEbiPorIdProy(idProyectoInversion);
    }

    /**
     * Método que obtiene el proyecto de inversión asociado a la actividad en BP
     *
     * @param idActividad ID actividad BP a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    public Long consultarBpProyectoInversionPorIdActividad(Long idActividad) throws SpddExceptions {
        return bpProyectoInversionServiceRepo.consultarBpProyectoInversionPorIdActividad(idActividad);
    }

    /**
     * Metodo que permite obtener los codigos de proyectos por id de proyectos
     *
     * @param idProyectos      lista de id de proyectos
     * @param codigoEntidad    codigo de la entidad
     * @param idPlanDesarrollo id del plan de desarrollo
     * @return lista de codigos de proyectos
     */
    public List<Long> obtenerCodigosPorIdProyectos(List<Long> idProyectos, String codigoEntidad, Long idPlanDesarrollo) {
        return bpProyectoInversionServiceRepo.obtenerCodigosPorIdProyectos(idProyectos, codigoEntidad, idPlanDesarrollo);
    }

    /**
     * Metodo que permite obtener los ids de proyectos historicos por codigo, pdd, entidad y fase PA(planes de apertura
     * o planes de validacion)
     *
     * @param codigosProyecto    lista de codigos de proyectos
     * @param idPlanDesarrollo   id del plan de desarrollo
     * @param codigoEntidad      codigo de la entidad
     * @param idPlanesApertura   lista de id de planes de apertura
     * @param idPlanesValidacion lista de id de planes de validacion
     * @return lista de ids de proyectos historicos
     */
    public List<Long> obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(List<Long> codigosProyecto, Long idPlanDesarrollo, String codigoEntidad, List<Long> idPlanesApertura, List<Long> idPlanesValidacion) {
        return bpProyectoInversionServiceRepo.obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(codigosProyecto, idPlanDesarrollo, codigoEntidad, idPlanesApertura, idPlanesValidacion);
    }


    /**
     * Metodo que permite obtener todos los BpProyInvEtnico por idPoblacion condicionado
     *
     * @param idPoblacion     Long que representa el identificador del proyecto de inversion poblacion asociado
     * @param idProyInversion lista de tipo Long que representa el identificador del proyecto inversion
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosCondicionPoblacionalPorIdLsEtarioYProyectos(List<Long> idPoblacion, List<Long> idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvEtnicoDTO> lista = bpProyInvEtnicoMapper.bpProyInvEtnicoEntitiesToDTO(
                bpProyInvEtnicoServiceRepo.obtenerTodosCondicionPoblacionalPorIdLsEtarioYProyectos(idPoblacion, idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Consulta todas las actividades asociadas a la relacion entre objetivo especifico y meta plan
     *
     * @param idProyMetaPlan ID proy meta plan a filtrar
     * @return lista de actividades obtenidas
     * @throws SpddExceptions excepcion general de segplan
     */
    public List<BpProyInvActividadDTO> consutarTodosBpProyInvActividadPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions {
        return bpProyInvActividadMapper
                .bpProyInvActividadEntitiesToDTO(
                        bpProyInvActividadServiceRepo.consutarTodosBpProyInvActividadPorIdProyMetaPlan(idProyMetaPlan));
    }

    /**
     * Consulta todas las versiones registradas del proyecto consultado y los ordena ascendentemente
     *
     * @param idProyInversion  ID proyecto a filtrar
     * @param estadoRegistrado ID argumento Estado registrado
     * @return proyectos registrados encontrados
     * @throws SpddExceptions excepcion general
     */
    public List<BpProyectoInversionDTO> consultarProyectosRegistradosPorProyectoAsc(Long idProyInversion, Long estadoRegistrado) throws SpddExceptions {
        return bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                bpProyectoInversionServiceRepo.consultarProyectosRegistradosPorProyectoAsc(idProyInversion, estadoRegistrado));
    }

    /**
     * Obtiene las preguntas de viabilidad de BP asociadas a un dirigido de viabilidad
     *
     * @param idPregDirig ID dirigido a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    public List<BpProyInvPreguntaViaDTO> obtenerPreguntasViabilidadPorIdPregDirig(Long idPregDirig) throws SpddExceptions {
        return bpProyInvPreguntaViaMapper.bpProyInvPreguntaViaEntitiesToDTO(
                bpProyInvPreguntaViaServiceRepo.obtenerPreguntasViabilidadPorIdPregDirig(idPregDirig));
    }

    /**
     * Metodo que permite obtener un BpProyInvUpl por id
     *
     * @param idBpProyInvUpl id del UPL
     * @return UPL obtenido
     * @throws SpddExceptions excepcion general segplan
     */
    public BpProyInvUplDto obtenerBpProyInvUplPorId(Long idBpProyInvUpl) throws SpddExceptions {
        return bpProyInvUplMapper.bpProyInvUplEntityToDTO(bpProyInvUplServiceRepo.obtener(idBpProyInvUpl));
    }

    /**
     * Metodo que permite obtener los UPLs asociados a un proyecto de inversion
     *
     * @param idProyecto id del proyecto
     * @return lista de UPLs
     * @throws SpddExceptions excepcion general segplan
     */
    public List<BpProyInvUplDto> obtenerBpProyInvUplPorIdProyectoInversion(Long idProyecto) throws SpddExceptions {
        return bpProyInvUplMapper.bpProyInvUplsEntitiesToDTO(
                bpProyInvUplServiceRepo.obtenerPorIdProyectoInversion(idProyecto)
        );
    }

    /**
     * Obtiene los componentes de inversión asociados a una actividad
     *
     * @param idActividad ID BP actividad a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    public List<BpProyInvComponenteDTO> consultarBpProyInvComponentePorIdActividad(Long idActividad) throws SpddExceptions {
        return bpProyInvComponenteMapper.bpProyInvComponenteEntitiesToDTO(
                bpProyInvComponenteServiceRepo.consultarBpProyInvComponentePorIdActividad(idActividad));
    }

    /**
     * Obtiene las asociaciones de MP y objetivo descartando la que se envia por parámetro
     *
     * @param idProyObjEspecif ID objetivo especifico a filtrar
     * @param idMetaProducto   ID MP a filtrar
     * @param idProyMetaPlan   ID relacion a descartar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    public List<BpProyInvMetaPlanDTO> consultarTodosBpProyInvMetaPlanPorIdProyObjEspecifYMP(
            Long idProyObjEspecif, Long idMetaProducto, Long idProyMetaPlan) throws SpddExceptions {
        return bpProyInvMetaPlanMapper.bpProyInvMetaPlanEntitiesToDTO(
                bpProyInvMetaPlanServiceRepo.consultarTodosBpProyInvMetaPlanPorIdProyObjEspecifYMP(idProyObjEspecif, idMetaProducto, idProyMetaPlan));
    }

    /**
     * Metodo que permite obtener todos los BpProyInvProducto correspondientes a un idLsDenominacion
     *
     * @param idLsDenominacion Long que representa el id de la lista simple de denominacion de un producto
     * @param idProyInversion  Long que representa el id proy inversion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpProyInvProductoPorIdLsDenominacionYProyecto(Long idLsDenominacion, Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvProductoDTO> lista = bpProyInvProductoMapper.bpProyInvProductoEntitiesToDTO(
                bpProyInvProductoServiceRepo.obtenerTodosPorIdLsDenominacionYProyecto(idLsDenominacion, idProyInversion));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal((long) lista.size());
        return respuesta;
    }

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los BpProyInvProducto
     * correspondientes a un identificador Ls Denominacion
     *
     * @param idLsDenominacion Long que representa el id de la lista simple de denominacion de un producto
     * @param idProyInversion  Long que representa el ID proy inversion a filtrar
     * @param idProducto       Long que representa el ID producto a descartar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBpProyInvProductoPorIdLsDenominacionYProyectoDiferenteBPProducto(
            Long idLsDenominacion, Long idProyInversion, Long idProducto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvProductoDTO> lista = bpProyInvProductoMapper.bpProyInvProductoEntitiesToDTO(
                bpProyInvProductoServiceRepo.obtenerPorIdLsDenominacionYProyectoDiferenteIdProducto(
                        idLsDenominacion, idProyInversion, idProducto));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setTotal((long) lista.size());
        return respuesta;
    }

    /**
     * Obtiene los productos por denominacion, metaplan y que sean diferentes al id producto enviado
     *
     * @param idLsDenominacion ID denominación a filtrar
     * @param idProyMetaPlan   id meta plan a filtrar
     * @param idProducto       id producto a descartar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general segplan
     */
    public List<BpProyInvProductoDTO> consultarProductoPorIdLsDenominacionYIdProyMetaPlanDiferenteBPProducto(
            Long idLsDenominacion, Long idProyMetaPlan, Long idProducto) throws SpddExceptions {
        return bpProyInvProductoMapper.bpProyInvProductoEntitiesToDTO(
                bpProyInvProductoServiceRepo.obtenerPorIdLsDenominacionYIdProyMetaPlanDiferenteBPProducto(
                        idLsDenominacion, idProyMetaPlan, idProducto));
    }

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña clasificacion
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Clasificacion diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    public boolean pestaniaClasificacionDiligenciada(Long idProyecto) throws SpddExceptions {
        return bpProyInvProductoServiceRepo.pestaniaClasificacionDiligenciada(idProyecto);
    }

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña identificacion del problema
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene datos de identificacion del problema diligenciados
     * @throws SpddExceptions excepcion general segplan
     */
    public boolean pestaniaIdentificacionProblemaDiligenciada(Long idProyecto) throws SpddExceptions {
        return bpProyInvProductoServiceRepo.pestaniaIdentificacionProblemaDiligenciada(idProyecto);
    }

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña Fuentes de financiacion
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Fuentes de financiacion diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    public boolean pestaniaFuentesFinanciaDiligenciada(Long idProyecto) throws SpddExceptions{
        return bpProyInvProductoServiceRepo.pestaniaFuentesFinanciaDiligenciada(idProyecto);
    }

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña
     * Componentes de Inversion y Flujo Financiero
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Componentes de Inversion y Flujo Financiero diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    public boolean pestaniaCompInversionFlujoDiligenciada(Long idProyecto) throws SpddExceptions{
        return bpProyInvProductoServiceRepo.pestaniaCompInversionFlujoDiligenciada(idProyecto);
    }

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña Poblacion Objetivo
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Poblacion Objetivo diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    public boolean pestaniaPoblacionObjetivoDiligenciada(Long idProyecto) throws SpddExceptions{
        return bpProyInvProductoServiceRepo.pestaniaPoblacionObjetivoDiligenciada(idProyecto);
    }

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña Ubicacion de la Inversion
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Ubicacion de la Inversion diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    public boolean pestaniaUbicacionInversionoDiligenciada(Long idProyecto) throws SpddExceptions{
        return bpProyInvProductoServiceRepo.pestaniaUbicacionInversionoDiligenciada(idProyecto);
    }

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña Formulacion y Estudio
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Formulacion y Estudio diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    public boolean pestaniaFormulacionEstudioDiligenciada(Long idProyecto) throws SpddExceptions{
        return bpProyInvProductoServiceRepo.pestaniaFormulacionEstudioDiligenciada(idProyecto);
    }

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña Viabilidad
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Viabilidad diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    public boolean pestaniaViabilidadDiligenciada(Long idProyecto) throws SpddExceptions{
        return bpProyInvProductoServiceRepo.pestaniaViabilidadDiligenciada(idProyecto);
    }

    public boolean tieneCertificadoPot(Long idProyInversion) {
        return bpProyInvProductoServiceRepo.tieneCertificadoPot(idProyInversion);
    }
}
