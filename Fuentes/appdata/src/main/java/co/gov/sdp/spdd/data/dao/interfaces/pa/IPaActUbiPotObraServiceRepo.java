package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.pa.PaActUbiPotObra;
import co.gov.sdp.spdd.data.model.pa.PaActUbiTransv;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Pot Obra que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/2020
 */
public interface IPaActUbiPotObraServiceRepo extends IOperacionesBasicasFacade<PaActUbiPotObra, Long>, Serializable {

    /**
     * Metodo que permite obtener el PaActUbiPotObra por idNivel
     * @param idNivel Long que contiene el id Nivel para filtrar la consulta
     * @return una lista de tipo PaActUbiPotObra que contiene la informacion filtrada
     */
    List<PaActUbiPotObra> obtenerPorIdNivel(Long idNivel);

    /**
     * Metodo que permite obtener el PaActUbiPotObra por idPaUbicacion
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idPiObraPot   Long que representa el primary key de la relación
     * @return un objeto de tipo PaActUbiPotObra que contiene la informacion filtrada
     */
    PaActUbiPotObra obtenerPorIdPaUbicacion(Long idPaUbicacion, Long idPiObraPot);

    /**
     * Metodo que permite obtener el PaActUbiPotObra por idPaUbicacion
     * @param idPaUbicacion Long que representa el identificador de la pa ubicacion
     * @return una lista de tipo PaActUbiPotObra asociada contiene la informacion filtrada
     */
    List<PaActUbiPotObra> obtenerPorIdPaActUbicacion(Long idPaUbicacion);

    /**
     * Metodo que permite obtener una lista PaActUbiPotObra asociados a una actividad
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return una lista de tipo PaActUbiPotObra que contiene la informacion filtrada
     */
    List<PaActUbiPotObra> obtenerTodosPorIdPaActividad(Long idPaActividad);

    /**
     * Metodo que permite consultar Pa Act Ubi Pot Obra Por Id Pi Obra Pot
     * @param idPiObraPot Long que representa el primary key de la relación
     * @return una lista de tipo PaActUbiPotObra que contiene la informacion filtrada
     */
    List<PaActUbiPotObra> consultarPaActUbiPotObraPorIdPiObraPot(Long idPiObraPot);
}
