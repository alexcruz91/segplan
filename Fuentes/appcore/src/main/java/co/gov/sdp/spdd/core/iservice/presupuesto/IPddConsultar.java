package co.gov.sdp.spdd.core.iservice.presupuesto;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los metodos para trabar con el modulo de pdd
 *
 * @author Alexander Leal
 * @version 1.0 26/07/2020
 */
public interface IPddConsultar {

    /**
     * Metodo para consultar el plan de desarrollo
     *
     * @return un dto que contiene un listado de los pddd
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPdd() throws SpddExceptions;

}
