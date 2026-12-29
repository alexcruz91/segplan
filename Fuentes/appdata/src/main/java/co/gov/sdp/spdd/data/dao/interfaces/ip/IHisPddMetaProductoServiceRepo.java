package co.gov.sdp.spdd.data.dao.interfaces.ip;

import co.gov.sdp.spdd.data.model.ip.HisPddMetaProducto;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;

public interface IHisPddMetaProductoServiceRepo extends IOperacionesBasicasFacade<HisPddMetaProducto, Long>, Serializable {

    /**
     * Método que permite actualizar la ponderación histórica del PDD
     *
     * @param idMetaProducto id del meta producto
     * @param ponderacion    nueva ponderación
     * @param anioVigente  año vigente
     */
    void actualizarPonderacionHisPddMetaProducto(Long idMetaProducto, Float ponderacion, String anioVigente);

    /**
     * Método que permite eliminar el registro histórica del meta producto
     *
     * @param idMetaProducto identificador del indicador del meta producto
     */
    void eliminarRegistrosHistoricos(Long idMetaProducto);


    /**
     * Metodo que permite llamar al proceso almacenado en BD que añade los registros históricos del indicador
     *
     * @param idMetaProducto Long con el id del nuevo indicador del meta producto
     * @param ponderacion    Float con la ponderación del nuevo registro
     * @param magnitud       Float con la magnitud del nuevo registro
     */
    void agregarRegistrosHistoricosMetaProducto(
            Long idMetaProducto, Float ponderacion, Float magnitud);


}