package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMeta;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a una Meta de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
public interface IPddMetaServiceRepo extends IOperacionesBasicasFacade<PddMeta, Long>, Serializable {

    /**
     * Metodo que permite consultar Metas Compromiso Estrategico
     * @param idEspecifico Long quee contiene el id especifico para filtrar la consulta
     * @return lista que contiene las metas de compromiso estrategico filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMeta> consultarMetasCompromistoEstrategico(Long idEspecifico) throws SpddExceptions;


    /**
     * Metodo que permite validar Meta, Tipo Y Especifico
     * @param meta       String que contiene la meta a validar
     * @param especifico long que contiene el especifico a validar
     * @param tipo       Long que contiene el tipo a validar
     * @return Un objeto de tipo pdd meta que contiene la validacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMeta validarMetaTipoYEspecifico(String meta, Long especifico, Long tipo) throws SpddExceptions;


    /**
     * Metodo que permite eliminar Todas Las Metas De Compromisos
     * @param idCompromiso Long que contiene el id compromiso para filtrar la eliminacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodasLasMetasDeCompromisos(Long idCompromiso) throws SpddExceptions;

    /**
     * Metodo que permite obtener las PddMeta filtradas y paginadas
     * @param pddMetaDTO Objeto de tipo PddMEtaDTO que contiene la informacion paginado
     * @param inicio     Long que representa el inicio del paginado
     * @param limite     Integer que representa el final del paginado
     * @return un objeto de filtroDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PddMetaDTO pddMetaDTO, Long inicio, Integer limite) throws SpddExceptions;

}
