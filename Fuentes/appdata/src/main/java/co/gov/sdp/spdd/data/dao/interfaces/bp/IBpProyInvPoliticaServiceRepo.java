package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoliticaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPolitica;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvPolitica que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 10/06/2020
 */
public interface IBpProyInvPoliticaServiceRepo extends IOperacionesBasicasFacade<BpProyInvPolitica, Long>, Serializable {

    /**
     * Metodo que permite obtener todas las relaciones entre proyecto de inversion y politica publica filtrados por sus campos
     * @param bpProyInvPoliticaDTO objeto DTO de tipo BpProyInvPoliticaDTO que contiene la informacion para filtrar
     * @param inicio               Long que representa la pagina de inicio para el paginado
     * @param limite               Integer que representa el liminte de registros para el paginado
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO obtenerTodosFiltrado(BpProyInvPoliticaDTO bpProyInvPoliticaDTO, Long inicio, Integer limite);

    /**
     * Metodo que permite obtener un BpProyInvPolitica por medio de la llave de unicidad entre el identificador de la politica
     * y el identificador del proyecto de inversion
     * @param idPolPub        Long que representa el identificador de la politica publica porl a que se va filtrar
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @return Un objeto de tipo BpProyInvPolitica que contiene la informacion correspondiente
     */
    BpProyInvPolitica obtenerPorIdPolPubYIdProyInversion(Long idPolPub, Long idProyInversion);

    /**
     * Método que obtiene las politicas publicas de BP asociadas a un proyecto de inversion
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @return una lista de tipo BpProyInvPolitica con los resultados obtenidos
     */
    List<BpProyInvPolitica> obtenerPorIdProyectoInversion(Long idProyInversion);

    /**
     * Metodo que obtiene las politicas en BP por proyecto y que no estén asociadas a la ubicación enviada
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idPaUbicacion   Long que representa el identificador del PaUbicacion por el cual se va filtrar
     * @return una lista de tipo BpProyInvPolitica con los resultados obtenidos
     */
    List<BpProyInvPolitica> obtenerPorProyectoNotInUbicacion(Long idProyInversion, Long idPaUbicacion);
}
