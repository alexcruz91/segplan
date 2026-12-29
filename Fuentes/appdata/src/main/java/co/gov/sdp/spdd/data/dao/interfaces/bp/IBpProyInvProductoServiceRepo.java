package co.gov.sdp.spdd.data.dao.interfaces.bp;

import co.gov.sdp.spdd.data.model.bp.BpProyInvProducto;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a BpProyInvMetaPlan que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author eleal@sumset.com
 * @version 1.0 28/05/2020
 */
public interface IBpProyInvProductoServiceRepo extends IOperacionesBasicasFacade<BpProyInvProducto, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los BpProyInvProducto correspondientes a una metaplan
     *
     * @param idProyMetaPlan Long que representa el identificador de la meta plan por la que se piensa filtrar
     * @return una lista de BpProyInvProducto con la informacion correspondiente
     */
    List<BpProyInvProducto> obtenerTodosPorIdProyMetaPlan(Long idProyMetaPlan);

    /**
     * Metodo que permite obtener un BpProyInvProducto por medio de la unicidad de los campos de denominacion, maginitud y metaplan
     *
     * @param idLsDenominacion Long que representa el identificador del argumento de lista simple de denominacion
     * @param magnitud         Long que representa la maginitud
     * @param idProyMetaPlan   Long que representa el identificador de la meta plan
     * @return un objeto de tipo BpProyInvProducto con la informacion correspondiente
     */
    BpProyInvProducto obtenerPorIdLsDenominacionYMagnitudYIdProyMetaPlan(Long idLsDenominacion, Long magnitud, Long idProyMetaPlan);

    /**
     * Metodo que permite obtener un BpProyInvProducto por medio de la unicidad de los campos de denominacion, maginitud y metaplan
     *
     * @param idLsDenominacion Long que representa el identificador del argumento de lista simple de denominacion
     * @param idProyMetaPlan   Long que representa el identificador de la meta plan
     * @return un objeto de tipo BpProyInvProducto con la informacion correspondiente
     */
    BpProyInvProducto obtenerPorIdLsDenominacionYIdProyMetaPlan(Long idLsDenominacion, Long idProyMetaPlan);

    /**
     * Metodo que permite obtener todos los BpProyInvProducto correspondientes a un proyecto de inversion especifico
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BpProyInvProducto con la informacion correspondiente
     */
    List<BpProyInvProducto> obtenerTodosProductoPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite obtener todos los BpProyInvProducto correspondientes a un idLsDenominacion
     *
     * @param idLsDenominacion Long que representa el id de la lista simple de denominacion de un producto
     * @param idProyInversion  Long que representa el id proy inversion a filtrar
     * @return una lista de BpProyInvProducto
     */
    List<BpProyInvProducto> obtenerTodosPorIdLsDenominacionYProyecto(Long idLsDenominacion, Long idProyInversion);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los BpProyInvProducto
     * correspondientes a un identificador Ls Denominacion
     *
     * @param idLsDenominacion Long que representa el id de la lista simple de denominacion de un producto
     * @param idProyInversion  Long que representa el ID proy inversion a filtrar
     * @param idProducto       Long que representa el ID producto a descartar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    List<BpProyInvProducto> obtenerPorIdLsDenominacionYProyectoDiferenteIdProducto(
            Long idLsDenominacion, Long idProyInversion, Long idProducto);

    /**
     * Obtiene los productos por denominacion, metaplan y que sean diferentes al id producto enviado
     *
     * @param idLsDenominacion ID denominación a filtrar
     * @param idProyMetaPlan   id meta plan a filtrar
     * @param idProducto       id producto a descartar
     * @return resultados obtenidos
     */
    List<BpProyInvProducto> obtenerPorIdLsDenominacionYIdProyMetaPlanDiferenteBPProducto(
            Long idLsDenominacion, Long idProyMetaPlan, Long idProducto);

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña clasificacion
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Clasificacion diligenciadas
     */
    boolean pestaniaClasificacionDiligenciada(Long idProyecto);

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña identificacion del problema
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene identificacion del problema diligenciadas
     */
    boolean pestaniaIdentificacionProblemaDiligenciada(Long idProyecto);


    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña Fuentes de financiación
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Fuentes de financiación diligenciadas
     */
    boolean pestaniaFuentesFinanciaDiligenciada(Long idProyecto);

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña
     * Componentes de Inversion y Flujo Financiero
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Componentes de Inversion y Flujo Financiero diligenciadas
     */
    boolean pestaniaCompInversionFlujoDiligenciada(Long idProyecto);

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña Poblacion Objetivo
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Poblacion Objetivo diligenciadas
     */
    boolean pestaniaPoblacionObjetivoDiligenciada(Long idProyecto);

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la Ubicacion de la Inversion
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de UI diligenciadas
     */
    boolean pestaniaUbicacionInversionoDiligenciada(Long idProyecto);

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a Formulacion y Estudio
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Formulacion y Estudio diligenciadas
     */
    boolean pestaniaFormulacionEstudioDiligenciada(Long idProyecto);

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a Viabilidad
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Viabilidad diligenciadas
     */
    boolean pestaniaViabilidadDiligenciada(Long idProyecto);

    /**
     * Consulta si el proyecto tiene adjunto un certificado POT
     *
     * @param idProyInversion Proyecto inversion a consultar
     * @return True si tiene certificado
     */
    boolean tieneCertificadoPot(Long idProyInversion);
}


