package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos de consultar lista compuesta por obra
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IPotObraConsultar {

    /**
     * Metodo que sirve para obtener lista compuesta por obra
     *
     * @return un dto que contiene la lista compuesta filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPotObra() throws SpddExceptions;

}
