package co.gov.sdp.spdd.core.ip.iservice.ippot;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que tiene todos los metodos a implementar para consultar IIPPotI
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
public interface IIPPotIConsultarService {

    /**
     * metodo que permite la comunicación entre el appdata y el appcore para obtener
     * la paginación de los objetos del pot
     *
     * @param peticion objeto de tipo potDTO:RespuestaDTO
     * @return un objeto de tipo GenericoDTO
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO potObtenerPaginado(PotDTO peticion) throws SpddExceptions;

    /**
     * metodo que permite la comunicación entre el appdata y el appcore para obtener
     * las ramas de un pot
     *
     * @param idPot Long que representa el identificador del pot
     * @return un objeto de tipo GenericoDTO con la informacion consultada
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosRamaPotPorIdPot(Long idPot) throws SpddExceptions;

    /**
     * metodo que permite la comunicación entre el appData y el appcore para obtener
     * las ramas de un pot ordenadas de forma desdecendiente por el numero de rama
     *
     * @param idPot Long que representa el identificador del pot
     * @return un objeto de tipo GenericoDTO con la información consultada
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotRamaPorIdPotNumeroRamaDesc(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para obtener
     * todos los niveles de una rama pot
     *
     * @param idRamaPot Long que representa el identificador de la rama
     * @return un objeto de tipo GenericoDTO con la información de los niveles
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosNivelPotPorIdRamaPot(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para obtener
     * todos los niveles de una rama pot ordenados de forma desciendiente
     *
     * @param idRamaPot Long que representa el identificador de la rama
     * @return un objeto de tipo GenericoDTO con la información de los niveles
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosNivelPotPorIdRamaPotDesc(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los sub-niveles de un nivel de un pot
     *
     * @param idNivelPot Long que represetna el identificador del nivel
     * @return un objeto de tipo GenericoDTO con la información de los niveles
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosNivelPotPorIdNivel(Long idNivelPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los sub-niveles de un nivel de un pot de forma descediente
     *
     * @param idNivelPot Long que represetna el identificador del nivel
     * @return un objeto de tipo GenericoDTO con la información de los niveles
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosNivelPotPorIdNivelDesc(Long idNivelPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener todos
     * los PotObra correspondientes a un nivel pot paginado
     *
     * @param peticion DTO con identificador del NivelPot por el cual se quiere filtrar
     * @return una lista de PotObra con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotObraPorIdNivelPotPaginado(PotObraDTO peticion) throws SpddExceptions;

    /**
     * Metodo que pemite la comunicacion entre appdata y appcore para consultar
     * todos los PotIntrumento filtrados y paginados
     *
     * @param peticion Objeto de tipo PotInstrumentoDTO con la informacion
     *                 para filtar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotInstrumentoFiltrado(PotInstrumentoDTO peticion) throws SpddExceptions;

    /**
     * Consulta las obras por POT
     *
     * @param peticion DTO con datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotObraPorPot(PotObraDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los PotObra de ultimo nivel del Pot vigente
     *
     * @return una lista de PotObra con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigente() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los PotObra de ultimo nivel del Pot vigente por entidad
     *
     * @param codigoEntidad String que contiene el codifo de la entidad para filtrar la consulta
     * @return una lista de PotObra con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigentePorEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los PotObra por entidad
     *
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return una lista de PotObra con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarObrasPotPorEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Permite obtener todos los Pot ordenados por codigoPot
     *
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotOrdenadosPorCodigoPot() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appcore para obtener un
     * pot por el identificador
     *
     * @param idPot Long representa en identificador del Pot
     * @return un objeto de tipo PotDto con la información del pot o null en caso
     * contrario
     * @throws SpddExceptions excepcion general
     */
    PotDTO consultarPotPorId(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y app core para obtener
     * la ruta de una obra pot
     *
     * @param idNivelPot id del Nivel obra proyecto
     * @return la ruta de la obra pot asociado al idObraProyecto
     * @throws SpddExceptions excepcion general
     */
    PotDTO consultarRutaObraPot(Long idNivelPot) throws SpddExceptions;

    /**
     * Método que permite la comunicación entre el appData y appCore para obtener el
     * pot vigente
     *
     * @return un objeto de tipo PotDto con la información del pot vigente o null en
     * caso que no haya un pot vigente
     * @throws SpddExceptions excepcion general
     */
    PotDTO consultarPotVigente() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para validar
     * la estructura de un pot
     *
     * @param idPot Long que representa el identificador del pot al que se le quiere
     *              validar la estructura
     * @return un objeto de tipo respuesta DTO con los mensajes correspondientes
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO validarEstructuraPot(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para
     * obtener todos los niveles obra/proyecto de una rama pot
     *
     * @param idRamaPot Long que representa el identificador de la rama Pot
     * @return una objeto de tipo GenericoDTO con la lista de los niveles Obra/proyectos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarNivelesObraProyectoPorRamaPot(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite consultar la estructura del pot a traves del id de la ubicacion
     *
     * @param idNivel identificador de la ubicacion
     * @return GenericoDTO con los Pot
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarEstructuraPotPorIdNivel(Long idNivel) throws SpddExceptions;

    /**
     * MEtodo que permite la comunicación entre el appData y el appCore para obtener todos los PotInstrumento correspondientes al POT vigente
     *
     * @return una lista de PotInstrumento
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPotInstrumentoDePotVigente() throws SpddExceptions;

}
