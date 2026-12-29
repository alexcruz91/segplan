package co.gov.sdp.spdd.data.dao.interfaces.ip;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al plan de desarrollo Local que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Jose Alvaro Rodriguez
 * @version 1.0 05/03/2020
 */
public interface IPdlServiceRepo extends IOperacionesBasicasFacade<Pdl, Long>, Serializable {

    /**
     * Metodo que permite filtrar por algun campo en especifico de Pdl
     *
     * @param pdlDTO objeto DTO de tipo PdlDTO que contiene la informacion para filtrar.
     * @param inicio long que indica la pagina
     * @param limite Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions Excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PdlDTO pdlDTO, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Pdls por un estado en especifico
     *
     * @param idEstado Long que representa el estado por el cual se piensa filtrar o discriminar los pdds
     * @return una lista de Pdl que contiene todos los planes que corresponden al estado o null en caso de que no exista ninguna pdd
     * @throws SpddExceptions Excepcion general de Segplan
     */
    List<Pdl> obtenerPdlsPorEstado(Long idEstado) throws SpddExceptions;

    /**
     * Metodo que permite consultar los PDL de una entidad
     *
     * @param codigoEntidad  String que representa el codigo de la entidad por el cual se quiere hacer la busqueda
     * @param idLsEstadoPlan Long que contiene el id ls del estado del plan para filtrar la consulta
     * @return una lista de entidades PDL correspondientes a la busqueda o null en caso contrario
     */
    List<Pdl> obtenerPorIdLsEstadoPlanYCodigoEntidad(Long idLsEstadoPlan, String codigoEntidad);

    /**
     * Metodo que permite consultar los PDL por una entidad y el argumento del estado del plan
     *
     * @param argumento     String que representa el argumento del estado del plan local
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return una lista de Pdl
     */
    List<Pdl> obtenerPorArgumentoLsEstadoPlanYCodigoEntidad(String argumento, String codigoEntidad);


    /**
     * Metodo que permite obtenre todos los PDL New
     *
     * @return una lista de tipo Pdl que contiene la informacion requerida
     */
    List<Pdl> obtenerTodosOrdenadosPorPdlASC();

    /**
     * Consulta los PDL existentes por estado, entidad y que sean diferentes a un PDL determinado
     *
     * @param idEstadoVigente ID ls estado vigente
     * @param codigoEntidad   codigo entidad a filtrar
     * @param idPlanLocal     ID PDL a filtrar
     * @return resultados obtenidos
     */
    List<Pdl> consultarPdlPorIdLsEstadoPlanYCodigoEntidadDiferenteIdPdl(Long idEstadoVigente, String codigoEntidad, Long idPlanLocal);

    /**
     * Consulta el PDL asociado a un nivel atributo de PDL
     *
     * @param idNivelAtributoPDL ID nivel atributo a filtrar
     * @return resultado obtenido
     */
    Pdl consultarPdlPorIdNivelAtributo(Long idNivelAtributoPDL);

    /**
     * Ejecuta el procedimiento almacenado encargado de pasar la estructura completa de PDD a PDL
     *
     * @param idPdd      ID plan desarrollo distrital a filtrar
     * @param idPdl      ID plan local destino
     * @param numNiveles Numero de niveles autorizados para copiar en PDL
     */
    void pasarEstructuraCompletaPddAPdl(Long idPdd, Long idPdl, Long numNiveles);
}
