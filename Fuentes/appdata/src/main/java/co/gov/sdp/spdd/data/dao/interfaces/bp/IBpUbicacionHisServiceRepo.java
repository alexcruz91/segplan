package co.gov.sdp.spdd.data.dao.interfaces.bp;

import co.gov.sdp.spdd.data.model.bp.BpUbicacionHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a BpUbicacionHis que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 06/12/2021
 */
public interface IBpUbicacionHisServiceRepo extends IOperacionesBasicasFacade<BpUbicacionHis, Long>, Serializable {

    /**
     * Metodo que se encarga de obtener todos los registros que hay en BD de la tabla BpAporteCiudadano pero que aun no
     * tienen una relacion con el proyecto BpProyectoInversion indicado en el parametro
     * @param idProyInversion Long que representa el identificador del BpProyectoInversion para restringir la consultar
     * @return Una lista de BpUbicacionHis con todos los registros correspondientes
     */
    List<BpUbicacionHis> obtenerTodosPorProyectoInversion(Long idProyInversion);

}
