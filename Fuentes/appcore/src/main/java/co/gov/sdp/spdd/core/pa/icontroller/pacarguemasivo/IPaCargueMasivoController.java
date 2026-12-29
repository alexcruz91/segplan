/**
 *
 */
package co.gov.sdp.spdd.core.pa.icontroller.pacarguemasivo;

import org.springframework.web.multipart.MultipartFile;

import co.gov.sdp.nhspdd.common.dto.CarguePlanoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que sirve para administrar los metodos y funciones de carga de
 *
 * @author Jose Alvaro Rodriguez Botero
 * @version 1.0 17/02/2021
 */
public interface IPaCargueMasivoController {

    /**
     * Metodo que permite cargar archivo procesado
     *
     * @param archivo MultipartFile que contiene el archivo a cargar
     * @param tema    Long que contiene el tema para realizar la creacion del archivo
     * @param usuario String que contiene informacion del usuario logueado para realziar la consulta
     * @param modulo  Long que contiene el modulo para realizar la consulta
     * @return un objeto de tipo CarguePlanoDTO que contiene la informacion del archivo
     * @throws SpddExceptions excepcion general de Segplan
     */
    CarguePlanoDTO crearArchivoProcesado(MultipartFile archivo, Long tema, String usuario, Long modulo)
            throws SpddExceptions;

}
