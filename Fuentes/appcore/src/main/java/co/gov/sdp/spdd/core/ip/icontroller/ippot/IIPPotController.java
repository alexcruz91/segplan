package co.gov.sdp.spdd.core.ip.icontroller.ippot;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotRamaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface del controlador que expone los servicios y metodos de IIPPot
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
public interface IIPPotController {

    /**
     * Metodo que permite obtener todos los planes de ordenamiento territorial
     *
     * @param peticion objeto de tipo PotDTO:RespuestaDTO que contiene la
     *                 informacion del paginado (pagina y tamanioPagina)
     * @return un objetoDTO de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotPorFiltro(PotDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite almacenar un plan de ordenamiento territorial
     *
     * @param peticion objeto de Tipo PotDTO que contiene la informacion del pot que
     *                 se va almacenar
     * @return un PotDTO con la información almacenada
     * @throws JsonProcessingException excepcion al validar JSON
     * @throws SpddExceptions          excepcion general
     */
    PotDTO registrarPot(PotDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar almacenar un plan de ordenamiento territorial
     *
     * @param peticion objeto de tipo PotDTO que contiene la información del pot que
     *                 se va modificar
     * @return un PotDTO con la información modificada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PotDTO modificarPot(PotDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite obtener todas las ramas de un plan de ordenamiento
     * territorial
     *
     * @param idPot Long identificación del pot
     * @return un GenericoDTO con la información de la ramas del pot
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotRamaPorIdPot(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las ramas de un pot ordenado de forma
     * descendiente por el numero de rama
     *
     * @param idPot Long identificación del pot
     * @return un GenericoDTO con la información de las
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotRamaPorIdPotNumeroRamaDesc(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite almacenar una rama de un pot
     *
     * @param peticion objeto de tipo PotRamaDTO con la información de la rama
     * @return objeto de tipo PotRamaDTO con la información de la rama que se
     * almaceno
     * @throws SpddExceptions excepcion general
     */
    PotRamaDTO registrarPotRama(PotRamaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar una rama de un pot
     *
     * @param idPotRama Long identificador de la rama
     * @return objeto de tipo PotRamaDTO de la rama que se desea eliminar
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PotRamaDTO eliminarPotRama(Long idPotRama) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite obtener todos los niveles de una rama de un pot
     *
     * @param idRamaPot Long identificador de la rama
     * @return objeto de tipo GenericoDTO con la información de los niveles
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosNivelPotPorIdRamaPot(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los sub-niveles de un nivel de un pot
     *
     * @param idNivelPot Long identificador de un pot
     * @return objeto de tipo GenericoDTO con la información de los niveles
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosNivelPotPorIdNivel(Long idNivelPot) throws SpddExceptions;

    /**
     * metodo que permite guardar la información de un nivel de un pot
     *
     * @param peticion Dto que contiene la información del nivel
     * @return dto con la información a guardar
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PotNivelDTO guardarNivelPotDTO(PotNivelDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar un nivel de un pot
     *
     * @param idNivelPot Long que representa el identificador del nivel
     * @return objeto de tipo PotNivelDTO del nivel que se desea eliminar
     * @throws SpddExceptions excepcion general
     */
    PotNivelDTO eliminarPotNivel(Long idNivelPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PotObra correspondientes a un nivel pot
     * paginado
     *
     * @param peticion DTO con identificador del NivelPot por el cual se quiere filtrar
     * @return una lista de PotObra con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotObraPorIdNivelPotPaginado(PotObraDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar una PotObra
     *
     * @param peticion objeto de tipo PotObraDTO con la informacion a guardar
     * @return un objeto de tipo PotObraDTO con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    PotObraDTO registrarPotObra(PotObraDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar una PotObra
     *
     * @param peticion objeto de tipo PotObraDTO con la informacion a modificar
     * @return un objeto de tipo PotObraDTO con la informacion modificada
     */
    PotObraDTO modificarPotObra(PotObraDTO peticion);

    /**
     * Metodo que permite eliminar una PotObra
     *
     * @param idPotObra objeto de tipo Long con la informacion a eliminar
     * @return un objeto de tipo PotObraDTO con la informacion eliminada
     */
    PotObraDTO eliminarPotObra(Long idPotObra);

    /**
     * Metodo que pemite consultar todos los PotIntrumento filtrados y paginados pot
     * idPot
     *
     * @param peticion Objeto de tipo PotInstrumentoDTO con la informacion
     *                 para filtar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosPotInstrumentoPorIdPotFiltrado(PotInstrumentoDTO peticion);

    /**
     * Metodo que permite guardar una potInstrumento
     *
     * @param peticion objeto de tipo PotInstrumentoDTO con la informacion
     *                 a guardar.
     * @return un objeto de tipo PotInstrumentoDTO con la informacion guardada
     */
    PotInstrumentoDTO registrarPotInstrumento(PotInstrumentoDTO peticion);

    /**
     * Metodo que permite modificar una potInstrumento
     *
     * @param peticion objeto de tipo PotInstrumentoDTO con la informacion
     *                 a modificar.
     * @return un objeto de tipo PotInstrumentoDTO con la informacion modificada
     */
    PotInstrumentoDTO modificarPotInstrumento(PotInstrumentoDTO peticion);

    /**
     * Metodo que permite eliminar un potInstrumento
     *
     * @param idPotInstrumento Long que representa el identificador del
     *                         potInstrumento a eliminar
     * @return un objeto de tipo PotInstrumentoDTO con la informacion
     * correspondiente
     */
    PotInstrumentoDTO eliminarPotInstrumento(Long idPotInstrumento);

    /**
     * Modifica un nivel POT
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PotNivelDTO modificarPotNivel(PotNivelDTO peticion) throws JsonProcessingException;

    /**
     * Metodo que permite consultar Todos Pot Obra Por Pot
     *
     * @param peticion objeto de tipo PotObraDTO que contiene la informacion para filtrar la consulta
     * @return objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO consultarTodosPotObraPorPot(PotObraDTO peticion);

    /**
     * Metodo que permtie modificar Estado Nivel
     * @param idNivel Long que contiene el id Nivel para filtrar la consulta
     * @param cerrado Long que contiene el cerrado para filtrar la consulta
     * @return objeto de tipo PotNivelDTO que contien los campos modificados
     */
    PotNivelDTO modificarEstadoNivel(Long idNivel, Long cerrado);

    /**
     * Metodo que permite modificar Estado Rama
     * @param idRama long que contiene el id de la rama para filtrar la consulta
     * @param cerrado Long que contiene el cerrado para filtrar la consulta
     * @return objeto de tipo PotRamaDTO que contien los campos modificados
     */
    PotRamaDTO modificarEstadoRama(Long idRama, Long cerrado);

    /**
     * Metodo que permite obtener todos los PotObra de ultimo nivel del Pot vigente
     *
     * @return una lista de PotObra con la informacion correspondiente
     */
    GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigente();

    /**
     * Metodo que permite obtener todos los PotObra de ultimo nivel del Pot vigente por entidad
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @return una lista de PotObra con la informacion correspondiente
     */
    GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigentePorEntidad(String codigoEntidad);

    /**
     * Metodo que permite obtener todos los PotObra por entidad
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @return una lista de PotObra con la informacion correspondiente
     */
    GenericoDTO consultarObrasPotPorEntidad(String codigoEntidad);

    /**
     * permite obtener todos los Pot ordenados por codigoPot
     *
     * @return resultados obtenidos
     */
    GenericoDTO obtenerTodosPotOrdenadosPorCodigoPot();

    /**
     * Metodo que permite la comunicación entre el appData y appcore para obtener un
     * pot por el identificador
     *
     * @param idPot Long representa en identificador del Pot
     * @return un objeto de tipo PotDto con la información del pot o null en caso
     * contrario
     */
    PotDTO consultarPotPorId(Long idPot);

    /**
     * Metodo que permite consultar la ruta del arbol de una obra proyecto del pot
     *
     * @param idNivelPot id de nivel Obra/Proyecto que está asociado a la obra
     * @return resultados obtenidos
     */
    PotDTO consultarRutaObraPot(Long idNivelPot);

    /**
     * Metodo que permite consultar el pot vigente
     *
     * @return un objeto de tipo PotDTO con la información del pot vigente o null en caso contrario
     */
    PotDTO consultarPotVigente();

    /**
     * Metodo que permite validar la estructura de un POT
     *
     * @param idPot Long que representa el identificador del pot al que se le quiere validar la estructura
     * @return un objeto de tipo respuestaDTO con los mensajes correspondientes a las validaciones
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO validarEstructuraPot(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite consultar los niveles ObraProyecto de una Rama pot
     *
     * @param idRamaPot Long que representa el identificador de la rama pot
     * @return un objeto de tipo GenericoDTO con la lista de los niveles Obra/proyecto de la rama pot
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarNivelesObraProyectoPorRamaPot(Long idRamaPot) throws SpddExceptions;

    /**
     * Modificar rama POT
     *
     * @param idRama ID rama a modificar
     * @param nombre nombre a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PotRamaDTO modificarPotRama(Long idRama, String nombre) throws SpddExceptions;

    /**
     * MEtodo que permite obtener todos los PotInstrumento correspondientes al POT vigente
     *
     * @return una lista de PotInstrumento
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotInstrumentoDePotVigente() throws SpddExceptions;
}
