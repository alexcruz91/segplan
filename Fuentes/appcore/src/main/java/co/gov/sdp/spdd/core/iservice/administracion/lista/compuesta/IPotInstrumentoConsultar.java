package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos de consultar lista compuesta por IPotInstrumento
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IPotInstrumentoConsultar {

    /**
     * Metodo que sirve para obtener por instrumento
     *
     * @return un dto que contiene un listado de PotInstrumento
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPotInstrumento() throws SpddExceptions;

}
