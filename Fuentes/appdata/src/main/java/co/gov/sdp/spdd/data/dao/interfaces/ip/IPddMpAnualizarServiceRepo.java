package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpAnualizarDTO;
import co.gov.sdp.spdd.data.model.ip.PddMpAnualizar;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mp Anualizar de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 26/03/2020
 */
public interface IPddMpAnualizarServiceRepo extends IOperacionesBasicasFacade<PddMpAnualizar, Long> {

    /**
     * Metodo que permite obtener Mp Anualizar Por Meta Producto
     * @param idMetaProducto Long que representa el id del meta producto a consultar
     * @return Lista de los mp anualizar por meta filtrados
     */
    List<PddMpAnualizar> obtenerMpAnualizarPorMetaProducto(Long idMetaProducto);

    /**
     * Metodo que permite obtener un PddMpAnualizar por el idMetaProducto y por vigencia
     * @param idMetaProducto Long que representa el id del meta producto a verificar
     * @param vigencia       String que representa la vigencia asociada a la meta producto
     * @return un objeto de tipo PddMpAnualizar
     */
    PddMpAnualizar consultarPorIdMetaYVigencia(Long idMetaProducto, String vigencia);

    /**
     * Metodo que permite obtener un FiltroDTO con todos los PddMpAnualizar asociados a un MP por el id
     * @param mpAnualizar objeto de tipo PddMpAnualizarDTO con la informacion requerida
     * @param inicio      Long que representa el inicio del paginado
     * @param limite      Integer que representa el final del paginado
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO obtenerTodosAsociadosAMetaProductoFiltrado(PddMpAnualizarDTO mpAnualizar, Long inicio, Integer limite);

    /**
     * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones.
     * @param idPlanDesarrollo Long que contiene el  id del Plan Desarrollo para realizar la validacion
     * @return una lista con las validacines correspondientes
     */
    List<PddMpAnualizar> validarAsociacionesMpAnualizar(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, segunda ruta
     * @param idPlanDesarrollo Long que contiene el  id del Plan Desarrollo para realizar la validacion
     * @return una lista con las validacines correspondientes
     */
    List<PddMpAnualizar> validarAsociacionesMpAnualizarDos(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, tercera ruta
     * @param idPlanDesarrollo Long que contiene el  id del Plan Desarrollo para realizar la validacion
     * @return una lista con las validacines correspondientes
     */
    List<PddMpAnualizar> validarAsociacionesMpAnualizarTres(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, cuatro ruta
     * @param idPlanDesarrollo Long que contiene el  id del Plan Desarrollo para realizar la validacion
     * @return una lista con las validacines correspondientes
     */
    List<PddMpAnualizar> validarAsociacionesMpAnualizarCuatro(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

}
