package co.gov.sdp.spdd.core.pa.iservice.pareprogramacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaProgramaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Iterface que contiene la declaracion de metodos de registrar del servicio de
 * PA - reprogramacion
 *
 * @author eleal@sumset.com
 * @version 1.0 13/01/2020
 */
public interface IPAReprogramacionRegistrarService {

    /**
     * Metodo que permite el registro de un PaIndicadorAnualiza en la base de datos
     *
     * @param peticion dto de tipo PaIndicadorAnualizaDTO que contiene la informacion del PAIndicador
     * @return dto que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO guardarPaIndicadorAnualiza(PaIndicadorAnualizaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la copia de una PddMpIndicador a un PaIndicador
     *
     * @param peticion objeto de tipo PaIndicadorDTO que contiene la informacion a copiar
     * @return un dto que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO copiarPddMpIndicadorEntidadToPaIndicadorReprogramacion(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar el cronograma de una tarea
     *
     * @param peticion objeto de tipo PaCronogramaTareaDTO que contiene la informacion de la tarea o el cronograma
     * @return un dto de tipo PaCronogramaTarea que contiene la informacion con la que se guardo o un mensaje de fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PaCronogramaTareaDTO registrarCronogramaTarea(PaCronogramaTareaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar un PACronogramaPrograma
     *
     * @param peticion dto de tipo PaCronogramaProgramaDTO que contiene la informacion a registrar
     * @return un dto de tipo PaCronogramaPrograma que contiene la informacion registrada o un mensaje de fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PaCronogramaProgramaDTO registrarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion) throws SpddExceptions, JsonProcessingException;

}
