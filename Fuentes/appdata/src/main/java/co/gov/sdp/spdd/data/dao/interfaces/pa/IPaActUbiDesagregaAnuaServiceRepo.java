package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregaAnua;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Desagrega Anua que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 09/02/2021
 */
public interface IPaActUbiDesagregaAnuaServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiDesagregaAnua, Long>, Serializable {

    /**
     * Metodo que obtiene todos los PaActUbiDesagregaAnua por idPaUbicacion y vigOrigen
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro principal
     * @return una lista de tipo PaActUbiDesagregaAnua que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(Long idPaUbicacion,
                                                                                            Long vigOrigen) throws SpddExceptions;

    /**
     * Metodo que obtiene todos los PaActUbiDesagregaAnua por idProyInversion
     * @param idProyInversion Long que representa el identiricador del proyecto de inversion por el cual se va filtrar
     * @return una lista de tipo PaActUbiDesagregaAnua que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que obtiene todos los PaActUbiDesagregaAnua por idPAUbicacion
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagregaAnua que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(Long idPaUbicacion)
            throws SpddExceptions;

    /**
     * Metodo que permite ejecutar el procedimiento de traspaso de información de suma seguimiento a reprogramacion
     * @param idProyectoInversion Long que representa el ID del proyecto de inversión
     * @param vigencia            Long que representa la Vigencia para los indicadores
     * @param idValidacion        Long que representa el ID plan validación
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiarSumaReprogramacionEntidad(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions;

    /**
     * Metodo que permite ejecutar el procedimiento de traspaso de información de suma seguimiento a reprogramacion AL
     * @param idProyectoInversion Long que representa el ID del proyecto de inversión
     * @param vigencia            Long que representa la Vigencia para los indicadores
     * @param idValidacion        Long que representa el ID plan validación
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiarSumaReprogramacionAlcaldia(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para obtener todos los PaActUbiDesagregaAnua por
     * idProyInversion
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param vigencia        Long que contiene vigencia de anualizacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia) throws SpddExceptions;
}
