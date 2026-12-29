package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx;
import co.gov.sdp.spdd.data.model.pa.PaAvanceRecursoProyPt;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Avance Recurso Proy Pt que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 10/08/2022
 */
public interface IPaAvanceRecursoProyPtServiceRepo extends IOperacionesBasicasFacade<PaAvanceRecursoProyPt, Long>, Serializable {

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPt por lista de IDs y los transforma a DTO
     * @param idGeoUbiPt Lista tipo Long de IDs a consultar
     * @return una lista de DTOs transformados
     */
    List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPt(List<Long> idGeoUbiPt);

}
