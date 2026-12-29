package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.bp.BpProyInvMetaPlan;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvMetaPlan que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author eleal@sumset.com
 * @version 1.0 28/05/2020
 */
public interface IBpProyInvMetaPlanServiceRepo extends IOperacionesBasicasFacade<BpProyInvMetaPlan, Long>, Serializable {

    /**
     * Metodo que permite la meta por objetivo especifico el identificador del proyecto de inversion pasado como parametro
     * @param idProyObjEspecif Long que representa el identificador del proyecto de inversion por el cual se va a filtra
     * @return una lista BpProyInvMetaPlan con la informacion correspondiente
     */
    List<BpProyInvMetaPlan> obtenerTodosPorIdProyObjEspecif(Long idProyObjEspecif);

    /**
     * Metodo que permite obtener un BpProyInvMetaPlan correspondiente a los identificadores del objetivo especifico y meta producto
     * @param idProyObjEspecif Long que representa el identificador del objetivo especifico
     * @param idMetaProducto   Long que representa el identificador del meta producto
     * @return objeto de tipo BpProyInvMetaPlan con la informacion correspondiente
     */
    BpProyInvMetaPlan obtenerPorIdProyObjEspecifYIdMetaProducto(Long idProyObjEspecif, Long idMetaProducto);


    /**
     * Metodo que permite la meta por id metaproducto
     * @param idMetaProductp Long que representa el identificador meta producto
     * @return una lista BpProyInvMetaPlan con la informacion correspondiente
     */
    List<BpProyInvMetaPlan> obtenerTodosPorIdMetaProducto(Long idMetaProductp);

    /**
     * Metodo que permite obtener todos los metaPlan relacionados a un proyecto de inversion
     * @param idProyInversion Long que representa el proyecto de inversion del cual se quieren obtener los meta plan
     * @return una lista de BpProyInvMetaPlan con la informacion correspondiente
     */
    List<BpProyInvMetaPlan> obtenerTodosPorIdProyInversion(Long idProyInversion);

    /**
     * Obtiene las asociaciones de MP y objetivo descartando la que se envia por parámetro
     *
     * @param idProyObjEspecif ID objetivo especifico a filtrar
     * @param idMetaProducto   ID MP a filtrar
     * @param idProyMetaPlan   ID relacion a descartar
     * @return resultados obtenidos
     */
    List<BpProyInvMetaPlan> consultarTodosBpProyInvMetaPlanPorIdProyObjEspecifYMP(Long idProyObjEspecif, Long idMetaProducto, Long idProyMetaPlan);
}
