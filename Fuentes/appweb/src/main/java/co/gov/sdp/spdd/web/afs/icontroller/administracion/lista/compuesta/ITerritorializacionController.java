package co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta;

import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import co.gov.sdp.nhspdd.common.dto.TerritorializacionDTO;

/**
 * Interface que manjea los metodos del controlador Territorializacion
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
public interface ITerritorializacionController {

    /**
     * Metodo que crea una territorializacion realizando una peticion
     * @param territorializacion        objeto TerritorializacionDTO
     * @param model                     modelo necesario para la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param u                         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return página donde se ve la consulta realizada
     */
    public String crearTerritorializacion(TerritorializacionDTO territorializacion, Model model, RedirectAttributes redirectAttributes,
                                          String u);

    /**
     * Metodo que cambia el estado de territorialización
     * @param id		Long con el identificador para cambiar el estado de territorialización
     * @return página donde se ve la consulta realizada
     */
    public String cambiarEstadoTerritorializacion(Long id);

}
