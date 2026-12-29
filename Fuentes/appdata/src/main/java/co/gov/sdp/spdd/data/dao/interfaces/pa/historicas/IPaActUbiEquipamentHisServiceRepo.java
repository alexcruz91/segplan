package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEquipamentHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Equipamient His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiEquipamentHisServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiEquipamentHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaActUbiEquipamentHis por idUbicación
     * @param idUbicacion            Long que representa el id de la ubicación
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiEquipamentHis que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEquipamentHis> obtenerTodosPaActUbiEquipamentoPorIdUbicacionHis(Long idUbicacion, Long idPlanAperturaAnterior)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaActUbiEquipamentHis por medio de su llave de unicidad entre equipamento y ubicacion
     * @param idUbicacion   Long que representa el id de la ubicación
     * @param idEquipamento Long que representa el id del equipamento
     * @return un objeto de tipo PaActUbiEquipamentHis con la información correspondiente o vacia en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEquipamentHis consultarPorIdEquipamentoEIdUbicacionHis(Long idUbicacion, Long idEquipamento) throws SpddExceptions;

}
