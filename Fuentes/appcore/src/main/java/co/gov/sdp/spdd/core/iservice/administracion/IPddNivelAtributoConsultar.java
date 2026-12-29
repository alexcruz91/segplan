package co.gov.sdp.spdd.core.iservice.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Iterfaz para crear los metodos y consultad para IPdd Nivel de Atributo
 *
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
public interface IPddNivelAtributoConsultar {

    /**
     * Metodo para realizar la consulta de los niveles de atributo libres
     *
     * @return un dto que contiene  un listado de los niveles de atributo libres
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO pddNivelAtributoObtenerLibres() throws SpddExceptions;

}
