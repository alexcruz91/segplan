package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.PddNivelAtribEntPpi;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Nivel Atrib Ent Ppi de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 11/08/2020
 */
public interface IPddNivelAtribEntPpiServiceRepo extends IOperacionesBasicasFacade<PddNivelAtribEntPpi, Long> {

    /**
     * Metodo que permite consultar un PddNivelAtribEntPpi por medio del identificador del nivel atributo,
     * la vigencia y el código de la entidad
     * @param idAtributo    Long que representa el identificador del PddNivelAtributo del PddNivelAtribEntPpi que se desea obtener
     * @param vigencia      String que representa la vigencia del PddNivelAtribEntPpi que se desea obtener
     * @param codigoEntidad String que representa el codigo de la entidad del PddNivelAtribEntPpi que se desea obtener
     * @return un objeto de tipo PddNivelAtribEntPpi con la información o null en caso contrario
     */
    PddNivelAtribEntPpi obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(Long idAtributo, String vigencia, String codigoEntidad);

    /**
     * Metodo que permite obtener todos los registros relacionados a un pddNivelAtributo
     * @param idAtributo Long que representa el identificador del pddNivelAtributo
     * @return una lista con la informacion correspondiente
     */
    List<PddNivelAtribEntPpi> obtenerTodosPorIdAtributo(Long idAtributo);

    /**
     * Metodo que permite obtener todos los registros relacionados a un pddNivelAtribEnt segun su entidad
     *
     * @param codigoEntidad String que representa el identificador de la entidad
     * @return una lista con la informacion correspondiente
     */
    List<PddNivelAtribEntPpi> obtenerTodosPorCodigoEntidad(String codigoEntidad);

    /**
     * Metodo que permite obtener todos los  registros de PddNivelAtribEntPpi segun la entidad e identificador de pddAtributo
     * @param idAtributo    Long que representa el identificador del pddAtributo
     * @param codigoEntidad String que representa el identificador de la entidad
     * @return una lista de PddNivelAtribEntPpi
     */
    List<PddNivelAtribEntPpi> obtenerTodosPorIdAtributoYCodigoEntidad(Long idAtributo, String codigoEntidad);
}
