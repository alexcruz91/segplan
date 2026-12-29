package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioAnual;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarAnualSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Etario Anual Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 30/12/2022
 */
public interface IPaActUbiEtarAnualSegServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiEtarAnualSeg, Long>, Serializable {

    /**
     * Método que consulta la anualización relacionada al grupo etario por vigencia y versión de seguimiento
     *
     * @param idUbiEtario ID grupo etario a filtrar
     * @param version     ID version seguimiento a filtrar
     * @param vigencia    Vigencia a filtrar
     * @return Registro encontrado
     * @throws SpddExceptions excepción general
     */
    PaActUbiEtarAnualSeg obtenerAnualizacionPoblacionPorUbiEtarioVersionVigencia(Long idUbiEtario, Long version, Long vigencia) throws SpddExceptions;

}
