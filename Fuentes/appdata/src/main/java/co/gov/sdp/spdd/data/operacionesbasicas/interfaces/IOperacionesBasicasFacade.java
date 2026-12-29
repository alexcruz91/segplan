package co.gov.sdp.spdd.data.operacionesbasicas.interfaces;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de repo que esta relacionado a Operaciones Basicas que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
public interface IOperacionesBasicasFacade<T, I extends Serializable> {

    /**
     * Metodo que guarda en la bd
     * @param entity Objeto de tipo T a guardar
     * @return un Objeto de tipo T con la entidad guardada
     */
    T guardar(T entity);

    /**
     * Metodo que elimna de la bd
     * @param id del objeto que se desea eliminar
     */
    void eliminar(I id);

    /**
     * Metodo que retorna un solo objeto de una lista por el id
     * @param id el objeto que se desea buscar en la lista
     * @return el objeto encontrado de la lista
     */
    T obtener(I id);

    /**
     * Metodo que retorna un resultList
     * @return un resulList de un objeto
     */
    List<T> obtenerTodos();

}