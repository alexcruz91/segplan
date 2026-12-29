package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.ProyectosInversionUsuario;

/**
 * Interface de repo que esta relacionado a Proyecto Inversion Usuario que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IProyectosInversionUsuarioRepo extends CrudRepository<ProyectosInversionUsuario, Long>, Serializable  {

    /**
     * Metodo de consulta a la base de datos que obtiene todos los ProyectosInversionUsuario asociados a un usuario especifico
     * @param usuario String que representa a el Usuario para buscar en la base de datos
     * @return una lista de entidades resultado de la consulta
     */
    @Query("SELECT piu FROM ProyectosInversionUsuario piu WHERE piu.codigoUsuario = :usuario")
    public List<ProyectosInversionUsuario> obtenerPorUsuario(@Param("usuario") String usuario);
    
    /**
     * Metodo de consulta a la base de datos que obtiene todos los ProyectosInversionUsuario asociados a un usuario especifico
     * y una entidad
     * @param codigoUsuario String que representa a el  Usuario para buscar en la base de datos
     * @param codigoEntidad String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @return una lista de entidades resultado de la consulta
     */
    @Query("SELECT piu FROM ProyectosInversionUsuario piu WHERE piu.codigoUsuario = :codigoUsuario AND piu.idProyInversion.codigoEntidad.codigoEntidad = :codigoEntidad ORDER BY piu.idProyInversion.codigo ASC")
    public List<ProyectosInversionUsuario> obtenerPorUsuarioYEntidad(@Param("codigoUsuario") String codigoUsuario,@Param("codigoEntidad") String codigoEntidad);
}
