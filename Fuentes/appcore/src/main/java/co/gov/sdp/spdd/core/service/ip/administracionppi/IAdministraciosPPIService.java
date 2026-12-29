package co.gov.sdp.spdd.core.service.ip.administracionppi;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de consulta para el
 * modulo de admnistracion PPIService
 *
 * @author eleal@sumset.com
 * @version 1.0 19/10/2020
 */
public interface IAdministraciosPPIService {

    /**
     * Metodo que permite Registrar un nivelPPI y una EntidadNivelPPI
     *
     * @param pddMpEntidadAnualizarDTO un objeto de tipo pddMpEntidadAnualizarDTO
     *                                 con la información necesaria para almacenar
     *                                 información en las tablas ppi
     * @throws SpddExceptions excepcion general de Segplan
     */
    void registraTablasPPI(PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO) throws SpddExceptions;

    /**
     * Metodo que permite actualizar las tablas PPI cuando se modifiquen los
     * mpEntidadAnualizar
     *
     * @param pddMpEntidadAnualizarDTO un objeto de tipo pddMpEntidadAnualizar
     *                                 con la información necesaria para actualizar
     *                                 información en las tablas ppi
     * @param indicador                el indicador de cada registro para actualizar
     *                                 las tablas ppi
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    void actualizarTablasPPi(PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO,
                             PddMpEntidadAnualizarDTO indicador) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar datos de las tablas ppi cuando se elimina una mpEntidad
     *
     * @param peticion pddMpentidadAnualizar con los datos que se van a modificar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarDatosTablasPPi(PddMpEntidadAnualizarDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar las tablas PPI cuando se modifica la relación de meta de resultado
     * con la estructura pdd
     *
     * @param peticion un objeto de PddMetaResultadoDTO con la información necesaria
     * @param anterior un objeto de PddMetaResultadoDTO con la información necesaria
     * @throws SpddExceptions excepcion general de Segplan
     */
    void modificarMetaResultado(PddMetaResultadoDTO peticion, PddMetaResultadoDTO anterior) throws SpddExceptions;
}
