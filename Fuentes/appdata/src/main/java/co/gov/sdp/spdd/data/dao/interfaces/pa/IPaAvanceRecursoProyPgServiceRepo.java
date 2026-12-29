package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx;
import co.gov.sdp.spdd.data.model.pa.PaAvanceRecursoProyPg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Avance Recurso Proy Pg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 10/08/2022
 */
public interface IPaAvanceRecursoProyPgServiceRepo extends IOperacionesBasicasFacade<PaAvanceRecursoProyPg, Long>, Serializable {

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPg por lista de IDs y los transforma a DTO
     * @param idGeoUbiPg Lista tipo Long de IDs a consultar
     * @return una Lista de DTOs transformados
     */
    List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPg(List<Long> idGeoUbiPg);

}
