package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaInconsistenciaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.IPaInconsistencia;
import co.gov.sdp.spdd.data.model.pa.IPaInconsistenciaSeg;
import co.gov.sdp.spdd.data.model.pa.PaInconsistencia;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Inconsistencias que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Daniel Trujillo
 * @version 1.0 18/08/2020
 */
public interface IPaInconsistenciaServiceRepo extends IOperacionesBasicasFacade<PaInconsistencia, Long>, Serializable {

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener la lista filtrada
     * @param paInconsistenciaDTO objeto DTO de tipo PaInconsistenciaDTO que contiene la informacion para filtrar
     * @param inicio              Long que indentifica el inicio del filtro
     * @param limite              Integer que indentifica el final o limite del filtro
     * @return un objeto FiltroDTO con los elementos filtrados
     * @throws SpddExceptions Excepcion general de Segplan
     */
    FiltroDTO obtenerPorFiltro(PaInconsistenciaDTO paInconsistenciaDTO, Long inicio, Integer limite)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaInconsistencia por idProyInversion y idLsEstadoInc
     * @param idProyInversion Long que representa el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idLsEstadoInc   Long que contiene el id ls del estado inc para filtrar la consulta
     * @param anio            Long que contiene el anio que  para filtrar la consulta
     * @param momentos        lista que contiene los momentos para filtrar la consulta
     * @return una lista de tipo PaInconsistencia que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaInconsistencia> obtenerTodosPaInconsistenciaPorIdProyInversionYDiferenteIdLsEstadoInc(Long idProyInversion,
                                                                                                 Long idLsEstadoInc, Long anio, List<Long> momentos) throws SpddExceptions;

    /**
     * Metodo que consulta las inconsistencias que van a cambiar en solicitud de cierre
     * @param idPlanDesarrollo Long que representa el ID plan de desarrollo
     * @param vigencia         Long que representa la vigencia a consultar
     * @param codigoEntidad    String que represneta el codigo entidad a consultar
     * @param idProyInversion  Long que representa el id proyecto inversion a consultar - cero si no hay filtro por proyecto
     * @param modulo           String que represneta el modulo a consultar
     * @param consecutivo      String que represneta el consecutivo a consultar
     * @param estadoActiva     Long que representa el estado de inconsistencia activa
     * @return una lista de IDs de inconsistencias que se van a actualizar
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarInconsistenciasAActualizar(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modulo, String consecutivo, Long estadoActiva) throws SpddExceptions;

    /**
     * Metodo que abre las inconsistencias que se cerraron a traves del funcionario de la SDP
     * @param idPlanDesarrollo      Long que representa el ID plan desarrollo a filtrar
     * @param codigoEntidad         tring que represneta el codigo de entidad a filtrar
     * @param vigenciaPlanificacion Long que representa la vigencia inconsistencia a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void restaurarInconsistenciasPorPDDYEntidad(Long idPlanDesarrollo, String codigoEntidad, Long vigenciaPlanificacion) throws SpddExceptions;

    /**
     * Realiza la consulta de las inconsistencias generadas en el procedimiento almacenado
     *
     * @param momento         Momento (fase de PA) donde se generó la inconsistencia
     * @param modulo          Modulo de PA filtrado
     * @param tipo            Tipo filtrado
     * @param idProyInversion Id proyecto inversion filtrado
     * @return Resultados obtenidos
     * @throws SpddExceptions Excepcion general segplan
     */
    List<IPaInconsistencia> consultarInconsistenciasPAGeneradas(
            Long momento, Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) throws SpddExceptions;

    /**
     * Realiza la consulta de las inconsistencias generadas en el procedimiento almacenado
     *
     * @param momento           Momento (fase de PA) donde se generó la inconsistencia
     * @param idPlanDesarrollo  Modulo de PA plan de desarrollo
     * @param vigencia          Modulo de PA vigencia
     * @param codigoEntidad     Modulo de PA codigo entidad
     * @param idProyInversion   Modulo de PA id Proyecto inversion
     * @param modUbicacion      Modulo de PA mod Ubicacion
     * @param modCronograma     Modulo de PA mod Cronograma
     * @param modIndicadores    Modulo de PA mod Indicadores
     * @param tipoIncosistencia Modulo de PA tipo Incosistencia
     * @param tipoAlerta        Modulo de PA tipoAlerta
     * @return                  retorno de datos
     * @throws SpddExceptions   Excepcion general segplan
     */
    List<IPaInconsistencia> consultarInconsistenciasHisPAGeneradas(Integer momento, Integer idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) throws SpddExceptions;

    /**
     *
     * @param idPlanDesarrollo
     * @param vigencia
     * @param codigoEntidad
     * @param idProyInversion
     * @param modulo
     * @param tipo
     * @return
     */
    List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoPAGeneradas(Integer idPlanDesarrollo, long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta);

    /**
     *
     * @param idPlanDesarrollo
     * @param vigencia
     * @param codigoEntidad
     * @param idProyInversion
     * @param modulo
     * @param tipo
     * @return
     */
    List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoHisPAGeneradas(Integer idPlanDesarrollo, long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta);
}
