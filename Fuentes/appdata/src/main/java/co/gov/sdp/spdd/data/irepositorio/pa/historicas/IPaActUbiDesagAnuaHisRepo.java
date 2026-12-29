package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregaAnua;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiDesagAnuaHis;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Desag Anua His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 09/02/21
 */

@Transactional
@Repository
public interface IPaActUbiDesagAnuaHisRepo extends CrudRepository<PaActUbiDesagAnuaHis, Long>, Serializable {

    /**
     * Metodo que permite obtener Todos Pa Act Ubi Desagrega Anua Por Id Pa Ubicacion Y Vigencia Origen His
     * @param idPaUbicacion          Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param vigOrigen              Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro principal
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagAnuaHis que contiene la informacion filtrada
     */
    @Query("SELECT pauda FROM PaActUbiDesagAnuaHis pauda " +
            "WHERE pauda.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND pauda.vigOrigen = :vigOrigen AND pauda.idDesagrega.version = :idPlanAperturaAnterior")
    List<PaActUbiDesagAnuaHis> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigenHis(
            @Param("idPaUbicacion") Long idPaUbicacion,
            @Param("vigOrigen") Long vigOrigen, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que obtiene las desagregaciones por ubicacion y plan apertura sin importar vigencia origen
     * @param idPaUbicacion          Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idPlanAperturaAnterior Long que representa el ID plan apertura anterior
     * @return una lista de tipo PaActUbiDesagAnuaHis de desagregaciones
     */
    @Query("SELECT pauda FROM PaActUbiDesagAnuaHis pauda " +
            "WHERE pauda.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND pauda.idDesagrega.version = :idPlanAperturaAnterior")
    List<PaActUbiDesagAnuaHis> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionHis(@Param("idPaUbicacion") Long idPaUbicacion,
                                                                                    @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);
}
