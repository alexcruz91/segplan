package co.gov.sdp.spdd.core.iservice.carga;

import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;

import org.springframework.dao.DataAccessException;

import co.gov.sdp.nhspdd.common.dto.CargaAchivoDTO;
import co.gov.sdp.nhspdd.common.dto.CarguePlanoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de modificicacion para el
 * modulo de presupuesto
 *
 * @author Raul Londono Murillo
 * @version 1.0 12/12/2021
 */
public interface IArchivoProcesadoCargaRegistrar {

    /**
     * Metodo para cargar el archivo de registro
     *
     * @param archivo  contiene la informacion a cargar en la base de datos
     * @param peticion HTTP para conexión a jasperserver
     * @return un dto que contiene una respuesta de exito o fracaso
     * @throws IOException         excepción al intentar leer o escribir en un archivo
     * @throws SpddExceptions      excepcion general de Segplan
     * @throws DataAccessException excepcion usada para manejar los errores que ocurren cuando la API esta en uso
     * @throws ParseException      excepcion al convertir un tipo de dato fecha o numerico
     */
    CarguePlanoDTO cargarArchivoProcesado(InputStream archivo, CargaAchivoDTO peticion)
            throws IOException, SpddExceptions, DataAccessException, ParseException;
}
