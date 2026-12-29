package co.gov.sdp.spdd.data.dao.interfaces.ip;

import co.gov.sdp.spdd.data.model.ip.HisPddIndicadorEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;

public interface IHisPddIndicadorEntidadServiceRepo extends IOperacionesBasicasFacade<HisPddIndicadorEntidad, Long>, Serializable {

    /**
     * Método que permite actualizar la ponderación histórica del PDD
     *
     * @param magnitud      nueva ponderación
     * @param idMetaProdInd id del indicador de entidad
     * @param anioVigente   año vigente
     */
    void actualizarPonderacionHisPddIndicadorEntidad(Long idMetaProdInd, Float magnitud, String anioVigente);

    /**
     * Elimina el historico de indicador entidad por ID
     *
     * @param idMpIndEntidad ID registro a eliminar
     */
    void eliminarHistoricoIndicadorEntidad(Long idMpIndEntidad);

    /**
     * Agrega registro historico de indicador por entidad
     *
     * @param idMpIndEntidad ID indicador por entidad a agregar
     * @param magnitud       magnitud a agregar
     */
    void agregarRegistrosHistoricosIndicadorEntidad(Long idMpIndEntidad, Float magnitud);


}
