package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCrpActividadSegHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Crp Actividad Seg His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaCrpActividadSegHisRepo extends CrudRepository<PaCrpActividadSegHis, Long>, Serializable {

    /**
     * Metodo que permite obtener PacrpActividadSeg relacionado a una PaActividadASociada
     * @param idPaActividad Long que representa el identificador de la ActividadAsociada
     * @return un objeto de PaCrpActividadSegHis
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pacrpseg FROM PaCrpActividadSegHis pacrpseg WHERE pacrpseg.idPaActividad.idPaActividad.idPaActividad =:idPaActividad")
    public List<PaCrpActividadSegHis> obtenerTodosPorIdPaCrpActividadSegHis(@Param("idPaActividad") Long idPaActividad)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista PaCrpActividadSegHis asociados a una actividad y una validiacion
     * @param idPaActividad            Long que representa el identificador de la actividad
     * @param idCrp                    Long que contiene el id del crp para filtrar la consulta
     * @param idPlanValidacionAnterior Long que sirve para filtrar la consulta por id Plan de validacion anterior
     * @return una lista de tipo PaCrpActividadSegHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pacrpseg FROM PaCrpActividadSegHis pacrpseg WHERE pacrpseg.idPaActividad.idPaActividad.idPaActividad =:idPaActividad " +
            "AND pacrpseg.idCrp.idCrp =:idCrp AND pacrpseg.idCrpSeg.version = :idPlanValidacionAnterior")
    public PaCrpActividadSegHis obtenerTodosPorIdPaCrpActividIdCrpHis(
            @Param("idPaActividad") Long idPaActividad, @Param("idCrp") Long idCrp,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior)
            throws SpddExceptions;

}
