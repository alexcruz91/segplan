package co.gov.sdp.spdd.data.irepositorio.ip;

import co.gov.sdp.spdd.data.model.ip.HisPddIndicadorEntidad;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface IHisPddIndicadorEntidadRepo extends CrudRepository<HisPddIndicadorEntidad, Long> {

    /**
     * Método que permite actualizar la ponderación histórica del PDD
     *
     * @param idMpIndEntidad id del indicador de entidad
     * @param magnitud       nueva magnitud
     * @param anioVigente    vigencia para actualizar historicos
     */
    @Transactional
    @Modifying
    @Query("UPDATE HisPddIndicadorEntidad SET ponderacion " +
            "= (SELECT spmie.ponderacion FROM PddMpIndicadorEntidad spmie WHERE spmie.idMpIndEntidad = :idMpIndEntidad) ," +
            "magnitud = :magnitud " +
            "WHERE pddMpIndicadorEntidad.idMpIndEntidad " +
            "=:idMpIndEntidad AND vigencia >= :anioVigente")
    void actualizarPonderacionHisPddIndicadorEntidad(Long idMpIndEntidad, Float magnitud, String anioVigente);


    /**
     * Método que permite eliminar el registro histórica de indicadores del PDD
     *
     * @param idMpIndEntidad identificador del indicador de entidad
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM HisPddIndicadorEntidad hpi WHERE hpi.pddMpIndicadorEntidad.idMpIndEntidad= :idMpIndEntidad")
    void eliminarRegistrosHistoricos(Long idMpIndEntidad);


    /**
     * Metodo que permite llamar al proceso almacenado en BD que añade los registros históricos del indicador de la entidad
     *
     * @param idMpIndEntidad Long con el id del nuevo indicador del meta producto
     * @param magnitud       Float con la magnitud del nuevo registro
     */
    @Procedure(name = "SP_PDD_HIS_INDICADOR_ENTIDAD")
    void agregarRegistrosHistoricosIndicadorEntidad(
            @Param("P_ID_MP_IND_ENTIDAD") Long idMpIndEntidad, @Param("P_MAGNITUD_ENTIDAD") Float magnitud);


}