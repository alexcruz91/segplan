package co.gov.sdp.spdd.core.bp.iservice.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.bp.*;
import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los metodos para eliminar proyecto inversion
 *
 * @author Pedro Pabon
 * @version 1.0 14/07/2022
 */
public interface IBPProyInvEliminarService {

    /**
     * Metod que permite la comunicacion entre el appdata y el appcore para eliminar
     * un BpProyInvAporte por medio de su identificador y tambien el
     * BpAporteCiudadano que esta relacionado.
     *
     * @param idProyAporte Long que representa el identificador del BpProyInvAporte
     *                     a eliminar
     * @return respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvAporteDTO eliminarBpProyInvAporte(Long idProyAporte) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * eliminar un BpProyectoInvresionDTO por medio del identificador
     *
     * @param idProyectoInversion Long que representa el indentificador del
     *                            BpProyectoInversion
     * @return un objeto de BpProyectoInversionDTO con la informacion eliminada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO eliminarBpProyectoInversion(Long idProyectoInversion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar un BpProyInvPoblacion
     *
     * @param peticion DTO con los datos a eliminar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPoblacionDTO eliminarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar un BpProyInvEtnico
     *
     * @param peticion DTO con los datos a eliminar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvEtnicoDTO eliminarBpProyInvEtnico(BpProyInvEtnicoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar el ProyInvFinancia por ID y sus ProyInvAnualiza
     * asociados
     *
     * @param idFuente id de la fuente a eliminar
     * @return BpProyInvFinanciaDTO con la informacion eliminada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFinanciaDTO eliminarProyInvFinanciaPorId(Long idFuente)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * eliminar un BpProyInvPolitica de la BD
     *
     * @param idProyPolitica Long que representa el identificador de la relacion
     *                       entre proyecto de inversion y politica publica
     * @return un Objeto BpProyInvPoliticaDTO
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPoliticaDTO eliminarBpProyInvPolitica(Long idProyPolitica)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore eliminar un
     * BpProyInvLinea de la BD
     *
     * @param idProyLinea Long que representa el identificador de la relacion
     *                    entre proyecto de inversion y linea de inversion
     * @return respuesta eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvLineaDTO eliminarBpProyInvLinea(Long idProyLinea) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * eliminar un BpProyInvPrm
     *
     * @param idProyPmr objeto de tipo BpProyInvLineaDTO con la informacion
     *                  a eliminar
     * @return respuesta eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPmrDTO eliminarBpProyInvPmr(Long idProyPmr)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * eliminar un BpProyInvObraPot en la BD
     *
     * @param idPiObraPot objeto de tipo BpProyInvObraPotDTO con la
     *                    informacion a eliminar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion eliminada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvObraPotDTO eliminarBpProyInvObraPot(Long idPiObraPot)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * eliminar un BpProyInvActividad
     *
     * @param idActividad objeto de tipo BpProyInvObraPotDTO con la
     *                    informacion a eliminar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion eliminada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvActividadDTO eliminarBpProyInvActividad(Long idActividad)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar BpProyecto Inversion Actividad
     *
     * @param peticion objeto de tipo BpProyInvActividadDTO que contiene la informacion a eliminar
     * @return objeto de tipo BpProyInvActividadDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     * @throws JsonProcessingException  excepción al momento de que se invalide el JSON enviado
     */
    BpProyInvActividadDTO eliminarBpProyInvActividad(BpProyInvActividadDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite comunicacion entre el appdata y el appcore para eliminar
     * un BpProyInvComponente por id
     *
     * @param idComponenteInv id del componente a eliminar
     * @return respuesta eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvComponenteDTO eliminarBpProyInvComponentePorId(Long idComponenteInv)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite comunicacion entre el appdata y el appcore para eliminar
     * un BpProyInvPosterior por id
     *
     * @param idPosterior el id del BpProyInvPosterior a eliminar
     * @return un objeto de tipo BpProyInvPosteriorDTO con la informacion eliminada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPosteriorDTO eliminarBpProyInvPosteriorPorId(Long idPosterior)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar un BpProyInvFutura por id
     *
     * @param idFutura el id del BpProyInvFutura a eliminar
     * @return respuesta eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFuturaDTO eliminarBpProyInvFuturaPorId(Long idFutura)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que elimina la relación entre proyecto de inversion y archivos de estudio por su ID
     *
     * @param idBpProyInvFileEstudio ID del registro a eliminar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFileEstudioDTO eliminarBpProyInvFileEstudioPorId(Long idBpProyInvFileEstudio)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que elimina la relación entre proyecto de inversion y archivo de respaldo por su ID
     *
     * @param idViabResp ID del registro a eliminar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFileRespDTO eliminarBpProyInvFileRespPorId(Long idViabResp)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para eliminar todas las relaciones
     * existentes entre el proyecto de inversion y sus aportes, no importa si son aportes cargados por archivos
     * o por pantalla
     *
     * @param idProyInv ID del registro a eliminar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvAporteDTO eliminarTodosBpProyInvAportePorProyId(Long idProyInv)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para eliminar todas las relaciones
     * existentes entre el proyecto de inversion y sus aportes que fueron cargados por Archivo plano
     *
     * @param idProyInv Long que representa el proyecto de inversion
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvAporteDTO eliminarTodosBpProyInvAporteCargadosPorArchivoPorIdProyInv(Long idProyInv) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para eliminar todas las relaciones
     * existentes entre el proyecto de inversion y sus aportes que fueron cargados por pantalla
     *
     * @param idProyInv Long que representa el proyecto de inversion
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvAporteDTO eliminarTodosBpProyInvAporteCargadosPorPantallaPorIdProyInv(Long idProyInv) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que elimina todas las iniciativas de un proyecto de inversion
     *
     * @param idProyInv ID del proyecto de inversion
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvIniciativaDTO eliminarTodasBpProyInvIniciativaPorProyId(Long idProyInv)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite Eliminar un BpProyInvCompApp por id
     *
     * @param idCompApp ID a eliminar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvCompAppDTO eliminarBpProyInvCompApp(Long idCompApp) throws SpddExceptions, JsonProcessingException;

    /**
     * Método que elimina los archivos de formulacion asociados a un proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto de inversion para eliminar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFileFormulaDTO eliminarBpProyInvFileFormulaPorIdProyInv(Long idProyectoInversion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para
     * eliminar de la BD todos los BpProyInvObraPot pasados en la lista como
     * parametro
     *
     * @param idProyInversion lista de BpProyInvObraPot que se desea elimimar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvObraPotDTO eliminarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para
     * eliminar de la BD todos los BpProyInvPmr pasados en la lista como parametro
     *
     * @param idProyInversion lista de BpProyInvPmr que se desea elimimar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPmrDTO eliminarTodosBpProyInvPmrPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appCore para
     * eliminar de la BD un archivo de identificación del problema
     *
     * @param id ID registro a eliminar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFileArbolDTO eliminarBpProyInvFileArbolPorId(Long id)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appCore para
     * eliminar de la BD un objetivo especifico de un proyecto de inversion
     * @param idEspecif id del registro a eliminar
     * @return respuesta eliminacion
     * @throws SpddExceptions error
     * @throws JsonProcessingException error
     */
    BpProyInvEspecifDTO eliminarBpProyInvEspecifPorIdEspecif(Long idEspecif)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appCore para
     * eliminar de la BD un meta plan de desarrollo de un proyecto de inversion
     *
     * @param idProyMetaPlan id del registro a eliminar
     * @return respuesta eliminacion
     * @throws SpddExceptions error
     * @throws JsonProcessingException error
     */
    BpProyInvMetaPlanDTO eliminarBpProyInvMetaPlanPorId(Long idProyMetaPlan) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appdata y el appCore para
     * eliminar de la BD un producto de un proyecto de inversion
     *
     * @param idProducto id del registro a eliminar
     * @return respuesta eliminacion
     * @throws SpddExceptions error
     * @throws JsonProcessingException error
     */
    BpProyInvProductoDTO eliminarBpProyInvProductoPorId(Long idProducto) throws SpddExceptions, JsonProcessingException;
}
