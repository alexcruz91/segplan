package co.gov.sdp.spdd.core.bp.iservice.bpiniciativa;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

import java.text.ParseException;

/**
 * Interface que contiene los metodos y consultas para los IBP servicios
 *
 * @author Bryan Muñoz
 * @version 1.0 26/07/2022
 */
public interface IBPIniciativaConsultarService {

    /**
     * Método que obtiene todas las iniciativas ciudadanas
     *
     * @param peticion Filtros para obtener las iniciativas
     * @return GenericoDTO con lista de iniciativas
     * @throws SpddExceptions error SpddExceptions
     * @throws ParseException excepcion al convertir un tipo de dato fecha o numerico
     */
    GenericoDTO obtenerTodasLaIniciativasCiudadanas(BpIniciativaCiudadanaDTO peticion) throws SpddExceptions, ParseException;

    /**
     * Metodo que obtiene toda la información de una iniciativa
     *
     * @param idIniciativa ID de la iniciativa a consultar
     * @return Detalle de la iniciativa
     * @throws SpddExceptions error SpddExceptions
     */
    BpIniciativaCiudadanaDTO consultaDetallaIniciativaCiudadana(Long idIniciativa) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todas las relaciones filtradas por iniciativa ciudadana
     *
     * @param idIniciativa Long que representa el identificador de la iniciativa por la cual se quiere filtrar
     * @return una lista de BpProyInvIniciativa con la informacion correspondiente
     * @throws SpddExceptions error SpddExceptions
     */
    GenericoDTO consultarTodosBpProyInvIniciativaPorIdIniciativa(Long idIniciativa) throws SpddExceptions;

}
