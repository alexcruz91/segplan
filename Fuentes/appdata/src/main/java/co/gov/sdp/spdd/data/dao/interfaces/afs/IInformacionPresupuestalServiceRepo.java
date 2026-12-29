package co.gov.sdp.spdd.data.dao.interfaces.afs;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Informacion Presupuestal
 *
 * @author Raul Londono Murillo
 * @version 1.0 14/01/2020
 */
public interface IInformacionPresupuestalServiceRepo extends IOperacionesBasicasFacade<InformacionPresupuestal, Long>, Serializable {

    /**
     * Metodo que permite obtener un EstadoServicio filtrado por campo inicio y limite
     *
     * @param informacionPresupuestalDTO objeto DTO de tipo InformacionPresupuestal que contiene la informacion solicitada.
     * @param inicio                     long que indica la pagina
     * @param limite                     Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo filtrarPorCampo con la informacion filtrada
     * @throws SpddExceptions Excepcion general de Segplan
     */
    public FiltroDTO filtrarPorCampo(InformacionPresupuestalDTO informacionPresupuestalDTO, Long inicio, Integer limite)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener la informacion del presupuesto por pdd
     *
     * @param id Long que sirve como filtro para la consulta
     * @return una lista que contiene el presupuesto del pdd filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<InformacionPresupuestal> obtenerInformacionPresupuestalPorPlanDesarrollo(Long id)
            throws SpddExceptions;

    /**
     * Metodo que permite la informacion del presupuesto por entidad
     *
     * @param id Long que sirve como filtro para la consulta
     * @return una lista que contiene el presupuesto del pdd filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<InformacionPresupuestal> obtenerInformacionPresupuestalPorEntidad(Long id) throws SpddExceptions;

    /**
     * Metodo que permite obtener el archivo de informacion
     *
     * @param idArchivo Long que sirve para filrar la consulta
     * @return un dto que contiene el archivo de informacion filtrado
     */
    public List<InformacionPresupuestal> obtenerPorArchivo(Long idArchivo);

    /**
     * Metodo que permite obtener una informacion presupuestal por medio de la combinacion de codigoEntidad (codigoDistrital), mes y año
     *
     * @param codigoEntidad String que represneta el codigo de la entidad o codigo distrital
     * @param mes           Long que representa el numero del mes
     * @param year          Long que represneta el año
     * @return un objeto de tipo InformacionPresupuestal con la informacion correspondiente
     */
    public InformacionPresupuestal obtenerPorCodigoEntidadYMesYYear(String codigoEntidad, Long mes, Long year);

    /**
     * Metodo que permite obtener una informacion presupuestal por medio de la combinacion de codigoProyecto, mes y año
     *
     * @param codigoProyecto Long que represneta el codigo del proyecto
     * @param mes            Long que representa el numero del mes
     * @param year           Long que represneta el año
     * @return un objeto de tipo InformacionPresupuestal con la informacion correspondiente
     */
    public InformacionPresupuestal obtenerPorCodigoProyectoEntidadYMesYYear(Long codigoProyecto, Long mes, Long year);

    /**
     * Metodo que permite validar la unicidad de una info presupuestal
     *
     * @param idPlanDesarrollo Long que representa el identifador del plan de desarrollo distrital
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param codigoProyecto   Long que representa el codigo del proyecto
     * @param codigoInterno    Long que representa el codigo interno
     * @param unidadEjecutora  String que representa el unidad ejecutura
     * @param mes              Long que representa el mes del año
     * @param year             Long que representa el año
     * @return un objeto de informacion presupuestal con la informacion correspondiente
     */
    public InformacionPresupuestal validarUnicidad(Long idPlanDesarrollo, String codigoEntidad, Long codigoProyecto, Long codigoInterno, String unidadEjecutora, Long mes, Long year);

    /**
     * Metodo que permite validar la unicidad de una info presupuestal para el registra por pantalla, esto debido a que la unidad ejecutora por pantalla
     * siempre sera null
     *
     * @param idPlanDesarrollo Long que representa el identifador del plan de desarrollo distrital
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param codigoProyecto   Long que representa el codigo del proyecto
     * @param codigoInterno    Long que representa el codigo interno
     * @param mes              Long que representa el mes del año
     * @param year             Long que representa el año
     * @return un objeto de informacion presupuestal con la informacion correspondiente
     */
    public InformacionPresupuestal validarUnicidadParaRegistrosPorPantalla(
            Long idPlanDesarrollo, String codigoEntidad, Long codigoProyecto, Long codigoInterno, Long mes, Long year);

    /**
     * Método que permite obtener la información presupuestas asociada a un BpProyectoInversion
     *
     * @param idProyectoInversion Long que representa el codigo del proyecto al cual esta relacionado la informacion presupuestal
     * @return una lista de informacion presupuestal
     * @throws SpddExceptions Excepcion general de Segplan
     */
    public List<InformacionPresupuestal> obtenerTodosInformacionPresupuestasPorCodigoBpProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros en donde el "InformacionPresupuestal.codigoProyecto" no sea null,
     * y filtrado por InformacionPresupuestal.codigoDistrital y InformacionPresupuestal.idPlanDesarrollo
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identifador del plan de desarrollo distrital
     * @return una lista de informacion presupuestal
     * @throws SpddExceptions Excepcion general de Segplan
     */
    public List<InformacionPresupuestal> obtenerTodosPorCodigoDistritalIdPlanDesarrolloYCodigoProyectoNoNull(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que guarda la lista de infomación presupuestal
     *
     * @param informacionPresupuestal informacionPresupuestal con datos a guardar
     */
    public void guardarInfoPresupuestal(InformacionPresupuestal informacionPresupuestal);

    /**
     * Metodo que ejecuta un procedimiento almacenado de forma dinamica
     *
     * @param informacionPresupuestal objeto que contiene la información a insertar
     * @param entidadesErrores        String de entidades con errores
     */
    public void adicionarInformacionPresupuestalSdh(InformacionPresupuestal informacionPresupuestal, StringBuilder entidadesErrores);

}
