package co.gov.sdp.spdd.core.iservice.carga;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionCargueArchivoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que sirve para crear los metodos de consulta para el cargue
 *
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
public interface IConfiguracionCargueArchivoConsultar {

    /**
     * Metodo para consultar la configuracion del archivo que se esta procesado en el cargue
     *
     * @param id identificardor del archivo que se esta cargando
     * @return un dto que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    ConfiguracionCargueArchivoDTO consultarConfigCargueArchivoProcesado(Long id) throws SpddExceptions;

}
