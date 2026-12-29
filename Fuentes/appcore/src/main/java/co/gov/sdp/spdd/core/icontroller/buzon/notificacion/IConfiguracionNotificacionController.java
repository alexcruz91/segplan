package co.gov.sdp.spdd.core.icontroller.buzon.notificacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;

/**
 * Interface que maneja los metodos asociados al controlador de
 * configuracionNotificacionController
 *
 * @author Bryan Munoz
 * @version 1.0 04/08/2020
 */
public interface IConfiguracionNotificacionController {

    /**
     * Metodo que crea una notificacion manual a partir de una peticion post
     *
     * @param peticion campos a crear
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     */
    ConfiguracionNotificacionDTO crearNotificacionManual(ConfiguracionNotificacionDTO peticion);

    /**
     * Metodo que crea una notificacion automatica a partir de una peticion post
     *
     * @param peticion campos a crear
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     */
    ConfiguracionNotificacionDTO crearNotificacionAutomatica(ConfiguracionNotificacionDTO peticion);

    /**
     * Metodo que obtiene una lista de configuraciones creadas automaticamente
     *
     * @param peticion objeto de tipo dto que contiene la informacion necesaria para filtrar la consulta
     * @return una lista,codigo y mensaje de respuesta
     */
    GenericoDTO obtenerAutomaticos(ConfiguracionNotificacionDTO peticion);

    /**
     * Metodo que modifica una configuracion
     *
     * @param peticion campos a modificar
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    ConfiguracionNotificacionDTO modificarConfiguracion(ConfiguracionNotificacionDTO peticion) throws JsonProcessingException;
}
