package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.GenericSelectDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegCondDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegCond;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Seg Cond que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/09/2020
 */
public interface IPaActUbiSegCondServiceRepo extends IOperacionesBasicasFacade<PaActUbiSegCond, Long>, Serializable {

    /**
     * Metodo que me permite obtener los PaActUbiSegCond asociados a un PaActUbiEtarioGrupo
     *
     * @param idEtGrupo Long que representa el identificador del grupo etario
     * @return una lista con los PaActUbiSegCond obtenidos
     */
    List<PaActUbiSegCond> obtenerPorIdEtGrupo(Long idEtGrupo);

    /**
     * Metodo que permite consultar Todos los Pa Act Ubi Seg Cond Por Id Seg Pob
     *
     * @param idSegPob Long que contiene el id SegPob para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO consultarTodosPaActUbiSegCondPorIdSegPob(Long idSegPob);

    /**
     * Metodo que permite consultar Todos Pa Act Ubi Seg Cond Por Id Seg Pob Y Id EtGrupo
     *
     * @param idSegPob  Long que contiene el id SegPob para filtrar la consulta
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @return una lista de tipo PaActUbiSegCond que contiene la informacion filtrada
     */
    List<PaActUbiSegCond> consultarTodosPaActUbiSegCondPorIdSegPobYIdEtGrupo(Long idSegPob, Long idEtGrupo);

    //********************* Junior Bonilla - Savne SAS - Reportes PA CRP CI*********************

    /**
     * Metodo que obtiene lista de todos los planes de desarrollo
     *
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getCRPSelectPdd();

    /**
     * Metodo que obtiene lista de entidades alcaldias
     *
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPACRPSelectEntidad();

    /**
     * Metodo que obtiene parametros para validacion de historico, actual por plan de desarrollo
     *
     * @param param String de uso general para enviar multiples valores separados por - tiene plan de desarrollo y entidad
     * @return una lista de tipo GenericoDTO con valores correspondientes
     */
    List<GenericSelectDTO> getPACRPGetParameters(String param);

    /**
     * Metodo que obtiene lista de proyectos por entidad
     *
     * @param param String de uso general para enviar multiples valores separados por - aunque actualmente solo se
     *              recibe el codigo de entidad
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPACRPSelectProject(String param);

    //********************* Junior Bonilla - Savne SAS - Reportes PA POAI*********************

    /**
     * Metodo que obtiene lista de anios por plan de desarrollo
     *
     * @param pdd String que representa el plan de desarrollo para filtrar
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectAnio(String pdd);

    /**
     * Metodo que obtiene lista de entidades
     *
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectEntidad();

    /**
     * Metodo que obtiene validacion de entidades si es alcaldia o no
     *
     * @param entidad String que representa la entidad para validar
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectValidarEntidad(String entidad);

    /**
     * Metodo que obtiene lista de localidades
     *
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectLocalidad();

    /**
     * Metodo que obtiene lista de ubicaciones UPZ por localidad
     *
     * @param localidad String que representa la ocalidad para filtrar
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectUpz(String localidad);

    /**
     * Metodo que obtiene lista de ubicaciones UPR por localidad
     *
     * @param localidad String que representa la localidad para filtrar
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectUpr(String localidad);

    /**
     * Metodo que obtiene lista de departamentos
     *
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectDepartamento();

    /**
     * Metodo que obtiene lista de municipios por departamento
     *
     * @param departamento String que representa el departamento para filtrar los municipios
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectMunicipio(String departamento);

    /**
     * Metodo que obtiene lista de ubicaciones por municipio y departamento
     *
     * @param param String que contiene la informacion del departamento y municipio
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectUbicaciones(String param);

    /**
     * Metodo que obtiene lista de Proyectos dependiendo de anio de vigencia, id_entidad, anio y plan de desarrollo
     *
     * @param para String de uso general para enviar multiples valores separados por - contiene id_entidad, anio, plan
     *             de desarrollo y anio de vigencia
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectProyecto(String para);

    /**
     * Metodo que obtiene lista de sectores
     *
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectSector();

    /**
     * Metodo que obtiene lista de entidades por sector
     *
     * @param sector String que representa el sector para filtrar las entidades
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectEntidadSec(String sector);

    /**
     * Metodo que obtiene lista de nombres de los niveles del plan de desarrollo de cod_nivel 1
     *
     * @param para String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectNivel1(String para);

    /**
     * Metodo que obtiene lista de nombres de los niveles del plan de desarrollo de cod_nivel 2
     *
     * @param para String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaPOAISelectNivel2(String para);

    //*********************Fernando Manjarres Reportes PA IA*********************

    /**
     * Metodo que permite obtener version select Pa IA
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaIaSelectVersion(String param);

    /**
     * Metodo que permite obtener la fecha seleccionada Pa Ia
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaIaSelectFecha(String param);

    /**
     * Metodo que permite obtener la entidad seleccionada Pa Ia
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaIaSelectEntidad(String param);

    /**
     * Metodo que permite obtener el proyecto seleccionado Pa Ia
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaIaSelectProyecto(String param);

    /**
     * Metodo que permite obtener el tipo de seleccion Pa Ia
     *
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaIaSelectTipo();

    /**
     * Metodo que permite obtener dia Pa Ia por plan
     *
     * @param planificacion String que contiene el id de la planificacion para filtrar la consulta
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaIaDateByPlan(String planificacion);
    //********************* Junior Bonilla - Savne SAS - Reportes PA UI*********************

    /**
     * Metodo que obtiene lista entidades del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo
     * @return una lista de select Generico con resultados obtenidos
     */
    List<GenericSelectDTO> getPaUISelectEntidad(String param);

    /**
     * Metodo que obtiene lista proyectos del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo
     * @return una lista de select Generico con resultados obtenidos
     */
    List<GenericSelectDTO> getPaUISelectProyecto(String param);

    /**
     * Metodo que obtiene lista Metas del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo
     * @return una lista de select Generico con resultados obtenidos
     */
    List<GenericSelectDTO> getPaUISelectMetas(String param);

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 3
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el  plan de desarrollo, nivel 2
     * @return una lista de select Generico con resultados obtenidos
     */
    List<GenericSelectDTO> getPaUISelectNivel3(String param);

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 4
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo,nivel 3
     * @return una lista de select Generico con resultados obtenidos
     */
    List<GenericSelectDTO> getPaUISelectNivel4(String param);

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 5
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el  plan de desarrollo,nivel 4
     * @return una lista de select Generico con resultados obtenidos
     */
    List<GenericSelectDTO> getPaUISelectNivel5(String param);

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 6
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 5
     * @return una lista de select Generico con resultados obtenidos
     */
    List<GenericSelectDTO> getPaUISelectNivel6(String param);

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 7
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 6
     * @return una lista de select Generico con resultados obtenidos
     */
    List<GenericSelectDTO> getPaUISelectNivel7(String param);


    //********************* Junior Bonilla - Savne SAS - Reportes PA CG*********************

    /**
     * Metodo que obtiene lista Proceso que se realiza a las planificaciones del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo y anio
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCgSelectVersion(String param);

    /**
     * Metodo que obtiene lista de Fechas de reporte de proceso del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio y version
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCgSelectFecha(String param);

    /**
     * Metodo que obtiene lista de entidades del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio y version
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCgSelectEntidad(String param);

    /**
     * Metodo que obtiene lista de Nombres de los niveles del plan de desarrollo del modulo de reportes Componente de gestion nivel 1
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version y planificacion
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCgSelectNivel1(String param);

    /**
     * Metodo que obtiene lista de Nombres de los niveles del plan de desarrollo del modulo de reportes Componente de gestion nivel 2
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo,
     *              anio, version, planificacion y nivel 1
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCgSelectNivel2(String param);

    /**
     * Metodo que obtiene lista de Sectores de clasificación de las entidades del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo,
     *              anio, version, planificacion
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCgSelectSector(String param);

    /**
     * Metodo que obtiene lista de entidades alcaldias del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo,
     *              anio, version, planificacion
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCgSelectAlcaldia(String param);

    /**
     * Metodo que obtiene lista de lineas de inversion del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo,
     *              anio, version, alcaldia y planificacion
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCgSelectLineaInversion(String param);


    /**
     * Metodo que obtiene lista de equipamientos del modulo de reportes Ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, entidad y proyecto
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaUiSelectEquipamiento(String param);

    /**
     * Metodo que obtiene estado de planificacion del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el version, planificacion y entidad
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCgSelectValidatePLanificaion(String param);

    //********************* Junior Bonilla - Savne SAS - Reportes PA CT*********************

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de tareas nivel 1
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo,
     *              anio y entidad
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCtSelectNivel1(String param);

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de tareas nivel 2
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo,
     *              y nivel 1
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCtSelectNivel2(String param);

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de tareas nivel 3
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo,
     *              nivel 1 y nivel 2
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCtSelectNivel3(String param);

    /**
     * Metodo que obtiene cantidad de niveles de un plan de desarrollo de nivel 3 del modulo de reportes cronograma de tareas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte y plan de desarrollo
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCtSelectnivelsPdd(String param);

    /**
     * Metodo que obtiene lista de Proyectos de inversión del modulo de reportes cronograma de tareas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio y entidad
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     */
    List<GenericSelectDTO> getPaCtSelectProyecto(String param);

    //*********************Fernando Manjarres Reportes PA Corpodesarrollo*********************

    /**
     * Metodo que permite obtener el plan de desarrollo del Pa Ci
     *
     * @param reporte String que contiene el reporte para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaCiSelectPdd(String reporte);

    /**
     * Metodo que permite obtener el año del Pa Ci
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaCiSelectAnio(String pdd);

    /**
     * Metodo que permite obtener la version del Pa Ci
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaCiSelectVersion(String pdd);

    /**
     * Metodo que permite obtener la fecha del Pa Ci
     *
     * @param para String que contien el paramentro general para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaCiSelectFecha(String para);

    /**
     * Metodo que permite obtener la entidad del Pa Ci
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaCiSelectEntidad(String pdd);

    /**
     * Metodo que permite obtener el sector del Pa Ci
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaCiSelectSector(String pdd);

    /**
     * Metodo que permite obtener el nivel 1 del Pa Ci
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaCiSelectNivel1(String pdd);

    /**
     * Metodo que permite obtener el nivel 2 del Pa Ci
     *
     * @param nivel1 String que contien el id del nivel 1 para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaCiSelectNivel2(String nivel1);

    /**
     * Metodo que permite obtener el nivel 2 del Pa Ci
     *
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorIdEtGrupo(Long idEtGrupo);


    //*********************Fernando Manjarres Reportes PA Corpodesarrollo UI*********************

    /**
     * Metodo que permite obtener el Tema T del Pa Ui
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectTemaT(String pdd);

    /**
     * Metodo que permite obtener la politica del del Pa Ui
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectPolitica(String pdd);

    /**
     * Metodo que permite obtener el proyecto del Pa Ui
     *
     * @param para String que contien el paramentro general para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectProyecto(String para);

    /**
     * Metodo que permite obtener el grupo etario del Pa Ui
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectEtario(String pdd);

    /**
     * Metodo que permite obtener las condiciones del del Pa Ui
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectCondiciones(String pdd);

    /**
     * Metodo que permite obtener la localizacion del Pa Ui
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectLocalizacion(String pdd);

    /**
     * Metodo que permite obtener la localidad del del Pa Ui
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectLocalidad(String pdd);

    /**
     * Metodo que permite obtener la UPZ del Pa Ui
     *
     * @param localidad String que contien la localidad para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectUPZ(String localidad);

    /**
     * Metodo que permite obtener el UPR del del Pa Ui
     *
     * @param localidad String que contien la localidad para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectUPR(String localidad);

    /**
     * Metodo que permite obtener el departamento del Pa Ui
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectDepartamento(String pdd);

    /**
     * Metodo que permite obtener el municipio del Pa Ui
     *
     * @param depa String que contien el departamento para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectMunicipio(String depa);

    /**
     * Metodo que permite obtener el nivel del Pa Ui
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectNivel(String pdd);

    /**
     * Metodo que permite obtener el nivel V del Pa Ui
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectNivelV(String pdd);

    /**
     * Metodo que permite obtener Meta P del Pa Ui
     *
     * @param pdd String que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<GenericSelectDTO> getPaUiSelectMetaP(String pdd);

    /**
     * Metodo que permite obtener todos los seguimientos de Grupos/situaciones/condiciones/sectores asociados a la ubicacion,
     * planificacion y grupo etario
     *
     * @param idUbicacion     Long que representa el ID de la ubicación asociada
     * @param idPlanificacion Long que representa el ID de la planificacion asociada
     * @param idUbiEtario     Long que representa el ID ubi etario asociado
     * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
     */
    List<PaActUbiSegCond> obtenerTodosPorUbicacionPlanificacionYUbiEtario(Long idUbicacion, Long idPlanificacion, Long idUbiEtario);

    /**
     * Consulta la lista de seguimientos de la población por proyecto de inversión ordenados del mas reciente al mas antiguo
     *
     * @param idEtnico        ID etnico BP a filtrar
     * @param idProyInversion ID proyecto inversion a filtrar
     * @param idLsPoblacion   Long que representa el ID lista simple de poblacion asociada
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaActUbiSegCond> consultarTodosPaActUbiSegCondPorBpIdEtnico(Long idEtnico, Long idProyInversion, Long idLsPoblacion) throws SpddExceptions;
}
