package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPoObrInsHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Po ObrIns His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiPoObrInsHisServiceRepo extends IOperacionesBasicasFacade<PaActUbiPoObrInsHis, Long>, Serializable {

    /**
     * Metodo que permite obtener un PaActUbiPoObrInsHis por idProyectoInstrumento
     * @param idProyectoInstrumento Long que representa la identificacion del proyecto instrumento
     * @return un objeto de tipo PaActUbiPoObrInsHis que contiene la informacion filtrada
     */
    PaActUbiPoObrInsHis obtenerPorIdProyectoInstrumentoHis(Long idProyectoInstrumento);

    /**
     * Metodo que permite obtener un PaActUbiPoObrInsHis por idUbiObra
     * @param idUbiObra Long que representa la identificacion de la ubicacion de la obra
     * @return un objeto de tipo PaActUbiPoObrInsHis que contiene la informacion filtrada
     */
    PaActUbiPoObrInsHis obtenerPorIdUbiObraHis(Long idUbiObra);

    /**
     * Metodo que permite obtener todos los PaActUbiPoObrInsHis por idProyectoInstrumento
     * @param idProyectoInstrumento Long que representa la identificacion del proyecto instrumento
     * @return una lista de registros asociados al id del proyecto instrumento
     */
    List<PaActUbiPoObrInsHis> obtenerTodosPorIdProyectoInstrumentoHis(Long idProyectoInstrumento);

    /**
     * Metodo que permite realizar un filtrado para obtener todos los PaActUbiPoObrInsHis que cumplan las condiciones
     * @param paActUbiPotObraInstr objeto de tipo PaActUbiPotObraInstrDTO con las variables a filtrar
     * @param inicio               Long que indentifica el inicio del filtro
     * @param limite               Integer que indentifica el final o limite del filtro
     * @return un objeto tipo FiltroDTO con la informacion necesaria
     * @throws SpddExceptions SpddExceptions excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampoHis(PaActUbiPotObraInstrDTO paActUbiPotObraInstr, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaActUbiPoObrInsHis por idUbiObra y por idProyectoInstrumento
     * @param idUbiObra             Long que representa la identificacion de la ubicacion de la obra
     * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
     * @return un objeto tipo PaActUbiPoObrInsHis con la informacion requerida
     */
    PaActUbiPoObrInsHis obtenerPorIdUbiObraYidProyInstrumentoHis(Long idUbiObra, Long idProyectoInstrumento);

}
