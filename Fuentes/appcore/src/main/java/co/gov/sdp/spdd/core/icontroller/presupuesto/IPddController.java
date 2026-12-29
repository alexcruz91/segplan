package co.gov.sdp.spdd.core.icontroller.presupuesto;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface para definir los metodos que trabajan en IPdd
 *
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */

public interface IPddController {

    /**
     * Metodo que permite consutla el plan de desarolllo
     *
     * @return un dto que contiene un listado con los planes de desarolllo
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPdd() throws SpddExceptions;
}

