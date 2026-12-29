package co.gov.sdp.spdd.core.ip.iservice.ipplandistrital;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddArmonizacionProyDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMRIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrPdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddRangoPonderacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que contiene los metodos eliminar del Plan distrital de IP
 *
 * @author Jose Alvaro Rodriguez
 * @version 1.0 05/03/2020
 */
public interface IIPPlanDistritalEliminarService {

    /**
     * Metodo que elimina los meta resultados por id
     *
     * @param idMetaResultado id que permite eliminar el meta resultado
     * @return un dto con una respuesta de exito o fracaso
     * @throws SpddExceptions          error SpddExceptions
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddMetaResultadoDTO eliminarMetaResultado(Long idMetaResultado) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que elimina los meta resultados por id para los capitulos de formulacion
     *
     * @param idMetaResultado id que permite eliminar el meta resultado
     * @return un dto con una respuesta de exito o fracaso
     * @throws SpddExceptions          error SpddExceptions
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddMetaResultadoDTO eliminarMetaResultadoParaCapitulosFormulacion(Long idMetaResultado) throws SpddExceptions, JsonProcessingException;


    /**
     * Metodo que elimina un indicador meta resultado
     *
     * @param indMetaResultado id que permite eliminar el meta resultado
     * @return dto PddMRIndicadorDTO
     * @throws SpddExceptions          error SpddExceptions
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddMRIndicadorDTO eliminarIndicadorMetaResultado(Long indMetaResultado) throws SpddExceptions, JsonProcessingException;

    /**
     * @param idMetaProducto id meta producto
     * @return dto PddMetaProductoDTO
     * @throws SpddExceptions          error SpddExceptions
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddMetaProductoDTO eliminarMetaProducto(Long idMetaProducto) throws SpddExceptions, JsonProcessingException;

    /**
     * @param idMpIndicador id indicador meta producto
     * @return dto PddMpIndicadorDTO
     * @throws SpddExceptions          error SpddExceptions
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddMpIndicadorDTO eliminarMpIndicador(Long idMpIndicador) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar un PddNivelAtriguto
     *
     * @param idAtributo Long que representa el identificador PddNivelAtriguto que se quiere eliminar
     * @return dto  PddNivelAtributoDTO
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddNivelAtributoDTO eliminarPddNivelAtributo(Long idAtributo) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que elimina la entidad meta producto
     *
     * @param peticion DTO con id de la entidad a eliminar
     * @return retorna un dto con una respuesta exitosa o de fracaso
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddMpIndicadorEntidadDTO eliminarMpEntidad(PddMpIndicadorEntidadDTO peticion) throws SpddExceptions, JsonProcessingException;


    /**
     * Metodo que elimina la entidad Rango ponderacion
     *
     * @param idRango id de la entidad a eliminar
     * @return retorna un dto con una respuesta exitosa o de fracaso
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddRangoPonderacionDTO eliminarPddRangoPonderacion(Long idRango) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar Entidad Y Anualizaciones Al PPI
     *
     * @param peticion objeto de tipo PddMpEntidadDTO que contiene la informacion a eliminar
     * @return objeto de tipo PddMpEntidadDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions           excepcion general de Segplan
     * @throws IllegalArgumentException si el tipo de destino del atributo no es un tipo gestionado
     * @throws JsonProcessingException  excepción al momento de que se invalide el JSON enviado
     */
    PddMpEntidadDTO eliminarEntidadYAnualizacionesAlPPI(PddMpEntidadDTO peticion) throws SpddExceptions, IllegalArgumentException, JsonProcessingException;

    /**
     * Metodo que permite eliminar Pdd Tema Transversal
     *
     * @param idTema Long que contiene el id del tema a eliminar
     * @return objeto de tipo PddTemaTransversalDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddTemaTransversalDTO eliminarPddTemaTransversal(Long idTema) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar Pdd Subtema Transversal
     *
     * @param idSubtema Long que contiene el id del subtema a eliminar
     * @return objeto de tipo PddSubtemaTransversalDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddSubtemaTransversalDTO eliminarPddSubtemaTransversal(Long idSubtema) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar Pdd Subtema Entidad
     *
     * @param peticion objeto de tipo PddSubtemaEntidadDTO que contiene la informacion a eliminar
     * @return objeto de tipo PddSubtemaEntidadDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddSubtemaEntidadDTO eliminarPddSubtemaEntidad(PddSubtemaEntidadDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar un PdlNivelAtriguto
     *
     * @param idAtributo Long que representa el identificador PdlNivelAtriguto que
     *                   se quiere eliminar
     * @return dto PdlNivelAtributoDTO
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PdlNivelAtributoDTO eliminarPdlNivelAtributo(Long idAtributo) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para elimina la asociacion de la meta resultados por id
     * con el pdl (tener en cuenta que no elimina la meta resultado de la BD, se elimina la relacion entre la meta resultado y el proyecto
     * estrategico local del pdl)
     *
     * @param idPddMrPdl id que permite eliminar la relacion
     * @return un dto con la informacion correspondiente
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddMrPdlDTO eliminarAsociacionMetaResultadoAPdl(Long idPddMrPdl) throws SpddExceptions, JsonProcessingException;

    /**
     * permite eliminar un PddArmonizacionProyDTO
     *
     * @param peticion objeto PddArmonizacionProyDTO
     * @return dto PddArmonizacionProyDTO
     * @throws SpddExceptions          error SpddExceptions
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddArmonizacionProyDTO eliminarPddArmonizacionProy(PddArmonizacionProyDTO peticion) throws SpddExceptions, JsonProcessingException;

}
