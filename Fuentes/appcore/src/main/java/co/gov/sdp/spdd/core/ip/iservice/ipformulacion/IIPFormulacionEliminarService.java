package co.gov.sdp.spdd.core.ip.iservice.ipformulacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los servicios y metodos para la eliminacion de Formulacion
 *
 * @author Alexander Leal
 * @version 1.0 28/02/2020
 */
public interface IIPFormulacionEliminarService {

    /**
     * Elimina la meta PDD
     *
     * @param id id a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddMetaDTO eliminarPddMeta(Long id) throws SpddExceptions, JsonProcessingException;

    /**
     * elimina una obra concreta
     *
     * @param id id a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddObraConcretaDTO eliminarPddObraConcreta(Long id) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar un
     * pddCompromisoEspecifico por medio de su identificador
     *
     * @param idPddCompromisoEspecifico Long que representa el identificador del
     *                                  pddCompromisoEspecifico que se desea
     *                                  eliminar
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion
     * correspondiente de exito o fallo en la eliminacion
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddCompromisoEspecificoDTO eliminarPddCompromisoEspecifico(Long idPddCompromisoEspecifico)
            throws SpddExceptions, JsonProcessingException;

    /**
     * elimina un PRB poblacion
     *
     * @param idPoblacion id a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddPrbPoblacionDTO eliminarPrbPoblacion(Long idPoblacion) throws SpddExceptions, JsonProcessingException;

    /**
     * Elimina un PRB Indicador
     *
     * @param idProbInd id a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddPrbIndicadorDTO eliminarPrbIndicador(Long idProbInd) throws SpddExceptions, JsonProcessingException;

    /**
     * Elimina un MP Entidad
     *
     * @param idMpEntidad id a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddMpEntidadDTO eliminarPddMpEntidad(Long idMpEntidad) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar un techoHacienda de un plan de desarrollo
     *
     * @param peticion DTO con datos a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddTechoHaciendaDTO eliminarPddTechoHacienda(PddTechoHaciendaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar Pdd Mp Entidad Pot
     *
     * @param pddMpEntidadPot long que contiene el id para filtrar la eliminacion
     * @return un objeto de tipo PddMpEntidadPotDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMpEntidadPotDTO eliminarPddMpEntidadPot(Long pddMpEntidadPot) throws SpddExceptions, JsonProcessingException;

    /**
     * metodo que permite eliminar Pdd Mp Entidad Anualizar
     *
     * @param idPddMpEntidadAnualizar long que contiene el identificador para filtrar la eliminacion
     * @return objeto de tipo PddMpEntidadAnualizarDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMpEntidadAnualizarDTO eliminarPddMpEntidadAnualizar(Long idPddMpEntidadAnualizar) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar datos de las tablas ppi cuando se elimina una mpEntidad
     *
     * @param peticion pddMpentidadAnualizar con los datos que se van a modificar
     * @throws SpddExceptions excepcion general
     */
    void eliminarDatosTablasPPi(PddMpEntidadAnualizarDTO peticion) throws SpddExceptions;

}
