package co.gov.sdp.spdd.core.icontroller.estado.servicio;

import co.gov.sdp.nhspdd.common.dto.EstadoServicioDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;

/**
 * Intergace maneja los metodos del controlador de estado de servicio
 *
 * @author Bryan Munoz
 * @version 1.0 07/02/2020
 */
public interface IEstadoServicioController {

    /**
     * Metodo que permite obtener todos los estados de servicio
     *
     * @param peticion contiene informacion para filtrar la consulta
     * @return retorna una lista con un codigo y un objeto
     */
    GenericoDTO obtenerTodos(EstadoServicioDTO peticion);
}
