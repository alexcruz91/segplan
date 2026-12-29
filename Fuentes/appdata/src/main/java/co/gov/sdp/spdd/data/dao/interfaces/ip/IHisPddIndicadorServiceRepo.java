package co.gov.sdp.spdd.data.dao.interfaces.ip;

import co.gov.sdp.spdd.data.model.ip.HisPddIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;

public interface IHisPddIndicadorServiceRepo extends IOperacionesBasicasFacade<HisPddIndicador, Long>, Serializable {

    /**
     * Método que permite actualizar la ponderación histórica del PDD
     *
     * @param idIndicador id del indicador
     * @param ponderacion nueva ponderación
     * @param anioVigente anio vigente para modificar anios posteriores
     */
    void actualizarPonderacionHisPddIndicador(Long idIndicador, Float ponderacion, String anioVigente);

    /**
     * Método que permite eliminar el registro histórica de indicador meta producto
     *
     * @param idMetaProdInd identificador del indicador del meta producto
     */
    void eliminarRegistrosHistoricos(long idMetaProdInd);


    /**
     * Metodo que permite llamar al proceso almacenado en BD que añade los registros históricos del indicador
     *
     * @param idMetaProdInd Long con el id del nuevo indicador del meta producto
     * @param ponderacion   Float con la ponderación del nuevo registro
     */
    void agregarRegistrosHistoricosIndicadorMetaProducto(Long idMetaProdInd, Float ponderacion);

}
