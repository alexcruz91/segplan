package co.gov.sdp.spdd.data.irepositorio.bp;

import co.gov.sdp.spdd.data.model.bp.BpProyInvAporte;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Aporte de la BD
 *
 * @author Bryan Munoz
 * @version 1.0 20/04/20
 */
@Transactional
@Repository
public interface IBpProyInvAporteRepo extends CrudRepository<BpProyInvAporte, Long> {

    /**
     * Metodo que permite obtener un BpProyInvAporte por el indentificador del aporte y el identificador del proyecto
     *
     * @param idAporte        Long que representa el identificador del aporte
     * @param idProyInversion Long que representa el identificador del proyecto
     * @return un objeto de tipo BpProyInvAporte con la informacion correspondiente
     */
    @Query("SELECT pia FROM BpProyInvAporte pia WHERE pia.idAporte.idAporte=:aporte AND pia.idProyInversion.idProyInversion=:proyecto")
    public BpProyInvAporte obtenerPorIdAporteYIdProyInversion(@Param("aporte") Long idAporte, @Param("proyecto") Long idProyInversion);

    /**
     * Metodo que permite obtener todos BpProyInvAporte por el identificador del proyecto de inversion y paginados.
     * Tener en cuenta que los aportes ciudadanos consultados son los aportes que no fueron cargados por archivos
     *
     * @param idProyInversion Long que representa el identificador del proyecto
     * @param paginador       Objeto de tipo pageable que contiene la informacion para paginar
     * @return un objeto de tipo BpProyInvAporte con la informacion correspondiente
     */
    @Query("SELECT pia FROM BpProyInvAporte pia WHERE pia.idProyInversion.idProyInversion=:proyecto " +
            "AND pia.idAporte.idArchivo.idArchivo = -1 ORDER BY pia.idAporte.consecutivo ASC")
    public Page<BpProyInvAporte> obtenerTodosPorIdProyInversionPaginado(@Param("proyecto") Long idProyInversion, Pageable paginador);

    /**
     * Metodo que permite eliminar todos los Aportes Ciudadanos que hayan sido cargados desde un archivo plano y que esten
     * relacionados con el proyecto de inversion pasado como parametro.
     * Es decir los registros en la tabla intermedia BpProyInvAporte
     *
     * @param idProyInversion Long que represente el identificado del proyecto al cual se le eliminaran todos lo apotes
     *                        ciudadanos cargados desde un archivo que esten relacionados.
     * @return Lista de resultados obtenidos
     */
    @Query("SELECT pia FROM BpProyInvAporte pia WHERE pia.idProyInversion.idProyInversion=:proyecto AND pia.idAporte.idArchivo <>  -1")
    public List<BpProyInvAporte> obtenerTodosCargadoArchivoPorIdProyInversion(@Param("proyecto") Long idProyInversion);

    /**
     * Metodo que permite obtener todos los BpProyInvAportes relacionados a un proyecto de inversion sin importar si son aportes
     * cargados por archivo plano o por pantalla.
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BpProyInvAporte
     */
    @Query("SELECT pia FROM BpProyInvAporte pia WHERE pia.idProyInversion.idProyInversion=:proyecto")
    public List<BpProyInvAporte> obtenerTodosDeArvhivosYPantallaPorIdProyInversion(@Param("proyecto") Long idProyInversion);
}
