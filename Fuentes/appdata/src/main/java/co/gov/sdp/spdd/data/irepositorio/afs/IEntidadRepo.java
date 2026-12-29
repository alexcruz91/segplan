package co.gov.sdp.spdd.data.irepositorio.afs;

import co.gov.sdp.spdd.data.model.afs.Entidad;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface de repo que esta relacionado a Entidad que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IEntidadRepo extends CrudRepository<Entidad, String>, Serializable {

    /**
     * Metodo que permite consultar Todas las alcadías Locales
     *
     * @param idArgumento Long que representa el id Argumento de la clasificación de entidades
     * @return una lista de entidades con clasificación de alcaldía Local
     */
    @Query("SELECT e From Entidad e where e.idLsClasificacion.idArgumento = :idArgumento ORDER BY e.codigoEntidad ASC")
    public List<Entidad> listarAlcaldiasLocales(@Param("idArgumento") Long idArgumento);

    /**
     * Metodo que permite obtener todas las entidades que NO tengan la clasificacion pasada como parametro
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
     * @return una lista de entidades
     */
    @Query("SELECT e From Entidad e where e.idLsClasificacion.idArgumento <> :idLsClasificacion AND e.idLsClasificacion.idArgumento IS NOT NULL ORDER BY e.codigoEntidad ASC")
    public List<Entidad> obtenerTodasDiferentesAIdLsClasificacion(@Param("idLsClasificacion") Long idLsClasificacion);

    /**
     * Metodo que permite obtener todas las entidades por una respectiva asociación
     *
     * @param idLsClasificacion Long que representa la Clasificación de la entidad
     * @return una lista de entidades encontradas
     */
    @Query("SELECT e From Entidad e where e.idLsClasificacion.idArgumento = :idLsClasificacion AND e.idLsClasificacion.idArgumento IS NOT NULL ORDER BY e.codigoEntidad ASC")
    public List<Entidad> obtenerTodasEntidadIgualesAIdLsClasificacion(Long idLsClasificacion);

    /**
     * Metodo que permite obtener todas las entidades por tema transversal y plan de desarrollo
     *
     * @param temaTransversal Lista de temas transversales a consultar
     * @param idPdd           Long que representa el identificador del pdd a filtrar
     * @return una lista de entidades
     */
    @Query("SELECT DISTINCT patrans.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad " +
            "FROM PaActUbiTransv patrans WHERE patrans.idSubtema.idTema.idTema IN(:temaTransversal) " +
            "AND patrans.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPdd")
    public List<Entidad> obtenerTodasPorTemaTransversalYPDD(@Param("temaTransversal") List<Long> temaTransversal, @Param("idPdd") Long idPdd);

    /**
     * Metodo que permite obtener todas las entidades que NO tengan la clasificacion pasada como parametro y
     * por tema transversal - DISTRITALES
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
     * @param temaTransversal   Lista de temas transversales a consultar
     * @param idPdd             ID pdd a filtrar
     * @return una lista de entidades
     */
    @Query("SELECT DISTINCT patrans.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad " +
            "FROM PaActUbiTransv patrans WHERE patrans.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad.idLsClasificacion.idArgumento <> :idLsClasificacion " +
            "AND patrans.idSubtema.idTema.idTema IN(:temaTransversal) " +
            "AND patrans.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPdd")
    public List<Entidad> obtenerTodasDiferentesAIdLsClasificacionYPorTemaTransversal(
            @Param("idLsClasificacion") Long idLsClasificacion,
            @Param("temaTransversal") List<Long> temaTransversal, @Param("idPdd") Long idPdd);

    /**
     * Metodo que permite obtener todas las entidades que tengan la clasificacion pasada como parametro y por tema
     * transversal - ALCALDIAS
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
     * @param temaTransversal   lista de temas transversales a consultar
     * @param idPdd             ID pdd a filtrar
     * @return una lista de entidades
     */
    @Query("SELECT DISTINCT patrans.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad " +
            "FROM PaActUbiTransv patrans WHERE patrans.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad.idLsClasificacion.idArgumento = :idLsClasificacion " +
            "AND patrans.idSubtema.idTema.idTema IN(:temaTransversal) " +
            "AND patrans.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPdd")
    public List<Entidad> obtenerTodasIgualesAIdLsClasificacionYPorTemaTransversal(
            @Param("idLsClasificacion") Long idLsClasificacion,
            @Param("temaTransversal") List<Long> temaTransversal, @Param("idPdd") Long idPdd);

    /**
     * Metodo que permite obtener todas las entidades que NO tengan la clasificacion pasada como parametro y por POLITICA PUBLICA- DISTRITALES
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
     * @param politicaPublica   Lista de politicas publicas a consultar
     * @param idPdd             ID pdd a filtrar
     * @return una lista de entidades
     */
    @Query("SELECT DISTINCT politicapa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad " +
            "FROM PaActUbiPolitica politicapa WHERE politicapa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad.idLsClasificacion.idArgumento <> :idLsClasificacion " +
            "AND politicapa.idProyPolitica.idPolPub.idPolPub IN(:politicaPublica) " +
            "AND politicapa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPdd")
    public List<Entidad> obtenerTodasDiferentesAIdLsClasificacionYPorPoliticaPublica(
            @Param("idLsClasificacion") Long idLsClasificacion,
            @Param("politicaPublica") List<Long> politicaPublica, @Param("idPdd") Long idPdd);

    /**
     * Metodo que permite obtener todas las entidades por medio de la politica publica y el pdd
     *
     * @param politicaPublica Lista de politicas publicas a consultar
     * @param idPdd           ID pdd a filtrar
     * @return una lista de entidades
     */
    @Query("SELECT DISTINCT politicapa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad " +
            "FROM PaActUbiPolitica politicapa WHERE politicapa.idProyPolitica.idPolPub.idPolPub IN(:politicaPublica) " +
            "AND politicapa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPdd")
    public List<Entidad> obtenerTodasEntidadesPorIdPddPoliticaPublica(
            @Param("politicaPublica") List<Long> politicaPublica, @Param("idPdd") Long idPdd);

    /**
     * Metodo que permite obtener todas las entidades que NO tengan la clasificacion pasada como parametro y por
     * POLITICA PUBLICA - ALCALDIAS
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
     * @param politicaPublica   Lista de politicas publicas a consultar
     * @param idPdd             id pdd a filtrar
     * @return una lista de entidades
     */
    @Query("SELECT DISTINCT politicapa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad " +
            "FROM PaActUbiPolitica politicapa WHERE politicapa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad.idLsClasificacion.idArgumento = :idLsClasificacion " +
            "AND politicapa.idProyPolitica.idPolPub.idPolPub IN(:politicaPublica) " +
            "and politicapa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPdd")
    public List<Entidad> obtenerTodasIgualesAIdLsClasificacionYPorPoliticaPublica(
            @Param("idLsClasificacion") Long idLsClasificacion,
            @Param("politicaPublica") List<Long> politicaPublica, @Param("idPdd") Long idPdd);

    /**
     * Metodo que permite obtener todas las entidades por Equipamiento y pdd
     *
     * @param equipamiento Lista de equipamientos a consultar
     * @param idPdd        Long que representa el identificador del plan de desarrollo
     * @return una lista de entidades
     */
    @Query("SELECT DISTINCT equipamientopa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad " +
            "FROM PaActUbiEquipamento equipamientopa WHERE equipamientopa.idEquipamento.idEquipamento IN(:equipamiento)" +
            "AND equipamientopa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPdd")
    public List<Entidad> obtenerTodasPorEquipamientoYPDD(@Param("equipamiento") List<Long> equipamiento, @Param("idPdd") Long idPdd);

    /**
     * Metodo que permite obtener todas las entidades que NO tengan la clasificacion pasada como parametro y por Equipamiento
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
     * @param equipamiento      Lista de equipamientos a consultar
     * @param idPdd             ID pdd a filtrar
     * @return una lista de entidades
     */
    @Query("SELECT DISTINCT equipamientopa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad " +
            "FROM PaActUbiEquipamento equipamientopa WHERE equipamientopa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad.idLsClasificacion.idArgumento <> :idLsClasificacion " +
            "AND equipamientopa.idEquipamento.idEquipamento IN(:equipamiento)" +
            "AND equipamientopa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPdd")
    public List<Entidad> obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(
            @Param("idLsClasificacion") Long idLsClasificacion,
            @Param("equipamiento") List<Long> equipamiento, @Param("idPdd") Long idPdd);

    /**
     * Metodo que permite obtener todas las entidades que tengan la clasificacion pasada como parametro y por Equipamiento
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
     * @param equipamiento      Lista de equipamientos a consultar
     * @param idPdd             ID pdd a filtrar
     * @return una lista de entidades
     */
    @Query("SELECT DISTINCT equipamientopa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad " +
            "FROM PaActUbiEquipamento equipamientopa WHERE equipamientopa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad.idLsClasificacion.idArgumento = :idLsClasificacion " +
            "AND equipamientopa.idEquipamento.idEquipamento IN(:equipamiento) " +
            "AND equipamientopa.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPdd")
    public List<Entidad> obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(
            @Param("idLsClasificacion") Long idLsClasificacion,
            @Param("equipamiento") List<Long> equipamiento, @Param("idPdd") Long idPdd);

    /**
     * Metodo que permite obtener todas las entidades por una respectiva asociación y sector - TODAS LAS ALCALDIAS
     *
     * @param idLsClasificacion Long que representa la Clasificación de la entidad
     * @param sector            String que represneta el codigo del sector de la entidad
     * @return lista de entidades encontradas
     */
    @Query("SELECT e From Entidad e, ReporteEntidad re where re.codigoDistrital=e.codigoEntidad AND re.codigoSector = :sector AND " +
            "e.idLsClasificacion.idArgumento = :idLsClasificacion AND e.idLsClasificacion.idArgumento IS NOT NULL ORDER BY e.codigoEntidad ASC")
    public List<Entidad> obtenerTodasEntidadIgualesAIdLsClasificacionYSector(
            @Param("idLsClasificacion") Long idLsClasificacion, @Param("sector") String sector);

    /**
     * Metodo que permite obtener todas las entidades diferentes a una respectiva asociación y por sector - TODAS LAS ENTIDADES
     *
     * @param idLsClasificacion Long que representa la Clasificación de la entidad
     * @param sector            String que represneta el codigo del sector de la entidad
     * @return lista de entidades encontradas
     */
    @Query("SELECT e From Entidad e, ReporteEntidad re where re.codigoDistrital=e.codigoEntidad AND re.codigoSector = :sector AND " +
            "e.idLsClasificacion.idArgumento <> :idLsClasificacion AND e.idLsClasificacion.idArgumento IS NOT NULL ORDER BY e.codigoEntidad ASC")
    public List<Entidad> obtenerTodasEntidadDiferentesAIdLsClasificacionYPorSector(
            @Param("idLsClasificacion") Long idLsClasificacion, @Param("sector") String sector);

    /**
     * Metodo que permite obtener todas las entidades relacionadas a las PotObra de ultimo nivel del Pot en estado pasado como parametro
     *
     * @param estado String que representa el estado del pot
     * @return una lista de Entidad
     */
    @Query("SELECT e From Entidad e where e.codigoEntidad IN (SELECT poe.codigoEntidad.codigoEntidad FROM PotObraEntidad poe WHERE poe.idObraProyPot.idNivelPot.esObra = 1 AND lower(poe.idObraProyPot.idNivelPot.idRamaPot.idPot.estado) = lower(:estado))")
    public List<Entidad> obtenerTodasRelacionadasAPotObraDeUltimoNivelDePotEnEstado(@Param("estado") String estado);

    /**
     * Metodo que permite obtener todas las entidades que no tengan null los campos idLsClasificacion, idLsAsociacion, y idBancoProyecto
     *
     * @return Una lista de entidades con todos los registros correspondientes
     */
    @Query("SELECT e From Entidad e where e.idLsClasificacion.idArgumento IS NOT NULL AND e.idLsAsociacion.idArgumento IS NOT NULL AND e.idBancoProyecto.idBancoProyecto IS NOT NULL")
    public List<Entidad> obtenerTodosNoNullIdBancoProyectoIdLsClasificacionIdLsAsociacion();

    /**
     * Metodo que permite obtener todas las entidades ordenadas de forma descendente
     *
     * @return Una lista de entidades con todos los registros correspondientes
     */
    @Query("SELECT e From Entidad e ORDER BY e.codigoEntidad ASC")
    public List<Entidad> listarTodasLasEntidadesDesc();
}
