package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVUbicacion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa POAI VUbicacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/2020
 */
public interface IPaPOAIVUbicacionServiceRepo extends IOperacionesBasicasFacade<PaPOAIVUbicacion, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaPOAIVUbicacion por idPOAIProyecto
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return una lista de tipo PaPOAIVUbicacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaPOAIVUbicacion> obtenerTodosPaPOAIVUbicacionPorIdPOAIProyecto(Long idPOAIProyecto)
            throws SpddExceptions;

    /**
     * Metodo que elimina las ubicaciones asociadas a la actividad copia version POAI asociada
     * @param idPaActividad Long que representa el ID actividad PA a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaPOAIVUbicacionPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que elimina las ubicaciones historicas asociadas a la actividad copia version POAI asociada
     * @param idPaActividad Long que representa el ID actividad PA a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaPOAIVUbicacionPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que elimina la copia version POAI para las ubicaciones sin recursos o que el POAI no haya sido validado
     * @param idPaUbicacion Long que representa el ID ubicacion a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que elimina la copia version POAI para las ubicaciones historicas sin recursos o que el POAI no haya sido validado
     * @param idPaUbicacion Long que representa el ID ubicacion a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacionHis(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que obtiene las ubicaciones de copiar version POAI si POAI está validado
     *
     * @param idPaUbicacion       ID PA ubicación a buscar
     * @param vigencia            Vigencia a buscarbuscar
     * @param planificacionActual ID planificación ligada, en BD solo se llena con ACTUALIZACION
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaPOAIVUbicacion> obtenerPoaiVUbicacionValidadoPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia, Long planificacionActual) throws SpddExceptions;
}
