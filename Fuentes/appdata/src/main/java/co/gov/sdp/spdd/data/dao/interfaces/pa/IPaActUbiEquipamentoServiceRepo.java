package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEquipamento;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Equipamiento que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 22/09/2020
 */
public interface IPaActUbiEquipamentoServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiEquipamento, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaActUbiEquipamento por idUbicacion
     * @param idUbicacion Long que representa el identificador de la ubicación
     * @return una lista de tipo PaActUbiEquipamento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEquipamento> obtenerTodosPaActUbiEquipamentoPorIdUbicacion(Long idUbicacion)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar todos los PaActUbiEquipamento enviados por parametro
     * @param lista lista de tipo PaActUbiEquipamento a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void guardarTodosPaActUbiEquipamento(List<PaActUbiEquipamento> lista) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaActUbiEquipamento por medio de su llave de unicidad entre equipamento y ubicacion
     * @param idUbicacion   Long que representa el id de la ubicación
     * @param idEquipamento Long que representa el id del equipamento
     * @return una objeto de tipo PaActUbiEquipamento con la informacion correspondiente o vacia en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEquipamento consultarPorIdEquipamentoEIdUbicacion(Long idUbicacion, Long idEquipamento) throws SpddExceptions;

}
