package co.gov.sdp.spdd.data.irepositorio.ip;

import co.gov.sdp.spdd.data.model.ip.HisPddMetaProducto;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface IHisPddMetaProductoRepo extends CrudRepository<HisPddMetaProducto, Long> {


    /**
     * Método que permite actualizar la ponderación histórica del PDD
     *
     * @param idMetaProducto id del meta producto
     * @param ponderacion nueva ponderación
     * @param anioVigente vigencia para actualizar historicos
     */
    @Transactional
    @Modifying
    @Query("UPDATE HisPddMetaProducto SET ponderacion = :ponderacion WHERE pddMetaProducto.idMetaProducto " +
            "=:idMetaProducto AND vigencia >= :anioVigente")
    void actualizarPonderacionHisPddMetaProducto(Long idMetaProducto, Float ponderacion, String anioVigente);

    /**
     * Método que permite eliminar el registro histórica del meta producto
     *
     * @param idMetaProducto identificador del indicador del meta producto
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM HisPddMetaProducto hpmp WHERE hpmp.pddMetaProducto.idMetaProducto = :idMetaProducto" )
    void eliminarRegistrosHistoricos(Long idMetaProducto);


    /**
     * Metodo que permite llamar al proceso almacenado en BD que añade los registros históricos del indicador
     *
     * @param idMetaProducto Long con el id del nuevo indicador del meta producto
     * @param ponderacion    Float con la ponderación del nuevo registro
     * @param magnitud       Float con la magnitud del nuevo registro
     */
    @Procedure(name = "SP_PDD_HIS_META_PRODUCTO")
    void agregarRegistrosHistoricosMetaProducto(@Param("P_ID_META_PRODUCTO") Long idMetaProducto, @Param("P_PONDERACION_META_PRODUCTO") Float ponderacion, @Param("P_MAGNITUD_META_PRODUCTO") Float magnitud);

}