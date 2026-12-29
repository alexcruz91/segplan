package co.gov.sdp.spdd.data.irepositorio.afs;

import co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx;
import co.gov.sdp.spdd.data.model.pa.PaAvanceRecursoProyPg;
import co.gov.sdp.spdd.data.model.pa.PaAvanceRecursoProyPt;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de repo que esta relacionado a Pa Avance Recurso Proy Pt que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 10/08/22
 */
@Repository
public interface IPaAvanceRecursoProyPtRepo extends CrudRepository<PaAvanceRecursoProyPt, Long>, Serializable {

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPt por lista de IDs y los transforma a DTO
     * @param idGeoUbiPt Lista de tipo Long con los IDs a consultar
     * @return una lista de DTOs transformados PaAvanceRecursoProyPx
     */
    @Query("SELECT distinct new co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx(u.idGeoUbiPt, u.nomProyecto,"
            + " u.nomEntidad, u.nomActividad, u.recursosPresupuesto, u.objectId, u.codProyecto) "
            + " FROM PaAvanceRecursoProyPt u where u.idGeoUbiPt IN (:idGeoUbiPt) ")
    List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPt(@Param("idGeoUbiPt") List<Long> idGeoUbiPt);

}
