package co.gov.sdp.spdd.core.bp.icontroller.bpiniciativa;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;

/**
 * Interface que contiene los metodos asociados a las iniciativas ciudadanas
 *
 * @author Bryan Muñoz
 * @version 1.0 06/06/2020
 */
public interface IBPIniciativaController {

    /**
     * Metodo que consulta todas las iniciativas ciudadanas
     *
     * @param peticion un dto conn los filtros que se desean aplicar a la consulta
     * @return un genericDto con una lista de iniciativas ciudadanas
     */
    GenericoDTO consultarTodasLasIniCiudadana(BpIniciativaCiudadanaDTO peticion);

    /**
     * Metodo que guarda una iniciativa ciudadana
     *
     * @param peticion dto que se va a almacenar
     * @return un dto con una respuesta de exito o fracaso
     */
    BpIniciativaCiudadanaDTO guardarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion);

    /**
     * Metodo que modifica la iniciativa ciudadana
     *
     * @param peticion datos a modificar
     * @return iniciativa modificada
     */
    BpIniciativaCiudadanaDTO modificarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion);

    /**
     * consulta del detalle de la iniciativa
     *
     * @param idIniciativa id de la iniciativa
     * @return un dto que contiene una lista de iniciativa ciudadana filtrada
     */
    BpIniciativaCiudadanaDTO consultaDetalladaIniciativaCiudadana(Long idIniciativa);

    /**
     * Eliminar iniciativa por ID
     *
     * @param idIniciativa id de la iniciativa
     * @return un dto que contiene una respuestad exito o fracaso BpIniciativaCiudadana
     */
    BpIniciativaCiudadanaDTO eliminarIniciativaCiudadana(Long idIniciativa);

    /**
     * Metodo que permite obtener todas las realaciones filtradas por iniciativa ciudadana
     *
     * @param idIniciativa Long que representa el identificador de la iniciativa por la cual se quiere filtrar
     * @return una lista de BpProyInvIniciativa con la informacion correspondiente
     */
    GenericoDTO consultarTodosBpProyInvIniciativaPorIdIniciativa(Long idIniciativa);

}
