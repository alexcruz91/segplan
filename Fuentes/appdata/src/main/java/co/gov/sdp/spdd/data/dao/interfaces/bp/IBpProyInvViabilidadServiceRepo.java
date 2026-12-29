package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.bp.BpProyInvViabilidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvViabilidad que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 21/07/2020
 */
public interface IBpProyInvViabilidadServiceRepo extends IOperacionesBasicasFacade<BpProyInvViabilidad, Long>, Serializable {

    /**
     * Metodo que permite obtener la BpProyInvViabilidad por el identificador del proyecto de inversion
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvViabilidad
     */
    BpProyInvViabilidad obtenerPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite obtener la BpProyInvViabilidad por el identificador del proyecto de inversion realizada
     * por una cabeza de sector
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvViabilidad
     */
    BpProyInvViabilidad obtenerPorIdProyInversionCabeza(Long idProyInversion);

}
