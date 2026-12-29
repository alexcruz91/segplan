package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface de service repo que esta relacionado al Reports Component que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 30/09/2020
 */
public interface IReportsComponentServiceRepo {

    /**
     * Metodo que permite obtener la estructura con niveles del POT para poder mandejar los datos a nivel de reporte
     * @param id long que contiene el id para filtrar la consulta
     * @return una lista con el registro encontrado
     */
    List<Object[]> estructuraNivelPOT(Long id);

    /**
     * Metodo que permite obtener los recursos de un pdd por nivel
     * @param idPdd   Long que contiene el para id del plan de desarrollo filtrar la consulta
     * @param version String que contiene la version para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Object[]> obtenerPddRecursosNivel(Long idPdd, String version) throws SpddExceptions;

    /**
     * Metodo que permite obtener los recursos de un pdd por nivel con versiones cerradas
     * @param idPdd   Long que contiene el para id del plan de desarrollo filtrar la consulta
     * @param version String que contiene la version para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     */
    List<Object[]> obtenerPddRecursosNivelHis(Long idPdd, String version);

    /**
     * Metodo que permite obtener los recursos de un pdd por sector
     * @param idPdd       Long que contiene el para id del plan de desarrollo filtrar la consulta
     * @param versionFnal String que contiene la version final para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     */
    List<Object[]> obtenerPddRecursosSector(Long idPdd, String versionFnal);

    /**
     * Metodo que permite obtener los recursos de un pdd por sector con una version cerrada
     * @param idPdd       Long que contiene el para id del plan de desarrollo filtrar la consulta
     * @param versionFnal String que contiene la version final para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     */
    List<Object[]> obtenerPddRecursosSectorHis(Long idPdd, String versionFnal);

    /**
     * Metodo que permite obtener los niveles de un pdd
     * @param programaGobierno String que contiene el programa Gobierno para filtrar la consulta
     * @param idAtributo       Long que contiene el id del Atributo para filtrar la consulta
     * @param codigoNivel      Long que contiene el codigo de Nivel para filtrar la consulta
     * @param versionFinal     String que contiene la version Final para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     */
    List<Object[]> obtenerPddNiveles(String programaGobierno, Long idAtributo, Long codigoNivel, String versionFinal);

    /**
     * Metodo que permite obtener las metas resultados de ultimo nivel de un pdd
     * @param idProyectoEstrategico Long que contiene el id para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     */
    List<Object[]> obtenerMetaResultadoPorProyectoEstrategico(Long idProyectoEstrategico);

    /**
     * Método que trae toda la info que se utiliza en el método de etructura pdd- estructura pot
     * @param idPot Long que contiene el identificador del port a consultar
     * @return una lista con la informacion obtenida
     */
    List<Object[]> obtenerInfoEstructuraPddEstructuraPot(Long idPot);

    /**
     * Metodo que permite obtener los niveles de un pdd con una version cerrada
     * @param programaGobierno String que contiene el programa Gobierno para filtrar la consulta
     * @param idAtributo       Long que contiene el id del Atributo para filtrar la consulta
     * @param codigoNivel      Long que contiene el codigo de Nivel para filtrar la consulta
     * @param versionFinal     String que contiene la version Final para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     */
    List<Object[]> obtenerPddNivelesHis(String programaGobierno, Long idAtributo, Long codigoNivel, String versionFinal);

    /**
     * Metodo que permite obtener los meta resultados de ultimo nivel de un pdd con una version cerrada
     * @param idProyectoEstrategico Long que contiene el id para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     */
    List<Object[]> obtenerMetaResultadoPorProyectoEstrategicoHis(Long idProyectoEstrategico);

    /**
     * Metodo que permite obtener la estructura de los niveles del pdl por el identificador del pdl
     * @param idPlanLocal Long que representa el identificador del plan local para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     */
    List<Object[]> obtenerEstructuraNivelesPDLPorIdPDL(Long idPlanLocal);

    /**
     * Metodo que permite obtener la estructura desde el meta resultado hasta entidad por id proyecto estrategico local
     * @param idProyectoEstrategicoLocal Long que representa el identificador del plan local para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     */
    List<Object[]> obtenerEstructuraMRAEntidadPorIdProyectoEstrategicoLocal(Long idProyectoEstrategicoLocal);

    /**
     * Metodo que permite obtener la estructura de un pdd mediante un procedimiento almacenado
     * @param idPdd      Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param codNivel   Long que contiene el codigo del Nivel  para filtrar la consulta
     * @param idAtributo Long que contiene el id del Atributo para filtrar la consulta
     * @return una lista de objetos que contiene la inforacion filtrada
     */
    List<Object[]> obtenerEstructuraPDDSectorEntidad(Long idPdd, Long codNivel, Long idAtributo);

    /**
     * Metodo que permite obtener los idAtributo de los niveles padre con codigo de nivel 1,por medio de los filtros de programaGobierno,
     * version, codNivel y idAtributo para ser utilizados en la query que me obtiene la estructura de los niveles del pdd
     * @param programaGobierno String que contiene el programa Gobierno para filtrar la consulta
     * @param idAtributo       Long que contiene el id del Atributo para filtrar la consulta
     * @param codigoNivel      Long que contiene el codigo de Nivel para filtrar la consulta
     * @param versionFinal     String que contiene la version Final para filtrar la consulta
     * @return una lista de objetos q ue contiene la inforacion filtrada
     */
    List<Object[]> obtenerPddEstructuraNiveles(String programaGobierno, Long idAtributo, Long codigoNivel, String versionFinal);
}
