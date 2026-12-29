package co.gov.sdp.spdd.data.irepositorio.bp;

import co.gov.sdp.spdd.data.model.bp.BpUbicacionHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Ubicacion His de la BD
 * @author Freddy Sabogal
 * @version 1.0 06/12/2021
 */
@Transactional
@Repository
public interface IBpUbicacionHisRepo extends CrudRepository<BpUbicacionHis, Long> {

    /**
     * Metodo que se encarga de obtener todos los registros que hay en BD de la tabla BpAporteCiudadano pero que aun no
     * tienen una relacion con el proyecto BpProyectoInversion indicado en el parametro
     * @param idProyInversion Long que representa el identificador del BpProyectoInversion para restringir la consultar
     * @return Una lista de BpAporteCiudadano con todos los registros correspondientes
     */
    @Query("SELECT uh FROM BpUbicacionHis uh WHERE uh.idProyInversion.idProyInversion=:idProyInversion ORDER BY uh.nombre")
    public List<BpUbicacionHis> obtenerTodosPorProyectoInversion(@Param("idProyInversion") Long idProyInversion);
}
