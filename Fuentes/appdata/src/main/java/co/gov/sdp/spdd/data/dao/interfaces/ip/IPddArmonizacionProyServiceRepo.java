package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddArmonizacionProy;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a una Armonizacion Proy de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/2020
 */
public interface IPddArmonizacionProyServiceRepo extends IOperacionesBasicasFacade<PddArmonizacionProy, Long> {

    /**
     * Metodo que permite guardar Lista Pdd Armonizacion Proy
     * @param lista lista a guardar
     * @return una lista con los campos guardados en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddArmonizacionProy> guardarListaPddArmonizacionProy(List<PddArmonizacionProy> lista) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Por Id Ent Armoniza
     * @param idEntArmoniza Long que contiene el id para filtrar la consulta
     * @return lista con los Pdd armonizacion filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddArmonizacionProy> obtenerTodosPorIdEntArmoniza(Long idEntArmoniza) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Por Id Ent Armoniza Y Continua
     * @param idEntArmoniza Long que contiene el id para filtrar la consulta
     * @param continua      Short que contiene el filtro para la consulta
     * @return lista con los Pdd armonizacion filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddArmonizacionProy> obtenerTodosPorIdEntArmonizaYContinua(Long idEntArmoniza, Short continua) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id
     * @param id Long que contiene el id para filtrar la consulta
     * @return lista con los Pdd armonizacion filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddArmonizacionProy obtenerPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Por Id Ent Armonizacion Y Proy Nuevo
     * @param idEntArmoniza Long que contiene el id para filtrar la consulta
     * @param proyNuevo     Short que contiene el nuevo proyecto para filtrar la consulta
     * @return lista con los Pdd armonizacion filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddArmonizacionProy> obtenerTodosPorIdEntArmonizacionYProyNuevo(Long idEntArmoniza, Short proyNuevo) throws SpddExceptions;

    /**
     * Consulta si el proyecto asociado al PDD saliente continuó en armonización
     *
     * @param idPddSaliente  ID pdd saliente a filtrar
     * @param codigoEntidad  codigo de entidad asociado al proyecto
     * @param codigoProyecto codigo del proyecto a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddArmonizacionProy armonizacionContinuaPorProyectoEntidadYPDD(Long idPddSaliente, String codigoEntidad, Long codigoProyecto) throws SpddExceptions;
}
