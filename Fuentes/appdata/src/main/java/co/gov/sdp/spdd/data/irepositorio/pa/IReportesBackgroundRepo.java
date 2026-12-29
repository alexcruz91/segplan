package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.ReportesBackground;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;

/**
 * Interface repo que esta relacionado al ReportesBackground que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Freddy Sabogal
 * @version 1.0 25/11/24
 */
@Repository
public interface IReportesBackgroundRepo extends CrudRepository<ReportesBackground, Long>, Serializable {

    /**
     * Actualiza en base de datos las solicitudes pendientes y las pasa a estado 3
     */
    @Transactional
    @Modifying
    @Query("UPDATE ReportesBackground SET state = 3 WHERE state = 1")
    void actualizarEstadosCleanReporteBackground();

    /**
     * Consulta si existe una solicitud de reporte en segundo plano en proceso
     *
     * @param usuarioDestinatario Usuario que realiza la solicitud, es null si es admin afs
     * @param filtrosUtilizados   string con filtros utilizados
     * @return true si existe una solicitud en estado 1 con el usuario y filtros solicitados
     */
    @Query("SELECT CASE WHEN COUNT(*)>0 THEN TRUE ELSE FALSE END FROM ReportesBackground WHERE state = 1 " +
            "AND (CASE WHEN :usuarioDestinatario IS NULL AND userRequest IS NULL THEN 1 " +
            "   WHEN userRequest = :usuarioDestinatario THEN 1 ELSE 0 END) = 1" +
            " AND filters = :filtrosUtilizados")
    boolean existeSolicitudEnProcesoReporteBackground(
            @Param("usuarioDestinatario") String usuarioDestinatario,
            @Param("filtrosUtilizados") String filtrosUtilizados);
}
