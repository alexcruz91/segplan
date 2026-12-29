package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PdlNivelAtributo;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Nivel Atributo de un plan de desarrollo Local que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 04/05/2020
 */
public interface IPdlNivelAtributoServiceRepo extends IOperacionesBasicasFacade<PdlNivelAtributo, Long> {

    /**
     * Metodo que permite obtener todos los PdlNivelAtributo de un nivel en especifico en orden ascendente
     * @param idPdlNivel Long que representa el identificador del nivel que se quieren obtener los atributos
     * @param paginador  objeto de tipo Pageable que contiene la informacion para paginar
     * @return un objeto de tipo PdlNivelAtributo que contiene la informacion correspondiente
     */
    Page<PdlNivelAtributo> obtenerTodosPorIdPdlNivelAtributoPaginado(Long idPdlNivel, Pageable paginador);

    /**
     * Permite obtener todos los PdlNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @param paginador       objeto de tipo Pageable que contiene la informacion para paginar
     * @return un objeto de tipo PdlNivelAtributo que contiene la informacion correspondiente
     */
    Page<PdlNivelAtributo> obtenerTodosPorIdAtributoPadrePaginado(Long idAtributoPadre, Pageable paginador);

    /**
     * Metodo que permite obetner un PdlNivelAtributo por medio de la denominacion y del identificador del nivel al que esta relacionado
     * @param denominacion String que representa la denominacion del nivel atributo
     * @param idPdlNivel   Long que representa el identificador del pdlNivel al que esta asociado el atributo nivel
     * @return un objeto de tipo PdlNivelAtributo con la informacion correspondiente.
     */
    PdlNivelAtributo obtenerPorDenominacionYIdPdlNivel(String denominacion, Long idPdlNivel);

    /**
     * Metodo que permite filtrar por algun campo en especifico de PdlNivelAtributo
     * @param pdlNivelAtributoDTO objeto DTO de tipo PdlNivelAtributoDTO que contiene la informacion para filtrar.
     * @param inicio              long que indica la pagina
     * @param limite              Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO obtenerTodosFiltrado(PdlNivelAtributoDTO pdlNivelAtributoDTO, Long inicio, Integer limite);

    /**
     * Permite obtener todos los PdlNivelAtributo de un nivel en especifico en orden ascendente
     * @param idPdlNivel Long que representa el identificador del nivel que se quieren obtener los atributos
     * @return una lista de tipo PdlNivelAtributo
     */
    List<PdlNivelAtributo> obtenerTodosPorIdPdlNivel(Long idPdlNivel);

    /**
     * Permite obtener todos los PdlNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @return una lista de tipo PdlNivelAtributo
     */
    List<PdlNivelAtributo> obtenerTodosPorIdAtributoPadre(Long idAtributoPadre);

    /**
     * Metodo que permite obetner un PdlNivelAtributo por medio del numeoro, el identificador del nivel y el
     * identificador del pdl atributo padre al que esta relacionado
     * @param numero          Long que representa el numero del nivel atributo
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que contiene el id para filtrat la consulta
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente.
     */
    PdlNivelAtributo obtenerPorNumeroYIdPddNivelYIdAtributoPadre(Long numero, Long idPddNivel, Long idAtributoPadre);

    /**
     * Metodo que permite obtener todos los PdlNivelAtributo que esten desbalanceados, es decir que el campo sumPond sea diferente de 100
     * @param idPlanLocal Long que representa el identificador del plan local para filtrar la consulta
     * @return una lista de tipo PdlNivelAtributo
     */
    List<PdlNivelAtributo> obtenerTodosDesbalanceados(Long idPlanLocal);

    /**
     * Metodo que permite obtener un pdlNivelAtributo por el numero o consecutivo que tiene, y por el numero o consecutivo de su nivelAtributo padre.
     * @param numeroNivelAtributo      Long que representa el numeor o consecutivo del nivel atributo
     * @param numeroNivelAtributoPadre Long que representa el numeor o consecutivo del nivel atributo padre
     * @param idPlanLocal              Long que represneta el identificador del plan local del cual se desea consultar el pdl nivel atributo
     * @return un objeto de tipo PdlNivelAtributo que contiene la informacion filtrada
     */
    PdlNivelAtributo obtenerPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(Long numeroNivelAtributo, Long numeroNivelAtributoPadre, Long idPlanLocal);

    /**
     * Metodo que permite obtener un pdlNivelAtributo por su numero y por su identificador de pdlNivel. Como el retorno es un solo objeto este
     * metodo esta construido para obtener solo pdlNivelAtributo de primer nivel pro su numero y por su identificador PdlNivel de primer nivel.
     * @param numeroNivelAtributo Long que representa el numero o consecutivo del nivel atributo
     * @param idPdlNivel          Long que represneta el identificador del pdl nivel de primer nivel del pdl que se requiere
     * @return un objeto de tipo PdlNivelAtributo que contiene la informacion filtrada
     */
    PdlNivelAtributo obtenerPorNumeroDePdlNivelAtributoYIdPdlNivel(Long numeroNivelAtributo, Long idPdlNivel);

    /**
     * Metodo que permite obtener la ponderacion total de todos los PdlNivelAtributo de un nivel en especifico
     * @param idPdlNivel Long que representa el identificador del nivel que se quieren obtener los atributos
     * @return un Float que corresponde a la suma de las ponderaciones de todos los PddNivelAtributo
     */
    Float obtenerPonderacionTotalDeTodosPorIdPddNivel(Long idPdlNivel);

    /**
     * Metodo que permite obtener la ponderacion total de todos los PdlNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @return un Float que corresponde a la suma de las ponderaciones de todos los PddNivelAtributo
     */
    Float obtenerPonderacionTotalDeTodosPorIAtributoPadre(Long idAtributoPadre);

}
