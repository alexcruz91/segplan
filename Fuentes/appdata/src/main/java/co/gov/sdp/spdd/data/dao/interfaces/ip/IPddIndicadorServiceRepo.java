package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Indicador de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Juan David
 * @version 1.0 20/03/2020
 */
public interface IPddIndicadorServiceRepo extends IOperacionesBasicasFacade<PddIndicador, Long> {

    /**
     * Metodo que valida que ya exista un indicador por los campos que se piden en los parametros
     * @param denominacion  String que representa el nombre del indicador
     * @param magnitud      BigDecimal que representa el campo a validar para obtener indicador
     * @param periodicidad  String que representa el campo a validar para obtener indicador
     * @param fuenteExterna Long que representa el campo a validar para obtener indicador
     * @param fuente        String que representa el campo a validar para obtener indicador
     * @param lineaBase     Long que representa el campo a validar para obtener indicador
     * @param magnitudLb    Bigdecimal que representa el campo a validar para obtener indicador
     * @param lineaBaseDesc String que representa el campo a validar para obtener indicador
     * @return si existe o no un indicador
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddIndicador> obtenerPddIndicadorMetaResultado(String denominacion, BigDecimal magnitud, String periodicidad,
                                                        Long fuenteExterna, String fuente, Long lineaBase, BigDecimal magnitudLb, String lineaBaseDesc)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los indicadores cargados de un archivo es decir los indicadores de la bateria
     * @return una lista de indicadores
     */
    List<PddIndicador> obtenerTodosCargadoDeArchivo();
}
