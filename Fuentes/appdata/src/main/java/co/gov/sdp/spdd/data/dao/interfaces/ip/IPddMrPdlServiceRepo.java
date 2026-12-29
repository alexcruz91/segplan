package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrPdlDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMrPdl;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mr Pdl de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 13/09/2020
 */
public interface IPddMrPdlServiceRepo extends IOperacionesBasicasFacade<PddMrPdl, Long> {

    /**
     * Metodo que permite obtener todos los metaResultados asociados a un PDL por medio del atributo de nivel, filtrados y paginados
     * @param pddMrPdlDTO objeto de tipo PddMrPdlDTO que contiene la informacion para realizar la paginacion
     * @param inicio      Long que representa el inicio del paginado
     * @param limite      Integer que representa el final del paginado
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO obtenerTodosFiltrados(PddMrPdlDTO pddMrPdlDTO, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria de las ponderaciones de la meta resultado asociado a un pdlNivelAtributo
     * de ultimo nivel decri a un proyecto estrategico local
     * @param idProyEstrategicoLocal Long que represneta el identificador del pdlNivelAtributo de utlimo nivel
     * @return un Float que contiene la sumatoria de las ponderaciones
     */
    BigDecimal sumarPonderacionesMetaResultadoAsociadasAProyectoEstrategicoLocal(Long idProyEstrategicoLocal);

    /**
     * Metodo que permite obtener un meta resultado asociado a un proyecto estrategico local por medio de sus identificadores
     * @param idMetaResultado        Long que respresnte el identificador de la meta resultado
     * @param idProyEstrategicoLocal Long que representa el identificador del proyecto estrategico local
     * @return un objeto de tipo PddMrPdl
     */
    PddMrPdl obtenerPorIdMetaResultadoYIdProyectoEstrategicoLocal(Long idMetaResultado, Long idProyEstrategicoLocal);

    /**
     * Metodo que permite consutar en la BD la lista de PddMrPdl que estan desbalanceadas
     * @param idPlanLocal Long que representa el identificador del plan local para filtrar la consulta
     * @return una lista de PddMrPdl con la informacion correspondiente
     */
    List<PddMrPdl> obtenerTodosDesbalanceados(Long idPlanLocal);

    /**
     * Metodo que permite obtener todas las PddMrPdl segun el identificador del proyecto estrategico local
     * @param idProyEstrategicoLocal Long que representa el identificador del proyecto estrategico local
     * @return una lista de PddMrPdl
     */
    List<PddMrPdl> obtenerTodosPorIdProyectoEstrategicoLocalParaFuncionalidadDeBalanceo(Long idProyEstrategicoLocal);

    /**
     * Consulta asociaciones de una meta resultado si fue creada en PDL
     *
     * @param idMetaResultado ID meta resultado a filtrar
     * @return Resultados obtenidos
     */
    List<PddMrPdl> consultarPddMrPdlCreadasPorIdMetaResultado(Long idMetaResultado);
}
