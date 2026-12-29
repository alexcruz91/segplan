/**
 *
 */
package co.gov.sdp.spdd.core.pa.iservice.pacarguemasivo;

import co.gov.sdp.nhspdd.common.dto.ArchivoProcesadoDTO;
import co.gov.sdp.nhspdd.common.dto.CarguePlanoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los metodos y servicios para consultar el cargue masivo IPa
 *
 * @author Nicolas Zuluaga
 * @version 1.0 17/02/2021
 */
public interface IPaCargueMasivoConsultarService {

    /**
     * Obtiene todos los cargue masivos
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerCargueMasivoTodos() throws SpddExceptions;

    /**
     * Obtiene el cargue por paginacion
     * @param peticion DTO con filtros
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPaginado(ArchivoProcesadoDTO peticion) throws SpddExceptions;

    /**
     * Consulta los registros por archivo plano
     * @param archivo DTO con datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    CarguePlanoDTO consultarRegistrosCargadosDeArchivoPlano(ArchivoProcesadoDTO archivo) throws SpddExceptions;

}
