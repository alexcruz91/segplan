package co.gov.sdp.spdd.core.ip.iservice.ipformulacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Iterface que contiene la declaracion de metodos de registrar del servicio de
 * IP
 *
 * @author Alexander Leal
 * @version 1.0 28/02/2020
 */
public interface IIPFormulacionRegistrarService {

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para registrar
     * un compromiso estrategico
     *
     * @param peticion objeto de tipo CompromisoEstrategicoDTO que contiene la
     *                 informacion para registrar o guardar
     * @return un objeto de tipo CompromisoEstrategicoDTO con la informacion
     * registrada o guardada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    CompromisoEstrategicoDTO registrarCompromisoEstrategico(CompromisoEstrategicoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para registrar
     * un Competencia Asociada
     *
     * @param peticion objeto de tipo PddCompetenciaAsociadaDTO que contiene la
     *                 informacion para guardar
     * @return un objeto de tipo PddCompetenciaAsociadaDTO con la informacion que se
     * guardo
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddCompetenciaAsociadaDTO registrarPddCompetenciaAsociada(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para registrar
     * un pdd compromiso especifico
     *
     * @param peticion objeto de tipo PddCompromisoEspecificoDTO que contiene la
     *                 informacion para registrar o guardar
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion
     * registrada o guardada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddCompromisoEspecificoDTO registrarPddCompromisoEspecifico(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para registrar
     * un pddCompromiso
     *
     * @param peticion objeto de tipo PddCompromisoDTO que contiene la informacion
     *                 para registrar o guardar
     * @return un objeto de tipo PddCompromisoDTO con la informacion registrada o
     * guardada.
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddCompromisoDTO registrarPddCompromiso(PddCompromisoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite que permite la comunicacion entre appdata y appcore para
     * guarda una PddMetaResultado
     *
     * @param peticion objeto de tipo PddMetaResultadoDTO que contiene la
     *                 inforamcion para guardar
     * @return un objeto de tipo PddMetaResultadoDTO con la informacion guardada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMetaResultadoDTO registrarPddMetaResultado(PddMetaResultadoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite que permite la comunicacion entre appdata y appcore para
     * asociar una pddMetaResultado a un proyecto estrategico de un plan de
     * desarrollo local
     *
     * @param peticion Objeto de tipo PddMetaResultadoDTO con la informacion
     *                 necesatia para asociar
     * @return un objeto de tipo PddMetaResultadoDTO con la asociacion
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMetaResultadoDTO asociarPddMetaResultadoAPdl(PddMetaResultadoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para registrar un
     * PddPrbValoracion
     *
     * @param peticion objeto de tipo PddPrbValoracionDTO que contiene la
     *                 informacion para guardar.
     * @return un objeto de tipo PddPrbValoracionDTO con la indormacion que se
     * guardo
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddPrbValoracionDTO registrarPddPrbValoracion(PddPrbValoracionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que sirve para registrar un meta por compromiso
     *
     * @param peticion objeto de tipo PddMetaDTO que contiene la informacion a registrar
     * @return un dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMetaDTO registrarMetaPorCompromiso(PddMetaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que sirve para registrar una obra concreta por meta
     *
     * @param peticion un objeto de tipo PddObraConcretaDTO que contiene la informacion a registrar
     * @return un dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddObraConcretaDTO registrarObraConcretaPorMeta(PddObraConcretaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que sirve para registar una problematica
     *
     * @param peticion un objeto de tipo PddProblematicaDTO que contiene la informacion a registrar
     * @return un dto que contien un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddProblematicaDTO registrarProblematica(PddProblematicaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que sirve para registrar un PrbPoblacion
     *
     * @param peticion objeto de tipo PddPrbPoblacionDTO que contiene la informacion a registrar
     * @return un dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddPrbPoblacionDTO registrarPrbPoblacion(PddPrbPoblacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que sirve para registrar un PrbIndicador
     *
     * @param peticion un objeto de tipo PddPrbIndicadorDTO que contiene la informacion a registrar
     * @return un dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddPrbIndicadorDTO registrarPrbIndicador(PddPrbIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar la relacion entre un indicador y una
     * problematica pero creando un indicador nuevo con la informacion que se manda
     * por la peticion
     *
     * @param peticion objeto de tipo PddPrbIndicadorDTO con la informacion
     *                 correspondiente
     * @return un objeto de tipo PddPrbIndicadorDTO
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddPrbIndicadorDTO registrarPrbIndicadorConInformacionDeIndicador(PddPrbIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar un
     * PddIndicador.
     *
     * @param peticion objeto de tipo PddIndicadorDTO que contiene la informacion
     *                 para guardar
     * @return un objeto de tipo PddIndicadorDTO con la informacion que se guardo.
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddPrbIndicadorDTO registrarPddIndicadorYPddPrbIndicador(PddPrbIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el backSegplan y el appdata para
     * guardar un PddMetaProducto con sus respesctivas anualizaciones
     *
     * @param peticion objeto de tipo PddMetaProductoDTO que contiene la informacion a registrar
     * @return un dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMetaProductoDTO registrarPddMetaProductoConSuAnualizar(PddMetaProductoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar un PddMpEntidadAnualizar
     *
     * @param peticion objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion a registrar
     * @return un dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO registrarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar un PddMpEntidadPot
     *
     * @param peticion objeto de tipo PddMpEntidadPotDTO que contiene la informacion a registrar
     * @return un dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMpEntidadPotDTO registrarPddMpEntidadPot(PddMpEntidadPotDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite guardar MpEntidad
     *
     * @param peticion objeto de tipo PddMpEntidadDTO que conteine la informacion a guardar
     * @return un dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMpEntidadDTO guardarMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar TechoHacienda
     *
     * @param peticion objeto de tipo PddTechoHaciendaDTO que contiene la informacion a registrar
     * @return un dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddTechoHaciendaDTO registrarTechoHacienda(PddTechoHaciendaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite Registrar un nivelPPI y una EntidadNivelPPI
     *
     * @param pddMpEntidadAnualizarDTO un objeto de tipo pddMpEntidadAnualizarDTO
     *                                 con la información necesaria para almacenar
     *                                 información en las tablas ppi
     * @throws SpddExceptions excepcion general de Segplan
     */
    void registraTablasPPI(PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO) throws SpddExceptions;

}
