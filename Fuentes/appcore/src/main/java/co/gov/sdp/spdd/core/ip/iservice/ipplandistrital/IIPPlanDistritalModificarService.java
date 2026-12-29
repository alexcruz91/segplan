package co.gov.sdp.spdd.core.ip.iservice.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * Interface que contiene los metodos para modificar del Plan distrital de IP
 *
 * @author Jose Alvaro Rodriguez
 * @version 1.0 05/03/2020
 */
public interface IIPPlanDistritalModificarService {

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para modificar
     * un plan de desarrollo distrital
     *
     * @param peticion objeto de tipo PddDTO:RespuestaDTO que contiene la
     *                 informacion para modificar
     * @return un objeto de tipo PddDTO:RespuestaDTO con la informacion modificada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddDTO modificarPdd(PddDTO peticion) throws SpddExceptions, JsonProcessingException;


    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para modificar
     * un plan de desarrollo local
     *
     * @param peticion objeto de tipo PdlDTO:RespuestaDTO que contiene la
     *                 informacion para modificar
     * @return un objeto de tipo PdlDTO:RespuestaDTO con la informacion modificada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    PdlDTO modificarPdl(PdlDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un
     * PddNivelAtributo
     *
     * @param peticion objeto de tipo PddNivelAtributoDTO que contiene la
     *                 informacion a modificar
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion que se
     * modifico
     * @throws JsonProcessingException error
     * @throws SpddExceptions          error
     */
    PddNivelAtributoDTO modificarPddNivelAtributo(PddNivelAtributoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para modificar
     * una PdlNivelAtributo en BD
     *
     * @param peticion objeto de tipo PdlNivelAtributoDTO con la
     *                 informacion a modificar
     * @return un objeto de tipo PdlNivelAtributoDTO con la informacion modficada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    PdlNivelAtributoDTO modificarPdlNivelAtributo(PdlNivelAtributoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que modifica la meta producto
     *
     * @param peticion DTO con datos a modificar
     * @return DTO con datos modificados
     * @throws SpddExceptions          error error
     * @throws JsonProcessingException error error
     */
    PddMetaProductoDTO modificarMetaProducto(PddMetaProductoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo modificar entidad meta producto
     *
     * @param peticion datos a modificar
     * @return Indicador modificado
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    PddMpIndicadorEntidadDTO modificarMpEntidad(PddMpIndicadorEntidadDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar una PddRangoPonderacion en BD
     *
     * @param idPlanDesarrollo ID pdd a filtrar
     * @param descripcion      Descripcion a modificar
     * @param idRango          ID rango a modificar
     * @param rango            Rango a modificar
     * @param logo             Logo a modificar
     * @return un objeto de tipo PddRangoPonderacionDTO con la informacion guardada
     * @throws SpddExceptions error
     * @throws IOException    error
     */
    PddRangoPonderacionDTO modificarPddRangoPonderacion(Long idRango, MultipartFile logo, String rango,
                                                        String descripcion, Long idPlanDesarrollo) throws SpddExceptions, IOException;

    /**
     * Metodo que permite modificar Pdd Ajuste Concejo
     *
     * @param pddAjusteConsejoDTO objeto de tipo PddAjusteConcejoDTO que contiene la informacion a modificar
     * @return objeto de tipo PddAjusteConcejoDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddAjusteConcejoDTO modificarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar Entidad Y Anualizaciones Al PPI
     *
     * @param pddMpEntidadDTO objeto de tipo PddMpEntidadDTO que contiene la informacion a modificar
     * @return objeto de tipo PddMpEntidadDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMpEntidadDTO modificarEntidadYAnualizacionesAlPPI(PddMpEntidadDTO pddMpEntidadDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar Pdd Tema Transversal
     *
     * @param pddTemaTransversalDTO objeto de tipo PddTemaTransversalDTO que contiene la informacion a modificar
     * @return objeto de tipo PddTemaTransversalDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddTemaTransversalDTO modificarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar Pdd Subtema Transversal
     *
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO que contiene la informacion a modificar
     * @return objeto de tipo PddSubtemaTransversalDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddSubtemaTransversalDTO modificarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar Pdd Subtema Entidad
     *
     * @param pddSubtemaEntidadDTO objeto de tipo PddSubtemaEntidadDTO que contiene la informacion a modificar
     * @return objeto de tipo PddSubtemaEntidadDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddSubtemaEntidadDTO modificarPddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar Bloqueo Carga Pdd
     *
     * @param id Long que contiene el id a modificar
     * @return objeto de tipo PddDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddDTO modificarBloqueoCargaPdd(Long id) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite verificar si hay asociaciones a las vigencias del pdd.
     *
     * @param pdd DTO con los datos a filtrar
     * @return respuesta del filtro
     * @throws SpddExceptions error
     */
    PddDTO validarAsociacionesVigenciasPdd(PddDTO pdd) throws SpddExceptions;

    /**
     * Metodo que permitte la comunicación entre el appData y el appCore
     *
     * @param idPlanDesarrollo ID pdd a filtrar
     * @return respuesta de validacion
     * @throws SpddExceptions error
     */
    boolean validarAnualizacionesPdd(PddDTO idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para modificar
     * la relacion existente entre la meta resultado y el pdl por medio del
     * nivelAtributo de proyecto estrategico local
     *
     * @param peticion objeto de tipo PddMrPdlDTO que contiene la informacion a
     *                 modificar
     * @return un objeto de tipo PddMrPdlDTO con la iformacion modificada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    PddMrPdlDTO modificarPddMetaResultadoAPdl(PddMrPdlDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para hacer
     * el copie a plan de acción
     *
     * @param idPdd ID pdd a filtrar
     * @return objeto RespuestaDTO
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    RespuestaDTO copiaAPlanDeAccion(Long idPdd) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar un archivo de un indicador, se le agrega el
     * nombre
     *
     * @param pddIndicadorDTO dto con el id del indicador y el nombre del archivo
     * @return un objeto tipo PddIndicadorDTO con la información modificada
     * @throws SpddExceptions error error
     */
    PddIndicadorDTO modificarArchivoPddIndicador(PddIndicadorDTO pddIndicadorDTO) throws SpddExceptions;

    /**
     * permite cambiar la continuidad de un PddARmonizacionProy, si continua (1) o no continua (0)
     * y tambien agregar para ese mismo la justificación de lo anterior
     *
     * @param peticion DTO con datos a modificar
     * @return DTO con datos modificados
     * @throws SpddExceptions error
     */
    PddArmonizacionProyDTO modificarContinuidadYJustificacionPddArmonizacionProy(PddArmonizacionProyDTO peticion) throws SpddExceptions;

    /**
     * permite modificar un PddArmonizacionProy
     *
     * @param peticion DTO con datos a modificar
     * @return DTO con datos modificados
     * @throws SpddExceptions error
     */
    PddArmonizacionProyDTO modificarPddArmonizacionProy(PddArmonizacionProyDTO peticion) throws SpddExceptions;

    /**
     * permite abrir el proceso de armonizacion cambiando el estado a 1 en PddEntArmonizacion
     *
     * @param peticion DTO con datos a modificar
     * @return DTO con datos modificados
     * @throws SpddExceptions error
     */
    PddEntArmonizacionDTO abrirProcesoArmonizacionEntidad(PddEntArmonizacionDTO peticion) throws SpddExceptions;

    /**
     * permite cerrar el proceso de armonizacion cambiando el estado a 0 en PddEntArmonizacion
     *
     * @param peticion DTO con datos a modificar
     * @return DTO con datos modificados
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddEntArmonizacionDTO cerrarProcesoArmonizacionEntidad(PddEntArmonizacionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * permite finalizar el proceso de armonizacion, validando que todas las entidades asociadas el pdd saliente
     * tengan cerrado el proceos de armonizacion
     *
     * @param peticion DTO con datos a modificar
     * @return DTO con datos modificados
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddEntArmonizacionDTO finalizarProcesoArmonizacion(PddEntArmonizacionDTO peticion) throws SpddExceptions, JsonProcessingException;

}
