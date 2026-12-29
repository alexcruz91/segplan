package co.gov.sdp.spdd.data.irepositorio.ip;

import co.gov.sdp.spdd.data.model.ip.HisPddIndicador;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface IHisPddIndicadorRepo extends CrudRepository<HisPddIndicador, Long> {

    /**
     * Método que permite actualizar la ponderación histórica del PDD
     *
     * @param idMetaProdInd id del indicador meta producto
     * @param ponderacion   nueva ponderación
     * @param anioVigente   anio vigente para actualizar vigencias posteriores
     */
    @Transactional
    @Modifying
    @Query("UPDATE HisPddIndicador SET ponderacion = :ponderacion " +
            "WHERE pddMpIndicador.idMetaProdInd" +
            "=:idMetaProdInd AND vigencia >= :anioVigente")
    void actualizarPonderacionHisPddIndicador(Long idMetaProdInd, Float ponderacion, String anioVigente);


    /**
     * Método que permite eliminar el registro histórica de indicador meta producto
     *
     * @param idMetaProdInd identificador del indicador del meta producto
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM HisPddIndicador hpi WHERE hpi.pddMpIndicador.idMetaProdInd = :idMetaProdInd")
    void eliminarRegistrosHistoricos(Long idMetaProdInd);


    /**
     * Metodo que permite llamar al proceso almacenado en BD que añade los registros históricos del indicador
     *
     * @param idMetaProdInd Long con el id del nuevo indicador del meta producto
     * @param ponderacion   Float con la ponderación del nuevo registro
     */
    @Procedure(name = "SP_PDD_HIS_MP_INDICADOR")
    void agregarRegistrosHistoricosIndicadorMetaProducto(@Param("P_ID_META_PROD_IND") Long idMetaProdInd, @Param("P_PONDERACION_INDICADOR") Float ponderacion);

}
