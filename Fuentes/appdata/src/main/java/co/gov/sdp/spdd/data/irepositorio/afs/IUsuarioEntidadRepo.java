package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.UsuarioEntidad;

/**
 * Interface de repo que esta relacionado a Usuario Entidad que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 21/02/21
 */
@Transactional
@Repository
public interface IUsuarioEntidadRepo extends CrudRepository<UsuarioEntidad, Long>, Serializable  {

    /**
     * Metodo de consulta a la base de datos que obtiene todos los UsuarioEntidad asociados a un usuario especifico
     * @param usuario String que representa el Usuario para buscar en la base de datos
     * @return una lista de entidades resultado de la consulta
     */
    @Query("SELECT ue FROM UsuarioEntidad ue WHERE lower(ue.codigoUsuario) = lower(:usuario) ")
    public List<UsuarioEntidad> obtenerPorUsuario(@Param("usuario") String usuario);
}
