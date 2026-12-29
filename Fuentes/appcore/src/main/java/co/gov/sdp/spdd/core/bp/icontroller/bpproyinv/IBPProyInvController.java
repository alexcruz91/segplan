package co.gov.sdp.spdd.core.bp.icontroller.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddPoliticaPublicaDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;
import net.sf.jasperreports.engine.JRException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Interface del controlador que expone los servicios al cliente. Esta interface
 * condensara los Capítulos 8,9,10 y 11 del modulo de BP.
 *
 * @author DANIE, Bryan
 * @version 1.0 01/04/2020
 */
public interface IBPProyInvController {

    /**
     * Metodo que permite consultar todos los BpProyectosInversion que esten en la
     * vista de VistaBpProyectoInversion
     *
     * @param peticion dto que contiene la informacion para realizar la consulta
     * @return un objeto genericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarProyectoInversionTodos(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite consultar todos los BpProyectosInversion que esten en la
     * vista de VistaBpProyectoInversion usando paginacion
     *
     * @param peticion dto que contiene la informacion para realizar la consulta
     * @return un objeto genericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarProyectoInversionTodosPaginado(@RequestBody BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite consultar todos los BpProyectosInversion para el capitulo
     * 9 de Bp (Registro)
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con la informacion para
     *                 filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosProyectoInversionParaCapitulo9(BpProyectoInversionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * consultar todos los BpProyectosInversion para el capitulo 10 de BP
     * (actualizacion)
     *
     * @param peticion DTO con datos a consultar
     * @return un objeto genericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosProyectoInversionParaCapitulo10(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * consultar todos los BpProyectosInversion para el capitulo 11 de BP (Versionamiento)
     *
     * @param peticion DTO con datos a consultar
     * @return un objeto genericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosProyectoInversionParaCapitulo11(BpProyectoInversionDTO peticion);


    /**
     * Metodo que permite registrar la informacion basica de un proyecto de
     * inversion. Este guardar corresponde a la informacion que existe en el
     * TAB-Identificacion del proyecto.
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene la
     *                 informacion para guardar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion que se
     * guardo
     */
    BpProyectoInversionDTO registrarProyectoInversionTABIndentificacionProyecto(BpProyectoInversionDTO peticion);

    /**
     * Metodo que se encarga de consultar todos los registros que hay en BD de la
     * tabla BpAporteCiudadano pero que aun no tienen una relacion con el proyecto
     * BpProyectoInversion indicado en el parametro
     *
     * @param idProyecto Long que representa el identificador del
     *                   BpProyectoInversion para restringir la consultar
     * @return Un objeto GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(Long idProyecto);

    /**
     * Metodo que permite registrar la informacion de un BpProyInvAporte la cual
     * indica la realacion entre un BpProyectoInversion y BpAporteCiudadano En este
     * caso registra la relacion entre un proyecto de inversion y varios aportes
     * ciudadanos cargados por archivo que fueron seleccionados
     *
     * @param peticion Objeto de tipo BpProyInvAporteDTO que contiene la
     *                 informacion para guardar
     * @return un objeto de tipo BpProyInvAporteDTO con la informacion que se guardo
     */
    BpProyInvAporteDTO registrarVariosBpAportesCiudadanosCargadosPorArchivoConBpProyectoInversion(
            BpProyInvAporteDTO peticion);

    /**
     * Metodo que permite buscar un BpProyInv por medio del identificador del
     * proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion por el cual se quiere buscar
     * @return un objeto de tipo BpProyInversionDTO con la informacion
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    BpProyectoInversionDTO consultarBpProyectoInversionPorId(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite obtener secciones por diligenciar de un proyecto en Actualización
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion por el cual se quiere buscar
     * @return un objeto de tipo BpProyInversionDTO con la informacion
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    BpProyectoInversionDTO obtenerSeccionesPendientesActualizacionPorIdProy(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite registrar la informacion de un BpAporteCiudadano
     *
     * @param peticion objeto de tipo BpAporteCiudadanoDTO con la
     *                 informacion para guardar
     * @return un objeto de tipo BpAporteCiudadanoDTO con la iformacion guardada
     * @throws SpddExceptions excepcion general
     */
    BpAporteCiudadanoDTO registrarBpAporteCiudadano(BpAporteCiudadanoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos BpProyInvAporte por el identificador del
     * proyecto paginados
     *
     * @param peticion objeto de tipo pageable que contiene la informacion
     *                 para paginar y filtrar
     * @return un objeto de tipo BpProyInvAporte con la informacion correspondiente
     */
    GenericoDTO consultarTodosBpProyInvAportePorIdProyInversionPaginado(BpProyInvAporteDTO peticion);

    /**
     * Metodo que permite buscar un BpAporteCiudadano por medio del identificador
     *
     * @param idAporte Long que representa el identificador del Aporte ciudadano
     * @return un objeto de tipo BpAporteCiudadanoDTO con la informacion
     * correspondiente
     */
    BpAporteCiudadanoDTO consultarBpAporteCiudadanoPorId(Long idAporte);

    /**
     * Metod que permite eliminar un BpProyInvAporte por medio de su identificador y
     * tambien el BpAporteCiudadano que esta relacionado.
     *
     * @param idProyAporte Long que representa el identificador del BpProyInvAporte
     *                     a eliminar
     * @return respuesta obtenida
     */
    BpProyInvAporteDTO eliminarBpProyInvAporte(Long idProyAporte);

    /**
     * Metodo que permite modificar la informacion de un BpAporteCiudadano
     *
     * @param peticion objeto de tipo BpAporteCiudadanoDTO con la
     *                 informacion para modificar
     * @return un objeto de tipo BpAporteCiudadanoDTO con la iformacion modificada
     */
    BpAporteCiudadanoDTO modificarBpAporteCiudadano(BpAporteCiudadanoDTO peticion);

    /**
     * Metodo que permite obtener todos los registros que hay en BD de la tabla
     * BpAporteCiudadano correspondiente a los aportes cargados desde un archivo
     * plano y que estan relacionados con el proyecto de inversion pasado como
     * parametro
     *
     * @param idProyecto Long que representa el identificador del
     *                   BpProyectoInversion para restringir la consultar
     * @return Una lista de BpAporteCiudadano con todos los registros
     * correspondientes
     */
    GenericoDTO colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(
            Long idProyecto);

    /**
     * Metodo que se encarga de obtener todos los registros que hay en BD de la
     * tabla BpAporteCiudadano correspondiente a los aportes cargados desde un
     * archivo plano pero que el atributo nivel esten entre los seleccionados para
     * el proyecto de inversion
     *
     * @param idProyecto Long que representa el proyecto de inversion
     * @return Una lista de BpAporteCiudadano con todos los registros
     * correspondientes
     */
    GenericoDTO consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(
            Long idProyecto);

    /**
     * Metodo que permite modificar la informacion basica de un proyecto de
     * inversion.
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que
     *                 contiene la informacion para guardar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion que se
     * guardo
     */
    BpProyectoInversionDTO modificarBpProyectoInversion(BpProyectoInversionDTO peticion);

    /**
     * Método que permite modificar solo campo nombre POAI del proyecto de
     * inversión, por ahora no esta atado a alguna regla de negocio, solo es para
     * modificar ese campo
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     */
    BpProyectoInversionDTO modificarBpProyectoInversionCampoPOAI(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todas las BpInciativasCiudadanas viables y filtradas
     *
     * @param peticion objeto de tipo BpIniciativaCiudadana con la
     *                 informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la ifnormacion correspondiente
     */
    GenericoDTO consultarTodosBpIniciativaCiudadanaViablesFiltradas(BpIniciativaCiudadanaDTO peticion);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todas las BpIniciativasCiudadanas que estan relacionadas con el proyecto de
     * inversion especificado
     *
     * @param idProyecto Long que representa el identificador del proyecto por el
     *                   cual se van a filtar o buscar las iniciativas
     * @return unas lista de objetos BpIniciativasCiudadanas
     */
    GenericoDTO consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(Long idProyecto);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de un BpProyInvIniciativa en BD
     *
     * @param peticion objeto de tipo BpProyInvIniciativaDTO con la
     *                 informacin para guardar en BD
     * @return un objeto de tipo BpProyInvIniciativaDTO con la informacion guardada
     */
    BpProyInvIniciativaDTO registrarVariasBpIniciativasCiudadanasViablesConBpProyectoInversion(
            BpProyInvIniciativaDTO peticion);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de un BpProyectoInversionDTO en BD
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con la informacion para
     *                 guardar en BD
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion guardada
     */
    BpProyectoInversionDTO registrarBpProyectoInversionLocaliza(BpProyInvLocalizaYTerritorizacionDTO peticion);

    /**
     * Metodo que permite eliminar un BpProyectoInvresionDTO por medio del
     * identificador
     *
     * @param idProyectoInversion Long que representa el indentificador del
     *                            BpProyectoInversion
     * @return un objeto de BpProyectoInversionDTO con la informacion eliminada
     * @throws SpddExceptions excepcion general
     */
    BpProyectoInversionDTO eliminarBpProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de un BpProyInvEspecif en BD
     *
     * @param peticion objeto de tipo BpProyInvEspecifDTO con la informacin para
     *                 guardar en BD
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvEspecifDTO registrarBpProyInvEspecif(BpProyInvEspecifDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de un BpProyInvMetaPlan en BD
     *
     * @param peticion objeto de tipo BpProyInvMetaPlanDTO con la informacin para
     *                 guardar en BD
     * @return un objeto de tipo BpProyInvMetaPlanDTO con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvMetaPlanDTO registrarBpProyInvMetaPlan(BpProyInvMetaPlanDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de un BpProyInvProducto en BD
     *
     * @param peticion objeto de tipo BpProyInvProductoDTO con la informacin para
     *                 guardar en BD
     * @return un objeto de tipo BpProyInvProductoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvProductoDTO registrarBpProyInvProducto(BpProyInvProductoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * actualizar la informacion de un BpProyInvProducto en BD
     *
     * @param peticion objeto de tipo BpProyInvProductoDTO con la informacin para
     *                 actualizar en BD
     * @return un objeto de tipo BpProyInvProductoDTO con la informacion actualizada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvProductoDTO modificarBpProyInvProducto(BpProyInvProductoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * actualizar la informacion de un BpProyInvMetaPlan en BD
     *
     * @param peticion objeto de tipo BpProyInvMetaPlan con la informacin para
     *                 actualizar en BD
     * @return un objeto de tipo BpProyInvMetaPlan con la informacion actualizada
     */
    BpProyInvMetaPlanDTO modificarBpProyInvMetaPlan(@RequestBody BpProyInvMetaPlanDTO peticion);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de un BpProyInvActividad en BD
     *
     * @param peticion objeto de tipo BpProyInvActividadDTO con la informacin para
     *                 guardar en BD
     * @return un objeto de tipo BpProyInvActividadDTO con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvActividadDTO registrarBpProyInvActividad(BpProyInvActividadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el BackSegplan para
     * obtener todas las ProyInvFiancia que estan relacionadas con el proyecto de
     * inversion especificado
     *
     * @param peticion DTO con Long que representa el identificador del proyecto por el
     *                 cual se van a filtar o buscar sus respectivos
     *                 financiaciones
     * @return unas lista de objetos ProyInvFiancia con sus respectivos montos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosProyInvFianciaPorIdProyInversionPaginado(BpProyInvFinanciaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar los grupos etarios, que hacen referencia al
     * modelo BpProyInvPoblacion
     *
     * @param bpProyInvPoblacionDTO DTO con datos necesarios a consultar
     * @return GenericoDTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarGruposEtarios(BpProyInvPoblacionDTO bpProyInvPoblacionDTO) throws SpddExceptions;

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @return DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerGrupoEtarioPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @param idLsEtario          ID proyecto inversion a filtrar
     * @return DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerGrupoEtarioPorIdProyectoInversionIdLsEtario(Long idProyectoInversion, Long idLsEtario) throws SpddExceptions;

    /**
     * Metodo que permite consultar los "ProyInvEtnico" asociados a un proyecto de
     * inversion
     *
     * @param bpProyInvEtnicoDTO peticion, peticion con el DTO requerido para la
     *                           consuta, con el id del proyecto de inversion,
     *                           informacion de paginacion
     * @return GenericoDTO, que contiene la lista
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosProyInvEtnicoAsociadosAProyectoInversion(BpProyInvEtnicoDTO bpProyInvEtnicoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de varios BpProyInvPoblacion asociados a un proyecto de
     * inversion Incluye en el DTO un id asociado a un ArgumentoListaSimple de la
     * tabla en BD en BD
     *
     * @param peticion objeto de tipo BpProyInvPoblacionDTO con la informacin para
     *                 guardar en BD
     * @return un objeto de tipo BpProyInvPoblacionDTO con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvPoblacionDTO registrarBpProyInvPoblacionAsociadoAProyInversion(BpProyInvPoblacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite registrar un BpProyInvEtnico
     *
     * @param peticion DTO con datos a registrasr
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BpProyInvEtnicoDTO registrarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar un BpProyInvPoblacion
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BpProyInvPoblacionDTO modificarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar un BpProyInvEtnico
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BpProyInvEtnicoDTO modificarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvPoblacion
     *
     * @param peticion DTO con datos a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BpProyInvPoblacionDTO eliminarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvEtnico
     *
     * @param peticion DTO con datos a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BpProyInvEtnicoDTO eliminarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * la informacion de un BpProyInvFinancia en BD
     *
     * @param peticion objeto de tipo BpProyInvFinanciaDTO con la informacin para
     *                 guardar en BD
     * @return un objeto de tipo BpProyInvFinanciaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvFinanciaDTO registrarBpProyInvFinancia(BpProyInvFinanciaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar ProyInvFinancia y sus ProyInvAnualiza asociados
     *
     * @param peticion DTO con datos a eliminar
     * @return un objeto de tipo BpProyInvFinanciaDTO con la respuesta respectiva
     * @throws SpddExceptions excepcion general
     */
    BpProyInvFinanciaDTO eliminarProyInvFinanciaPorId(BpProyInvFinanciaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar un ProyInvFinancia y sus ProyInvAnualiza
     * asociados
     *
     * @param peticion objeto BpProyInvFinanciaDTO a modificar
     * @return objeto BpProyInvFinanciaDTO con la informacion pertinente
     * @throws SpddExceptions excepcion general
     */
    BpProyInvFinanciaDTO modificarFuenteFinanciacion(BpProyInvFinanciaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las relaciones entre proyecto de inversion y
     * politica publica filtrados por sus campos
     *
     * @param peticion objeto de tipo BpIniciativaCiudadanaDTO que contiene la
     *                 informacion para filtrar
     * @return un GenericoDTO con toda la informacion filtrada
     */
    GenericoDTO consultarTodosBpProyInvPoliticaFiltrado(BpProyInvPoliticaDTO peticion);

    /**
     * Metodo que obtiene las politicas en BP por proyecto y que no estén asociadas a la ubicación enviada
     *
     * @param peticion Datos necesarios para la consulta
     * @return resultados obtenidos
     */
    GenericoDTO consultarBpProyInvPoliticaPorProyectoNotInUbicacion(BpProyInvPoliticaDTO peticion);

    /**
     * Metodo que permite obtenre todos las policitcas publicas filtradas por sus
     * campos
     *
     * @param peticion objeto de tipo PddPoliticaPublicaDTO que
     *                 contiene la informacion para filtar
     * @return un GenericoDTO con toda la informacion filtrada
     */
    GenericoDTO consultarTodosPddPoliticaPublicaFiltrado(PddPoliticaPublicaDTO peticion);

    /**
     * Metodo que permite consultar todas las politicas publicas
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return un objeto GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosPddPoliticaPublica(Long idProyInversion);

    /**
     * Metodo que permite consultar la fecha del primer registro del proyecto de inversion
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return un objeto proyecto con la informacion correspondiente
     */
    BpProyectoInversionDTO obtenerFechaEstadoRegistro(Long idProyInversion);

    /**
     * Metodo que permite guardar un BpProyInvPolitica en la BD
     *
     * @param peticion objeto de tipo BpProyInvPoliticaDTO con la
     *                 informacion a guardar
     * @return un objeto de tipo BpProyInvPoliticaDTO con la informacion guardada
     */
    BpProyInvPoliticaDTO registrarBpProyInvPolitica(BpProyInvPoliticaDTO peticion);

    /**
     * Metodo que permite modificar un BpProyInvPolitica en la BD
     *
     * @param peticion objeto de tipo BpProyInvPoliticaDTO con la
     *                 informacion a modificar
     * @return un objeto de tipo BpProyInvPoliticaDTO con la informacion guardada
     */
    BpProyInvPoliticaDTO modificarBpProyInvPolitica(BpProyInvPoliticaDTO peticion);

    /**
     * Metodo que permite eliminar un BpProyInvPolitica de la BD
     *
     * @param idProyPolitica Long que representa el identificador de la relacion
     *                       entre proyecto de inversion y politica publica
     * @return un dto con una respuesta de exito o fracaso  eliminarBpProyInvPolitica
     */
    BpProyInvPoliticaDTO eliminarBpProyInvPolitica(Long idProyPolitica);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * consutar una lista de BpProyInvLine por medio del identificador del proyecto
     * de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion por el cual se quiere buscar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosBpProyInvLineaPorIdProyectoInversion(Long idProyecto);

    /**
     * Metodo que permite guardar un BpProyInvLinea
     *
     * @param peticion objeto de tipo BpProyInvLineaDTO con la informacion
     *                 a guardar
     * @return un objeto de tipo bpProyInvLineaDTO con la informacion guardada
     */
    BpProyInvLineaDTO registrarBpProyInvLinea(BpProyInvLineaDTO peticion);

    /**
     * Metodo que permite modificar un BpProyInvLinea
     *
     * @param peticion objeto de tipo BpProyInvLineaDTO con la informacion
     *                 a modificar
     * @return un objeto de tipo bpProyInvLineaDTO con la informacion modificada
     */
    BpProyInvLineaDTO modificarBpProyInvLinea(BpProyInvLineaDTO peticion);

    /**
     * Metodo que permite eliminar un BpProyInvLinea de la BD
     *
     * @param idProyLinea Long que representa el identificador de la relacion
     *                    entre proyecto de inversion y linea de inversion
     * @return un dto con una respuesta de exito o fracaso  eliminarBpProyInvLinea
     */
    BpProyInvLineaDTO eliminarBpProyInvLinea(Long idProyLinea);

    /**
     * Metodo que permite obtener todas las relaciones entre proyecto de inversion y
     * MRIndicador filtrados por sus campos
     *
     * @param peticion objeto de tipo BpProyInvPmrDTO que contiene la
     *                 informacion para filtrar
     * @return un GenericoDTO con toda la informacion filtrada
     */
    GenericoDTO consultarTodosBpProyInvPmrDTOFiltrado(BpProyInvPmrDTO peticion);

    /**
     * Metodo que permite guardar un BpProyInvPrm en la BD
     *
     * @param peticion objeto de tipo BpProyInvLineaDTO con la informacion
     *                 a guardar
     * @return un objeto de tipo BpProyInvPmrDTO con la informacion guardada
     */
    BpProyInvPmrDTO registrarBpProyInvPmr(BpProyInvPmrDTO peticion);

    /**
     * Metodo que permite modificar un BpProyInvPrm
     *
     * @param peticion objeto de tipo BpProyInvLineaDTO con la informacion
     *                 a modificar
     * @return un objeto de tipo BpProyInvPmrDTO con la informacion modificada
     */
    BpProyInvPmrDTO modificarBpProyInvPmr(BpProyInvPmrDTO peticion);

    /**
     * Metodo que permite eliminar un BpProyInvPrm
     *
     * @param idProyPmr objeto de tipo Long con la informacion
     *                  a eliminar
     * @return un dto con una respuesta de exito o fracaso  eliminarBpProyInvLinea
     */
    BpProyInvPmrDTO eliminarBpProyInvPmr(Long idProyPmr);

    /**
     * Metodo que permite obtener todos los BpProyInvObraPot por el identificador
     * del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return una lista de BpProyInvObraPot con la informacio correspondiente
     */
    GenericoDTO consultarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite obtener todos los BpProyInvObraPot asociados a PA por el identificador
     * del proyecto de inversion y pot
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @param idPiObraPot     Long que representa el primary key de la relación
     *                        entre la obra POT y el proyecto de inversión
     * @return una lista de BpProyInvObraPot con la informacio correspondiente
     */
    GenericoDTO potEstaAsociadoPA(Long idProyInversion, Long idPiObraPot);

    /**
     * Metodo que permite guardar un BpProyInvObraPot en la BD
     *
     * @param peticion objeto de tipo BpProyInvObraPotDTO con la
     *                 informacion a guardar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion guardada
     */
    BpProyInvObraPotDTO registrarBpProyInvObraPot(BpProyInvObraPotDTO peticion);

    /**
     * Metodo que permite modificar un BpProyInvObraPot en la BD
     *
     * @param peticion objeto de tipo BpProyInvObraPotDTO con la
     *                 informacion a modificar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion moficada
     */
    BpProyInvObraPotDTO modificarBpProyInvObraPot(BpProyInvObraPotDTO peticion);

    /**
     * Metodo que permite eliminar un BpProyInvObraPot en la BD
     *
     * @param idPiObraPot objeto de tipo Long con la
     *                    informacion a eliminar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion eliminada
     */
    BpProyInvObraPotDTO eliminarBpProyInvObraPot(Long idPiObraPot);

    /**
     * Metodo que permite obtener todos los BpProyInvEspecif correspondientes a un
     * proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return una lista de BpProyInvEspecif con la informacion correspondiente
     */
    GenericoDTO consultarTodosBpProyInvEspecifPorIdProyInversion(Long idProyInversion);


    /**
     * Metodo que permite eliminar un BpProyInvEspecif por medio del identificador
     *
     * @param idEspecif Long que representa el identificador del objetivo especifico
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion eliminada
     */
    BpProyInvEspecifDTO eliminarBpProyInvEspecifPorIdEspecif(@PathVariable("id") Long idEspecif);

    /**
     * Metodo que permite buscar todos los BpProyInvMetaPlan por medio del
     * identificador del objetivo especifico
     *
     * @param idProyObjEspecif Long que representa el identificador
     *                         BpProyInvMetaPlan
     * @return un objeto de tipo BpProyInvMetaPlanDTO con la informacion
     * correspondiente
     */
    GenericoDTO consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(Long idProyObjEspecif);

    /**
     * Metodo que permite obtener todos los BpProyInvProducto correspondientes a una
     * metaplan
     *
     * @param idProyMetaPlan Long que representa el identificador de la meta plan
     *                       por la que se piensa filtrar
     * @return una lista de BpProyInvProducto con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyInvProductoPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvMetaPlan por medio del identificador
     *
     * @param idProyMetaPlan Long que representa el identificador de la meta plan
     * @return El objeto BpProyInvMetaPlanDTO con la informacion eliminada
     */
    BpProyInvMetaPlanDTO eliminarBpProyInvMetaPlanPorId(Long idProyMetaPlan);

    /**
     * Metodo que permite eliminar un BpProyInvProducto por medio del identificador
     *
     * @param idProducto Long que representa el identificador del producto
     * @return El objeto BpProyInvProductoDTO con la informacion eliminada
     */
    BpProyInvProductoDTO eliminarBpProyInvProductoPorId(Long idProducto);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todas los BpProyInvActividad por medio del identificador del producto
     *
     * @param idProducto Long que representa el identificador del prouducto
     * @return una lista de BpProyInvActividad con la informacion correspondiente
     */
    GenericoDTO consultarTodosBpProyInvActividadPorIdProducto(Long idProducto);

    /**
     * Metodo que permite obtener todas los BpProyInvActividad por medio del
     * identificador del producto
     *
     * @param peticion DTO con Long que representa el identificador del prouducto
     * @return una lista de BpProyInvActividad con la informacion correspondiente
     */
    BpProyInvActividadDTO modificarBpProyInvActividad(BpProyInvActividadDTO peticion);

    /**
     * Metodo que indica si una actividad en BP tiene PA asociado
     *
     * @param peticion DTO con Long que representa el identificador de la actividad
     * @return codigoRespuesta 400 si tiene PA asociado
     */
    BpProyInvActividadDTO actividadTienePaAsociado(BpProyInvActividadDTO peticion);

    /**
     * Metodo que permite eliminar un BpProyInvActividad
     *
     * @param idActividad objeto de tipo Long con la
     *                    informacion a eliminar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion eliminada
     */
    BpProyInvActividadDTO eliminarBpProyInvActividad(Long idActividad);

    /**
     * Metodo que permite eliminar un BpProyInvActividad
     *
     * @param peticion objeto de tipo BpProyInvObraPotDTO con la
     *                 informacion a eliminar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion eliminada
     */
    BpProyInvActividadDTO eliminarBpProyInvActividad(BpProyInvActividadDTO peticion);

    /**
     * Metodo que permite modificar el responsable de un proyecto de inversion
     * seleccionado
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con el id del proyecto
     *                 y los datos del responsable
     * @return un objeto de tipo BpProyectoInversionDTO con los datos y los mensajes
     * respectivos
     */
    BpProyectoInversionDTO modificarResponsableDelProyecto(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite obtener las territorializaciones asociadas a un proyecto
     * de inversión
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion
     * @return un Objeto de tipo GenericoDTO con la lista de territorializaciones
     * asociadas al proyecto de inversion
     */
    GenericoDTO consultarBpProyInvLocalizacionPorIdProyInv(Long idProyecto);


    /**
     * Metodo que permite obtener las UPL asociadas a un proyecto
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion
     * @return un Objeto de tipo GenericoDTO con la lista de upl asociadas al
     * proyecto de inversion
     */
    GenericoDTO consultarBpProyInvUplPorIdProyInv(@PathVariable("id") Long idProyecto);

    /**
     * metodo que permite obtener los archivos arbol del problema asociados a un
     * proyecto de inversión
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion
     * @return un objeto de tipo GenericoDTO con la lista de archivos del arbol del
     * problema asociados al proyecto de inversión
     */
    GenericoDTO obtenerBpProyInvFileArbolPorIdProy(Long idProyecto);

    /**
     * metodo que permite guardar la información de un archivo de arbol del problema
     *
     * @param peticion un objeto de tipo BpProyInvFileArbolDTO con la información a
     *                 guardar
     * @return un objeto de tipo BpProyInvFileArbolDTO con la información guardada
     */
    BpProyInvFileArbolDTO guardarBpProyInvFileArbol(BpProyInvFileArbolDTO peticion);

    /**
     * Metodo que permite actualizar el enfoque de genero de un proyecto de
     * inversion
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     */
    BpProyectoInversionDTO modificarEnfoqueGeneroBpProyectoInversion(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite consultar todos los BpProyInvComponente asociados a un
     * BpProyectoInversion
     *
     * @param peticion DTO con datos a consultar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(BpProyInvComponenteDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite registrar un BpProyInvComponente
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BpProyInvComponenteDTO registrarBpProyInvComponenteAsociadosAProyectoInversion(
            BpProyInvComponenteDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los meta productos relacionados a los
     * niveles atributos de nivel 2 que se asociaron al proyecto de inversion. Este
     * metodo permite saber por medio del identificador del proyecto de inversion si
     * el proyecto esta asociado a un PDL o PDD para determinar si trae los
     * atributos de nivel de un pdd o pdl
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion al cual se le asociaron los atributos de
     *                        nivel de nivel 2
     * @return un Objeto GenericoDTO con la informacion de los meta productos
     */
    GenericoDTO consutarTodosPddMetaProductoRelacionadosANivelAtributoDeNivel2DeProyectoInversion(
            Long idProyInversion);

    /**
     * Metodo que permite obtener todos los meta productos relacionados a los
     * niveles atributos de nivel 2 que se asociaron al proyecto de inversion y la entidad relacionada
     * en el ultimo nivel de la estructura. Este
     * metodo permite saber por medio del identificador del proyecto de inversion si
     * el proyecto esta asociado a un PDL o PDD para determinar si trae los
     * atributos de nivel de un pdd o pdl
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion al cual se le asociaron los atributos de
     *                        nivel de nivel 2
     * @param codigoEntidad   Long que representa el codigo de la entidad para hacer la consulta
     * @return un Objeto GenericoDTO con la informacion de los meta productos
     */
    GenericoDTO consutarTodosPddMetaProductoRelacionadosANivelAtributoDeNivel2DeProyectoInversionYEntidad(
            Long idProyInversion, String codigoEntidad);

    /**
     * Metodo que permite obtener todos los BpProyInvProducto correspondientes a un
     * proyecto de inversion especifico
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return una lista de GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosProductoPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los BpProyInvPosterior asociados a un
     * BpProyectoInversion
     *
     * @param peticion DTO con datos a consultar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(BpProyInvPosteriorDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los BpProyInvFutura asociados a un
     * BpProyectoInversion
     *
     * @param peticion DTO con datos a consultar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(BpProyInvFuturaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar un BpProyInvPosterior en la BD
     *
     * @param peticion objeto con la informacion a guardar
     * @return un objeto de tipo BpProyInvPosteriorDTO con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvPosteriorDTO guardarBpProyInvPosterior(BpProyInvPosteriorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar un BpProyInvFutura en la BD
     *
     * @param peticion objeto con la informacion a guardar
     * @return un objeto de tipo BpProyInvFuturaDTO objeto con la informacion
     * guardada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvFuturaDTO guardarBpProyInvFutura(BpProyInvFuturaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar la variable vigencias futuras del proyecto de
     * inversion
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con la informacion a
     *                 registrar
     * @return objeto de tipo BpProyectoInversionDTO con la infomacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO modificarTieneVigenciasFuturasElProyectoInv(BpProyectoInversionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar un componente por ID
     *
     * @param idComponenteInv id del componente a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BpProyInvComponenteDTO eliminarBpProyInvComponentePorId(Long idComponenteInv) throws SpddExceptions;

    /**
     * Metodo que permite modificar un BpProyInvComponente
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BpProyInvComponenteDTO modificarBpProyInvComponente(BpProyInvComponenteDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvPosterior por id
     *
     * @param idPosterior el id del BpProyInvPosterior a eliminar
     * @return un objeto de tipo BpProyInvPosteriorDTO con la informacion eliminada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvPosteriorDTO eliminarBpProyInvPosteriorPorId(Long idPosterior) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvFutura por id
     *
     * @param idFutura el id del BpProyInvFutura a eliminar
     * @return un dto con una respuesta de exito o fracaso BpProyInvFutura
     * @throws SpddExceptions excepcion general
     */
    BpProyInvFuturaDTO eliminarBpProyInvFuturaPorId(Long idFutura) throws SpddExceptions;

    /**
     * Metodo que permite modificar un BpProyInvPosterior
     *
     * @param peticion objeto de tipo BpProyInvPosteriorDTO con la informacion a
     *                 modificar
     * @return objeto BpProyInvPosteriorDTO con informacion actualizada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvPosteriorDTO modificarBpProyInvPosterior(BpProyInvPosteriorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar un BpProyInvFutura
     *
     * @param peticion objeto de tipo BpProyInvFuturaDTO con la informacion a
     *                 guardar
     * @return objeto BpProyInvFuturaDTO con la informacion modificada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvFuturaDTO modificarBpProyInvFutura(BpProyInvFuturaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener bpProyInvFileEstudioDTO filtrado
     *
     * @param bpProyInvFileEstudioDTO DTO con datos a consultar
     * @return un objeto de tipo bpProyInvFileEstudioDTO
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosProyInvFileEstudioPorIdProyInv(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar una BpProyInvEspecif en BD
     *
     * @param peticion objeto de tipo BpProyInvEspecifDTO con la informacion a
     *                 modificada
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion modificada
     */
    BpProyInvEspecifDTO modificarBpProyInvEspecif(BpProyInvEspecifDTO peticion);

    /**
     * Metodo que permite registrar un ProyInvFileFormula en BD
     *
     * @param peticion objeto de tipo BpProyInvFileFormulaDTO con la informacion a
     *                 modificada
     * @return un objeto de tipo BpProyInvFileFormulaDTO con la informacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileFormulaDTO registrarBPProyInvFileFormula(BpProyInvFileFormulaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite registrar un BpProyInvFileEstudio en BD
     *
     * @param bpProyInvFileEstudioDTO objeto de tipo BpProyInvFileEstudioDTO con la informacion a
     *                                modificada
     * @return un objeto de tipo BpProyInvFileEstudioDTO con la informacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileEstudioDTO registrarBpProyInvFileEstudio(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvFileEstudio de BD
     *
     * @param idBpProyInvFileEstudio long que contiene el id del proyecto a eliminar
     * @return un objeto de tipo BpProyInvFileEstudioDTO que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileEstudioDTO eliminarBpProyInvFileEstudioPorId(Long idBpProyInvFileEstudio) throws SpddExceptions;

    /**
     * Metodo que permite obtener la BpProyInvViabilidad por el identificador del
     * proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return un objeto de tipo BpProyInvViabilidad
     */
    BpProyInvViabilidadDTO consultarBpProyInvViabilidadPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar
     * un BpProyInvViabilidad en la BD
     *
     * @param peticion objeto de tipo BpProyInvViabilidadDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion guardada.
     */
    BpProyInvViabilidadDTO registrarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * modificar un BpProyInvViabilidad en la BD
     *
     * @param peticion objeto de tipo BpProyInvViabilidadDTO con la informacion a
     *                 modificar
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion
     * modificada.
     */
    BpProyInvViabilidadDTO modificarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion);

    /**
     * Metodo que permite realizar la reglas de validacion de la completitud de los
     * niveles del arbol que se maneja en cadena de valor.
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion al cual se le realiza las validaciones
     * @return un objeto de tipo RespuestaDTO con la informacion correspondiente
     */
    RespuestaDTO validarReglasNegocioDeCadenaDeValor(Long idProyInversion);

    /**
     * Metodo que permite agregar Observaciones a un Proyecto Inversion
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene la informacion a agregar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion agregaada a bd
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO agregarObservacionesProyectoInversion(BpProyectoInversionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los BpProyInvFileResp de acuerdo a los
     * filtros aplicados
     *
     * @param bpProyInvFileRespDTO objeto de tipot BpProyInvFileRespDTO que contiene
     *                             la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     */
    GenericoDTO consultarTodosBpProyInvFileResFiltrado(BpProyInvFileRespDTO bpProyInvFileRespDTO);

    /**
     * Método que permite la comunicación entre el app BpProyectoInversion de
     * acuerdo a los estados inscrito y registrado
     *
     * @return lista de los proyectos de inversión con estado inscrito y registrado
     */
    GenericoDTO consultarTodosBPProyectoIversionActualizar();

    /**
     * Metodo que permite guardar un BpProyInvFileResp en la BD
     *
     * @param peticion objeto de tipo BpProyInvFileRespDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion guardada.
     */
    BpProyInvFileRespDTO registrarBpProyInvFileResp(BpProyInvFileRespDTO peticion);

    /**
     * Metodo que permite modificar un BpProyInvFileResp en la BD
     *
     * @param peticion objeto de tipo BpProyInvFileRespDTO con la informacion a
     *                 modificar
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion modificada.
     */
    BpProyInvFileRespDTO modificarBpProyInvFileResp(BpProyInvFileRespDTO peticion);

    /**
     * Metodo que permite eliminar un BpProyFileResp por id
     *
     * @param idViabResp el id del BpProyInvFileRespo a eliminar
     * @return un dto con una respuesta de exito o fracaso BpProyInvFileResp
     * @throws SpddExceptions excepcion general
     */
    BpProyInvFileRespDTO eliminarBpProyInvFileRespPorId(Long idViabResp) throws SpddExceptions;

    /**
     * Metodo que permite eliminar todas las relaciones existentes entre el proyecto
     * de inversion y sus aportes, no importa si son aportes cargados por archivos o
     * por pantalla
     *
     * @param idProyInv Long con el ID proyecto inversion
     * @return Respuesta obtenida
     */
    BpProyInvAporteDTO eliminarTodosBpProyInvAportePorProyId(Long idProyInv);

    /**
     * Metodo que permite eliminar todas las relaciones existentes entre el proyecto
     * de inversion y sus aportes que fueron cargados por Archivo plano
     *
     * @param idProyInv Long que representa el proyecto de inversion
     * @return respuesta obtenida
     */
    BpProyInvAporteDTO eliminarTodosBpProyInvAporteCargadosPorArchivoPorIdProyInv(Long idProyInv);

    /**
     * Metodo que permite eliminar todas las relaciones existentes entre el proyecto
     * de inversion y sus aportes que fueron cargados por pantalla
     *
     * @param idProyInv Long que representa el proyecto de inversion
     * @return respuesta obtenida
     */
    BpProyInvAporteDTO eliminarTodosBpProyInvAporteCargadosPorPantallaPorIdProyInv(Long idProyInv);

    /**
     * Metodo que permite eliminar todos los BpProyInvIniciativa filtrado por proyecto inversion
     *
     * @param idProyInv Long que contiene el id del proyecto inversion para filtrar la eliminar
     * @return un objeto de tipo BpProyInvIniciativaDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvIniciativaDTO eliminarTodosBpProyInvIniciativaPorProyInv(Long idProyInv) throws SpddExceptions;

    /**
     * Metodo que permite registrar y editar un BpProyInvCompApp
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BpProyInvCompAppDTO registrarBpProyInvCompApp(BpProyInvCompAppDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los BpProyInvCompApp asociados a un
     * proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a consultar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyInvCompAppPorIdProyectoInversion(Long idProyectoInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvCompApp
     *
     * @param idCompApp ID registro a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BpProyInvCompAppDTO eliminarBpProyInvCompApp(Long idCompApp) throws SpddExceptions;

    /**
     * Método que permite consultar todos los proyectos de inversión asociados a una
     * entidad
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO consultarTodosBPProyectoIversionPorEntidad(String codigoEntidad);

    /**
     * Método que permite modificar el estado de los proyectos de inversión
     * asociados con una entidad a bloqueado
     *
     * @param codigoEntidad codigo entidad a consultar
     * @return respuesta de confirmación de la operación
     */
    RespuestaDTO bloquearProyectoInversionPorEntidad(String codigoEntidad);

    /**
     * Método que permite desbloquear el estado de un proyecto de inversión
     *
     * @param idProyectoInv id proyecto inversion a consultar
     * @return respuesta de confirmación de la operación
     */
    RespuestaDTO desbloquearProyectoInversionPorEntidad(Long idProyectoInv);

    /**
     * Metodo que permite consultar todos los proyectos de inversion que estan en
     * proceso de actualizacion o modificacion
     *
     * @param peticion DTO con datos a consultar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarProyectoInversionPorActualizado(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las pregunta de viabilidad relacionadas a un
     * proyecto de inversion
     *
     * @param idProyInversion Long que represnte el identificador del proyecto de
     *                        inversion
     * @return una lista de BpProyInvPreguntaVia
     */
    GenericoDTO consultarTodosBpProyInvPreguntaViaPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite guardar un BpProyInvPreguntaVia en la BD
     *
     * @param peticion objeto de tipo BpProyInvPreguntaViaDTO con la
     *                 informacion a guardar
     * @return un objeto de tipo BpProyInvPreguntaViaDTO con la informacion guardada
     */
    BpProyInvPreguntaViaDTO registrarBpProyInvPreguntaVia(BpProyInvPreguntaViaDTO peticion);

    /**
     * Metodo que permite consultar el BpProyInvFileFormulaDTO asociado a un
     * proyecto de inversion
     *
     * @param idProyInversion id del proyecto de inversion asociado
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    BpProyInvFileFormulaDTO obtenerBpProyectoInversionPorIdProyInv(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvFileFormulaPor por proyecto inversio
     *
     * @param idProyectoInversion Long que contiene el id del proyecto inversion para filtrar la eliminacio
     * @return un objeto de tipo  BpProyInvFileFormulaDTO que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileFormulaDTO eliminarBpProyInvFileFormulaPorIdProyInv(Long idProyectoInversion)
            throws SpddExceptions;

    /**
     * Método que permite consultar la información presupuestal de la entidad
     * InformacionPresupuestal asociada a un BpProyectoInversion (tener en cuenta
     * que antes se optenia por el id del proyecto de inversion pero esta asociacion
     * cambio y quedo relacionado con el codigo del proyecto)
     *
     * @param codigoProyecto Long que representa el codigo del proyecto al cual esta
     *                       relacionado la informacion presupuestal
     * @return un alista de informacion presupuestal
     */
    GenericoDTO consultarTodosInfomacionPresupuestalPorCodigoProyectoInversion(Long codigoProyecto);

    /**
     * Metodoq ue permite consultar todas las informacionres presupuestales
     * relacionadas al proyecto de inversion. (filtradas por codigoProyecto, plan de
     * desarrollo y codigo entidad), ademas de solo mostrar las informaciones
     * presupusetales anteriores al año actual y solo mostrar la mas reciente.
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con la informacion para
     *                 filtrar.
     * @return un genericoDTO con la iformacion correspondiente
     */
    GenericoDTO consultarTodosInformacionPresupuestalAniosAnterioresDeProyectoInvresion(
            BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite eliminar de la BD todos los BpProyInvObraPot pasados en la
     * lista como parametro
     *
     * @param idProyInversion ID proyecto inversion para eliminar
     * @return respuesta obtenida
     */
    BpProyInvObraPotDTO eliminarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite eliminar de la BD todos los BpProyInvPmr pasados en la
     * lista como parametro
     *
     * @param idProyInversion lista de BpProyInvPmr que se desea elimimar
     * @return respuesta obtenida
     */
    BpProyInvPmrDTO eliminarTodosBpProyInvPmrPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite obtener la entidad alcadia asociada a un proyecto de
     * inversion
     *
     * @param idProyInv id del proyecto de inversion
     * @return un objeto de tipo EntidadSeguridadDTO con la informacion obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    EntidadSeguridadDTO obtenerEntidadPorProyectoDeInversion(Long idProyInv) throws SpddExceptions;

    /**
     * Metodo que pemrite obtener la ficha EBI tanto inicial como final proyecto de
     * inversion, la cual es la informacion asociada a la tabla BpProyectoInversion
     *
     * @param peticion codigo del proyecto
     * @return objeto de tipo BpFichaEBIFinalDTO con la informacion requerida
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerFichaEBIPorCodigoProyecto(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite realizar la ficha EBI
     *
     * @param idProyInversion Long que contiene el id del proyecto inversion para filtrar la consulta
     */
    void realizarFichaEBI(Long idProyInversion);

    /**
     * Metodo que permite obtener el proyecto de inversion que se va a asociar a la
     * informacion presupuestal
     *
     * @param peticion Objeto de tipo InformacionPresupuestalDTO con la iformacion
     *                 necesaria para buscar el proyecto de inversion
     *                 (codigoProyecto,idPlanDesarrollo,codigoDistrital)
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion del
     * proyecto de inversion
     */
    BpProyectoInversionDTO consultarBpProyectoInversionParaInformacionPresupuestal(
            InformacionPresupuestalDTO peticion);

    /**
     * Metodo que permite consultar todos los proyecto de inversion pero en su
     * version mas reciente y aprobada
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene los
     *                 filtros a aplicar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosBpProyectoInversionVersionesAprobadas(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite obtener todos los proyecto de inversion de version
     * aprobadas y que aun no esten asociados al proyecto de inversion.
     *
     * @param peticion DTO con datos a consultar
     * @return una lista de proyectos de inversion
     */
    GenericoDTO consultarTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(UsuariosDTO peticion);

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que
     * se encarga de realizar el versionamiento o copia de informacion de toda
     * informacion del proyecto de inversion especificado.
     *
     * @param idProyInversion Long que representa el proyecto de inversion al cual
     *                        se le va a realizar la copia de informacion.
     * @return objeto de tipo BpProyectoInversionDTO con la informacion del proyecto
     * de inversion creado para la nueva version
     * @throws SpddExceptions excepcion general
     */
    BpProyectoInversionDTO realizarVersionamientoDeBpProyectoInversion(Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un BpProyInvFileResp por el identificador
     * principal
     *
     * @param idViabResp Long que representa el identificador principal
     * @return un objeto de tipo BpProyInvFileRespDTO
     */
    BpProyInvFileRespDTO consultarBpProyInvFileRespPorId(Long idViabResp);

    /**
     * Metodo que permite consulta todos los BpProyecto Inversion Por Actualizado
     *
     * @param codigoEntidad String que contiene el parametro de actualizacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene un listado con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyectoInversionPorActualizado(String codigoEntidad) throws SpddExceptions;

    /**
     * Método que me permite obtener los proyectos de inversión verificando si la
     * entidad asociada al usuario tiene la bandera del campo Gestion_Proyectos
     * activa o no
     *
     * @param peticion DTO con datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarBpProyectosInversionDeAcuerdoAGestionDeProyectos(UsuarioEntidadDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite aprobar la version actual del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @param codigo          Long que representa el codigo del proyecto para realizar la consulta
     * @param id              Long que representa el id del proyecto para realizar la consulta
     * @param codigoEntidad   String que representa el codigo de la Entidad  para realizar la consulta
     * @return un BpProyectoInversionDTO con la informacion del proyecto de
     * inversion.
     * @throws SpddExceptions excepcion general
     */
    BpProyectoInversionDTO aprobarVersionDeBpProyectoInversion(Long codigo, Long id, String codigoEntidad,
                                                               Long idProyInversion
    ) throws SpddExceptions;

    /**
     * Metodo que permite guardar y enviar la version del proyecto de inversion a
     * probacion de version
     *
     * @param idProyInversion Objeto de tipo BuzonNotificacionesDTO que contiene la
     *                        informacion para guardar y enviar la peticion de aprobacion
     *                        del proyecto de inversion
     * @return un objeto de tipo BuzonNotificacionesDTO con la informacion
     * correspondiente
     */
    BpProyectoInversionDTO guardarYEnviarBpProyectoInversionCapitulo10(Long idProyInversion);

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para
     * solicitar un ajuste de la actual version que esta siendo aprobada
     *
     * @param peticion Objeto de tipo BpProyectoInversionDTO que contiene la
     *                 informacion para solicitar ajuste
     * @return un objeto de BpProyectoInversionDTO
     */
    BpProyectoInversionDTO solicitarAjusteBpProyectoInversionCapitulo11(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite borrar un BpProyInvFileArbolDTO que pertenece a
     * identificación del problema.
     *
     * @param id ID registro a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    BpProyInvFileArbolDTO eliminarBpProyInvFileArbolPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los BpProyInvObraPot por el identificador
     * del proyecto de inversion, y validar si alguno de estos tiene asociacion con
     * un pot no vigente, para validar una regla de negocio del cpitulo 10 de BP
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return DTO con los campos y las validaciones
     */
    BpProyectoInversionDTO consultarTodosBpProyInvObraPotPorIdProyInversionValidacionAsociacionAPotNoVigente(
            Long idProyInversion);

    /**
     * Permite validar en todos los proyectos de inversion asociados de una entidad,
     * si alguno de estos no esta asociado al pot vigente.
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @return resultado obtenido
     */
    EntidadDTO consultarTodosBpProyInvPorEntidadValidacionAlMenosUnoAsociadoAPotVigente(String codigoEntidad);

    /**
     * Permite enviar una notificación al usuario que realizó una inscripción para
     * que realice los respectivos ajustes
     *
     * @param peticion un objeto de tipo BpProyectoInversionDTO con la información
     *                 necesaria
     * @return un objeto de tipo BpProyectoInversionDTO
     * @throws SpddExceptions excepcion general
     */
    BpProyectoInversionDTO solicitarAjusteBpProyectoInversionCapitulo9(BpProyectoInversionDTO peticion)
            throws SpddExceptions;

    /**
     * Permite obtener la información de viabilidad realizada por un jefe plan de
     * cabeza de sector
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversión
     * @return un objeto de tipo BpProyInvViabilidadDTO con la información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    BpProyInvViabilidadDTO obtenerBpProyInvViabilidadDTOPorIdProyCabeza(Long idProyInversion)
            throws SpddExceptions;

    /**
     * Permite obtener todas las preguntas de viabilidad asociadas a un proyecto de
     * inversión
     *
     * @param idProyInv    Long que representa el identificador del proyecto de
     *                     inversión
     * @param idLsDirigido Long que representa el identificador del
     *                     argumentoListaSimple de la lista simple dirigido A
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(Long idProyInv, Long idLsDirigido)
            throws SpddExceptions;

    /**
     * Permite obtener todas las versiones de un PI con el id del Proyecto de
     * inversion
     *
     * @param idProyInv identificador del proyecto de inversion
     * @return un GenericoDTO con la lista de proyectos de inversion asociados a un
     * PI
     */
    GenericoDTO obtenerAllVersionesDePIPorIdProyInv(Long idProyInv);

    /**
     * Metodo que permite modificar los componentes de flujo financiero
     *
     * @param idProyInv Long que representa el identificador de un proyecto de
     *                  inversion
     * @return un GenericoDTO con la información correspondiente
     */
    GenericoDTO modificarTabComponentes(Long idProyInv);

    /**
     * Metodo que permite consultar todas las pergunta de viabilidad por medio del
     * identificador de un argumento de lista simple
     * <p>
     * Nota: Este metodo devuelve un generico DTO con una lista de
     * BpPreguntasViabilidadDTO. Existe otro metodo que devuelve un generico DTO con
     * una lista de BpPregViabilidadDirigDTO. Este metodo se utilizaba antes de
     * 11/26/2020. se realiza el cambio por un control de cambios solititado
     * (incidencia 18479)
     *
     * @param idLsDirigido Long que representa el identificador del argumento de
     *                     lista simple de dirigido
     * @return un genericoDTO con la lista correspondiente
     */
    GenericoDTO consultarPreguntasViabilidadPorIdLsDirigido(Long idLsDirigido);

    /**
     * Metodo que permite obtener todas las BpPregViabilidadDirig por medio del
     * identificador de la lista simple dirigido
     * <p>
     * Nota: Este metodo devuelve un generico DTO con una lista de
     * BpPregViabilidadDirigDTO. Existe otro metodo que devuelve un generico DTO con
     * una lista de BpPreguntasViabilidadDTO. Este metodo se utiliza despues de
     * 11/26/2020. se realiza el cambio por un control de cambios solititado
     * (incidencia 18479) Actual
     *
     * @param idLsDirigido Long que representa el identificador del argumento de
     *                     lista simple
     * @return una lista BpPregViabilidadDirig
     */
    GenericoDTO consultarTodosBpPregViabilidadDirigPorIdLsDirigido(Long idLsDirigido);

    /**
     * Metodo que permite obtener la actividad por medio de su identificador
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo BpProyInvActividadDTO con la información necesaria
     * @throws SpddExceptions excepcion general
     */
    BpProyInvActividadDTO consultarActividadPorId(Long idActividad) throws SpddExceptions;

    /**
     * Metodo que permite validar si la entidad pasada como parametro
     * tiene asociaciones con obras Pot del pot vigente actual
     *
     * @param codigoEntidad String que representa el codigo de la entidad que se quiere validar
     * @return un objeto de tipo RespuestaDTO con las informacion correspondiente
     */
    RespuestaDTO validarAsociacionesDeEntidadConObrasPot(String codigoEntidad);

    /**
     * Metodo para el envio de documentos al UCM
     *
     * @param bpProyectoInversionDTO DTO con datos a enviar a UCM
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     * @throws SQLException            excepcion base de datos
     * @throws IOException             excepcion lectura o escritura archivo
     * @throws JRException             excepcion jasper
     */
    RespuestaDTO enviarDocumentosUcm(BpProyectoInversionDTO bpProyectoInversionDTO) throws SpddExceptions, JRException, IOException, SQLException;


    /**
     * Metodo para consultar documentos al UCM
     *
     * @param peticion DTO con datos a consultar
     * @return respuesta obtenida
     */
    GestionArchivoUcmDTO consultarDocumentoUCM(GestionArchivoUcmDTO peticion);

    /**
     * Metodo para consultar metas asociadas a niveles 1 y 2
     *
     * @param idProyInv id proyecto inversion a filtrar
     * @param idNivel1  ID nivel 1 a filtrar
     * @param idNivel2  ID nivel 2 a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerMetasCadenaValorPorNivel(Long idProyInv, Long idNivel1, Long idNivel2) throws SpddExceptions;

    /**
     * Método que consulta si el codLimit enviado tiene asociaciones a la tabla SPDD_PA_ACT_UBICACION
     *
     * @param codLimit codLimit a evaluar
     * @return genérico con la respuesta
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO tieneUbicacionesAsociadasACodLimit(Long codLimit) throws SpddExceptions;

    /**
     * Metodo que verifica el estado certificador
     *
     * @param idProyInv id del proyecto
     * @return Generico con respuesta
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO verificarEstadoCertificador(Long idProyInv) throws SpddExceptions;

    /**
     * Metodo que consulta documento mediante el idProyecto.
     *
     * @param idProyecto id del proyecto
     * @return un objeto de tipo GestionArchivoUcmDTO
     * @throws SpddExceptions excepcion general
     */
    GestionArchivoUcmDTO consultarDocumentoUcmPorIDProyectoInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Implementación del metodo que notifica a los usuarios con rol admin si el geoproceso fue ejecutado exitosamente
     * o con error
     *
     * @param peticion DTO con los datos necesarios para consumir el servicio
     * @return objeto RespuestaDTO con la respuesta del servicio
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO notificarEstadoGeoproceso(ConfiguracionNotificacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que consulta documento EBI mediante el idUcm.
     *
     * @param idUcm id del proyecto
     * @return un objeto de tipo GestionArchivoUcmDTO
     * @throws SpddExceptions excepcion general
     */
    GestionArchivoUcmDTO consultarDocumentoUcmPorIdUcm(Long idUcm) throws SpddExceptions;
}
