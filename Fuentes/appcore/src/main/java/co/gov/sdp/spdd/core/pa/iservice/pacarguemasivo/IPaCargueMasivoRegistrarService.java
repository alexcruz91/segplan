/**
 *
 */
package co.gov.sdp.spdd.core.pa.iservice.pacarguemasivo;

import java.io.IOException;
import java.io.InputStream;

import org.springframework.dao.DataAccessException;

import co.gov.sdp.nhspdd.common.dto.CargaAchivoDTO;
import co.gov.sdp.nhspdd.common.dto.CarguePlanoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los metodos y servicios para registrar el cargue masivo IPa
 *
 * @author Nicolas Zuluaga
 * @version 1.0 17/02/2021
 */
public interface IPaCargueMasivoRegistrarService {

    /**
     * Carga el archivo procesado
     *
     * @param archivo  archivo a cargar
     * @param peticion DTO con datos a diligenciar y validar
     * @return resultado obtenido
     * @throws IOException         Error lectura o escritura archivo
     * @throws SpddExceptions      excepcion general
     * @throws DataAccessException excepcion acceso a datos
     */
    CarguePlanoDTO cargarArchivoProcesado(InputStream archivo, CargaAchivoDTO peticion)
            throws IOException, SpddExceptions, DataAccessException;

}
