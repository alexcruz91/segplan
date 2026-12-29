package co.gov.sdp.spdd.data.irepositorio.bp;

import co.gov.sdp.spdd.data.model.bp.BpProyInvProducto;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Producto de la BD
 *
 * @author eleal@sumset.com
 * @version 1.0 28/05/20
 */
@Transactional
@Repository
public interface IBpProyInvProductoRepo extends CrudRepository<BpProyInvProducto, Long> {

        /**
         * Metodo que permite obtener todos los BpProyInvProducto correspondientes a una
         * metaplan
         *
         * @param idProyMetaPlan Long que representa el identificador de la meta plan
         *                       por la que se piensa filtrar
         * @return una lista de BpProyInvProducto con la informacion correspondiente
         */
        @Query("SELECT pimp FROM BpProyInvProducto pimp WHERE pimp.idProyMetaPlan.idProyMetaPlan = :idMetaPlan ORDER BY pimp.idLsDenominacion.idArgumento ASC")
        public List<BpProyInvProducto> obtenerTodosPorIdProyMetaPlan(@Param("idMetaPlan") Long idProyMetaPlan);

        /**
         * Metodo que permite obtener un BpProyInvProducto por medio de la unicidad de
         * los campos de denominacion, maginitud y metaplan
         *
         * @param idLsDenominacion Long que representa el identificador del argumento de
         *                         lista simple de denominacion
         * @param magnitud         Long que representa la maginitud
         * @param idProyMetaPlan   Long que representa el identificador de la meta plan
         * @return un objeto de tipo BpProyInvProducto con la informacion
         *         correspondiente
         */
        @Query("SELECT pimp FROM BpProyInvProducto pimp WHERE pimp.idLsDenominacion.idArgumento = :idLsDenominacion AND pimp.magnitud = :magnitud AND pimp.idProyMetaPlan.idProyMetaPlan = :idMetaPlan")
        public BpProyInvProducto obtenerPorIdLsDenominacionYMagnitudYIdProyMetaPlan(
                        @Param("idLsDenominacion") Long idLsDenominacion, @Param("magnitud") Long magnitud,
                        @Param("idMetaPlan") Long idProyMetaPlan);

        /**
         * Metodo que permite obtener un BpProyInvProducto por medio de la unicidad de
         * los campos de denominacion, maginitud y metaplan
         *
         * @param idLsDenominacion Long que representa el identificador del argumento de
         *                         lista simple de denominacion
         * @param idProyMetaPlan   Long que representa el identificador de la meta plan
         * @return un objeto de tipo BpProyInvProducto con la informacion
         *         correspondiente
         */
        @Query("SELECT pimp FROM BpProyInvProducto pimp WHERE pimp.idLsDenominacion.idArgumento = :idLsDenominacion AND pimp.idProyMetaPlan.idProyMetaPlan = :idMetaPlan")
        public BpProyInvProducto obtenerPorIdLsDenominacionYIdProyMetaPlan(
                        @Param("idLsDenominacion") Long idLsDenominacion, @Param("idMetaPlan") Long idProyMetaPlan);

        /**
         * Metodo que permite obtener todos los BpProyInvProducto correspondientes a un
         * proyecto de inversion especifico
         *
         * @param idProyInversion Long que representa el identificador del proyecto de
         *                        inversion
         * @return una lista de BpProyInvProducto con la informacion correspondiente
         */
        @Query("SELECT pimp FROM BpProyInvProducto pimp WHERE pimp.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion=:idProyInversion ORDER BY pimp.idLsDenominacion.resultado")
        public List<BpProyInvProducto> obtenerTodosProductoPorIdProyInversion(
                        @Param("idProyInversion") Long idProyInversion);

        /**
         * Metodo que permite obtener todos los BpProyInvProducto correspondientes a un
         * idLsDenominacion
         *
         * @param idLsDenominacion Long que representa el id de la lista simple de
         *                         denominacion de un producto
         * @param idProyInversion  Long que representa el id proy inversion a filtrar
         * @return una lista de BpProyInvProducto
         */
        @Query("SELECT pimp FROM BpProyInvProducto pimp WHERE pimp.idLsDenominacion.idArgumento = :idLsDenominacion " +
                        "AND pimp.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion")
        public List<BpProyInvProducto> obtenerTodosPorIdLsDenominacionYProyecto(
                        @Param("idLsDenominacion") Long idLsDenominacion,
                        @Param("idProyInversion") Long idProyInversion);

        /**
         * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
         * todos los BpProyInvProducto
         * correspondientes a un identificador Ls Denominacion
         *
         * @param idLsDenominacion Long que representa el id de la lista simple de
         *                         denominacion de un producto
         * @param idProyInversion  Long que representa el ID proy inversion a filtrar
         * @param idProducto       Long que representa el ID producto a descartar
         * @return un objeto de tipo GenericoDTO con la informacion correspondiente
         */
        @Query("SELECT pimp FROM BpProyInvProducto pimp WHERE pimp.idLsDenominacion.idArgumento = :idLsDenominacion " +
                        "AND pimp.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
                        "AND pimp.idProducto <> :idProducto")
        List<BpProyInvProducto> obtenerPorIdLsDenominacionYProyectoDiferenteIdProducto(
                        @Param("idLsDenominacion") Long idLsDenominacion,
                        @Param("idProyInversion") Long idProyInversion,
                        @Param("idProducto") Long idProducto);

        /**
         * Obtiene los productos por denominacion, metaplan y que sean diferentes al id
         * producto enviado
         *
         * @param idLsDenominacion ID denominación a filtrar
         * @param idProyMetaPlan   id meta plan a filtrar
         * @param idProducto       id producto a descartar
         * @return resultados obtenidos
         */
        @Query("SELECT pimp FROM BpProyInvProducto pimp WHERE pimp.idLsDenominacion.idArgumento = :idLsDenominacion " +
                        "AND pimp.idProyMetaPlan.idProyMetaPlan = :idMetaPlan AND pimp.idProducto <> :idProducto")
        List<BpProyInvProducto> obtenerPorIdLsDenominacionYIdProyMetaPlanDiferenteBPProducto(
                        @Param("idLsDenominacion") Long idLsDenominacion, @Param("idMetaPlan") Long idProyMetaPlan,
                        @Param("idProducto") Long idProducto);

        /**
         * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña
         * clasificacion
         *
         * @param idProyecto id proyecto a filtrar
         * @return true si tiene todas las tablas de Clasificacion diligenciadas
         */
        @Query("SELECT (CASE WHEN (count(c)>0) THEN true ELSE false END) FROM BpProyectoInversion c WHERE c.idProyInversion = :idProyecto "
                        +
                        "AND EXISTS(SELECT 1 FROM BpProyInvPolitica p WHERE p.idProyInversion.idProyInversion = :idProyecto) "
                        +
                        "AND (CASE WHEN c.aplicaPot = 0 OR EXISTS(SELECT 1 FROM BpProyInvObraPot pot WHERE pot.idProyInversion.idProyInversion = :idProyecto) THEN 1 "
                        +
                        "WHEN c.aplicaPmr = 0 OR EXISTS(SELECT 1 FROM BpProyInvPmr pmr WHERE pmr.idProyInversion.idProyInversion = :idProyecto) THEN 1 "
                        +
                        "ELSE 0 END) = 1")
        boolean pestaniaClasificacionDiligenciada(@Param("idProyecto") Long idProyecto);

        /**
         * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña clasificacion
         *
         * @param idProyecto id proyecto a filtrar
         * @return true si tiene todas las tablas de Clasificacion diligenciadas
         */
        @Query("SELECT (CASE WHEN (count(c)>0) THEN true ELSE false END) FROM BpProyectoInversion c WHERE c.idProyInversion = :idProyecto " +
                "AND c.antecedente IS NOT NULL AND c.situacion IS NOT NULL and c.cuantificacion IS NOT NULL")
        boolean pestaniaIdentificacionProblemaDiligenciada(@Param("idProyecto") Long idProyecto);

        /**
         * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña
         * Fuentes de financiación
         *
         * @param idProyecto id proyecto a filtrar
         * @return true si tiene todas las tablas de Fuentes de financiación
         *         diligenciadas
         */
        @Query("SELECT (CASE WHEN (count(c)>0) THEN true ELSE false END) FROM BpProyectoInversion c WHERE c.idProyInversion = :idProyecto "
                        +
                        "AND ((SELECT COUNT(t) FROM BpProyInvTipo t WHERE t.idProyInversion.idProyInversion = c.idProyInversion "
                        +
                        "AND t.idLsTipo.idArgumento = (SELECT r.valor.idArgumento FROM ReglaNegocioLs r WHERE r.llave = 'TIPO_PI_APP_PRIVADA')) > 0 OR "
                        +
                        "(SELECT COUNT(p) FROM BpProyInvFinancia p WHERE p.idProyInversion.idProyInversion = :idProyecto)>0) ")
        boolean pestaniaFuentesFinanciaDiligenciada(@Param("idProyecto") Long idProyecto);

        /**
         * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña
         * Componentes de Inversion y Flujo Financiero
         *
         * @param idProyecto id proyecto a filtrar
         * @return true si tiene todas las tablas de Componentes de Inversion y Flujo
         *         Financiero diligenciadas
         */
        @Query("SELECT (CASE WHEN (count(c)>0) THEN true ELSE false END) FROM BpProyectoInversion c WHERE c.idProyInversion = :idProyecto "
                        +
                        "AND ((SELECT COUNT(t) FROM BpProyInvTipo t WHERE t.idProyInversion.idProyInversion = c.idProyInversion "
                        +
                        "AND t.idLsTipo.idArgumento = (SELECT r.valor.idArgumento FROM ReglaNegocioLs r WHERE r.llave = 'TIPO_PI_APP_PRIVADA')) > 0 OR "
                        +
                        "(SELECT count(p) FROM BpProyInvComponente p WHERE p.idProyInversion.idProyInversion = :idProyecto) > 0"
                        +
                        "AND (CASE WHEN c.vigenciasFuturas = 0 OR EXISTS(SELECT 1 FROM BpProyInvPosterior pot WHERE pot.idProyInversion.idProyInversion = :idProyecto) THEN 1 "
                        +
                        "ELSE 0 END) = 1)")
        boolean pestaniaCompInversionFlujoDiligenciada(@Param("idProyecto") Long idProyecto);

        /**
         * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña
         * Poblacion Objetivo
         *
         * @param idProyecto id proyecto a filtrar
         * @return true si tiene todas las tablas de Poblacion Objetivo diligenciadas
         */
        @Query("SELECT (CASE WHEN (count(c)>0) THEN true ELSE false END) FROM BpProyectoInversion c WHERE c.idProyInversion = :idProyecto "
                        +
                        "AND EXISTS(SELECT 1 FROM BpProyInvPoblacion p WHERE p.idProyInversion.idProyInversion = :idProyecto)")
        boolean pestaniaPoblacionObjetivoDiligenciada(@Param("idProyecto") Long idProyecto);

        /**
         * Valida si el proyecto tiene diligenciadas las tablas asociadas a la Ubicacion
         * de la Inversion
         *
         * @param idProyecto id proyecto a filtrar
         * @return true si tiene todas las tablas de UI diligenciadas
         */
        @Query("SELECT (CASE WHEN (count(c)>0) THEN true ELSE false END) FROM BpProyectoInversion c WHERE c.idProyInversion = :idProyecto "
                        +
                        "AND EXISTS(SELECT 1 FROM GeoLimitTx p WHERE p.idProyInversion = :idProyecto)")
        boolean pestaniaUbicacionInversionoDiligenciada(@Param("idProyecto") Long idProyecto);

        /**
         * Valida si el proyecto tiene diligenciadas las tablas asociadas a Formulacion
         * y Estudio
         *
         * @param idProyecto id proyecto a filtrar
         * @return true si tiene todas las tablas de Formulacion y Estudio diligenciadas
         */
        @Query("SELECT (CASE WHEN (count(c)>0) THEN true ELSE false END) FROM BpProyectoInversion c WHERE c.idProyInversion = :idProyecto " +
                "AND EXISTS(SELECT 1 FROM BpProyInvFileFormula p WHERE p.idProyInversion = :idProyecto) " +
                "AND c.idLsEstado.idArgumento = (SELECT r.valor.idArgumento FROM ReglaNegocioLs r WHERE r.llave = 'BP_PROY_INV_ESTADO_REGISTRADO')")
        boolean pestaniaFormulacionEstudioDiligenciada(@Param("idProyecto") Long idProyecto);

        /**
         * Valida si el proyecto tiene diligenciadas las tablas asociadas a Viabilidad
         *
         * @param idProyecto id proyecto a filtrar
         * @return true si tiene todas las tablas de Viabilidad diligenciadas
         */
        // @Query("SELECT (CASE WHEN (count(c)>0) THEN true ELSE false END) FROM
        // BpProyectoInversion c WHERE c.idProyInversion = :idProyecto "
        // +
        // "AND EXISTS(SELECT 1 FROM BpProyInvFileResp p WHERE p.idProyInversion =
        // :idProyecto)")
        // @Query("SELECT (CASE WHEN ( " +
        // "COUNT(c) > 0 " +
        // ") THEN true ELSE false END) " +
        // "FROM BpProyectoInversion c " +
        // "WHERE c.idProyInversion = :idProyecto " +
        // "AND c.idLsEstado.idArgumento = (SELECT r.valor.idArgumento FROM
        // ReglaNegocioLs r WHERE r.llave IN ('BP_PROY_INV_ESTADO_INSCRITO',
        // 'BP_PROY_INV_ESTADO_REGISTRADO') ) "
        // +
        // "AND ((SELECT COUNT(p) FROM BpProyInvFinancia p WHERE p.idProyInversion =
        // :idProyecto) > 0) ")
        // boolean pestaniaViabilidadDiligenciada(@Param("idProyecto") Long idProyecto);
        @Query("SELECT (CASE WHEN COUNT(c) > 0 THEN true ELSE false END) " +
                "FROM BpProyectoInversion c " +
                "WHERE c.idProyInversion = :idProyecto " +
                "AND EXISTS (SELECT 1 FROM ReglaNegocioLs r WHERE c.idLsEstado.idArgumento = r.valor.idArgumento AND r.llave IN ('BP_PROY_INV_ESTADO_REGISTRADO')) " +
                "AND (SELECT COUNT(p) FROM BpProyInvFileResp p WHERE p.idProyInversion = :idProyecto) > 0")
        boolean pestaniaViabilidadDiligenciada(@Param("idProyecto") Long idProyecto);

        @Query("SELECT (CASE WHEN COUNT(p) > 0 THEN true ELSE false END) " +
                "FROM BpProyectoInversion p WHERE p.idProyInversion = :idProyecto " +
                "AND EXISTS (SELECT 1 FROM BpProyInvFileResp r WHERE r.idProyInversion.idProyInversion = p.idProyInversion " +
                "AND r.estadoCertificador = true)")
        boolean tieneCertificadoPot(@Param("idProyecto") Long idProyecto);
}
