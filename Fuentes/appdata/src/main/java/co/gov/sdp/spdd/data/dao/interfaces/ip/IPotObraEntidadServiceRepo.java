package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.PotObraEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado al Pot Obra Entidad que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 04/05/2020
 */
public interface IPotObraEntidadServiceRepo extends IOperacionesBasicasFacade<PotObraEntidad, Long>, Serializable {

    /**
     * Metodo que pemite obtener todos los PotObraEntidad por medio del potObra
     * @param idPotObra Long que representa el identificador del PotObra por el cual se va a buscar
     * @return una lista de PotObra con la informacion correspondiente
     */
    List<PotObraEntidad> obtenerTodosPorIdPotObra(Long idPotObra);

    /**
     * Metodo que permite eliminar todos los PotObraEntidad que se pasan en la lista
     * @param listaPotObraEntidad Lista de PotObraEntidad para eliminar
     */
    void eliminarTodos(List<PotObraEntidad> listaPotObraEntidad);

    /**
     * Metodo que permite obtener el PotObraEntidad correspondiente a la entidad y PotObra indicados
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param idPotObra     Long que representa el identificador de la potObra
     * @return un objeto de tipo PotObraEntidad con la informacion correspondiente
     */
    PotObraEntidad obtenerPotCodigoEntidadYIdPotObra(String codigoEntidad, Long idPotObra);

    /**
     * Metodo que pemite obtener todos los PotObraEntidad por medio del codigo de la entidad pero los los PotObra relacionados
     * son de ultimo nivel del POT en estado indicado en parametro
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param estadoPot     String que representa el estado del POT a consultar
     * @return una lista de PotObraEntidad con la informacion correspondiente
     */
    List<PotObraEntidad> obtenerTodosConPotObraDeUltimoNivelDePotPorCodigoEntidad(String codigoEntidad, String estadoPot);

    /**
     * Metodo que permite consultar Todos Pot Obra por Entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    List<PotObraEntidad> obtenerObrasPotPorCodigoEntidad(String codigoEntidad);
}
