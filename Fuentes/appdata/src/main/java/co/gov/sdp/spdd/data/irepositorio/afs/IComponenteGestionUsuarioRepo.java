package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.ComponenteGestionUsuario;

/**
 * Interface de repo que esta relacionado a Componente Gestion Usuario que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IComponenteGestionUsuarioRepo extends CrudRepository<ComponenteGestionUsuario, Long>, Serializable  {

    /**
     * Metodo que permite traer los componentes por usuario
     * @param usuario String que representa el usuario que desea obtener los componentes
     * @return una lista de componentes que tenga el usuario
     */
    @Query("SELECT c FROM ComponenteGestionUsuario c WHERE TRIM(UPPER(c.codigoUsuario)) = TRIM(UPPER(:usuario))")
    public List<ComponenteGestionUsuario> findByUsuario(@Param("usuario") String usuario);
    
    /**
     * Metodo que permite obtener todos los Componentes de Gestion de usuario por medio del identificador del componente (PddNivelAtributo)
     * @param idComponente Long que representa el componente de gestion (PddNivelAtributo)
     * @return Una lista de con la relacion correspondiente
     */
    @Query("SELECT c FROM ComponenteGestionUsuario c WHERE c.idComponenteGestion.idAtributo = :idComponente")
    public List<ComponenteGestionUsuario> obtenerPorIdComponenteGestion(@Param("idComponente") Long idComponente);

}
