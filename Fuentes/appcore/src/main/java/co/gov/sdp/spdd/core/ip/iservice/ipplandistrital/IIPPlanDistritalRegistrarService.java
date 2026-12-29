package co.gov.sdp.spdd.core.ip.iservice.ipplandistrital;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddAjusteConcejoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddArmonizacionProyDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMRIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoSegDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoSegDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrIndicadorSegDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrPdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProyectoSgrAvanceDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddRangoPonderacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que contiene los metodos para registrar del Plan distrital de IP
 *
 * @author Jose Alvaro Rodriguez
 * @version 1.0 05/03/2020
 */
public interface IIPPlanDistritalRegistrarService {

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para registrar
     * un plan de desarrollo distrital
     *
     * @param peticion objeto de tipo PddDTO:RespuestaDTO que contiene la
     *                 informacion para registrar o guardar
     * @return un objeto de tipo PddDTO:RespuestaDTO con la informacion registrada o
     * guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddDTO registrarPdd(PddDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre app core y appdata para registra y
     * modificar un nivel de plan de desarrollo distrital (PddNivel)
     *
     * @param peticion peticion objeto de tipo PddDTO:RespuestaDTO que contiene la
     *                 informacion para registrar o guardar
     * @return un objeto de tipo PddNivelDTO:RespuestaDTO con la informacion
     * registrada o guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    GenericoDTO registrarPddNivel(PddNivelDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar un
     * PddNivelAtributo
     *
     * @param peticion objeto de tipo PddNivelAtributoDTO que contiene la
     *                 informacion a guardar
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion que se
     * guardo
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddNivelAtributoDTO registrarPddNivelAtributo(PddNivelAtributoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para registrar
     * un plan de desarrollo local
     *
     * @param peticion objeto de tipo PdlDTO:RespuestaDTO que contiene la
     *                 informacion para registrar o guardar
     * @return un objeto de tipo PdlDTO:RespuestaDTO con la informacion registrada o
     * guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PdlDTO registrarPdl(PdlDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar un indicador meta resultado y en caso de que no
     * exista crear el indicador
     *
     * @param peticion DTO con datos a registrar
     * @return DTO con datos registrados
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    PddMRIndicadorDTO registrarIndicadorMetaResultado(PddIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para copiar la
     * estructara del pdd al pdl vigente
     *
     * @param pdlDTO Long que representa el identificador del pdd del cual se va a
     *               copiar la estrutura de niveles
     * @return un GenerticoDTO con la respuesta correspondiente
     * @throws SpddExceptions          error SpddExceptions
     * @throws JsonProcessingException error JsonProcessingException
     */
    GenericoDTO copiarEstructuraPddToPdl(PdlDTO pdlDTO) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite obetner un PdlNivelAtributo por medio de la denominacion y
     * del identificador del nivel al que esta relacionado
     *
     * @param peticion DTO con datos a registrar
     * @return un objeto de tipo PdlNivelAtributo con la informacion
     * correspondiente.
     * @throws SpddExceptions          error SpddExceptions
     * @throws JsonProcessingException error JsonProcessingException
     */
    PdlNivelAtributoDTO registrarPdlNivelAtributo(PdlNivelAtributoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar los meta productos asociados a un meta resultado
     *
     * @param peticion el meta producto que se desea registrar
     * @return retorna un mensaje de exito o fracaso
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    PddMetaProductoDTO registrarMetaProducto(PddMetaProductoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar una meta producto indicador
     *
     * @param peticion DTO con datos a registrar
     * @return DTO con datos registrados
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    PddMpIndicadorDTO registrarMetaProductoIndicador(PddIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que registra una entidad meta producto
     *
     * @param peticion entidad a registrar
     * @return retorna un dto con el codigo y mensaje de respuesta
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    PddMpIndicadorEntidadDTO registrarMpEntidad(PddMpIndicadorEntidadDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que registrar un rango ponderacion
     *
     * @param idPlanDesarrollo ID pdd a registrar
     * @param rango            rango a registrar
     * @param idRango          ID rango a registrar
     * @param descripcion      descripcion a registrar
     * @param logo             logo a registrar
     * @return retorna un dto con el codigo y mensaje de respuesta
     * @throws SpddExceptions error
     * @throws IOException    error
     */
    PddRangoPonderacionDTO registrarPddRangoPonderacion(Long idRango, MultipartFile logo, String rango,
                                                        String descripcion, Long idPlanDesarrollo) throws SpddExceptions, IOException;

    /**
     * Metodo que permite la comunicación entre el backsegplan y el appdata para
     * guardar el historico de un plan de desarrollo
     *
     * @param id ID a registrar
     * @return Respuesta obtenida
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */

    PddDTO registrarHistorico(Long id) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el backSegplan y el appData para
     * restaurar un pdd a una versión especifica
     *
     * @param id      ID a copiar
     * @param version version a copiar
     * @return Respuesta obtenida
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    RespuestaDTO copiaAPlanDeAccion(Long id, String version) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el backsegplan y el appdata para
     * guardar el ajusteConcejo
     *
     * @param pddAjusteConsejoDTO DTO con los datos a registrar
     * @return DTO con datos registrados
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    PddAjusteConcejoDTO registrarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar Anualizaciones Pdd Mp Entidad
     *
     * @param peticion objeto de tipo PddMpEntidadDTO que contiene la informacion a registrar
     * @return objeto de tipo PddMpEntidadAnualizarDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadAnualizarDTO registrarAnualizacionesPddMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar Entidad Y Anualizaciones Al PPI
     *
     * @param peticion objeto de tipo PddMpEntidadDTO que contiene la informacion a registrar
     * @return objeto de tipo PddMpEntidadDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMpEntidadDTO registrarEntidadYAnualizacionesAlPPI(PddMpEntidadDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar Pdd Tema Transversal
     *
     * @param pddTemaTransversalDTO objeto de tipo PddTemaTransversalDTO que contiene la informacion a registrar
     * @return objeto de tipo PddTemaTransversalDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddTemaTransversalDTO registrarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar Pdd Subtema Transversal
     *
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO que contiene la informacion a registrar
     * @return objeto de tipo PddSubtemaTransversalDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddSubtemaTransversalDTO registrarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar Pdd Subtema Entidad
     *
     * @param pddSubtemaEntidadDTO objeto de tipo PddSubtemaEntidadDTO que contiene la informacion a registrar
     * @return objeto de tipo PddSubtemaEntidadDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddSubtemaEntidadDTO registrarPddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite que permite la comunicacion entre appdata y appcore para
     * asociar una pddMetaResultado a un proyecto estrategico de un plan de
     * desarrollo local
     *
     * @param peticion Objeto de tipo PddMrPdlDTO con la informacion necesatia para
     *                 asociar
     * @return un objeto de tipo PddMetaResultadoDTO con la asociacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error JsonProcessingException
     */
    PddMrPdlDTO registrarPddMetaResultadoAPdl(PddMrPdlDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * registrar un pddMrIndicadorSeg
     *
     * @param peticion DTO con datos a registrar
     * @return DTO con datos registrados
     * @throws SpddExceptions error
     */
    PddMrIndicadorSegDTO registrarSeguimientoIndicadorMetaResultado(PddMrIndicadorSegDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite registrar metasResultado del cap 18
     *
     * @param peticion DTO con datos a registrar
     * @return DTO con datos registrados
     * @throws SpddExceptions error
     * @throws JsonProcessingException error procesamiento json
     */
    PddMetaResultadoSegDTO registrarMetasResultado(PddMetaResultadoSegDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar
     * un PddProyectoSgrAvance
     *
     * @param peticion DTO con datos a registrar
     * @return DTO con datos registrados
     * @throws SpddExceptions error
     * @throws JsonProcessingException error procesamiento json
     */
    PddProyectoSgrAvanceDTO guardarPddProyectoSgrAvance(PddProyectoSgrAvanceDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * permite registrar un PddArmonizacionProy
     *
     * @param peticion DTO con datos a registrar
     * @return DTO con datos registrados
     * @throws SpddExceptions error
     */
    PddArmonizacionProyDTO guardarPddArmonizacionProy(PddArmonizacionProyDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar
     * el avanceDeEntidades
     *
     * @param peticion DTO con datos a registrar
     * @return DTO con datos registrados
     * @throws SpddExceptions error
     * @throws JsonProcessingException excepcion procesamiento json
     */
    RespuestaDTO guardarAvanceDeEntidades(PaIndSeguimientoDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar
     * un PddMetaProductoSeg
     *
     * @param peticion DTO con datos a registrar
     * @return DTO con datos registrados
     * @throws SpddExceptions error
     * @throws JsonProcessingException excepcion procesamiento json
     */
    PddMetaProductoSegDTO guardarPddMetaProductoSegDTO(PddMetaProductoSegDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite obtener Metas Producto Sin Avance Todas Entidades
     *
     * @param peticion               objeto de tipo PddMetaResultadoSegDTO quec contiene informacion necesaria para ejecutar la consulta
     * @param metasProductoAsociadas objeto de tipo GenericoDTO que contiene las metas asociadas al producto
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerMetasProductoSinAvanceTodasEntidades(PddMetaResultadoSegDTO peticion, GenericoDTO metasProductoAsociadas) throws SpddExceptions;
}
