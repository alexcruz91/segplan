package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.spdd.data.model.ip.PddNivelAtribPpi;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Nivel Atrib Ppi de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 09/07/2020
 */
public interface IPddNivelAtribPpiServiceRepo extends IOperacionesBasicasFacade<PddNivelAtribPpi, Long> {

    /**
     * Metodo que permite obtener todos Pdd Nivel Atrib Ppi Por IdAtributo
     * @param idAtributo Long que contiene el id para filtrat la consulta
     * @return lista con los pdd filtrados
     */
    List<PddNivelAtribPpi> obtenerodosPddNivelAtribPpiPorIdAtributo(Long idAtributo);

    /**
     * Metodo que permite obtener Pdd Nivel Atrib Ppi Por Id Atributo Y Vigencia
     * @param idAtributo Long que contiene el id para filtrat la consulta
     * @param vigencia   String que representa el año o vigencia por la cual se quiere filtrar
     * @return objeto de tipo PddNivelAtribPpi que contiene los pdd filtrados
     */
    PddNivelAtribPpi obtenerPddNivelAtribPpiPorIdAtributoYVigencia(Long idAtributo, String vigencia);

}
