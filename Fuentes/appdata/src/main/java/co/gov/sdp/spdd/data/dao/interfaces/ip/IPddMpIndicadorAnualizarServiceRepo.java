package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicadorAnualizar;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mp Indicador Anualizar de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 08/09/2020
 */
public interface IPddMpIndicadorAnualizarServiceRepo extends IOperacionesBasicasFacade<PddMpIndicadorAnualizar, Long> {

    /**
     * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones
     * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la validacion
     * @return lista que contiene las validaciones filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizar(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, segunda ruta
     * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la validacion
     * @return lista que contiene las validaciones filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizarDos(Long idPlanDesarrollo)
            throws SpddExceptions;

    /**
     * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, tercera ruta
     * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la validacion
     * @return lista que contiene las validaciones filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizarTres(Long idPlanDesarrollo)
            throws SpddExceptions;

    /**
     * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, cuarta ruta
     * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la validacion
     * @return lista que contiene las validaciones filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizarCuatro(Long idPlanDesarrollo)
            throws SpddExceptions;

}
