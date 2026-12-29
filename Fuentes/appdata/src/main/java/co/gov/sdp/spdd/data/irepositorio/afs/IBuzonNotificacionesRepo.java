package co.gov.sdp.spdd.data.irepositorio.afs;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.BuzonNotificaciones;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface de repo que esta relacionado a Buzon Notificaciones que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IBuzonNotificacionesRepo extends CrudRepository<BuzonNotificaciones, Long>, Serializable {

    /**
     * Metodo que direcciona para obtener los mensajes por usuario
     *
     * @param usuario String que representa el usuario que desea obtener mensajes
     * @return una lista tipo BuzonNotificaciones con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT c FROM BuzonNotificaciones c where c.codigoUsuarioDestino = :usuario")
    public List<BuzonNotificaciones> obtenerPorUsuario(@Param("usuario") String usuario) throws SpddExceptions;

    /**
     * Metodo que cuenta la cantidad de notificaciones de un usuario
     *
     * @param usuario String que representa el usuario que desea obtener mensajes
     * @param estado  String que contiene el estado del servicio a insertar
     * @return un Long con la cantidad de notificaciones encontradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT count(c) FROM BuzonNotificaciones c where LOWER(c.codigoUsuarioDestino) = LOWER(:usuario) AND c.estado = :estado")
    public Long notificacionesPorUsuario(@Param("usuario") String usuario, @Param("estado") int estado)
            throws SpddExceptions;

    /**
     * Metodo que permite leer las notificaciones informativas
     *
     * @param idNotificacion ID notificacion a filtrar
     * @return un objeto de tipo BuzonNotificaciones con la informacion correspondiente
     */
    @Query("SELECT c FROM BuzonNotificaciones c where c.idNotificacion = :idNotificacion")
    public BuzonNotificaciones leerNotificacionesInformativas(@Param("idNotificacion") Long idNotificacion);

    /**
     * Metodo que se encarga de obtener una lista de buzon de notificaciones por codigoEntidad e indicador
     *
     * @param codigoEntidad String que representa el argumento de codigo de la entidad
     * @param idIndicador   Long que representa el argumento de indicador
     * @return Una lista de BuzonNotificaciones con todos los registros correspondientes
     */
    @Query("SELECT w FROM BuzonNotificaciones w JOIN w.codigoEntidad e " +
            "WHERE e.codigoDistrital = :codigoEntidad AND w.idIndicador = :idIndicador AND w.estado <> 2")
    public List<BuzonNotificaciones> consultarDevolucionPorEntidadYIdIndicador(@Param("codigoEntidad") String codigoEntidad, @Param("idIndicador") Long idIndicador);
}
