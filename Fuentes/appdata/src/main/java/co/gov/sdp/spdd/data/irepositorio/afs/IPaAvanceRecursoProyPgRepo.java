package co.gov.sdp.spdd.data.irepositorio.afs;

import co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx;
import co.gov.sdp.spdd.data.model.pa.PaAvanceRecursoProyPg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de repo que esta relacionado a Pa Avance Recurso Proy Pg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 10/08/22
 */
@Repository
public interface IPaAvanceRecursoProyPgRepo extends CrudRepository<PaAvanceRecursoProyPg, Long>, Serializable {

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPg por lista de IDs y los transforma a DTO
     * @param idGeoUbiPg Lista de tipo Long con los IDs a consultar
     * @return una lista de DTOs transformados PaAvanceRecursoProyPx
     */
    @Query("SELECT distinct new co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx(u.idGeoUbiPg, u.nomProyecto,"
            + " u.nomEntidad, u.nomActividad, u.recursosPresupuesto, u.objectId, u.codProyecto) "
            + " FROM PaAvanceRecursoProyPg u where u.idGeoUbiPg IN (:idGeoUbiPg) ")
    List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPg(@Param("idGeoUbiPg") List<Long> idGeoUbiPg);

}
