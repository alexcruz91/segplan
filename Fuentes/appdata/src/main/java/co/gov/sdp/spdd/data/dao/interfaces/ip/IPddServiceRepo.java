package co.gov.sdp.spdd.data.dao.interfaces.ip;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.GenericSelectDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Alexander Leal
 * @version 1.0 18/02/2020
 */
public interface IPddServiceRepo extends IOperacionesBasicasFacade<Pdd, Long>, Serializable {

    /**
     * Metodo que permite obtener Todos los Pdd
     *
     * @return un listado de tipo Pdd que contiene todos los planes de desarrollo
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Pdd> obtenerTodosPdd() throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Estado Vigente y Finalizado
     *
     * @param vigente    Long que contiene la vigente para filtrar la consulta
     * @param finalizado Long que contiene el finalizado para filtrar la consulta
     * @return un listado de tipo Pdd que contiene todos los planes de desarrollo filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Pdd> obtenerPorEstadoVigenteyFinalizado(Long vigente, Long finalizado) throws SpddExceptions;

    /**
     * Metodo que permite filtrar por algun campo en especifico de Pdd
     *
     * @param pddDTO objeto DTO de tipo PddDTO que contiene la informacion para filtrar.
     * @param inicio long que indica la pagina
     * @param limite Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PddDTO pddDTO, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Pdds por un estado en especifico
     *
     * @param idEstado Long que representa el estado por el cual se piensa filtrar o discriminar los pdds
     * @return una lista de Pdd que contiene todos los planes que corresponden al estado o null en caso de que no exista ninguna pdd
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Pdd> obtenerPddsPorEstado(Long idEstado) throws SpddExceptions;

    /**
     * Metodo que permite consultar un PDD por el identifcador
     *
     * @param idPlan Long que represneta el identificador del plan de desarrollo a buscar
     * @return un objeto de Pdd con la informacion correspondiente
     */
    Pdd obtenerPorId(Long idPlan);

    /**
     * Metodo que permite obtenre todos los PDD en orden ascendente
     *
     * @return un listado de todos los planes de desarrollo ordenados de manera ascendente
     */
    List<Pdd> obtenerTodosOrdenadosASC();

    /**
     * Metodo que permite obtener el bloqueo de Carga de un pdd
     *
     * @param id Long que contiene el id del pdd para filtrar la consulta
     * @return un Long que contien el bloqueo de carga del plan de desarrollo filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    Long obtenerBloqueoCarga(Long id) throws SpddExceptions;

    /**
     * Metodo que consulta el pdd por version e id
     *
     * @param version          String que contiene la version para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id Plan Desarrollo para filtrar la consulta
     * @return Objeto de tipo Pdd que contiene el plan de desarrollo filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    Pdd obtenertPorVersionYId(String version, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite modificar los registros enviados en la lista
     *
     * @param lista Lista a modificar del pdd
     * @return una lista modificada de Pdd
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Pdd> modificarListaPdd(List<Pdd> lista) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PDD en orden ascendente siendo el primero el pdd activo
     *
     * @return un listado con los pdd ordenados
     */
    List<GenericSelectDTO> obtenerTodosOrdenadosPorActivoASC();

    /**
     * Metodo que permite obtener todas Metas de Resultado de un Pdd
     *
     * @param idPlanDesarrollo Long que contiene el id del Plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos
     */
    List<GenericSelectDTO> obtenerMetasResultadoPdd(Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener todas las Metas de Resultado de un Producto
     *
     * @param idPlanDesarrollo Long que contiene el id del Plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos
     */
    List<GenericSelectDTO> obtenerMetasResultadoProducto(Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener todas las entidades a sosciadas al objeto Meta Resultado Producto
     *
     * @param idMetap Long Meta Resultado Producto para filtrar la consulta
     * @return un listado de Objetos select genéricos
     */
    List<GenericSelectDTO> obtenerEntidadesProducto(Long idMetap);

    /**
     * Metodo que permite obtener todos los sectores a sosciadas al objeto Meta Resultado Producto
     *
     * @param idMetap Long Meta Resultado Producto para filtrar la consulta
     * @return un listado de Objetos select genéricos
     */
    List<GenericSelectDTO> obtenerSectoresProducto(Long idMetap);

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @return un listado de Objetos select genéricos (Programas de gobierno)
     */
    List<GenericSelectDTO> obtenerProgramasGobiernoF01();

    /**
     * Metodo que permite obtener las Versiones F01 por id del plan de gobierno
     *
     * @param idPdg Long que representa el Plan de Gobierno (id PDD) para filtrar la consulta
     * @return un listado de Objetos select genéricos (Versiones)
     */
    List<GenericSelectDTO> obtenerVersionesF01(Long idPdg);

    /**
     * Metodo que permite obtener los Niveles F01 por id del plan de gobierno
     *
     * @param idPdg Long que representa el Plan de Gobierno (id PDD) para filtrar la consulta
     * @return un listado de Objetos select genéricos (Niveles)
     */
    List<GenericSelectDTO> obtenerNivelesF01(Long idPdg);

    /**
     * Metodo que permite obtener Niveles F01 01 por id del plan de gobierno
     *
     * @param idPdg Long que representa el lan de Gobierno (id PDD) para filtrar la consulta
     * @return un listado de Objetos select genéricos (Niveles)
     */
    List<GenericSelectDTO> obtenerNivelesF0101(Long idPdg);

    /**
     * Metodo que permite obtener los Componentes F01 por filtro
     *
     * @param para String que contiene los filtros para la ejecucion de la consulta
     * @return un listado de Objetos select genéricos (Componentes)
     */
    List<GenericSelectDTO> obtenerComponentesF01(String para);

    /**
     * Metodo que permite obtener los Sectores F01 por id del plan de gobierno
     *
     * @param idPdg Long que representa el Plan de Gobierno (id PDD) para filtrar la consulta
     * @return un listado de Objetos select genéricos (Sectores)
     */
    List<GenericSelectDTO> obtenerSectoresF01(Long idPdg);

    /**
     * Metodo que permite obtener los Sectores de reporte sector por id del plan de gobierno
     *
     * @param idPdg Long que representa el Plan de Gobierno (id PDD) para filtrar la consulta
     * @return un listado de Objetos select genéricos (Sectores)
     */
    List<GenericSelectDTO> obtenerSectores(Long idPdg);

    /**
     * Metodo que permite obtener todos los Pots 07
     *
     * @return un listado de Objetos select genéricos (Programas de gobierno)
     */
    List<GenericSelectDTO> obtenerPots07();

    /**
     * Metodo que permite obtener los Pdd 04 por id de plan de ordenamiento territorial
     *
     * @param idPot Long que representa el Plan de ordenamiento territorial (id POT) para filtrar la consulta
     * @return un listado de Objetos select genéricos (PDDs)
     */
    List<GenericSelectDTO> obtenerPdd04(Long idPot);

    /**
     * Metodo que permite obtener todas las Entidades dependientes del POT por id de plan de ordenamiento territorial
     *
     * @param idPot Long que representa el Plan de ordenamiento territorial (id POT) para filtrar la consulta
     * @return un listado de Objetos select genéricos (Entidades)
     */
    List<GenericSelectDTO> obtenerEntidad04(Long idPot);

    /**
     * Metodo que permite obtener las fechas de corte 09 por filtro
     *
     * @param para String que contiene los filtros para la ejecucion de la consulta
     * @return un listado de Objetos select genéricos (fecha)
     */
    List<GenericSelectDTO> obtenerFechaCorte09(String para);

    /**
     * Metodo que permite obtener el PDD entrante dependientes del PDD saliente
     *
     * @param idPddS Long que representa el PDD Saliente (idPddS) para filtrar la consulta
     * @return un listado de Objetos select genéricos (PDD Entrante)
     */
    List<GenericSelectDTO> obtenerPddE20(Long idPddS);

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel 16
     *
     * @param para String que contiene los filtros para la ejecucion de la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerComponentes16(String para);

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel 1_19
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerNivel1_19(Long idPdd);

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel 2_19
     *
     * @param idNivel2 Long que cotniene el id del nivel 2 para filtrar la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerNivel2_19(Long idNivel2);

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel 8_19
     *
     * @param idNivel8 Long que cotniene el id del nivel 8 para filtrar la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerNivel8_19(Long idNivel8);

    /**
     * Metodo que permite obtener las Entidades 21 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerEntidades21(Long idPdd);

    /**
     * Metodo que permite obtener las Entidades 23 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerEntidades23(Long idPdd);

    /**
     * Metodo que permite obtener los Temas 21 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerTemas21(Long idPdd);

    /**
     * Metodo que permite obtener los Subtemas 21 por id del plan de desarrollo
     *
     * @param para String que contiene los filtros para la ejecucion de la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerSubtemas21(String para);

    /**
     * Metodo que permite obtener las Ubicaciones 21 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerUbicaciones21(Long idPdd);

    /**
     * Metodo que permite obtener las Vigencias 22 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerVigencias22(Long idPdd);

    /**
     * Metodo que permite obtener los Nivel 2_23 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerNivel2_23(Long idPdd);

    /**
     * Metodo que permite obtener la Region 23 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos (Atributos de nivel)
     */
    List<GenericSelectDTO> obtenerRegion23(Long idPdd);

    /**
     * Metodo que permite obtener los Ocad 23 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> obtenerOcad23(Long idPdd);

    /**
     * Metodo que permite obtener los Bpin 23 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> obtenerBpin23(Long idPdd);

    /**
     * Metodo que permite obtener Proyect 23  por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> obtenerProyect23(Long idPdd);

    /**
     * Metodo que permite obtener Sector 23 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> obtenerSector23(Long idPdd);

    /**
     * Metodo que permite obtener Indicadores 24 por id del plan de desarrollo
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> obtenerIndicadores24(Long idPdd);

    /**
     * Metodo que permite obtener Vigencias 25 por el id del Pdl
     *
     * @param idPdl Long que contiene el id del Pdl para filtrar la consulta
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> obtenerVigencias25(Long idPdl);

    /**
     * Metodo que permite obtener Nivel 3_26
     *
     * @param idNivel2 Long que contiene el id del nivel 2 para filtrar la consulta
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> obtenerNivel3_26(Long idNivel2);

    /**
     * Metodo que permite obtener Pdd Saliente 20
     *
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> obtenerPddSaliente20();

    /**
     * Metodo que permite obtener Pdd Entrante 20
     *
     * @param idPddS Long que representa el PDD Saliente (idPddS) para filtrar la consulta
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> obtenerPddEntrante20(Long idPddS);

    /**
     * Metodo que permite obtener Entidades 20
     *
     * @param para String que contiene los filtros para la ejecucion de la consulta
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> obtenerEntidades20(String para);

    /**
     * Metodo que permite insertar Entidades Temp
     *
     * @param entidades Lista de entidades seguridad DTO a insertar
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> insertarEntidadesTemp(List<EntidadSeguridadDTO> entidades);

    /**
     * Metodo que permite eliminar Entidades Temp
     *
     * @param tabla String que contiene la tabla de la base de datos donde se alojan los valores a eliminar
     * @return un listado de Objetos select genéricos con la informacion requerida
     */
    List<GenericSelectDTO> eliminarEntidadesTemp(String tabla);

    /**
     * Metodo que permite ejecutar el SP_ACTUALIZA_V_PDD_NIVEL para actualizar los PDD y niveles para VC
     */
    void actualizarVPlanDesarrolloNivel();

    /**
     * Indica si la estructura del PDD contiene una localidad asociada
     *
     * @param idPlanDesarrollo ID PDD a filtrar
     * @param codigoEntidad Codigo localidad a filtrar
     * @return true si contiene localidad, false si no contiene localidad
     */
    boolean pddContieneLocalidad(Long idPlanDesarrollo, String codigoEntidad);

    /**
     * Metodo que permite obtener todas Metas de Resultado de un Proyecto estrategico
     *
     * @param idAtributo Long que contiene el id del Proyecto estrategico para filtrar la consulta
     * @param idPdd
     * @return un listado de Objetos select genéricos
     */
    List<GenericSelectDTO> obtenerMetasResultadoProyEstrategico(Long idAtributo, Long idPdd);
}
