package co.gov.sdp.spdd.data.irepositorio.afs;

import co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx;
import co.gov.sdp.spdd.data.model.pa.PaAvanceRecursoProyPl;
import co.gov.sdp.spdd.data.model.pa.PaAvanceRecursoProyPt;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de repo que esta relacionado a Pa Avance Recurso Proy Pl que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 10/08/22
 */
@Repository
public interface IPaAvanceRecursoProyPlRepo extends CrudRepository<PaAvanceRecursoProyPl, Long>, Serializable {

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPl por lista de IDs y los transforma a DTO
     * @param idGeoUbiPl Lista de tipo Long con los IDs a consultar
     * @return una lista de DTOs transformados PaAvanceRecursoProyPx
     */
    @Query("SELECT distinct new co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx(u.idGeoUbiPl, u.nomProyecto,"
            + " u.nomEntidad, u.nomActividad, u.recursosPresupuesto, u.objectId, u.codProyecto) "
            + " FROM PaAvanceRecursoProyPl u where u.idGeoUbiPl IN (:idGeoUbiPl) ")
    List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPl(@Param("idGeoUbiPl") List<Long> idGeoUbiPl);

}
