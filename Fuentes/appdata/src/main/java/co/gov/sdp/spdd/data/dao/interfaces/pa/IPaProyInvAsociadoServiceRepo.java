package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaProyInvAsociado;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Proy Inv Asociado que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 24/08/2020
 */
public interface IPaProyInvAsociadoServiceRepo
        extends IOperacionesBasicasFacade<PaProyInvAsociado, Long>, Serializable {

    /**
     * Metodo que me obtiene la informacion de un proyecto de inversion asociado a PA
     * @param codigo   Long que representa el identificador proyecto de inversion
     * @param version  Long que representa la Version actual cargada n PA
     * @return un objeto d e tipo PaProyInvAsociado con la informacion consultada
     */
    public PaProyInvAsociado obtenerPorVersionVigenciaYCodigo(Long codigo, Long version);

    /**
     * Metodo que permite obtener una asociacion de un proyecto de inversion a plan de accion por medio del codigo de
     * proyecto, codigo de entidad, identificador del plan de desarrollo y la vigencia o año de sociacion
     * @param codigoProyecto   Long que representa el codigo del proyecto de inversion
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el idenficador del proyecto de inversion
     * @return un objeto de tipo PaProyInvAsociado con la iformacion correspondiente
     */
    public PaProyInvAsociado obtenerProyectoInversionAsociado(Long codigoProyecto, String codigoEntidad,
                                                              Long idPlanDesarrollo);

    /**
     * Metodo que permite filtrar por algun campo en especifico y paginar los registros de PaProyInvAsociado
     * @param paProyInvAsociadoDTO objeto DTO de tipo PaProyInvAsociadoDTO que contiene la informacion para filtrar y paginar
     * @param inicio               long que indica la pagina
     * @param limite               Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    public FiltroDTO filtrarPorCampo(PaProyInvAsociadoDTO paProyInvAsociadoDTO, Long inicio, Integer limite);

    /**
     * Metodo que permite obtener una asociación de un proyecto de inversión a plan de acción por medio del identificador
     * de un proyecto de inversion
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo PaProyInvAsociado con la informacion correspondiente
     */
    public PaProyInvAsociado obtenerProyectoInversionAsociadoPorIdProyInv(Long idProyInversion);

    /**
     * Metodo que permite obtener todos PaProyInvAsociado por plan de desarrollo y entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return una lista de tipo PaProyInvAsociado que contiene la informacion filtrada
     */
    public List<PaProyInvAsociado> obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(Long idPlanDesarrollo,
                                                                                       String codigoEntidad);

    /**
     * Metodo que permite obtener todos PaProyInvAsociado por plan de desarrollo PROYECTO INVERSION y entidad
     * @param idPlanDesarrollo    Long que representa el identificador del plan de desarrollo
     * @param codigoEntidad       String que representa el codigo de la entidad
     * @param idProyectoInversion Long que representa el identidicador del proyecto de inversion
     * @return una lista de tipo PaProyInvAsociado que contiene la informacion filtrada
     */
    public List<PaProyInvAsociado> obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(
            Long idPlanDesarrollo, String codigoEntidad, Long idProyectoInversion);
}
