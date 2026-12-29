package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PotProyectoInstrumento;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado al Pot Proyecto Instrumento que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IPotProyectoInstrumentoServiceRepo extends IOperacionesBasicasFacade<PotProyectoInstrumento, Long>, Serializable {

    /**
     * Metodo que permite filtrar por algun campo en especifico de Pdd
     * @param potProyectoInstrumentoDTO objeto de tipo PotProyectoInstrumentoDTO que contiene la informacion para filtrar.
     * @param inicio                    long que indica la pagina
     * @param limite                    Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions Excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite buscar Por Id Ls Pot Obra y Id Ls Pot Instrumento
     * @param idPotInstrumento Long que representa el identificador del potInstrumento a consultar
     * @param idPotProyecto    Long que representa el identificador del potProyecto para filtrar la consulta
     * @return objeto de tipo PotProyectoInstrumento que contiene la informacion filtrada
     * @throws SpddExceptions Excepcion general de Segplan
     */
    PotProyectoInstrumento buscarPorIdLsPotObraAndIdLsPotInstrumento(Long idPotInstrumento, Long idPotProyecto) throws SpddExceptions;

}
