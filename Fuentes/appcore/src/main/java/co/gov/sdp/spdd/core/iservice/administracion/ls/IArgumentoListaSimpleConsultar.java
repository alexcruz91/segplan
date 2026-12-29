package co.gov.sdp.spdd.core.iservice.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

import java.sql.SQLException;

/**
 * Interface que tiene los metodos asociados cons consultar un argumento lista
 * simple
 *
 * @author Bryan Munoz
 * @version 1.0 27/11/2019
 */
public interface IArgumentoListaSimpleConsultar {

    /**
     * Metodo que obtiene todos los argumentos lista simple
     *
     * @param id ID a filtrar
     * @return una lista de argumentos dependiendo de una lista simple
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodos(Long id) throws SpddExceptions;

    /**
     * Metodo que obtiene los argumentos por el nombre de una lista simple
     *
     * @param nombre el nombre por el que se desea buscar la lista
     * @return una lista,codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPorNombre(String nombre) throws SpddExceptions;

    /**
     * Metodo que permite consultar Linea Inversion Iniciativas
     *
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    GenericoDTO consultarLineaInversionIniciativas() throws SQLException;

    /**
     * Obtiene argumento lista simple por filtros
     *
     * @param peticion DTO con datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPorFiltro(ArgumentoListaSimpleDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar o buscar los ArgumentosListaSimple que representa las tematicas que estan relacionadas con un plan de desarrollo
     *
     * @param idPlan Long que representa el identificador del plan de desarrollo del cual se necesitan las tematicas
     * @return una lista de ArgumentoListaSimple que representa la lista de tematicas correspondiente al plan de desarrollo
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarArgumentoPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y appcore para consultar una ReglaNegocioLs por su llave
     *
     * @param llave String que representa la llave de la ReglaNegocioLs de la cual se quiere obtener la información
     * @return un objeto de tipo ReglaNegocioLsDTO con la información o null en caso contrario
     * @throws SpddExceptions excepcion general
     */
    ReglaNegocioLsDTO consultarReglaNegocioLsPorLlave(String llave) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y appcore para consultar una ReglaNegocioLs por su valor
     *
     * @param valor Long que representa el valor  de la ReglaNegocioLs de la cual se quiere obtener la información
     * @return un objeto de tipo ReglaNegocioLsDTO con la información o null en caso contrario
     * @throws SpddExceptions excepcion general
     */
    ReglaNegocioLsDTO consultarReglaNegocioLsPorValor(Long valor) throws SpddExceptions;

}
