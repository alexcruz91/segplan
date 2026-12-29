package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.ProyectoInversion;

/**
 * Interface de repo que esta relacionado a Proyecto Inversion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IProyectoInversionRepo extends CrudRepository<ProyectoInversion, Long>, Serializable  {

    /**
     * Metodo de consulta a la base de datos que obtiene todos los ProyectosInversion sin asociar
     * @return Una lista con los proyectos de inversion
     */
    @Query("SELECT pi FROM ProyectoInversion pi WHERE pi.idProyectoInversion not in (select pu.idProyInversion.idProyInversion from ProyectosInversionUsuario pu)")
    public List<ProyectoInversion> obtenerDisponibles();
}
