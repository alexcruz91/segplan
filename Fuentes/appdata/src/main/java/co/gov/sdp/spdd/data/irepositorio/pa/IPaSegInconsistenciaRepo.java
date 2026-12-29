package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.PaSegInconsistencia;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Seg Inconsistencia que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 02/05/22
 */
@Transactional
@Repository
public interface IPaSegInconsistenciaRepo extends PagingAndSortingRepository<PaSegInconsistencia, Long>, Serializable {


    /**
     * Metodo que consulta las inconsistencias que van a cambiar en solicitud de cierre
     * @param modulo        String que representa el modulo a consultar
     * @param subModulo     String que representa el submodulo a consultar
     * @param tipo          Long que representa el tipo a consultar
     * @param bloqueante    Long que representa el si es bloqueante
     * @param consecutivo   Long que representa el consecutivo a consultar
     * @param descripcion   String que representa el descripcion a consultar
     * @param vigencia      Long que representa la vigencia a consultar
     * @param codigoEntidad String que representa el codigo de entidad a consultar
     * @param estadoActiva  Long que representa el estado de inconsistencia activa
     * @return una lista de IDs de las inconsistencias que se van a actualizar
     */
    @Query("SELECT DISTINCT inc.idInconsistencia FROM PaSegInconsistencia inc WHERE inc.modulo = :modulo AND inc.subModulo=:subModulo " +
            "AND inc.tipo = :tipo AND inc.bloqueante = :bloqueante AND inc.consecutivo = :consecutivo AND inc.descripcion = :descripcion " +
            "AND inc.vigencia = :vigencia AND inc.codigoEntidad = :codigoEntidad AND inc.idLsEstado.idArgumento = :estadoActiva")
    List<Long> consultarInconsistenciasSegAActualizar(
            @Param("modulo") String modulo, @Param("subModulo") String subModulo, @Param("tipo") Long tipo, @Param("bloqueante") Long bloqueante,
            @Param("consecutivo") Long consecutivo, @Param("descripcion") String descripcion, @Param("vigencia") Long vigencia,
            @Param("codigoEntidad") String codigoEntidad, @Param("estadoActiva") Long estadoActiva);
}
