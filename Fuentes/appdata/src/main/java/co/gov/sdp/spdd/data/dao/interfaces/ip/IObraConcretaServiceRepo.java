package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddObraConcreta;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface que contiene la declaracion de metodos para ser implementados y por
 * consiguiente ser utilizados en el modulo de Obra Concreta
 * @author Juan David
 * @version 1.0 11/03/2020
 */
public interface IObraConcretaServiceRepo extends IOperacionesBasicasFacade<PddObraConcreta, Long> {

    /**
     * Metodo que permite buscar Obra Concreta Por Meta
     * @param id Long que contiene el id de la meta para filtrar la consulta
     * @return una lista con todos las obras concretas filtradas
     */
    List<PddObraConcreta> buscarPorMeta(Long id);

    /**
     * Metodo que permite validar Campos de la obra concreta
     * @param idMeta       Long que contiene el id de la meta para realizar la validacion
     * @param obraConcreta String que contiene la obra concreta para realizar la validacion
     * @return objeto de tipo PddObraConcreta que contiene los campos validados
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddObraConcreta validarCampos(Long idMeta, String obraConcreta) throws SpddExceptions;

    /**
     * Metodo que permite obtener Obra Por Id Pdd
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return List que contiene las obras filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddObraConcreta> obtenerObraPorIdPdd(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener las PddObraConcreta filtradas y paginadas
     *
     * @param pddObraConcretaDTO Objeto de tipo PddObraConcretaDTO que contiene la informacion paginado
     * @param inicio             Long que representa el inicio del paginado
     * @param limite             Integer que representa el final del paginado
     * @return un objeto de filtroDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PddObraConcretaDTO pddObraConcretaDTO, Long inicio, Integer limite) throws SpddExceptions;

}
