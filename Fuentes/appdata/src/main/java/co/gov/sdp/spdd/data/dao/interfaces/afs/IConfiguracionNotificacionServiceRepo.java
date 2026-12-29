package co.gov.sdp.spdd.data.dao.interfaces.afs;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ConfiguracionNotificacion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Notificacion
 *
 * @author Alexander Leal
 * @version 1.0 14/02/2020
 */
public interface IConfiguracionNotificacionServiceRepo extends IOperacionesBasicasFacade<ConfiguracionNotificacion, Long> {


    /**
     * Metodo que permite filtrar por algun campo en especifico de CompromisoEstrategico
     *
     * @param componente objeto DTO de tipo ConfiguracionNotificacionDTO que contiene la informacion para filtrar.
     * @param inicio     long que indica la pagina
     * @param limite     Integer que indica la cantidad de elementos a filtrar
     * @return Filtro realizado
     * @throws SpddExceptions Excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(ConfiguracionNotificacionDTO componente, Long inicio, Integer limite)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar una configuracionNotificacion por merdio de la operacion origen y el modulo
     *
     * @param operacionOrigen String que representa la operacion origen
     * @param moduloOrigen    String que representa el modulo origen
     * @return un objeto de tipo ConfiguracionNotificacion
     */
    public ConfiguracionNotificacion obtenerPorOperacionOrigenYModulo(String operacionOrigen, String moduloOrigen);

}
