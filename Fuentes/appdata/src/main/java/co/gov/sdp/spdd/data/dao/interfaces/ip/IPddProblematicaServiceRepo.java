package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddProblematica;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a una Problematica de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Juan David
 * @version 1.0 19/03/2020
 */
public interface IPddProblematicaServiceRepo extends IOperacionesBasicasFacade<PddProblematica, Long>, Serializable {

    /**
     * Metodo que permite filtrar Por Campo
     * @param argumento objeto de tipo PddProblematicaDTO que contiene el campo para filtrar la informacion
     * @return un objeto de tipo FiltroDTO que contien la informacion filtrada por el campo especifico
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PddProblematicaDTO argumento) throws SpddExceptions;

    /**
     * Metodo que permite validar Llave De Negocio
     * @param idCompromiso Long que representa el identificador del pdd Compromiso por el cual se piensa buscar o filtrar
     * @param problematica String que contiene la problematica necesaria para realizar la consulta
     * @return un objeto de tipo PddProblematica que contiene la validacion de la llave de negocios
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddProblematica validarLlaveDeNegocio(Long idCompromiso, String problematica) throws SpddExceptions;

    /**
     * Metodo que permite consultar Por Id Compromiso
     * @param idCompromiso Long que representa el identificador del pdd Compromiso por el cual se piensa buscar o filtrar
     * @return una lista de PddProblematica con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddProblematica> consultarPorIdCompromiso(Long idCompromiso) throws SpddExceptions;
}
