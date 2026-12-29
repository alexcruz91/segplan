package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaCronoTareaActSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.PaCronogramaTarea;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;

/**
 * Interface repo que esta relacionado al Pa Cronograma Tarea Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 05/11/21
 */
@Transactional
@Repository
public interface IPaCronogramaTareaSegRepo extends PagingAndSortingRepository<PaCronogramaTareaSeg, Long>, Serializable {

    /**
     * Metodo que obtiene el max(version)
     * @param idTarea Long que representa el ID tarea a buscar
     * @return Long con el maximo obtenido
     */
    @Query("SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = :idTarea")
    Long obtenerMaxVersionPorIdTarea(@Param("idTarea") Long idTarea);

    /**
     * Metodo que obtiene el max(version) de PA_CRONOGRAMA_SEG
     * @param idPaCronograma Long que representa el ID cronograma a buscar
     * @return Long con el maximo obtenido
     */
    @Query("SELECT MAX(m.idPaCronograma.version) FROM PaCronogramaSeg m WHERE m.idPaCronograma.idPaCronograma = :idPaCronograma")
    Long obtenerMaxVersionCronogramaPorIdCronograma(@Param("idPaCronograma") Long idPaCronograma);
}
