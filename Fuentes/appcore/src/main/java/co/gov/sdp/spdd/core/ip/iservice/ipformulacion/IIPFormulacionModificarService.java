package co.gov.sdp.spdd.core.ip.iservice.ipformulacion;

import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interfaz que contiene los servicios y metodos para la modificacion de Formulacion
 *
 * @author Alexander Leal
 * @version 1.0 28/02/2020
 */
public interface IIPFormulacionModificarService {

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para modificar
     * un compromiso estrategico
     *
     * @param peticion objeto de tipo CompromisoEstrategicoDTO que contiene la
     *                 informacion para modificar
     * @return un objeto de tipo CompromisoEstrategicoDTO con la informacion
     * modificada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    CompromisoEstrategicoDTO modificarCompromisoEstrategico(CompromisoEstrategicoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para modificar
     * un pdd compromiso especifico
     *
     * @param peticion objeto de tipo PddCompromisoEspecificoDTO que contiene la
     *                 informacion para modificar
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion
     * modificada Metodo que permite la comunicacion entre el appdata y
     * appcore para modificar un PddCompetenciaAsociada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddCompetenciaAsociadaDTO modificarPddCompetenciaAsociada(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para modificar
     * un pdd compromiso especifico
     *
     * @param peticion objeto de tipo PddCompromisoEspecificoDTO que contiene la
     *                 informacion para modificar
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion
     * modificada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddCompromisoEspecificoDTO modificarPddCompromisoEspecifico(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Modifica una meta asociada
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddMetaDTO modificarPddMeta(PddMetaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite que permite la comunicacion entre appdata y appcore para
     * modifica una PddMetaResultado (capitulo7-15)
     *
     * @param peticion objeto de tipo PddMetaResultadoDTO que contiene la
     *                 inforamcion para modificar
     * @return un objeto de tipo PddMetaResultadoDTO con la informacion guardada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddMetaResultadoDTO modificarPddMetaResultado(PddMetaResultadoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para modificar
     * un PddMetaResultado en el capitulo 8
     *
     * @param peticion objeto de tipo PddMetaResultadoDTO que contiene la
     *                 inforamcion para modificar
     * @return un objeto de tipo PddMetaResultadoDTO con la informacion guardada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddMetaResultadoDTO modificarPddMetaResultadoCapitulo8(PddMetaResultadoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Modifica una obra concreta
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddObraConcretaDTO modificarObraConcreta(PddObraConcretaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un
     * PddPrbValoracion
     *
     * @param peticion objeto de tipo PddPrbValoracionDTO que contiene la
     *                 informacion para modificar.
     * @return un objeto de tipo PddPrbValoracionDTO con la indormacion que se
     * modifico
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddPrbValoracionDTO modificarPddPrbValoracion(PddPrbValoracionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Modifica un PRB poblacion
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddPrbPoblacionDTO modificarPrbPoblacion(PddPrbPoblacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Modifica un indicador PRB
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddPrbIndicadorDTO modificarPrbIndicador(PddPrbIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar la relacion entre un indicador y una
     * problematica pero modificando el indicador
     *
     * @param peticion objeto de tipo PddPrbIndicadorDTO con la informacion
     *                 correspondiente
     * @return un objeto de tipo PddPrbIndicadorDTO
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddPrbIndicadorDTO modificarPrbIndicadorConInformacionDeIndicador(PddPrbIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un
     * PddIndicador.
     *
     * @param peticion objeto de tipo PddIndicadorDTO que contiene la informacion
     *                 para modificar
     * @return un objeto de tipo PddIndicadorDTO con la informacion que se guardo.
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddIndicadorDTO modificarPddIndicador(PddIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appcore y appdata para modificar
     * un pddCompromiso
     *
     * @param peticion objeto de tipo PddCompromisoDTO que contiene la informacion
     *                 para modificar
     * @return un objeto de tipo PddCompromisoDTO con la informacion registrada o
     * modificar.
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddCompromisoDTO modificarPddCompromiso(PddCompromisoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar Pdd Problematica
     *
     * @param peticion objeto de tipo PddProblematicaDTO que contiene la informacion a modificar
     * @return un objeto de tipo PddProblematicaDTO que contiene la informacion modificada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddProblematicaDTO modificarPddProblematica(PddProblematicaDTO peticion)
            throws SpddExceptions, JsonProcessingException;


    /**
     * Peticion que permite la comunicacion entre el appData y el appCore para modificar la informacion de una problematica.
     * <p>
     * Nota: tener en cuenta que dependiendo de las sublocalizaciones seleccionadas se pueden escoger varias upz o upr de cada una, por esta
     * razon en la variable de idLzLsUpzUprConcatenadas vienen las upz y upr seleccionadas concatenadas tambien con el id de la sublocalizacion a la cual
     * pertenece, es decir "1-2;1-3" donde el primer numero (antes del -) es el identificador de la sublocalizacion o localidad, y el segundo numero (despues del -)
     * es el identificador del argumetno de lista simple de la upz o upr
     * <p>
     * Nota: este endpoint permite modificar la informcion la problematica teniendo en cuenta que son multiples sublocalizaciones y
     * multiples upz y upr segun la sublocalizacion
     *
     * @param peticion objeto de tipo PddProblematicaDTO con la informacion a modificar
     * @return un objeto de tipo PddProblematicaDTO con la informacion modificada.
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddProblematicaDTO modificarPddProblematicaMultiplesSublocalidadesYUpzUpr(PddProblematicaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar Pdd Mp Entidad Anualizar
     *
     * @param peticion objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion a modificar
     * @return objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion modificada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMpEntidadAnualizarDTO modificarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar Pdd Mp Entidad Pot
     *
     * @param peticion objeto de tipo PddMpEntidadPotDTO que contiene la informacion a modificar
     * @return objeto de tipo PddMpEntidadPotDTO que contiene la informacion modificada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddMpEntidadPotDTO modificarPddMpEntidadPot(PddMpEntidadPotDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un
     * PddMpEntidad.
     *
     * @param peticion objeto de tipo PddMpEntidadDTO que contiene la información
     *                 para modificar
     * @return Un objeto de tipo PddMpEntidadDTO que contiene la informacicón
     * registrada.
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddMpEntidadDTO modificarPddMpEntidad(PddMpEntidadDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un
     * techo hacienda de un plan de desarrollo.
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PddTechoHaciendaDTO modificarPddTechoEntidad(PddTechoHaciendaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite actualizar las tablas PPI cuando se modifiquen los
     * mpEntidadAnualizar
     *
     * @param pddMpEntidadAnualizarDTO DTO con datos a actualizar
     * @param indicador                indicador asociado al PPI
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    void actualizarTablasPPi(PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO,
                             PddMpEntidadAnualizarDTO indicador) throws SpddExceptions, JsonProcessingException;

}
