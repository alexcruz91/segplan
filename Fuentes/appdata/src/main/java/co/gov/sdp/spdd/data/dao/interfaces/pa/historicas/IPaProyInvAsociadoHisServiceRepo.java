package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaProyInvAsociadoHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Proy Inv Asociado His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 01/09/2022
 */
public interface IPaProyInvAsociadoHisServiceRepo
        extends IOperacionesBasicasFacade<PaProyInvAsociadoHis, Long>, Serializable {

    /**
     * Metodo que consulta los historicos de ponderacion de PA asociados al proyecto de inversion
     * @param idProyInversion Long que representa el ID proyecto inversion a filtrar
     * @return una lista de resultados obtenidos
     */
    List<PaProyInvAsociadoHis> obtenerPorProyectoInversion(Long idProyInversion);

    /**
     * Metodo que permite filtrar por algun campo en especifico y paginar los registros de PaProyInvAsociado
     * @param paProyInvAsociadoDTO objeto DTO de tipo PaProyInvAsociadoDTO que contiene la informacion para filtrar y paginar
     * @param inicio               long que indica la pagina
     * @param limite               Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PaProyInvAsociadoDTO paProyInvAsociadoDTO, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite obtener una asociacion de un proyecto de inversion a plan de accion por medio del codigo de
     * proyecto, codigo de entidad, identificador del plan de desarrollo y la vigencia o año de sociacion historico
     * @param codigoProyecto   Long que representa el codigo del proyecto de inversion
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el idenficador del proyecto de inversion
     * @param idPlanApertura   ID plan apertura a filtrar
     * @return un objeto de tipo PaProyInvAsociado con la iformacion correspondiente
     */
    PaProyInvAsociadoHis obtenerProyectoInversionAsociado(Long codigoProyecto, String codigoEntidad, Long idPlanDesarrollo, Long idPlanApertura);

    /**
     * Metodo que consulta la ponderacion historica por proyecto y plan apertura
     * @param idProyInversion Long que representa el ID proyecto inversion a filtrar
     * @param idPlanApertura  Long que representa elID plan apertura a filtrar
     * @return una lista de resultados obtenidos
     */
    PaProyInvAsociadoHis obtenerProyectoInversionAsociadoPorIdProyInvHis(Long idProyInversion, Long idPlanApertura);

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaProyInvAsociado por plan de
     * desarrollo y entidad
     *
     * @param idPlanDesarrollo       Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad          String que representa el codigo de la entidad
     * @param idPlanAperturaAnterior ID plan apertura historico a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    List<PaProyInvAsociadoHis> obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadHis(
            Long idPlanDesarrollo, String codigoEntidad, Long idPlanAperturaAnterior);

    PaProyInvAsociadoHis obtenerProyectoInversionAsociadoSeguimiento(Long codigoProyecto, String codigoEntidad, Long idPlanDesarrollo, Long idPlanApertura);
}
