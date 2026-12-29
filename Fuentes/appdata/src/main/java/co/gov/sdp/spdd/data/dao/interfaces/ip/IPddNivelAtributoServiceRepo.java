package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Nivel Atributo de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 22/04/2020
 */
public interface IPddNivelAtributoServiceRepo extends IOperacionesBasicasFacade<PddNivelAtributo, Long> {

    /**
     * Metodo que permite Obtener Libres pdd Nivel Atributo
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return lista que contiene los pdd libres con nivel atributo
     */
    List<PddNivelAtributo> pddNivelAtributoObtenerLibres(Long idPlanDesarrollo);

    /**
     * Metodo que permite obetner un PddNivelAtributo por medio del numeoro y del identificador del nivel al que esta relacionado
     * @param numero          Long que representa el numero del nivel atributo
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que representa el identificador del atributo padre para filtrar la consulta
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente.
     */
    PddNivelAtributo obtenerPorNumeroYIdPddNivel(Long numero, Long idPddNivel, Long idAtributoPadre);

    /**
     * Modulo que permite obtener todos los PddNivelAtributo de un nivel en especifico en orden ascendente y paginado
     * @param idPddNivel        Long que representa el identificador del nivel que se quieren obtener los atributos
     * @param paginador         objeto de tipo pageable que contiene la informacion para paginar
     * @param idsFiltroNivelDos Lista de elementos Long que representa el nivel 2 para gerencia (seguimiento de programas)
     * @return una objeto de tipo PddNivelAtributo
     */
    Page<PddNivelAtributo> obtenerTodosPorIdPddNivelPaginado(Long idPddNivel, Pageable paginador, List<Long> idsFiltroNivelDos);

    /**
     * Modulo que permite obtener todos los PddNivelAtributo de un nivel en especifico en orden ascendente no paginado
     * @param idPddNivel    Long que representa el identificador del nivel que se quieren obtener los atributos
     * @param idPddNivelDos Lista de elementos Long que representa el nivel 2 para gerencia (seguimiento de programas)
     * @return una lista de tipo PddNivelAtributo
     */
    List<PddNivelAtributo> obtenerTodosPorIdPddNivel(Long idPddNivel, List<Long> idPddNivelDos);

    /**
     * Metodo que permite obetner un PddNivelAtributo por medio de la denominacion y del identificador del nivel al que esta relacionado
     * @param denominacion    String que representa la denominacion
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que representa el identificador del atributo padre
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente.
     */
    PddNivelAtributo obtenerPorDenominacionYIdPddNivelYIdAtributoPadre(String denominacion, Long idPddNivel, Long idAtributoPadre);

    /**
     * Metodo que permite obetner un PddNivelAtributo por medio de la denominacion y del identificador del nivel al que esta relacionado
     * @param denominacion String que representa la denominacion
     * @param idPddNivel   Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente.
     */
    PddNivelAtributo obtenerPorDenominacionYIdPddNivel(String denominacion, Long idPddNivel);

    /**
     * Metodo que permite obtener todos los PddNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre   Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @param paginador         objeto de tipo pageable que contiene la informacion para paginar
     * @param idsFiltroNivelDos Lista de elementos long que filtra aquellos que tienen relación con nivel 2
     *                          (Null si no es necesario el filtro)
     * @return una lista de tipo PddNivelAtributo
     */
    Page<PddNivelAtributo> obtenerTodosPorIAtributoPadrePaginado(Long idAtributoPadre, Pageable paginador, List<Long> idsFiltroNivelDos);

    /**
     * Metodo que permite obtener todos los PddNivelAtributo que esten desbalanceados, es decir que el campo sumPond sea
     * diferente de 100
     * @param idPlanDesarrollo contiene el id del plan de desarrollo para realizar la consulta
     * @return una lista de tipo PddNivelAtributo
     */
    List<PddNivelAtributo> obtenerTodosDesbalanceados(Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener todos los PddNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre   Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @param idsFiltroNivelDos Lista de elementos long que Filtra aquellos que tienen relación con nivel 2
     *                          (Null si no es necesario el filtro)
     * @return una lista de tipo PddNivelAtributo
     */
    List<PddNivelAtributo> obtenerTodosPorIAtributoPadre(Long idAtributoPadre, List<Long> idsFiltroNivelDos);

    /**
     * Metodo que permite obtener un PddNivelAtributo por el numero del PddNivelAtributo del codigo de nivel 1 del PddNivel
     * @param numero           Long que respresenta el numero del pddNivelAtributo de primer nivel que se quiere buscar
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para realizar la consulta
     * @return un objeto PddNivelAtributo con la informacion correspondiente
     */
    PddNivelAtributo obtenerPorNumeroDePrimerNivelDeIdPlanDesarrollo(Long numero, Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener un PddNivelAtributo por el numero del PddNivelAtributo, el codigo_numero del PddNivel
     * y el identificador del pddnivelAtributo
     * @param numero          Long que respresenta el numero del pddNivelAtributo de primer nivel que se quiere buscar
     * @param codigoNumero    Long que represnta el codigoNumero del PddNivel al que esta asociado el PddNivelAtributo
     * @param idAtributoPadre Long que representa el identificador del atributopadre al que esta relacionado
     * @return un objeto PddNivelAtributo con la informacion correspondiente
     */
    PddNivelAtributo obtenerPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(Long numero, Long codigoNumero, Long idAtributoPadre);

    /**
     * Permite obtener la ponderacion total de todos los PddNivelAtributo de un nivel en especifico
     * @param idPddNivel Long que representa el identificador del nivel que se quieren obtener los atributos
     * @return un Float que corresponde a la suma de las ponderaciones de todos los PddNivelAtributo
     */
    Float obtenerPonderacionTotalDeTodosPorIdPddNivel(Long idPddNivel);

    /**
     * Permite obtener la ponderacion total de todos los PddNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @return un Float que corresponde a la suma de las ponderaciones de todos los PddNivelAtributo Padre
     */
    Float obtenerPonderacionTotalDeTodosPorIAtributoPadre(Long idAtributoPadre);

    /**
     * Metodo que permite obtener todos los pddNivelAtributo segun su padre y segun la entidad. (Esta consulta se utiliza
     * en el capitulo 16 de IP para traer los pddNivelAtributo filtrados por la entidad cuando esta es seleccionada)
     * @param idAtributoPadre Long que representa el identificador del atributo padre
     * @param codigoEntidad   String que representa el identificador de la entidad
     * @return una lista de pddNivelAtributo
     */
    List<PddNivelAtributo> obtenerTodosPorIdAtributoPadreYCodigoEntidad(Long idAtributoPadre, String codigoEntidad);

    /**
     * Metodo que permite obtener todos los pddNivelAtributo segun su nivel y segun la entidad. (Esta consulta se utiliza
     * en el capitulo 16 de IP para traer los todos pddNivelAtributo filtrados por la entidad cuando esta es seleccionada,
     * para mostrar todos los Atributos que pueden ser seleccionados como padre)
     * @param idPddNivel    Long que contiene el id del plan de desarrollo nivel para filtrar la consulta
     * @param codigoEntidad String que representa el identificador de la entidad
     * @return una lista de pddNivelAtributo
     */
    List<PddNivelAtributo> obtenerTodosPorIdPddNivelYCodigoEntidad(Long idPddNivel, String codigoEntidad);

    /**
     * Metodo que permite obtener todo los PddnivelAtributos filtrados por sus campos
     * @param pddNivelAtributoDTO Objeto de tipo PddNivelAtributoDTO con la informacion para filtrar
     * @param inicio              Long que representa la pagina de inicio para el paginado
     * @param limite              Integer que representa el liminte de registros para el paginado
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO obtenerTodosfiltrados(PddNivelAtributoDTO pddNivelAtributoDTO, Long inicio, Integer limite);

    /**
     * Metodo que permite obtener un pddNivelAtributo por su numero y por su identificador de pdlNivel. Como el retorno
     * es un solo objeto este metodo esta construido para obtener solo pddNivelAtributo de primer nivel pro su numero y
     * por su identificador PddNivel de primer nivel.
     * @param numeroNivelAtributo Long que representa el numero o consecutivo del nivel atributo
     * @param idPddNivel          Long que represneta el identificador del pdd nivel de primer nivel del pdd que se requiere
     * @return un objeto tipo PddNivelAtributo que contiene la informacion filtrada
     */
    PddNivelAtributo obtenerPorNumeroDePddNivelAtributoYIdPddNivel(Long numeroNivelAtributo, Long idPddNivel);

    /**
     * Metodos que permite obtener todos pddNivelAtributo por idPdd y por idNivel
     * @param idPlanDesarrollo Long que representa el ID plan distrital a filtrar
     * @param idPddNivel       Long que representa el ID nivel atributo a filtrar
     * @return Lista de resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddNivelAtributo> obtenerTodosPddNivelAtributoPorIdPddYPorNivel(Long idPlanDesarrollo, Long idPddNivel) throws SpddExceptions;

    /**
     * Metodo que consulta un nivel atributo por su ID y plan distrital para verificar que exista dicha relación
     * @param idPlanDesarrollo Long que representa el ID plan distrital a filtrar
     * @param idNivel          Long que representa el ID nivel atributo a filtrar
     * @return un objeto tipo PddNivelAtributo con el resultado obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributo consultarPddNivelAtributoPorIdYPDD(Long idPlanDesarrollo, Long idNivel) throws SpddExceptions;
}
