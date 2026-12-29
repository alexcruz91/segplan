package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvActividad que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 01/06/2020
 */
public interface IBpProyInvActividadServiceRepo extends IOperacionesBasicasFacade<BpProyInvActividad, Long>, Serializable {

    /**
     * Metodo que permite obtener todas los BpProyInvActividad por medio del identificador del producto
     * @param idProducto Long que representa el identificador del prouducto
     * @return una lista de BpProyInvActividad con la informacion correspondiente
     */
    public List<BpProyInvActividad> obtenerTodosPorIdProducto(Long idProducto);

    /**
     * Metodo que permite obtener un BpProyInvActividad por medio de la unicidad de los campos de consecutivo, proceso,
     * magnitud, identificador de la unidad de medidad e identificador del producto
     * @param consecutivo      Long que representa el consecutivo
     * @param proceso          String que representa el proceso
     * @param bigDecimal       Long que representa la magnitud
     * @param idLsUnidadMedida Long que representa el identificador de la unidad de medidad
     * @param idProducto       Long que representa el identificador del producto
     * @return un objeto de tipo BpProyInvActividad con la informacion correspondiente
     */
    public BpProyInvActividad obtenerPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(Long consecutivo, String proceso, BigDecimal bigDecimal, Long idLsUnidadMedida, Long idProducto);

    /**
     * Metodo de peticion que permite obtener todos las actividades de un proyecto de inversion
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @return una lista de BpProyInvActividad
     */
    public List<BpProyInvActividad> obtenerTodosPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite buscar u obtener una actividad por el proceso y la descripcion pero dentro de los registro
     * relacionados a un poryecto de inversion en especifico
     * @param proceso         String que representa el proceso por el cual se va a filtrar
     * @param descripcion     String que representa la descripcion por la cual se va a filtrar
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo BpProyInvActividad
     */
    public BpProyInvActividad obtenerPorProcesoYDescripcionDeProyectoInversion(String proceso, String descripcion, Long idProyInversion);

    /**
     * Metodo que permite obtener todas las actividades VIGENTES asociadas a un proyecto de inversión
     * @param idProyInversion id del proyecto
     * @param idLsEstadoVigente id estado vigente
     * @return lista de actividades VIGENTES asociadas
     */
    List<BpProyInvActividad> obtenerTodosPorIdProyInversionVigentes(Long idProyInversion, Long idLsEstadoVigente);

    /**
     * Metodo que permite obtener todas las actividades VIGENTES asociadas a un proyecto de inversión asociadas a PA
     * @param idProyInversion id del proyecto
     * @param idLsEstadoVigente id estado vigente
     * @return lista de actividades VIGENTES asociadas
     */
    List<BpProyInvActividad> consutarTodosBpProyInvActividadPorIdProyInversionVigentesAsociadasPA(Long idProyInversion, Long idLsEstadoVigente);

    /**
     * Consulta todas las actividades asociadas a la relacion entre objetivo especifico y meta plan
     *
     * @param idProyMetaPlan ID proy meta plan a filtrar
     * @return lista de actividades obtenidas
     */
    List<BpProyInvActividad> consutarTodosBpProyInvActividadPorIdProyMetaPlan(Long idProyMetaPlan);
}
