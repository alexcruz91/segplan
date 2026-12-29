package co.gov.sdp.spdd.data.irepositorio.afs;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.afs.ConfiguracionNotificacion;

/**
 * Interface de repo que esta relacionado a Configuracion Notificacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Leal
 * @version 1.0 14/02/20
 */
public interface IConfiguracionNotificacionRepo extends CrudRepository<ConfiguracionNotificacion, Long> {

    /**
     * Metodo que permite extraer una lista de notificaciones que se crearon de manera automatica
     * @return una lista de tipo configuracionNotificacion con la informacion correspondiente
     */
    @Query("SELECT DISTINCT c FROM ConfiguracionNotificacion c JOIN BuzonNotificaciones bn ON c.idConfigNotificacion=bn.idConfigNotificacion WHERE bn.tipoMensaje=0")
    public List<ConfiguracionNotificacion> obtenerAutomaticos();
    
    /**
     * Metodo que permite consultar una configuracionNotificacion por merdio de la operacion origen y el modulo
     * @param operacionOrigen String que representa la operacion origen
     * @param moduloOrigen    String que representa el modulo origen
     * @return un objeto de tipo ConfiguracionNotificacion con la informacion correspondiente
     */
    @Query("SELECT cn FROM ConfiguracionNotificacion cn WHERE LOWER(cn.operacionOrigen) = LOWER(:operacionOrigen) AND LOWER(cn.moduloOrigen) = LOWER(:moduloOrigen)")
    public ConfiguracionNotificacion obtenerPorOperacionOrigenYModulo(@Param("operacionOrigen") String operacionOrigen,@Param("moduloOrigen") String moduloOrigen);
}
