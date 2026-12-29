package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.VcFechaCierre;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.Date;

/**
 * Interface repo que esta relacionado a la tabla VC_FECHA_CIERRE
 *
 * @author Freddy Sabogal
 * @version 1.0 30/05/2023
 */
@Transactional
@Repository
public interface IVcFechaCierreRepo extends PagingAndSortingRepository<VcFechaCierre, Long>, Serializable {

    /**
     * Metodo que actualiza la ultima fecha de cierre de planificacion de ingreso E/AL
     *
     * @param fechaCierre fecha de cierre nueva
     */
    @Transactional
    @Modifying
    @Query("UPDATE VcFechaCierre d SET d.fechaCierre = :fechaCierre, d.estado = 0")
    void actualizarFechaCierre(@Param("fechaCierre") Date fechaCierre);
}
