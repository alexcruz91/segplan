package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.pa.PaSegInconsistencia;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Seg inconsistencia que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 02/05/2020
 */
public interface IPaSegInconsistenciaServiceRepo extends IOperacionesBasicasFacade<PaSegInconsistencia, Long>, Serializable {

    /**
     * Metodo que consulta las inconsistencias que van a cambiar en solicitud de cierre
     * @param modulo        String que representa el modulo a consultar
     * @param subModulo     String que representa el submodulo a consultar
     * @param tipo          Long que representa el tipo a consultar
     * @param bloqueante    Long que representa el si es bloqueante
     * @param consecutivo   Long que representa el consecutivo a consultar
     * @param descripcion   String que representa el descripcion a consultar
     * @param vigencia      Long que representa la vigencia a consultar
     * @param codigoEntidad String que representa el codigo de entidad a consultar
     * @param estadoActiva  Long que representa el estado de inconsistencia activa
     * @return una lista de IDs de las inconsistencias que se van a actualizar
     */
    List<Long> consultarInconsistenciasSegAActualizar(String modulo, String subModulo, Long tipo, Long bloqueante, Long consecutivo, String descripcion, Long vigencia, String codigoEntidad, Long estadoActiva);
}
