package co.gov.sdp.spdd.core.bp.iservice.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;
import net.sf.jasperreports.engine.JRException;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Interfaz que contiene los metodos para Registrar IBPProyInv
 *
 * @author Pedro Pabon
 * @version 1.0 14/07/2022
 */
public interface IBPProyInvRegistrarService {

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion basica de un proyecto de inversion. Este guardar corresponde a
     * la informacion que existe en el TAB-Identificacion del proyecto.
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que
     *                 contiene la informacion para guardar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion que se
     * guardo
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO registrarProyectoInversionIndentificacionProyecto(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * registrar la informacion de un BpProyInvAporte la cual indica la realacion
     * entre un BpProyectoInversion y BpAporteCiudadano
     *
     * @param peticion Objeto de tipo BpProyInvAporteDTO que contiene la
     *                 informacion para guardar
     * @return un objeto de tipo BpProyInvAporteDTO con la informacion que se guardo
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvAporteDTO registrarBpProyInvAporte(BpProyInvAporteDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * registrar la informacion de un BpAporteCiudadano
     *
     * @param peticion objeto de tipo BpAporteCiudadanoDTO con la
     *                 informacion para guardar
     * @return un objeto de tipo BpAporteCiudadanoDTO con la iformacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpAporteCiudadanoDTO registrarBPAporteCiudadano(BpAporteCiudadanoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de un BpProyInvIniciativa en BD
     *
     * @param peticion objeto de tipo BpProyInvIniciativaDTO con la
     *                 informacin para guardar en BD
     * @return un objeto de tipo BpProyInvIniciativaDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvIniciativaDTO registrarBpProyInvIniciativa(BpProyInvIniciativaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de un BpProyInvLocaliza en BD
     *
     * @param bpProyInvLocalizaYTerritorizacionDTO objeto de tipo
     *                                             BpProyInvLocalizaYTerritorizacionDTO
     *                                             con la informacin para guardar en
     *                                             BD
     * @return un objeto de tipo BpProyInvLocalizaYTerritorizacionDTO con la
     * informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO registrarBPProyectoInvLocaliza(
            BpProyInvLocalizaYTerritorizacionDTO bpProyInvLocalizaYTerritorizacionDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de un BpProyInvEspecif en BD
     *
     * @param peticion objeto de tipo BpProyInvEspecifDTO con la informacin para
     *                 guardar en BD
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvEspecifDTO registrarBpProyInvEspecif(BpProyInvEspecifDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite guardar una BpProyInvMetaPlan en BD
     *
     * @param peticion objeto de tipo BpProyInvMetaPlanDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvMetaPlanDTO registrarBpProyInvMetaPlan(BpProyInvMetaPlanDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite guardar una BpProyInvProducto en BD
     *
     * @param peticion objeto de tipo BpProyInvProductoDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo BpProyInvProductoDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvProductoDTO registrarBpProyInvProducto(BpProyInvProductoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite guardar una BpProyInvActividad en BD
     *
     * @param peticion objeto de tipo BpProyInvActividadDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo BpProyInvActividadDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvActividadDTO registrarBpProyInvActividad(BpProyInvActividadDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite guardar una BpProyInvPoblacion en BD
     *
     * @param peticion objeto de tipo BpProyInvPoblacionDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo BpProyInvPoblacionDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPoblacionDTO registrarBpProyInvPoblacionAsociadoaProyInv(BpProyInvPoblacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite guardar una BpProyInvEtnico en BD
     *
     * @param peticion objeto de tipo BpProyInvPoblacionEtnicoDTO con la informacion
     *                 a guardar
     * @return un objeto de tipo BpProyInvEtnicoDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvEtnicoDTO registrarBpProyInvEtnico(BpProyInvEtnicoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite guardar una BpProyInvFinancia en BD
     *
     * @param peticion objeto de tipo BpProyInvActividadDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo BpProyInvActividadDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFinanciaDTO registrarBpProyInvFinancia(BpProyInvFinanciaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * un BpProyInvPolitica en la BD
     *
     * @param peticion objeto de tipo BpProyInvPoliticaDTO con la
     *                 informacion a guardar
     * @return un objeto de tipo BpProyInvPoliticaDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPoliticaDTO registrarBpProyInvPolitica(BpProyInvPoliticaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * un BpProyInvLinea
     *
     * @param peticion objeto de tipo BpProyInvLineaDTO con la informacion
     *                 a guardar
     * @return un objeto de tipo bpProyInvLineaDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvLineaDTO registrarBpProyInvLinea(BpProyInvLineaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar
     * la información de un archivo en la bd
     *
     * @param peticion un objeto de tipo BpProyInvFileArbolDTO que contiene la
     *                 información del archivo
     * @return un objeto de BpProyInvFileArbolDTO con la información almacenada del
     * archivo
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFileArbolDTO guardarBpProyInvFileArbol(BpProyInvFileArbolDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * un BpProyInvPrm en la BD
     *
     * @param peticion objeto de tipo BpProyInvLineaDTO con la informacion
     *                 a guardar
     * @return un objeto de tipo BpProyInvPmrDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPmrDTO registrarBpProyInvPmr(BpProyInvPmrDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * un BpProyInvObraPot en la BD
     *
     * @param peticion objeto de tipo BpProyInvObraPotDTO con la
     *                 informacion a guardar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvObraPotDTO registrarBpProyInvObraPot(BpProyInvObraPotDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * un BpProyInvComponente en la BD
     *
     * @param peticion DTO con los datos a registrar
     * @return Registro guardado
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvComponenteDTO registrarBpProyInvComponente(BpProyInvComponenteDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite guardar un BpProyInvPosterior en la BD
     *
     * @param bpProyInvPosteriorDTO objeto con la informacion a guardar
     * @return un objeto de tipo BpProyInvPosteriorDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPosteriorDTO guardarBpProyInvPosterior(BpProyInvPosteriorDTO bpProyInvPosteriorDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite guardar un BpProyInvFutura en la BD
     *
     * @param bpProyInvFuturaDTO objeto con la informacion a guardar
     * @return un objeto de tipo BpProyInvFuturaDTO objeto con la informacion
     * guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFuturaDTO guardarBpProyInvFutura(BpProyInvFuturaDTO bpProyInvFuturaDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite guardar un BpProyInvFileFormula en la BD
     *
     * @param peticion objeto con la informacion a guardar
     * @return un objeto de tipo BpProyInvFileFormulaDTO objeto con la informacion
     * guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFileFormulaDTO registrarBPProyInvFileFormula(BpProyInvFileFormulaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar un archivo de estudio de BpProyInv
     *
     * @param bpProyInvFileEstudioDTO objeto de tipo BpProyInvFileEstudioDTO que contiene la informacion a registrar
     * @return un objeto de tipo BpProyInvFileEstudioDTO que contiene la informacion registrada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    BpProyInvFileEstudioDTO registrarBpProyInvFileEstudio(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * un BpProyInvViabilidad en la BD
     *
     * @param peticion objeto de tipo BpProyInvViabilidadDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion guardada.
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvViabilidadDTO registrarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * un BpProyInvFileResp en la BD
     *
     * @param peticion objeto de tipo BpProyInvFileRespDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion guardada.
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFileRespDTO registrarBpProyInvFileResp(BpProyInvFileRespDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite agregar observaciones de un Proyecto Inversion
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene las observaciones a agregar
     * @return un objeto de tipo BpProyectoInversionDTO que contiene las informacion agregada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    BpProyectoInversionDTO agregarObservacionesProyectoInversion(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar un BpProyInvCompApp en la BD
     *
     * @param peticion objeto de tipo BpProyInvCompAppDTO
     * @return objeto de tipo BpProyInvCompAppDTO
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvCompAppDTO registrarBpProyInvCompApp(BpProyInvCompAppDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * un BpProyInvPreguntaVia en la BD
     *
     * @param peticion objeto de tipo BpProyInvPreguntaViaDTO con la
     *                 informacion a guardar
     * @return un objeto de tipo BpProyInvPreguntaViaDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPreguntaViaDTO registrarBpProyInvPreguntaVia(BpProyInvPreguntaViaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para guardar
     * y enviar la version del proyecto de inversion a probacion de version
     *
     * @param idProyInversion Objeto de tipo BuzonNotificacionesDTO que contiene la
     *                        informacion para guardar y enviar la peticion de aprobacion
     *                        del proyecto de inversion
     * @return un objeto de tipo BuzonNotificacionesDTO con la informacion
     * correspondiente
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO guardarYEnviarBpProyectoInversionCapitulo10(Long idProyInversion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para
     * solicitar un ajuste de la actual version que esta siendo aprobada
     *
     * @param peticion Objeto de tipo BpProyectoInversionDTO que contiene la
     *                 informacion para solicitar ajuste
     * @return un objeto de BpProyectoInversionDTO
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO solicitarAjusteBpProyectoInversionCapitulo11(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para
     * solicitar un ajuste al operador que realizo la inscripción
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene la
     *                 información para solicitar ajuste
     * @return un objeto de tipo BpProyectoInversionDTO
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO solicitarAjusteBpProyectoInversionCapitulo9(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que gestiona los archivos UCM de un proyecto de inversion
     *
     * @param bpProyectoInversionDTO DTO con los datos necesarios para la gestion
     * @return DTO con la respuesta obtenida
     * @throws SpddExceptions error SpddExceptions
     * @throws JRException    error JRException
     * @throws IOException    error IOException
     * @throws SQLException   error SQLException
     */
    RespuestaDTO gestionarArchivosUcm(BpProyectoInversionDTO bpProyectoInversionDTO) throws SpddExceptions, JRException, IOException, SQLException;

    /**
     * Implementación del metodo que notifica a los usuarios con rol admin si el geoproceso fue ejecutado exitosamente
     * o con error
     *
     * @param peticion DTO con los datos necesarios para consumir el servicio
     * @return objeto RespuestaDTO con la respuesta del servicio
     * @throws SpddExceptions excepcion general
     * @throws JsonProcessingException excepcion al convertir a json
     */
    RespuestaDTO notificarEstadoGeoproceso(ConfiguracionNotificacionDTO peticion) throws SpddExceptions, JsonProcessingException;
}
