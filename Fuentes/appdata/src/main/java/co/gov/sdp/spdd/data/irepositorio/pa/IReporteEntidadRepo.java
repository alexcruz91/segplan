package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.ReporteEntidad;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;

/**
 * Interface repo que esta relacionado al Reporte Entidad que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 06/05/22
 */
@Transactional
@Repository
public interface IReporteEntidadRepo extends CrudRepository<ReporteEntidad, String>, Serializable {

    /**
     * Metodo que elimina todos los registros de ReporteEntidad
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM ReporteEntidad")
    void eliminarTodos();
}
