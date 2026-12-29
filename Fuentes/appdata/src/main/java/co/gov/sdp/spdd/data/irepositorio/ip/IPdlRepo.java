package co.gov.sdp.spdd.data.irepositorio.ip;

import co.gov.sdp.spdd.data.model.ip.Pdl;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdl de la BD
 *
 * @author Jose Alvaro
 * @version 1.0 05/03/20
 */
@Transactional
@Repository
public interface IPdlRepo extends CrudRepository<Pdl, Long>, Serializable {

    /**
     * Metodo que permite consultar los PDL de un estado en especifico
     *
     * @param idEstado Long que representa el identificador del estado por el cual se quiere hacer la busqueda
     * @return una lista de entidades PDL correspondientes a la busqueda o null en caso contrario
     */
    @Query("SELECT p FROM Pdl p WHERE p.idLsEstadoPlan.idArgumento=:estado")
    public List<Pdl> obtenerPorEstado(@Param("estado") Long idEstado);

    /**
     * Metodo que permite consultar los PDL de una entidad
     *
     * @param idLsEstadoPlan Long que contiene el id ls del estado del plan para filtrar la consulta
     * @param codigoEntidad  Long que representa el codigo de la entidad por el cual se quiere hacer la busqueda
     * @return una lista de entidades PDL correspondientes a la busqueda o null en caso contrario
     */
    @Query("SELECT p FROM Pdl p WHERE p.idLsEstadoPlan.idArgumento = :idLsEstadoPlan AND p.codigoEntidad.codigoEntidad = :codigo")
    public List<Pdl> obtenerPorIdLsEstadoPlanYCodigoEntidad(@Param("idLsEstadoPlan") Long idLsEstadoPlan, @Param("codigo") String codigoEntidad);

    /**
     * Metodo que permite consultar los PDL de una entidad
     *
     * @param argumento     String que representa el argumento del estado del plan local
     * @param codigoEntidad String que representa el codigo de la entidad por el cual se quiere hacer la busqueda
     * @return una lista de entidades PDL correspondientes a la busqueda o null en caso contrario
     */
    @Query("SELECT p FROM Pdl p WHERE LOWER(p.idLsEstadoPlan.argumento)= LOWER(:argumento) AND p.codigoEntidad.codigoEntidad=:codigo")
    public List<Pdl> obtenerPorArgumentoLsEstadoPlanYCodigoEntidad(@Param("argumento") String argumento, @Param("codigo") String codigoEntidad);

    /**
     * Consulta los PDL existentes por estado, entidad y que sean diferentes a un PDL determinado
     *
     * @param idEstadoVigente ID ls estado vigente
     * @param codigoEntidad   codigo entidad a filtrar
     * @param idPlanLocal     ID PDL a filtrar
     * @return resultados obtenidos
     */
    @Query("SELECT p FROM Pdl p WHERE p.idLsEstadoPlan.idArgumento = :idEstadoVigente AND p.codigoEntidad.codigoEntidad = :codigoEntidad " +
            "AND p.idPlanLocal != :idPlanLocal")
    List<Pdl> consultarPdlPorIdLsEstadoPlanYCodigoEntidadDiferenteIdPdl(
            @Param("idEstadoVigente") Long idEstadoVigente, @Param("codigoEntidad") String codigoEntidad, @Param("idPlanLocal") Long idPlanLocal);

    /**
     * Consulta el PDL asociado a un nivel atributo de PDL
     *
     * @param idNivelAtributoPDL ID nivel atributo a filtrar
     * @return resultado obtenido
     */
    @Query("SELECT DISTINCT nv.idPdlNivel.idPlanLocal FROM PdlNivelAtributo nv WHERE nv.idAtributo = :idNivelAtributoPDL")
    Pdl consultarPdlPorIdNivelAtributo(@Param("idNivelAtributoPDL") Long idNivelAtributoPDL);

    /**
     * Ejecuta el procedimiento almacenado encargado de pasar la estructura completa de PDD a PDL
     *
     * @param idPdd      ID plan desarrollo distrital a filtrar
     * @param idPdl      ID plan local destino
     * @param numNiveles Numero de niveles autorizados para copiar en PDL
     */
    @Procedure(name = "SP_ESTRUCTURA_IP_PDD_PDL")
    void pasarEstructuraCompletaPddAPdl(
            @Param("P_ID_PLAN_DESARROLLO") Long idPdd, @Param("P_ID_PLAN_LOCAL") Long idPdl,
            @Param("P_NUM_NIVELES") Long numNiveles);
}
