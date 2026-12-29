package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotAnualizaDTO;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadAnualizar;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadPotAnualiza;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mp Entidad Pot Anualizar de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 02/07/2020
 */
public interface IPddMpEntidadPotAnualizaServiceRepo extends IOperacionesBasicasFacade<PddMpEntidadPotAnualiza, Long> {

    /**
     * Metodo que permite obtener Todos Por Id Mp Ent Pot
     * @param idMpEntPot long que contiene el id para filtrar la consulta
     * @return lista de todos los pdd mp entidad filtrados
     */
    List<PddMpEntidadPotAnualiza> obtenerTodosPorIdMpEntPot(Long idMpEntPot);

    /**
     * Metodo que permite eliminar Todos Por Id Mp Ent Pot
     * @param listaPddMpEntidadPotAnualiza lista necesaria para filtrar la consulta
     */
    void eliminarTodosPorIdMpEntPot(List<PddMpEntidadPotAnualiza> listaPddMpEntidadPotAnualiza);

    /**
     * Metodo que permite obtener Entidad Por Id Mp Ent Pot Y Vigencia
     * @param idMpEntPot long que contiene el id para filtrar la eliminacion
     * @param vigencia   String que representa el año o vigencia por la cual se quiere filtrar
     * @return objeto de tipo PddMpEntidadPotAnualiza que contiene la entidad filtrada
     */
    PddMpEntidadPotAnualiza obtenerEntidadPorIdMpEntPotYVigencia(Long idMpEntPot, String vigencia);

    /**
     * Metodo que permite obtener Entidad Por Vigencia
     * @param vigencia String que representa el año o vigencia por la cual se quiere filtrar
     * @return objeto de tipo PddMpEntidadPotAnualiza que contiene la entidad filtrada
     */
    PddMpEntidadPotAnualiza obtenerEntidadPorVigencia(String vigencia);

    /**
     * Metodo que permite validar si el mpEntidadPotAnualizar de un pdd tiene anualizaciones.
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo
     * @return lista que contiene las validaciones filtradas
     */
    List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizar(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite validar si el mpEntidadPotAnualizar de un pdd tiene anualizaciones, segunda ruta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo
     * @return lista que contiene las validaciones filtradas
     */
    List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizarDos(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite validar si el mpEntidadPotAnualizar de un pdd tiene anualizaciones, tres ruta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo
     * @return lista que contiene las validaciones filtradas
     */
    List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizarTres(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite validar si el mpEntidadPotAnualizar de un pdd tiene anualizaciones, cuarta ruta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo
     * @return lista que contiene las validaciones filtradas
     */
    List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizarCuatro(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo);

}
