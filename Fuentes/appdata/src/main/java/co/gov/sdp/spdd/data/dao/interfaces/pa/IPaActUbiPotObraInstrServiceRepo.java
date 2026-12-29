package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.*;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiPotObraInstr;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Pot Obra Instr que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/2020
 */
public interface IPaActUbiPotObraInstrServiceRepo extends IOperacionesBasicasFacade<PaActUbiPotObraInstr, Long>, Serializable {

    /**
     * Metodo que permite obtener un PaActUbiPotObraInstr por idProyectoInstrumento
     * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
     * @return un objeto de tipo PaActUbiPotObraInstr que contiene la informacion filtrada
     */
    PaActUbiPotObraInstr obtenerPorIdProyectoInstrumento(Long idProyectoInstrumento);

    /**
     * Metodo que permite obtener un PaActUbiPotObraInstr por idUbiObra
     * @param idUbiObra Long que representa el identificador de la ubicacion de la obra
     * @return un objeto de tipo PaActUbiPotObraInstr que contiene la informacion filtrada
     */
    PaActUbiPotObraInstr obtenerPorIdUbiObra(Long idUbiObra);

    /**
     * Metodo que permite obtener todos los PaActUbiPotObraInstr por idProyectoInstrumento
     * @param idProyectoInstrumento Long que representa la identificacion del proyecto instrumento
     * @return una lista de registro asociado al id del proyecto instrumento
     */
    List<PaActUbiPotObraInstr> obtenerTodosPorIdProyectoInstrumento(Long idProyectoInstrumento);

    /**
     * Metodo que permite realizar un filtrado para obtener todos los PaActUbiPotObraInstr que cumplan las condiciones
     * @param paActUbiPotObraInstr objeto DTO de tipo PaActUbiPotObraInstrDTO que contiene la informacion para filtrar
     * @param inicio               Long que representa la pagina de inicio para el paginado
     * @param limite               Integer que representa el liminte de registros para el paginado
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PaActUbiPotObraInstrDTO paActUbiPotObraInstr, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaActUbiPotObraInstr por idUbiObra y por idProyectoInstrumento
     * @param idUbiObra             Long que representa la identificacion de la ubicacion de la obra
     * @param idProyectoInstrumento Long que representa la identificador del proyecto instrumento
     * @return un objeto de tipo PaActUbiPotObraInstr con la informacion requerida
     */
    PaActUbiPotObraInstr obtenerPorIdUbiObraYidProyInstrumento(Long idUbiObra, Long idProyectoInstrumento);

}
