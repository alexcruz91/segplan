package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEquipamentHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Equipament His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaActUbiEquipamentHisRepo extends CrudRepository<PaActUbiEquipamentHis, Long> {

    /**
     * Metodo que permite obtener todos las PaActUbiTransvHis por idubicacion
     * @param idUbicacion            Long que representa la identificacion de la ubicacion
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiTransvHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pe FROM PaActUbiEquipamentHis pe where pe.idPaUbicacion.idPaUbicacion.idPaUbicacion =:idUbicacion " +
            "AND pe.idUbiEquip.version = :idPlanAperturaAnterior")
    public List<PaActUbiEquipamentHis> obtenerTodosPorIdUbicacionHis(
            @Param("idUbicacion") Long idUbicacion, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaActUbiEquipamentHis por medio de su llave de unicidad entre equipamento y ubicación
     * @param idUbicacion   Long que representa el id de la ubicación
     * @param idEquipamento Long que representa el id del equipamento
     * @return un objeto de tipo PaActUbiEquipamentHis con la información correspondiente o vacia en caso contrario
     */
    @Query("SELECT pe FROM PaActUbiEquipamentHis pe where pe.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idUbicacion and pe.idEquipamento.idEquipamento =:idEquipamento")
    public PaActUbiEquipamentHis consultarPorIdEquipamentoEIdUbicacionHis(
            @Param("idUbicacion") Long idUbicacion, @Param("idEquipamento") Long idEquipamento);


}
