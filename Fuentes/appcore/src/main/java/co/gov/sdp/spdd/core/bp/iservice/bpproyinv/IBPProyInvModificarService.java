package co.gov.sdp.spdd.core.bp.iservice.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interfaz que contiene los metodos para modificar IBPProyInv
 *
 * @author Freddy Sabogal
 * @version 1.0 14/07/2022
 */
public interface IBPProyInvModificarService {

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * modificar la informacion de un BpAporteCiudadano
     *
     * @param peticion objeto de tipo BpAporteCiudadanoDTO con la
     *                 informacion para modificar
     * @return un objeto de tipo BpAporteCiudadanoDTO con la iformacion modificada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpAporteCiudadanoDTO modificarBpAporteCiudadano(BpAporteCiudadanoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar la informacion basica de un proyecto de
     * inversion.
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que
     *                 contiene la informacion para guardar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion que se
     * guardo
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO modificarProyectoInversion(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Método que permite actualizar solo el campo nombre POAI del proyecto de
     * inversion, por ahora no se validan reglas de negocio, solo permite actualizar
     * dicho campo
     *
     * @param peticion DTO con datos a modificar
     * @return Registro modificado
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO modificarBpProyectoInversionCampoPOAI(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar un BpProyInvPoblacion
     *
     * @param peticion DTO con datos a modificar
     * @return Registro modificado
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPoblacionDTO modificarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar un BpProyInvPoblacion
     *
     * @param peticion DTO con datos a modificar
     * @return Registro modificado
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvEtnicoDTO modificarBpProyInvEtnico(BpProyInvEtnicoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * modificar un BpProyInvPolitica en la BD
     *
     * @param peticion objeto de tipo BpProyInvPoliticaDTO con la
     *                 informacion a modificar
     * @return un objeto de tipo BpProyInvPoliticaDTO con la informacion guardada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPoliticaDTO modificarBpProyInvPolitica(BpProyInvPoliticaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * modificar un BpProyInvLinea
     *
     * @param peticion objeto de tipo BpProyInvLineaDTO con la informacion
     *                 a modificar
     * @return un objeto de tipo bpProyInvLineaDTO con la informacion modificada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvLineaDTO modificarBpProyInvLinea(BpProyInvLineaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * metodo que permite modificar la informacion de las anualizaciones vinculadas
     * a un ProyInvFinancia
     *
     * @param peticion objeto de tipo BpProyInvFinanciaDTO con la informacion a
     *                 modificar
     * @return un objeto de tipo BpProyInvFinanciaDTO con la informacion respectiva
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFinanciaDTO modificarFuenteFinanciacion(BpProyInvFinanciaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * modificar un BpProyInvPrm
     *
     * @param peticion objeto de tipo BpProyInvLineaDTO con la informacion
     *                 a modificar
     * @return un objeto de tipo BpProyInvPmrDTO con la informacion modificada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPmrDTO modificarBpProyInvPmr(BpProyInvPmrDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar el enfoque de genero de un BpProyectoInversion
     *
     * @param peticion DTO con datos a modificar
     * @return Registro modificado
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO modificarEnfoqueGeneroBpProyectoInversion(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * modificar un BpProyInvObraPot en la BD
     *
     * @param peticion objeto de tipo BpProyInvObraPotDTO con la
     *                 informacion a modificar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion moficada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvObraPotDTO modificarBpProyInvObraPot(BpProyInvObraPotDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todas los BpProyInvActividad por medio del identificador del producto
     *
     * @param peticion DTO con el ID Long que representa el identificador del prouducto
     * @return una lista de BpProyInvActividad con la informacion correspondiente
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvActividadDTO modificarBpProyInvActividad(BpProyInvActividadDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite comunicar entre el appdata y el backsegplan para modificar
     * un proyecto de inversion
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene los datos
     *                 a actualizar con el id respectivo
     * @return un objeto de tipo BpProyectoInversionDTO con el estado resultante de
     * la modificacion
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO modificarResponsableDelProyecto(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar la variable vigencias futuras del proyecto de
     * inversion
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con la informacion a
     *                 registrar
     * @return objeto de tipo BpProyectoInversionDTO con la infomacion registrada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO modificarTieneVigenciasFuturasElProyectoInv(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite conectar entre appdata y appcore para modificar un
     * BPProyInvComponente
     *
     * @param peticion objeto de tipo BpProyInvComponenteDTO con la informacion a
     *                 modificar
     * @return objeto de tipo BpProyInvComponenteDTO con la informacion registrrada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvComponenteDTO modificarBpProyInvComponente(BpProyInvComponenteDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite conectar el appdata y el appcore para modificar un
     * BpProyInvPosterior
     *
     * @param peticion objeto de tipo BpProyInvPosteriorDTO con la informacion a
     *                 modificar
     * @return objeto de tipo BpProyInvPosteriorDTO con la informacion registrada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvPosteriorDTO modificarBpProyInvPosterior(BpProyInvPosteriorDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite conectar el appdata y el appcore para modificar un
     * BpProyInvFutura
     *
     * @param peticion objeto de tipo BpProyInvFuturaDTO con la informacion a
     *                 modificar
     * @return objeto de tipo BpProyInvFutura con la informacion registrada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFuturaDTO modificarBpProyInvFutura(BpProyInvFuturaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite conectar el appdata y el appcore para modificar una
     * BpProyInvEspecif en BD
     *
     * @param peticion objeto de tipo BpProyInvEspecifDTO con la informacion a
     *                 modificada
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion modificada
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvEspecifDTO modificarBpProyInvEspecif(BpProyInvEspecifDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * modificar un BpProyInvViabilidad en la BD
     *
     * @param peticion objeto de tipo BpProyInvViabilidadDTO con la informacion a
     *                 modificar
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion
     * modificada.
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvViabilidadDTO modificarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * modificar un BpProyInvFileResp en la BD
     *
     * @param bpProyInvFileRespDTO objeto de tipo BpProyInvFileRespDTO con la informacion a
     *                             modificar
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion modificada.
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvFileRespDTO modificarBpProyInvFileResp(BpProyInvFileRespDTO bpProyInvFileRespDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Método que permite la comunicación entre el appdata y el appcore para
     * bloquear los proyectos de inversión asociados a una entidad
     *
     * @param codigoEntidad Entidad por la cual se van a bloquear los proyectos de
     *                      inversión
     * @return Respuesta de confirmación de la operación
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    RespuestaDTO bloquearProyectoInversionPorEntidad(String codigoEntidad)
            throws SpddExceptions, JsonProcessingException;

    /**
     * método que desbloquea un proyecto de inversión de acuerdo a su id
     *
     * @param idProyectoInv id proyecto a desbloquear
     * @return respuesta de confirmación de la operación
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    RespuestaDTO desbloquearProyectoInversionPorEntidad(Long idProyectoInv)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para aprobar
     * la version actual del proyecto de inversion
     *
     * @param codigo          codigo del proyecto a aprobar
     * @param id              ID del proyecto a aprobar
     * @param codigoEntidad   Codigo de la entidad del proyecto asociado
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return un BpProyectoInversionDTO con la informacion del proyecto de
     * inversion.
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyectoInversionDTO aprobarVersionDeBpProyectoInversion(Long codigo, Long id, String codigoEntidad,
                                                               Long idProyInversion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * consultar los componentes asociados a un bpProySinGuardar
     *
     * @param idProyInv Long que representa el identificador del proyecto de
     *                  inversión
     * @return un objeto de tipo GenericoDTO con la lista información
     * correspondiente
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    GenericoDTO modificarTodosComponentesSinGuardar(Long idProyInv)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * modificar un BpProyInvProducto
     *
     * @param peticion objeto de tipo BpProyInvProductoDTO con la informacion a
     *                 modificar
     * @return un objeto de tipo BpProyInvProductoDTO con la informacion
     * modificada.
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvProductoDTO modificarBpProyInvProducto(BpProyInvProductoDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * modificar un BpProyInvMetaPlan
     *
     * @param peticion objeto de tipo BpProyInvMetaPlanDTO con la informacion a modificar
     * @return un objeto de tipo BpProyInvMetaPlanDTO con la informacion modificada.
     * @throws SpddExceptions          error
     * @throws JsonProcessingException error
     */
    BpProyInvMetaPlanDTO modificarBpProyInvMetaPlan(BpProyInvMetaPlanDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Implementación del metodo para conocer si una actividad BP tiene PA asociado
     *
     * @param peticion objeto BpProyInvActividadDTO
     * @return codigoRespuesta 400 si tiene PA asociado
     * @throws SpddExceptions excepcion general segplan
     */
    BpProyInvActividadDTO actividadTienePaAsociado(BpProyInvActividadDTO peticion) throws SpddExceptions;
}
