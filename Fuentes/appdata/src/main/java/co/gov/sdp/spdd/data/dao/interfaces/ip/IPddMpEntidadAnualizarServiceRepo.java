package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.PddMpAnualizar;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadAnualizar;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mp Entidad Anualizar de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 24/06/2020
 */
public interface IPddMpEntidadAnualizarServiceRepo extends IOperacionesBasicasFacade<PddMpEntidadAnualizar, Long> {

    /**
     * Metodo que permite obtener Todos Por Id Mp Entidad
     * @param idMpEntidad Long que contiene el id para filtrar la consulta
     * @return lista que contiene todos los elementos filtrados
     */
    List<PddMpEntidadAnualizar> obtenerTodosPorIdMpEntidad(Long idMpEntidad);

    /**
     * Metodo que permite obtener Entidad Por Id Y Vigencia
     * @param idMpEntidad Long que contiene el id para filtrar la consulta
     * @param vigencia    String que representa el año o vigencia por la cual se quiere filtrar
     * @return objeto de tipo PddMpEntidadAnualizar que cotiene las entidades filtradas
     */
    PddMpEntidadAnualizar obtenerEntidadPorIdYVigencia(Long idMpEntidad, String vigencia);

    /**
     * Metodo que permite obtener Total Anualizacion
     * @param idMpEntidad Long que contiene el id para filtrar la consulta
     * @return BigDecimal que contiene el total de anualizacion filtrado
     */
    BigDecimal obtenerTotalAnualizacion(Long idMpEntidad);

    /**
     * Metodo que permite validar si el mpEntidadAnualizar de un pdd tiene anualizaciones.
     * @param idPlanDesarrollo long que cotiene el id del plan de desarrollo para filtrar la validacion
     * @return un listado con las validaciones de las asoaciaciones filtradas
     */
    List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizar(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite validar si el mpEntidadAnualizar de un pdd tiene anualizaciones, segunda ruta
     * @param idPlanDesarrollo long que cotiene el id del plan de desarrollo para filtrar la validacion
     * @return un listado con las validaciones de las asoaciaciones filtradas
     */
    List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizarDos(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite validar si el mpEntidadAnualizar de un pdd tiene anualizaciones, tercera ruta
     * @param idPlanDesarrollo long que cotiene el id del plan de desarrollo para filtrar la validacion
     * @return un listado con las validaciones de las asoaciaciones filtradas
     */
    List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizarTres(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite validar si el mpEntidadAnualizar de un pdd tiene anualizaciones, cuarta ruta
     * @param idPlanDesarrollo long que cotiene el id del plan de desarrollo para filtrar la validacion
     * @return un listado con las validaciones de las asoaciaciones filtradas
     */
    List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizarCuatro(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener la totalización de la magnitud por vigencia
     * @param idMetaProducto Long que representa el identificador del metaProducto
     * @param vigencia       String que representa la vigencia a solicitar
     * @return un BigDecimal con el total de magnitud por la vigencia
     */
    BigDecimal totalizarMagnitudPorIdMpyVigencia(Long idMetaProducto, String vigencia);

    /**
     * Metodo que permite obtener la totalización del valor por vigencia
     * @param idMetaProducto Long que representa el identificador del metaProducto
     * @param vigencia       String que representa la vigencia a solicitar
     * @return un BigDecimal con el total del valor por la vigencia
     */
    BigDecimal totalizarValorPorIdMpyVigencia(Long idMetaProducto, String vigencia);

    /**
     * Consulta que permite obtener todas las anualizaciones de las entidades asociadas a
     * un meta producto directamente por el identificador del meta producto
     * @param idMetaProducto Long que representa el identificador de la meta producto
     * @return una lista de Meta producto
     */
    List<PddMpEntidadAnualizar> obtenerTodosPorIdMetaProducto(Long idMetaProducto);

}
