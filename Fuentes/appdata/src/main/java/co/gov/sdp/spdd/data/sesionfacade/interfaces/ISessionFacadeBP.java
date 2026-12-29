package co.gov.sdp.spdd.data.sesionfacade.interfaces;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.GestionArchivoUcmDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitTxDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoSDH;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;
import java.util.Optional;


/**
 * Interface del SessionFacade del modulo BP que permite la comunicacion entre appdata y appcore
 *
 * @author bryanmunoz
 * @version 1.0 01/04/2020
 */
public interface ISessionFacadeBP {

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para consultar un BpProyectoInversion segun el
     * filtro aplicado para este
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    @SuppressWarnings("unchecked")
    GenericoDTO consultarBpProyectoInversionPorFiltro(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para consutar una lista de BpProyInvLine por
     * medio del identificador del proyecto de inversion
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarBpProyectoInversionTodos() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para consutar una lista de BpProyInvLine por
     * medio del identificador del proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversion por el cual se quiere buscar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvLineaPorIdProyectoInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para consutar una lista de BpProyInvTipo por
     * medio del identificador del proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversion por el cual se quiere buscar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarBpProyInvTipoPorIdProyectoInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para buscar un BpProyInvTipo que corresponda a
     * los identificadores del tipo y proyecto que se pasan como parametro
     *
     * @param idLsTipo        Long que representa el identificador del argumento de lista simple que representa el tipo
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvTipoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvTipoDTO consultarBpProyInvTipoPorIdLsTipoYIdProyInv(Long idLsTipo, Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que se encarga de la comunicacion entre el appdata y el appcore para consultar todos los registros que hay
     * en BD de la tabla BpAporteCiudadano.
     *
     * @return Una lista de BpAporteCiudadano con todos los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarBpAporteCiudadanoTodos() throws SpddExceptions;

    /**
     * Metodo que se encarga de la comunicacion entre el appdata y el appcore para consultar todos los registros que hay
     * en BD de la tabla BpAporteCiudadano pero que aun no tienen una relacion con el proyecto BpProyectoInversion
     * indicado en el parametro
     *
     * @param idProyecto Long que representa el identificador del BpProyectoInversion para restringir la consultar
     * @return Una lista de BpAporteCiudadano con todos los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(Long idProyecto)
            throws SpddExceptions;

    /**
     * Metodo que permite filtrar Iniciativa Ciudadana
     *
     * @param peticion objeto de tipo BpIniciativaCiudadanaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO filtrarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las iniciativas ciudadanas de la tabla de iniciativas no de la vista. Tener en
     * cuenta que la vista puede generar registros repetidos debido a que se contruye la vista entre iniciativas
     * ciudadanas y proyecto de inversion
     *
     * @param peticion objeto de tipo BpIniciativaCiudadanaDTO con la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     * @throws ParseException excepcion de validacion de conversion de data
     */
    GenericoDTO consultarTodosIniciativaDeTablaOriginalPorFiltro(BpIniciativaCiudadanaDTO peticion)
            throws SpddExceptions, ParseException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar la informacion basica de un
     * proyecto de inversion. Este guardar corresponde a la informacion que existe en el TAB-Identificacion del proyecto
     *
     * @param bpProyectoInversionDTO objeto de tipo BpProyectoInversionDTO que contiene la informacion para guardar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO guardarProyectoInversionIndentificacionProyecto(
            BpProyectoInversionDTO bpProyectoInversionDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar la informacion basica de un tipo de
     * proyecto de inversion. Este guardar corresponde a la informacion que existe en el TAB-Identificacion del proyecto
     *
     * @param bpProyInvTipoDTO objeto de tipo BpProyInvTipoDTO que contiene la informacion para guardar
     * @return un objeto de tipo BpProyInvTipoDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvTipoDTO guardarProyInvTipo(BpProyInvTipoDTO bpProyInvTipoDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para consutar un BpProyInv por medio del
     * identificador del proyecto de inversion
     *
     * @param bpProyInvAporteDTO Objeto de tipo BpProyInvAporteDTO que contiene la informacion para guardar
     * @return un objeto de tipo BpProyInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvAporteDTO guardarBpProyInvAporte(BpProyInvAporteDTO bpProyInvAporteDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar de la BD todos los BpProyInvTipo
     * que estan relacionados a un proyecto de inversion
     *
     * @param idBpProyectoInversion Long que representa el identificador del proyecto de inversion del cual se quiere
     *                              eliminar los BpProyInvTipo
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvTiposDeIdProyectoInversion(Long idBpProyectoInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para consutar un BpProyInv por medio del
     * identificador del proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversion por el cual se quiere buscar
     * @return un objeto de tipo BpProyInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO consultarProyInvPorId(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar la informacion de un
     * BpAporteCiudadano
     *
     * @param bpAporteCiudadanoDTO objeto de tipo BpAporteCiudadanoDTO con la informacion para guardar
     * @return un objeto de tipo BpAporteCiudadanoDTO con la iformacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpAporteCiudadanoDTO guardarBPAporteCiudadano(BpAporteCiudadanoDTO bpAporteCiudadanoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar Iniciativa Ciudadana
     *
     * @param peticion Objeto de tipo BpIniciativaCiudadanaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo BpIniciativaCiudadanaDTO con la iformacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpIniciativaCiudadanaDTO guardarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Grupos Etarios
     *
     * @param idIniciativa Long que representa el identificador de la iniciativa por la cual se quiere filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarGruposEtarios(Long idIniciativa) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Iniciativa Ciudadana
     *
     * @param idIniciativa Long que representa el identificador de la iniciativa por la cual se quiere filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarIniciativaCiudadana(Long idIniciativa) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Ubicaciones
     *
     * @param idIniciativa Long que representa el identificador de la iniciativa por la cual se quiere filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarUbicaciones(Long idIniciativa) throws SpddExceptions;

    /**
     * Metodo que permite guardar Grupos Etarios
     *
     * @param peticion objeto de tipo BpIniciativaEtarioDTO que contiene la informacion a filtrar
     * @return un objeto de tipo BpIniciativaEtarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpIniciativaEtarioDTO guardarGruposEtarios(BpIniciativaEtarioDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar Ubiacion Iniciativa Ciudadana
     *
     * @param peticion objeto de tipo BpIniciativaUbicacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo BpIniciativaUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpIniciativaUbicacionDTO guardarUbicacionIniciativaCiudadana(BpIniciativaUbicacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Bp Proy Inv Aporte por Identificador Proy Inversion Paginado
     *
     * @param bpProyInvAporteDTO Objeto de tipo BpProyInvAporteDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo BpProyInvAporte con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvAportePorIdProyInversionPaginado(BpProyInvAporteDTO bpProyInvAporteDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para buscar un BpAporte Ciudadano por medio del
     * identificador
     *
     * @param idAporte Long que representa el identificador del Aporte ciudadano
     * @return un objeto de tipo BpAporteCiudadanoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpAporteCiudadanoDTO consultarBpAporteCiudadanoPorId(Long idAporte) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar un BpProyInvAporte por medio de su
     * identificador
     *
     * @param idProyAporte Long que representa el identificador del BpProyInvAporte a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvAporte(Long idProyAporte) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar un BpAporteCiudadano por medio de
     * su identificador
     *
     * @param idAporte Long que representa el identificador del BpAporteCiudadano a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpAporteCiudadano(Long idAporte) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para buscar un BpProyInvAporte por medio del
     * identificador
     *
     * @param idProyInvAporte Long que representa el identificador Bp Proy Inv Aporte
     * @return un objeto de tipo BpProyInvAporteDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvAporteDTO consultarProyInvAportePorId(Long idProyInvAporte) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para modificar la informacion de un Bp Aporte
     * Ciudadano
     *
     * @param bpAporteCiudadanoDTO objeto de tipo BpAporteCiudadanoDTO con la informacion para modificar
     * @return un objeto de tipo BpAporteCiudadanoDTO con la iformacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpAporteCiudadanoDTO modificarBpAporteCiudadano(BpAporteCiudadanoDTO bpAporteCiudadanoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener un Bp Aporte Ciudadano mediante la
     * combinacion de campos pasados como parametros
     *
     * @param accion             String que representa la accion por la cual se va a buscar
     * @param fuente             String que representa la fuente por la cual se va a buscar
     * @param idPddNivelAtributo Long que representa el identificador del nivels atributo por el cual se va a buscar
     * @return Un objeto BpAporteCiudadano con la informacion correspondientes.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpAporteCiudadanoDTO consultarBpAporteCiudadanoPorAccionYFuenteYIdNivelPdd(String accion, String fuente,
                                                                               Long idPddNivelAtributo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar todos los Aportes Ciudadanos que
     * hayan sido cargados desde un archivo plano y que esten relacionados con el proyecto de inversion pasado como
     * parametro. Es decir los registros en la tabla intermedia BpProyInvAporte
     *
     * @param idProyInversion Long que represente el identificador del proyecto de Inversion al cual se le eliminaran
     *                        todos lo apotes ciudadanos cargados desde un archivo que esten relacionados.
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvAporteCargadosArchivoPorIdProyecto(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los registros que hay en BD
     * de la tabla BpAporteCiudadano correspondiente a los aportes cargados desde un archivo plano
     *
     * @param idProyecto Long que representa el identificador del proyecto
     * @return Una lista de BpAporteCiudadano con todos los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(
            Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que se encarga de obtener todos los registros que hay en BD de la tabla BpAporteCiudadano correspondiente
     * a los aportes cargados desde un archivo plano y que estan relacionados con el proyecto de inversion pasado como
     * parametro
     *
     * @param idProyecto Long que representa el identificador del proyecto para restringir la consulta
     * @return Una lista de BpAporteCiudadano con todos los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(
            Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para modificar la informacion basica de un
     * proyecto de inversion.
     *
     * @param bpProyectoInversionDTO objeto de tipo BpProyectoInversionDTO que contiene la informacion para guardar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO modificarProyectoInversionProyecto(BpProyectoInversionDTO bpProyectoInversionDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Condiciones por Iniciativa
     *
     * @param idIniciativa Long que representa el identificador de la iniciativa
     * @return una lista de tipo BpIniciativaCondicionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<BpIniciativaCondicionDTO> obtenerCondicionesPorIniciativa(Long idIniciativa) throws SpddExceptions;

    /**
     * Metodo que permite guardar Iniciativa Condicion
     *
     * @param peticion objeto de tipo BpIniciativaCondicionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo BpIniciativaCondicionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpIniciativaCondicionDTO guardarIniciativaCondicion(BpIniciativaCondicionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Todas Condicion Iniciativa
     *
     * @param idIniciativa Long que representa el indificador de la Iniciativa
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodasCondicionIniciativa(Long idIniciativa) throws SpddExceptions;

    /**
     * Metodo que permite consultar Bp Iniciativa Ciudadana por Identificador
     *
     * @param idIniciativa Long que representa el indificador de la Iniciativa
     * @return un objeto de tipo BpIniciativaCiudadanaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpIniciativaCiudadanaDTO consultarBpIniciativaCiudadanaPorId(Long idIniciativa) throws SpddExceptions;

    /**
     * Metodo que permite consultar Grupos Etarios por Iniciativa
     *
     * @param idIniciativa Long que representa el indificador de la Iniciativa
     * @return una lista de tipo BpIniciativaEtarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<BpIniciativaEtarioDTO> consultarGruposEtariosPorIniciativa(Long idIniciativa) throws SpddExceptions;

    /**
     * Metodo que permite consultar Ubicaciones Grupos Etarios por Iniciativa
     *
     * @param idIniciativa Long que representa el indificador de la Iniciativa
     * @return una lista de tipo BpIniciativaUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<BpIniciativaUbicacionDTO> consultarUbicacionesGruposEtariosPorIniciativa(Long idIniciativa)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todas las BpIniciativasCiudadanas
     * que estan relacionadas con el proyecto de inversion especificado
     *
     * @param idProyecto Long que representa el identificador del proyecto por el cual se van a filtar o buscar las
     *                   iniciativas
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */

    GenericoDTO consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(Long idProyecto)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todas las relaciones entre
     * iniciativa ciudadana y proyecto de inversion segun el identificador del proyecto de inversion pasado como
     * parametro
     *
     * @param idProyecto Long que representa el identificador del proyecto por el cual se va a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvIniciativaPorIdProyInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para elimnar todas las relaciones entre
     * iniciativa ciudadana y proyecto de inversion correspondientes al proyecto de inversion especificado
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversion al cual se le va a elimnar los
     *                   registros
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvIniciativaPorIdProyInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar la informacion de un Bp Proy Inv
     * Iniciativa en BD
     *
     * @param bpProyInvIniciativaDTO objeto de tipo BpProyInvIniciativaDTO con la informacin para guardar en BD
     * @return un objeto de tipo BpProyInvIniciativaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvIniciativaDTO guardarBpProyInvIniciativa(BpProyInvIniciativaDTO bpProyInvIniciativaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar la informacion de un Bp Proy Inv Localiza en BD
     *
     * @param BpProyInvLocalizaDTO objeto de tipo BpProyInvLocalizaDTO con la informacion para guardar en BD
     * @return un objeto de tipo BpProyInvLocalizaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvLocalizaDTO guardarBPProyectoInvLocaliza(BpProyInvLocalizaDTO BpProyInvLocalizaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite elimnar todas las relaciones entre territorializacion y proyecto de inversion correspondientes
     * al proyecto de inversion especificado
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion al cual se le va a elimnar
     *                        los registros
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvLocalizaPorIdProyecto(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite guardar una Bp Proy Inv Especifico en BD
     *
     * @param peticion objeto de tipo BpProyInvEspecifDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvEspecifDTO guardarBpProyInvEspecif(BpProyInvEspecifDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar una BpProyInvMetaPlan en BD
     *
     * @param peticion objeto de tipo BpProyInvMetaPlanDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvMetaPlanDTO guardarBpProyInvMetaPlan(BpProyInvMetaPlanDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite buscar un BpProyInvEspecif por medio del identificador
     *
     * @param idProyObjEspecif Long que representa el identificador Proy Inv Especif
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvEspecifDTO consultarBpProyInvEspecifPorId(Long idProyObjEspecif) throws SpddExceptions;

    /**
     * Metodo que permite guardar una BpProyInvProducto en BD
     *
     * @param peticion objeto de tipo BpProyInvProductoDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvProductoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvProductoDTO guardarBpProyInvProducto(BpProyInvProductoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite buscar un BpProyInvProducto por medio del identificador
     *
     * @param idProducto Long que representa el identificador del producto
     * @return un objeto de tipo BpProyInvProductoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvProductoDTO consultarBpProyInvProductoPorId(Long idProducto) throws SpddExceptions;

    /**
     * Metodo que permite consultar Bp Proy Inv Actividad por Identificador
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo BpProyInvActividadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvActividadDTO consultarBpProyInvActividadPorId(Long idActividad) throws SpddExceptions;

    /**
     * Metodo que permite guardad Bp Proy Inv Actividad
     *
     * @param peticion Objeto de tipo BpProyInvActividadDTO que contiene la informacion a filtrar
     * @return un objeto de tipo BpProyInvActividadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvActividadDTO guardarBpProyInvActividad(BpProyInvActividadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para buscar todos los BpProyInvMetaPlan por
     * medio del identificador del objetivo especifico
     *
     * @param idProyObjEspecif Long que representa el identificador Proy Obj Especif
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(Long idProyObjEspecif) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todas las realaciones filtradas por
     * iniciativa ciudadana
     *
     * @param idIniciativa Long que representa el identificador de la iniciativa por la cual se quiere filtrar
     * @return una objeto de GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvIniciativaPorIdIniciativa(Long idIniciativa) throws SpddExceptions;

    /**
     * Metodo que permite Consultar Todos Proy Inv Finacia por Identificador Proy Inversion Paginado
     *
     * @param bpProyInvFinanciaDTO objeto de tipo BpProyInvFinanciaDTO  de Bp Proy Inv Financia DTO
     * @return un objeto de GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosProyInvFianciaPorIdProyInversionPaginado(BpProyInvFinanciaDTO bpProyInvFinanciaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos BpProyInvAnualiza por el
     * identificador de la fuente paginados
     *
     * @param bpProyInvAnualizaDTO objeto de tipo BpProyInvAnualizaDTO de la entidad
     * @return un objeto de GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosProyInvAnualizaPorIdFuentePaginado(BpProyInvAnualizaDTO bpProyInvAnualizaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar un BpProyInvFinancia por medio del identificador
     *
     * @param peticion objeto de tipo BpProyInvFinanciaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvFinanciaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFinanciaDTO registrarBpProyInvFinancia(BpProyInvFinanciaDTO peticion) throws SpddExceptions;

    /**
     * metodo que permite obtener un proyecto de inversion finania por identificador Lsfuente y por identificador Proy
     *
     * @param idLsFUente    Long de Identificador de la lista fuente
     * @param idProyectoInv Long de Identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvFinanciaDTO con la informacion correspondiente
     */
    BpProyInvFinanciaDTO consultarProyInvFinanciaPorIdLSFuYIdProy(Long idLsFUente, Long idProyectoInv);

    /**
     * Metodo que permite consultar un proyecto de inversion por idFuente
     *
     * @param idFuente Long que representa el id de la fuente a filtrar
     * @return un objeto de tipo BpProyInvFinanciaDTO con la informacion correspondiente
     */
    BpProyInvFinanciaDTO consultarProyInvFinanciaPorId(Long idFuente);

    /**
     * Metodo que permite guardar un BpProyInvAnualiza por medio del identificador
     *
     * @param peticion objeto de tipo BpProyInvAnualizaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvAnualizaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvAnualizaDTO registrarBpProyInvAnualiza(BpProyInvAnualizaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar los proyectos de tipo "BpProyInvPoblacion" asociados a un proyecto de inversion
     *
     * @param bpProyInvPoblacionDTO BpProyInvPoblacionDTO, representa el dto requerido con la informacion de consulta,
     *                              identificador del proyecto deinversion, datos de paginacion.
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarGruposEtarios(BpProyInvPoblacionDTO bpProyInvPoblacionDTO) throws SpddExceptions;

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerGrupoEtarioPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion a filtrar
     * @param idLsEtario          Long que representa el identificador del argumento de lista simple de grupo etario
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerGrupoEtarioPorIdProyectoInversionIdLsEtario(Long idProyectoInversion, Long idLsEtario) throws SpddExceptions;

    /**
     * Metodo que permite consultar los proyectos de tipo "BpProyInvEtnico" asociados a un proyecto de inversion
     *
     * @param peticion BpProyInvEtnicoDTO, representa el dto requerido con la informacion de consulta, id del proyecto
     *                 de inversion, datos de paginacion.
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosProyInvEtnicoAsociadosAProyectoInversion(BpProyInvEtnicoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite guardad un Bp Proy Inv Poblacion
     *
     * @param peticion objeto de tipo BpProyInvPoblacionDTO con la informacion requerida
     * @return un objeto de tipo BpProyInvPoblacionDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPoblacionDTO guardarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardad un Bp Proy Inv Etnico
     *
     * @param peticion objeto de tipo BpProyInvEtnicoDTO con la informacion requerida
     * @return un objeto de tipo BpProyInvEtnicoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvEtnicoDTO guardarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite validar la unicidad de un Bp Proy Inv Poblacion antes de ser guardado
     *
     * @param peticion objeto de tipo BpProyInvPoblacionDTO con la informacion requerida
     * @return un objeto de tipo BpProyInvPoblacionDTO con un valor booleano que contiene la validacion de unicidad,
     * NOTA: si el valor el true, no viola la unicidad y se puede guardad, si el valor es false, viola la unicidad y no
     * se puede guardar.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPoblacionDTO consultarBpProyInvPoblacionUnicidad(BpProyInvPoblacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite validar la unicidad de un BpProyInvEtnico antes de ser guardado
     *
     * @param peticion objeto de tipo BpProyInvEtnicoDTO con la informacion requerida
     * @return un objeto de tipo BpProyInvEtnicoDTO con un valor booleano que contiene la validacion de unicidad,
     * NOTA: si el valor el true, no viola la unicidad y se puede guardad, si el valor es false, viola la unicidad y no
     * se puede guardar.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvEtnicoDTO consultarBpProyInvEtnicoUnicidad(BpProyInvEtnicoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar un Bp Proy Inv Poblacion
     *
     * @param peticion objeto de tipo BpProyInvPoblacionDTO con la informacion requerida
     * @return un objeto de tipo BpProyInvPoblacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPoblacionDTO modificarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar un Bp Proy Inv Poblacion
     *
     * @param peticion objeto de tipo BpProyInvPoblacionDTO con la informacion requerida
     * @return un objeto de tipo BpProyInvPoblacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPoblacionDTO consultarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un Bp Proy Inv Poblacion
     *
     * @param peticion objeto de tipo BpProyInvPoblacionDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un Bp Proy Inv Etnico
     *
     * @param peticion objeto de tipo BpProyInvEtnicoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar la existencia de un proyecto de inversion
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con la informacion requerida
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO consultarBpProyectoInversion(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar un Bp Proy Inv Etnico
     *
     * @param peticion objeto de tipo BpProyInvEtnicoDTO  con la informacion requerida
     * @return un objeto de tipo BpProyInvEtnicoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvEtnicoDTO consultarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todas las relaciones entre proyecto
     * de inversion y politica publica filtrados por sus campos
     *
     * @param bpProyInvPoliticaDTO objeto de tipo BpProyInvPoliticaDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con toda la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvPoliticaFiltrado(BpProyInvPoliticaDTO bpProyInvPoliticaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar todos los ProyInvAnualiza por el ID de la fuente
     *
     * @param idFuente Long que representa el id de la fuente en cuestion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosProyInvAnualizaPorIdFuente(Long idFuente) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un Proy Inv Financia por identificador
     *
     * @param idFuente Long que representa el id de la fuente en cuestion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarProyInvFinanciaPorId(Long idFuente) throws SpddExceptions;

    /**
     * Metodo que permite modificar un BpProyInvAnualiza
     *
     * @param peticion objeto de tipo BpProyInvAnualizaDTO con el id y los campos a modificar
     * @return un objeto de tipo BpProyInvFinanciaDTO con toda la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFinanciaDTO modificarProyInvFinancia(BpProyInvFinanciaDTO peticion) throws SpddExceptions;

    /**
     * Obtiene las anualizaciones por id fuente financiacion
     *
     * @param idFuente ID fuente a filtrar
     * @return resultados obtenidos
     */
    List<BpProyInvAnualizaDTO> obtenerTodosProyInvAnualizacionPorIdFuente(Long idFuente) throws SpddExceptions;

    /**
     * Metodo que permite obtener un BpProyInvPolitica por medio de la llave de unicidad entre el identificador de la
     * politica y el identificador del proyecto de inversion
     *
     * @param idPolPub        Long que representa el identificador de la politica publica porl a que se va filtrar
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @return Un objeto de tipo BpProyInvPolitica que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPoliticaDTO consultarBpProyInvPoliticaPorIdPolPubYIdProyInversion(Long idPolPub,
                                                                               Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar un BpProyInvPolitica en la BD
     *
     * @param bpProyInvPoliticaDTO objeto de tipo BpProyInvPoliticaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvPoliticaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPoliticaDTO guardarBpProyInvPolitica(BpProyInvPoliticaDTO bpProyInvPoliticaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para modificar un Bp Proy Inv Politica en la BD
     *
     * @param bpProyInvPoliticaDTO objeto de tipo BpProyInvPoliticaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvPoliticaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPoliticaDTO modificarBpProyInvPolitica(BpProyInvPoliticaDTO bpProyInvPoliticaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener un BpProyInvPolitica por medio de
     * su identificador
     *
     * @param idProyPol Long que representa el identificador de proyecto de politica
     * @return Un objeto de tipo BpProyInvPolitica que contiene la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPoliticaDTO consultarBpProyInvPoliticaPorId(Long idProyPol) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar un Bp Proy Inv Politica de la BD
     *
     * @param idProyPolitica Long que representa el identificador de la relacion entre proyecto de inversion y politica
     *                       publica
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvPolitica(Long idProyPolitica) throws SpddExceptions;

    /**
     * Metodo que permite obtener un BpProyInvLinea por medio de la unicidad entre el identificador de la linea de
     * inversion y el identificador del proyecto de inversion
     *
     * @param idLineaInversion Long que representa el identificador de la linea de inversion
     * @param idProyecto       Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvLinea con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvLineaDTO consultarBpProyInvLineaPorIdLineaInversionYIdProyInversion(Long idLineaInversion,
                                                                                 Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite obtener un Bp Proy Inv Linea por el identificador
     *
     * @param idProyLinea Long que representa el identificador de la relacion entre proyecto de inversion y la linea de
     *                    inversion
     * @return un objeto de tipo BpProyInvLinea con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvLineaDTO consultarBpProyInvLineaPorId(Long idProyLinea) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar un Bp Proy Inv Linea
     *
     * @param bpProyInvLineaDTO objeto de tipo BpProyInvLineaDTO con la informacion a guardar
     * @return un objeto de tipo bpProyInvLineaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvLineaDTO guardarBpProyInvLinea(BpProyInvLineaDTO bpProyInvLineaDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para modificar un Bp Proy Inv Linea
     *
     * @param bpProyInvLineaDTO objeto de tipo BpProyInvLineaDTO con la informacion a modificar
     * @return un objeto de tipo bpProyInvLineaDTO con la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvLineaDTO modificarBpProyInvLinea(BpProyInvLineaDTO bpProyInvLineaDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore eliminar un Bp Proy Inv Linea de la BD
     *
     * @param idProyLinea Long que representa el identificador de la relacion entre proyecto de inversion y linea de
     *                    inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvLinea(Long idProyLinea) throws SpddExceptions;

    /**
     * Metodo que permite modificar el responsable de un proyecto de inversión
     *
     * @param bpProyectoInversionDTO objeto de tipo BpProyectoInversionDTO con la informacion a actualizar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO modificarResponsableDelProyecto(BpProyectoInversionDTO bpProyectoInversionDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appCore para obtener las territorializaciones asociadas
     * a un proyecto de inversión
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversión
     * @return un objeto de tipo GenericoDTO que contiene la lista de las territorializaciones asociadas al proyecto de
     * inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarBpProyInvLocalizacionPorIdProyInv(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener los archivos de arbol del problema
     * asociados a un proyecto de inversión
     *
     * @param idProyecto Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO que contiene la lista de archivos asociados al proyecto de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerBpProyInvFileArbolPorIdProy(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar la información de un archivo en la
     * bd
     *
     * @param peticion un objeto de tipo BpProyInvFileArbolDTO que contiene la información del archivo
     * @return un objeto de BpProyInvFileArbolDTO con la información almacenada del archivo
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileArbolDTO guardarBpProyInvFileArbol(BpProyInvFileArbolDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las relaciones entre proyecto de inversion y MRIndicador filtrados por sus
     * campos
     *
     * @param bpProyInvPmrDTO objeto de tipo BpProyInvPmrDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con toda la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvPmrDTOFiltrado(BpProyInvPmrDTO bpProyInvPmrDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar un Bp Proy Inv Prm en la BD
     *
     * @param bpProyInvPrmDTO objeto de tipo BpProyInvLineaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvPmrDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPmrDTO guardarBpProyInvPmr(BpProyInvPmrDTO bpProyInvPrmDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para modificar un BpProyInvPrm
     *
     * @param bpProyInvPrmDTO objeto de tipo BpProyInvPmrDTO con la informacion a modificar
     * @return un objeto de tipo BpProyInvPmrDTO con la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPmrDTO modificarBpProyInvPmr(BpProyInvPmrDTO bpProyInvPrmDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar un Bp Proy Inv Prm
     *
     * @param idProyPmr Long que representa el identificador de BpProyInvPmr
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvPmr(Long idProyPmr) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener un BpProyInvPmr por medio de los
     * campos de unicidad de idIndMr e idProyInversion
     *
     * @param idIndMr         Long que representa el identificador de MrIndicador
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvPmr con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPmrDTO consultarBpProyInvPmrPorIdIndMrYIdProyInversion(Long idIndMr, Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener un Bp Proy Inv Pmr por medio del
     * identificador
     *
     * @param idProyPmr Long que representa el identificador de BpProyInvPmr
     * @return un objeto de tipo BpProyInvPmr con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPmrDTO consultarBpProyInvPmrPorId(Long idProyPmr) throws SpddExceptions;

    /**
     * Metodo que permite modificar el enfoque de genero de un Bp Proyecto Inversion
     *
     * @param bpProyectoInversionDTO objeto de tipo BpProyectoInversionDTO con la informacion a actualizar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO modificarEnfoqueGeneroBpProyectoInversion(
            BpProyectoInversionDTO bpProyectoInversionDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los BpProyInvObraPot por el
     * identificador del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener el BpProyInvObraPot por el
     * identificador del proyecto de inversion y el identificador de la PotObra
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param idObraProyPot   Long que representa el identificador de Obra Proy Pot
     * @return una un objeto de tipo BpProyInvObraPotDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvObraPotDTO consultarBpProyInvObraPotPorIdObraProyPotYIdProyInversion(Long idObraProyPot,
                                                                                  Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener el Bp Proy Inv Obra Pot por el
     * identificador del proyecto de inversion y el identificador de la PotObra
     *
     * @param idPiObraPot Long que representa el identificador Pi de Obra Pot
     * @return un un objeto de tipo BpProyInvObraPotDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvObraPotDTO consultarBpProyInvObraPotPorId(Long idPiObraPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar un BpProyInvObraPot en la BD
     *
     * @param bpProyInvObraPotDTO objeto de tipo BpProyInvObraPotDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvObraPotDTO guardarBpProyInvObraPot(BpProyInvObraPotDTO bpProyInvObraPotDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para modificar un Bp Proy Inv Obra Pot en la BD
     *
     * @param bpProyInvObraPotDTO objeto de tipo BpProyInvObraPotDTO con la informacion a modificar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion moficada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvObraPotDTO modificarBpProyInvObraPot(BpProyInvObraPotDTO bpProyInvObraPotDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar un Bp Proy Inv Obra Pot en la BD
     *
     * @param idPiObraPot Long que representa el identificador Pi de Obra Pot
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvObraPot(Long idPiObraPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los Bp Proy Inv Especif
     * correspondientes a un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvEspecifPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los BpProyInvProducto
     * correspondientes a una metaplan
     *
     * @param idProyMetaPlan Long que representa el identificador de la meta plan por la que se piensa filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvProductoPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todas los Bp Proy Inv Actividad por
     * medio del identificador del producto
     *
     * @param idProducto      Long que representa el identificador del prouducto
     * @param idProyInversion Long que representa el identificador del proyecto de inversion al cual esta relacionado el
     *                        produto, no es obligatorio, este parametro solo se utiliza para conocer el consecutivo de
     *                        la actividad siguiente en cadena de valor
     * @return una lista de BpProyInvActividad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvActividadPorIdProducto(Long idProducto, Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Bp Proy Inv Actividad
     *
     * @param bpProyInvActividadDTO objeto de tipo BpProyInvActividadDTO de Bp Proy Inv Actividad DTO
     * @return un objeto de tipo BpProyInvActividadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvActividadDTO modificarBpProyInvActividad(BpProyInvActividadDTO bpProyInvActividadDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener un BpProyInvActividad por medio de
     * la unicidad de los campos de consecutivo, proceso, magnitud, identificador de la unidad de medidad e
     * identificador del producto
     *
     * @param consecutivo      Long que representa el consecutivo
     * @param proceso          String que representa el proceso
     * @param bigDecimal       Long que representa la magnitud
     * @param idLsUnidadMedida Long que representa el identificador de la unidad de medidad
     * @param idProducto       Long que representa el identificador del producto
     * @return un objeto de tipo BpProyInvActividad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvActividadDTO consultarBpProyInvActividadPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(
            Long consecutivo, String proceso, BigDecimal bigDecimal, Long idLsUnidadMedida, Long idProducto)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar los proyectos de tipo "BpProyInvComponente" asociados a un proyecto de inversion
     *
     * @param bpProyInvComponenteDTO objeto de tipo BpProyInvComponenteDTO de bp Proy Inv Componente DTO
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(
            BpProyInvComponenteDTO bpProyInvComponenteDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los BpProyInvFlujo asociados a un Bp Proy Inv Componente
     *
     * @param idComponenteInv long de identificador de componente Inv
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvFlujoAsociadosABpProyInvComponente(Long idComponenteInv)
            throws SpddExceptions;

    /**
     * Metodo para obtener un Bp Proy Inv Tipo por id
     *
     * @param idTipo long de identificacion Tipo
     * @return un objeto de tipo BpProyInvTipoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvTipoDTO obtenerBpProyInvTipoPorId(Long idTipo) throws SpddExceptions;

    /**
     * Metodo que permite guardar Bp Proy Inv Componente
     *
     * @param bpProyInvComponenteDTO objeto de tipo BpProyInvComponenteDTO de bp Proy Inv Componente DTO
     * @return un objeto de tipo BpProyInvComponenteDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvComponenteDTO guardarBpProyInvComponente(BpProyInvComponenteDTO bpProyInvComponenteDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Bp Proy Inv Componente
     *
     * @param bpProyInvComponenteDTO objeto de tipo BpProyInvComponenteDTO de bp Proy Inv Componente DTO
     * @return un objeto de tipo BpProyInvComponenteDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvComponenteDTO modificarBpProyInvComponente(BpProyInvComponenteDTO bpProyInvComponenteDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar todos los BpProyInvAtribPdd por
     * medio del proyecto de inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvAtribPddPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar todos los BpProyInvAtribPdl por
     * medio del proyecto de inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplans
     */
    void eliminarTodosBpProyInvAtribPdlPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar un Bp Proy Inv Atrib Pdd en la Bd
     *
     * @param bpProyInvAtribPddDTO objeto de tipo BpProyInvAtribPddDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvAtribPddDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplans
     */
    BpProyInvAtribPddDTO guardarBpProyInvAtribPdd(BpProyInvAtribPddDTO bpProyInvAtribPddDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar un Bp Proy Inv Atrib Pdl en la Bd
     *
     * @param bpProyInvAtribPdlDTO objeto de tipo BpProyInvAtribPdlDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvAtribPdlDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvAtribPdlDTO guardarBpProyInvAtribPdl(BpProyInvAtribPdlDTO bpProyInvAtribPdlDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos las relaciones de Atributo
     * Nivel Pdd con Bp Proyecto Inversion por medio del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvAtribPddPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos las relaciones de Atributo
     * Nivel Pdl con Bp Proyecto Inversion por medio del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvAtribPdlPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un objeto de tipo BpProyInvTipo correspondiente al argumento y al proyecto de
     * inversion correspondiente
     *
     * @param argumento       String que corresponde al argumento de LS asociado al tipo
     * @param idProyInversion Long que representa el id del proyecto de inversion
     * @return un objeto de tipo BpProyInvTipo con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvTipoDTO obtenerPorIdProyInversionYArgumentoLs(String argumento, Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un objeto de tipo BpProyInvComponenteDTO asociado a un proyecto de inversion a un
     * producto MGA y a una actividad
     *
     * @param idProyInversion Long identificador del proyecto de inversion
     * @param idProducto      Long identificador del productoMGA
     * @param idActividad     Long identificador de la Actividad
     * @param idLsInsumo      Long identificador de Ls Insumo
     * @return un objeto de tipo BpProyInvComponenteDTO con la informacion determinada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvComponenteDTO obtenerPorIdProyectoPorIdProductoPorIdActividad(Long idProyInversion, Long idProducto,
                                                                           Long idActividad, Long idLsInsumo) throws SpddExceptions;

    /**
     * Metodo que permite guardar un Bp Proy Inv Flujo en la Bd
     *
     * @param bpProyInvFlujoDTO objeto de tipo BpProyInvFlujoDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvFlujoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFlujoDTO guardarBpProyInvFlujo(BpProyInvFlujoDTO bpProyInvFlujoDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los BpProyInvProducto correspondientes a un proyecto de inversion especifico
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosProductoPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar los BpProyInvPosterior asociados a un proyecto de inversion
     *
     * @param bpProyInvPosteriorDTO objeto de tipo BpProyInvPosteriorDTO de Bp Proy Inv Posterior DTO
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(
            BpProyInvPosteriorDTO bpProyInvPosteriorDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar los BpProyInvFutura asociados a un proyecto de inversion
     *
     * @param bpProyInvPosteriorDTO objeto de tipo BpProyInvPosteriorDTO de Bp Proy Inv Posterior DTO
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(
            BpProyInvFuturaDTO bpProyInvPosteriorDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar un BpProyInvPosterior en la BD
     *
     * @param bpProyInvPosteriorDTO objeto de tipo BpProyInvPosteriorDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvPosteriorDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPosteriorDTO guardarBpProyInvPosterior(BpProyInvPosteriorDTO bpProyInvPosteriorDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar un BpProyInvFutura en la BD
     *
     * @param bpProyInvFuturaDTO objeto de tipo BpProyInvFuturaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvFuturaDTO objeto con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFuturaDTO guardarBpProyInvFutura(BpProyInvFuturaDTO bpProyInvFuturaDTO) throws SpddExceptions;

    /**
     * Metodo que permite modificar la variable vigencias futuras del proyecto de inversion
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con la informacion a registrar
     * @return objeto de tipo BpProyectoInversionDTO con la infomacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO modificarTieneVigenciasFuturasElProyectoInv(BpProyectoInversionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar los BpProyInvComponente por el identificador
     *
     * @param idComponenteInv long de identificador de componente Inv
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvComponentePorId(Long idComponenteInv) throws SpddExceptions;

    /**
     * Metodo que permite eliminar todos los BpProyInvFLujo asociados a un componente sInv
     *
     * @param idComponenteInv long de identificador de componente Inv
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvFLujoPorIdComponenteInv(Long idComponenteInv) throws SpddExceptions;

    /**
     * Metodo que permite obtener un componente por su Identificador
     *
     * @param idComponenteInv long de identificador de componente Inv
     * @return un objeto de tipo BpProyInvComponenteDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvComponenteDTO consultarBpProyInvComponentePorId(Long idComponenteInv) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los FLujos asociados a un componente
     *
     * @param idComponenteInv long de identificador de componente Inv
     * @return una lista de tipo BpProyInvFlujoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<BpProyInvFlujoDTO> obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(Long idComponenteInv)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvPosterior por identificador
     *
     * @param idPosterior Long que representa el id del BpProyInvPosterior a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvPosteriorPorId(Long idPosterior) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvFutura por identificador
     *
     * @param idFutura Long que representa el id del BpProyInvFutura a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvFuturaPorId(Long idFutura) throws SpddExceptions;

    /**
     * Metodo que permite obtener un BpProyInvPosteriorDTO por su identificador
     *
     * @param idPosterior ong que representa el id del BpProyInvPosterior a consultar
     * @return un objeto de tipo BpProyInvPosteriorDTO con la informacion solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPosteriorDTO consultarBpProyInvPosteriorPorId(Long idPosterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener un BpProyInvFuturaDTO por su identificador
     *
     * @param idFuturas Long que representa el id del BpProyInvFuturaDTO
     * @return un objeto de tipo BpProyInvFuturaDTO con la informacion solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFuturaDTO consultarBpProyInvFuturaPorId(Long idFuturas) throws SpddExceptions;

    /**
     * Metodo que permite obtener un BPPRoyInvFUtura por id del proyecto y por numero
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @param numero          Long que representa el numero
     * @return un objeto de tipo BpProyInvFuturaDTO con la informacion solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFuturaDTO consultarBpProyInvFUturaPorNumeroYIDproyInv(Long idProyInversion, Long numero)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar Todos Bp Proy Inv Mp Ind por Identificador Proy Meta Plan
     *
     * @param idProyMetaPlan Long que representa el identificador de la meta plan
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvMpIndPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions;

    /**
     * Metodo que permite guardar un BpProyInvMpInd en la BD
     *
     * @param bpProyInvMpIndDTO objeto de tipo BpProyInvMpIndDTO con la iformacion a guardar.
     * @return un objeto de tipo BpProyInvMpIndDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvMpIndDTO guardarBpProyInvMpIndDTO(BpProyInvMpIndDTO bpProyInvMpIndDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener un BpProyInvMpInd por medio del identificador de proyectoMetaPlan y el identificador
     * de MetaProductoIndicador
     *
     * @param idProyMetaPlan Long que representa el identificador de la relacion entre proyecto estrategico y meta plan
     *                       (metaProducto)
     * @param idMetaProdInd  Long que representa el identificador de la relacion entre metaProducto e indicador
     * @return un objeto de tipo BpProyInvMpInd con la iformacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvMpIndDTO consultarBpProyInvMpIndPorIdProyMetaPlanYIdMetaProdInd(Long idProyMetaPlan,
                                                                             Long idMetaProdInd) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los BpproyInvFileEstudio filtrados
     *
     * @param bpProyInvFileEstudioDTO objto de tipo BpProyInvFileEstudioDTO con la informacion requerida
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosProyInvFileEstudioPorIdProyInv(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Proy Inv File Formula por Identificador
     *
     * @param idArchFormul Long que representa el identificador de Arch Formul
     * @return un objeto de tipo BpProyInvFileFormulaDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileFormulaDTO consultarProyInvFileFormulaPorId(Long idArchFormul) throws SpddExceptions;

    /**
     * Metodo que permite guardar Bp Prroy Inv File Formula
     *
     * @param peticion Objeto de tipo BpProyInvFileFormulaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo BpProyInvFileFormulaDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileFormulaDTO guardarBpPrroyInvFileFormula(BpProyInvFileFormulaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar una Bp Proy Inv Especif en BD
     *
     * @param peticion objeto de tipo BpProyInvEspecifDTO con la informacion a modificada
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvEspecifDTO modificarBpProyInvEspecif(BpProyInvEspecifDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un BpProyInvEspecif por la unicidad del campo especifico y el identificador Proy
     * Inversion
     *
     * @param especifico          string que representa la descripcion del objetivo especifico
     * @param idProyInversion     Long que representa el identificador del proyecto de inversion
     * @param idObjetivoDescartar Long que representa identificador a descartar
     * @return Un objeto de tipo BpProyInvEspecif con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvEspecifDTO obtenerBpProyInvEspecifPorEspecificoYIdProyInversion(String especifico,
                                                                             Long idProyInversion, Long idObjetivoDescartar) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los BpProyInvMpInd por medio
     * del identificodor del meta plan
     *
     * @param idProyMetaPlan Long que representa el identificador de la meta plan relacionada a un objetivo especifico
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvMpIndTodosPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore obtener todos los metaPlan relacionados a un
     * proyecto de inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion del cual se quieren obtener los meta plan
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvMetaPlanPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Peticion que permite la comunicacion entre el appdata y el appcore obtener todos las actividades de un proyecto
     * de inversion
     *
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consutarTodosBpProyInvActividadPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener una meta plan por el identificador
     * principal
     *
     * @param idProyMetaPlan Long que representa el identificador de la meta plan
     * @return un objeto de tipo BpProyInvMetaPlanDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvMetaPlanDTO consultarBpProyInvMetaPlanPorId(Long idProyMetaPlan) throws SpddExceptions;

    /**
     * Metodo que permite guardar Bp Proy Inv File Estudio
     *
     * @param bpProyInvFileEstudioDTO objeto de tipo BpProyInvFileEstudioDTO con la iformacion a guardar.
     * @return un objeto de tipo BpProyInvFileEstudioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileEstudioDTO guardarBpProyInvFileEstudio(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Bp Proy Inv File Estudio por Identificador
     *
     * @param bpProyInvFileEstudio Long que representa el identificador del bpProyInvFileEstudio
     * @return un objeto de tipo BpProyInvFileEstudioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileEstudioDTO consultarBpProyInvFileEstudioPorId(Long bpProyInvFileEstudio) throws SpddExceptions;

    void eliminarBpProyInvFileEstudioPorId(Long IdBpProyInvFileEstudio) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener la Bp Proy Inv Viabilidad por el
     * identificador del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvViabilidadDTO consultarBpProyInvViabilidadPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener la Bp Proy Inv Viabilidad por el
     * identificador principal
     *
     * @param idViabilidad Long que representa el identificador del BpProyInvViabilidad
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvViabilidadDTO consultarBpProyInvViabilidadPorId(Long idViabilidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar un Bp Proy Inv Viabilidad en la BD
     *
     * @param peticion objeto de tipo BpProyInvViabilidadDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion guardada.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvViabilidadDTO guardarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para modificar un Bp Proy Inv Viabilidad en la
     * BD
     *
     * @param peticion objeto de tipo BpProyInvViabilidadDTO con la informacion a modificar
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion modificada.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvViabilidadDTO modificarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los Bp Proy Inv File Resp de
     * acuerdo a los filtros aplicados
     *
     * @param bpProyInvFileRespDTO objeto de tipo BpProyInvFileRespDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvFileResFiltrado(BpProyInvFileRespDTO bpProyInvFileRespDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para obtener los Bp Proyecto Inversion que
     * aparecen en la opción actualizar (cuyo estado sea inscrito o registrado)
     *
     * @return lista de objetos tipo BpProyectoInversionDTO con los proyectos de inversión que aparecen en la ventana de
     * modificar Proyecto de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyectoInversionActualizar() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para un Bp Proy Inv File Resp de acuerdo al
     * identificador principal
     *
     * @param idViabResp Long que representa el identificador principal del BpProyInvFileRes
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileRespDTO consultarBpProyInvFileResPorId(Long idViabResp) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar un Bp Proy Inv File Resp en la BD
     *
     * @param bpProyInvFileRespDTO objeto de tipo BpProyInvFileRespDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion guardada.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileRespDTO guardarBpProyInvFileResp(BpProyInvFileRespDTO bpProyInvFileRespDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para modificar un Bp Proy Inv File Resp en la BD
     *
     * @param bpProyInvFileRespDTO DTO con los datos a modificar
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion modificada.
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileRespDTO modificarBpProyInvFileResp(BpProyInvFileRespDTO bpProyInvFileRespDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar un BpProyFileResp por
     * identificador
     *
     * @param idViabResp el id del BpProyInvFileRespo a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvFileRespPorId(Long idViabResp) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para eliminar todos los aportes ciudadanos
     * asociados a un proyecto de inversion
     *
     * @param idProyInv long de identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvAportes(Long idProyInv) throws SpddExceptions;

    /**
     * Metoodo que permite la comunicación entre el appdata y el app core para eliminar todas las iniciativas ciudadanas
     * asociadas a un proyecto de inversión
     *
     * @param idProyInv long de identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvTodasIniciativasCiudadanas(Long idProyInv) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el app core para consultar todos los Bp Proy Inv Comp App
     * asociados a un proyecto de inversion
     *
     * @param idProyectoInversion Long que representa el ID proyecto inversion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosBpProyInvCompAppPorIdProyectoInversion(Long idProyectoInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el app core para consultar un Bp Proy Inv Comp App por
     * Identificador
     *
     * @param idProyectoInversion Long que representa el ID proyecto inversion a filtrar
     * @return un objeto de tipo BpProyInvCompAppDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvCompAppDTO obtenerBpProyInvCompAppPorId(Long idProyectoInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el app core para guardar un Bp Proy Inv Comp App
     *
     * @param peticion Objeto de tipo BpProyInvPosteriorDTO que contiene la informacion para guardar
     * @return un objeto de tipo BpProyInvCompAppDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvCompAppDTO guardarBpProyInvCompApp(BpProyInvCompAppDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Bp Proy Inv Comp App
     *
     * @param idCompApp Long que representa el Identificador a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvCompApp(Long idCompApp) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el app core para consultar los proyectos de inversión por
     * codigo de entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyectoInversionPorEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permiente obtener Todos Bp Proyecto Inversion por Entidad No Actualizados
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosBpProyectoInversionPorEntidadNoActualizados(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el app core para obtener todas las pregunta de viabilidad
     * relacionadas a un proyecto de inversion
     *
     * @param idProyInversion Long que represnte el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvPreguntaViaPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el app core para guardar un Bp Proy Inv Pregunta Via en la
     * BD
     *
     * @param bpProyInvPreguntaViaDTO objeto de tipo BpProyInvPreguntaViaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvPreguntaViaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvPreguntaViaDTO guardarBpProyInvPreguntaVia(BpProyInvPreguntaViaDTO bpProyInvPreguntaViaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el app core para elimnar todas las relaciones entre Bp
     * Pregunta Viabilidad y proyecto de inversion correspondientes al proyecto de inversion especificado
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion al cual se le va a elimnar
     *                        los registros
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvPreguntaViaPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Bp Roy Inv Obra Pot por Identificador Obra Pot
     *
     * @param idObraPot Long que representa el identificador de obraPot
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerBpProyInvObraPotPorIdObraPot(Long idObraPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para consultar un Bp Proy Inv File FormulaDTO
     * asociado a un proyecto de inversion por identificador
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvFileFormulaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileFormulaDTO obtenerBpProyectoInversionPorIdProyInv(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Proy Inv File Fromula por Idroy Inv
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvFileFormulaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileFormulaDTO consultarProyInvFileFormulaPorIdroyInv(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite modificar Bp Proy Inv File Formula
     *
     * @param peticion objeto de tipo BpProyInvFileFormulaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo BpProyInvFileFormulaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileFormulaDTO modificarBpProyInvFileFormula(BpProyInvFileFormulaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar Bp Proy Inv File Formula por Identificador Proyecto Inversion
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvFileFormulaPorIdProyInv(Long idProyectoInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Proy Inv File Respo por Identificador Proyecto Inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileRespDTO consultarProyInvFileRespPorIdProyInv(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un proyecto de inversion por su nombre
     *
     * @param nombre String que representa el nombre del proyecto de inversion
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<BpProyectoInversionDTO> consultarBpProyectoInversionPorNombre(String nombre) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para eliminar de la BD todos los Bp Proy Inv
     * Obra Pot pasados en la lista como parametro
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar de la BD todos los Bp Proy Inv Pmr
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvPmrPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Bp Proy Inv Actividad por Identificador Actividad
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo BpProyInvActividadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvActividadDTO consultarBpProyInvActividadPorIdActividad(Long idActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para consultar proyectos de inversion con un
     * codigo y pdd seleccionados
     *
     * @param codigo           long que contiene el codigo del proyecto
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyectoInversionPorCodigoyIdPdd(Long codigo, Long idPlanDesarrollo)
            throws SpddExceptions;

    /**
     * Metodo que permite realizar Ficha EBI
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     */
    void realizarFichaEBI(Long idProyInversion);

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para obtener todos los proyecto de inversion de
     * version aprobadas y que aun no esten asociados al proyecto de inversion.
     *
     * @param nombreUsuario String que contiene el nombre del Usuario para la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(String nombreUsuario) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para obtener los grupos asociados al proyecto de
     * inversion
     *
     * @param idProyInversion Long que representa el identificador de proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvGrupoPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para realizar el llamado del procedimiento
     * almacenado en BD que se encarga de realizar el versionamiento o copia de informacion de toda informacion del
     * proyecto de inversion especificado.
     *
     * @param idProyInversion Long que representa el proyecto de inversion al cual se le va a realizar la copia de
     *                        informacion.
     * @return un objeto de tipo Long con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    Long realizarVersionamientoDeBpProyectoInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el
     * versionamiento o copia de informacion de cronograma de tareas del proyecto de inversion especificado al nuevo
     * especificado.
     *
     * @param idProyInversion      Long que representa el proyecto de inversion al cual se le va a realizar la copia de
     *                             informacion.
     * @param idProyInversionNuevo Long que representa el proyecto de inversión destino
     * @throws SpddExceptions excepcion general de Segplan
     */
    void realizarCopiaCronogramaTareasVersionamiento(Long idProyInversion, Long idProyInversionNuevo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para obtener un Bp Proyecto Inversion File Resp
     * por el identificador principal
     *
     * @param idViabResp Long que representa el identificador principal
     * @return un objeto de tipo BpProyInvFileRespDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileRespDTO consultarBpProyInvFileRespPorId(Long idViabResp) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdta y el appcore para obtener un Bp Proy Inv File Arbol DTO con el
     * consecutivo mas alto por PI
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo BpProyInvFileArbolDTO con la informacion solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvFileArbolDTO obtenerUltimoArchivoPorIdProyectoInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Bp Proyecto Inversion por Actualizado
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyectoInversionPorActualizado(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite eliminar de la BD el archivo de identificacion del problema.
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarBpProyInvFileArbolPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore, para actualizar el campo nombre POAI en un
     * proyecto de inversión actual vigente oficial ficha EBI, validando que no exista otro proyecto que ya tenga ese
     * nombre POAI
     *
     * @param peticion objeto de tipo CompromisoEstrategicoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO modificarBpProyectoInversionNombrePOAI(BpProyectoInversionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre appdata y el appcore para eliminar las preguntas de viabilidad asociadas
     * a un PI y con un argumento Ls dirigido determinado
     *
     * @param idProyInversion     Long que representa el identificador del proyecto de inversion
     * @param argumentoLsDirigido Long de argumento Ls dirigido
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvPreguntasViaPorIdProyInversionYIdLsDirigido(Long idProyInversion,
                                                                           Long argumentoLsDirigido) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre appdata y el appcore para obtener un Bp Proy Inv Atrib Pdd relacion con
     * el pddNivelAtributo
     *
     * @param idAtributoPdd Long que representa el identificador del nivel del atributo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvAtribPddPorIdAtributo(Long idAtributoPdd) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre appdata y el appcore para obtener un Bp Proy Inv Atrib Pdl por medio de
     * su relacion con pdlNiveAtributo
     *
     * @param idAtributoPdl Long que represneta el identificador del nivel del atributo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvAtribPdlPorIdAtributo(Long idAtributoPdl) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un Bp Proy Inv Viabilidad DTO por
     * medio de su relación con un proyecto de inversión que realizo un jefe plan de una cabeza de sector
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversión
     * @return un objeto de tipo BpProyInvViabilidadDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvViabilidadDTO obtenerBpProyInvViabilidadDTOPorIdProyCabeza(Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener todas las preguntas de viabilidad
     * relacionadas a un proyecto de inversion
     *
     * @param idProyInv    Long que representa el identificador del proyecto de inversión
     * @param idLsDirigido Long que representa el identificador del argumento Lista Simple de la lista simple dirigido A
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(Long idProyInv, Long idLsDirigido)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Aportes Ciudadanos relacionados a un pdd Nivel Atributo
     *
     * @param idAtributo Long que contiene el id del atributo para filtrar la consulta
     * @return una lista de aportes ciudadanos con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpAporteCiudadanoPorIdPddNivelAtributo(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que me obtiene el bp Proyecto Inversion Mp Ind por su identificador
     *
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvMpIndDTO consultarBpProyInvMpIndPorId(Long idMetaProdInd) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para consultar los componentes asociados a un bp
     * Proy Sin Guardar
     *
     * @param idProyInv Long que representa el identificador del proyecto de inversión
     * @return un objeto de tipo GenericoDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarComponentesSinGuardar(Long idProyInv) throws SpddExceptions;

    /**
     * Metodo que permite traer todos los proyectos asociados a una entidad y a al pdd saliente
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param idPddSaliente Long que representa el id del plan de desarrollo saliente
     * @return un objeto de tipo GenericoDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyectoInversionParaArmonizacion(String codigoEntidad, Long idPddSaliente)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para consultar los posteriores asociados a un
     * proyecto de inversión sin guardar
     *
     * @param idProyInv Long que representa el identificador del proyecto de inversión
     * @return un objeto de tipo GenericoDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */

    GenericoDTO consultarPosterioresSinGuardar(Long idProyInv) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para buscar u obtener una actividad por el
     * proceso y la descripcion pero dentro de los registro relacionados a un poryecto de inversion en especifico
     *
     * @param proceso         String que representa el proceso por el cual se va a filtrar
     * @param descripcion     String que representa la descripcion por la cual se va a filtrar
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo BpProyInvActividadDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyInvActividadDTO consultarBpProyInvActividadPorProcesoYDescripcionDeProyectoInversion(String proceso,
                                                                                               String descripcion, Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos Bp Proyecto Inversion por Identificador Plan Desarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyectoInversionPorIdPlanDesarrollo(Long idPlanDesarrollo)
            throws SpddExceptions;

    /**
     * Metodo que permite obener los BpProyInvObraPotDTO por id proyecto de inversion que se pueden asignar a una
     * ubicacion en PA
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @return objeto de tipo GenericoDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(Long idProyectoInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un BpProyectoInversionDTO por codigo y codigoEntidad
     *
     * @param codigoEntidad  String que representa el codigo de la entidad
     * @param codigoProyecto Long que representa el codigo del proyecto
     * @return objeto de tipo BpProyectoInversionDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BpProyectoInversionDTO obtenerBpProyectoInversionPorCodigoEntidadYCodigo(String codigoEntidad,
                                                                             Long codigoProyecto) throws SpddExceptions;

    /**
     * Metodo que permite obtener un BpProyectoInversionDTO por codigo y codigoEntidad
     *
     * @param codigoEntidad  String que representa el codigo de la entidad
     * @param codigoProyecto Long que representa el codigo del proyecto
     * @return una lista de tipo BpProyectoInversionDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<BpProyectoInversionDTO> obtenerTodosBpProyectoInversionPorCodigoEntidadYCodigo(String codigoEntidad,
                                                                                        Long codigoProyecto) throws SpddExceptions;

    /**
     * Metodo que permite actualizar Todos Bp Proyecto Inversion
     *
     * @param lista Lista de tipo BpProyectoInversionDTO que contiene la informacion correspondiente
     * @return un objeto de tipo GenericoDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO actualizarTodosBpProyectoInversion(List<BpProyectoInversionDTO> lista) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los Bp Proyecto Inversion
     * Aportes relacionados a un proyecto de inversion sin importar si son aportes cargados por archivo plano o por
     * pantalla.
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la lista informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvAporteDeArvhivosYPantallaPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar una lista de Bp Proy Inv Aporte
     * DTO pasadas como parametro
     *
     * @param listaBpProyInvAporteDTO lista de tipo BpProyInvAporteDTO que se desea eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosBpProyInvAportesLista(List<BpProyInvAporteDTO> listaBpProyInvAporteDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los Aportes Ciudadanos que
     * hayan sido cargados desde un archivo plano y que esten relacionados con el proyecto de inversion pasado como
     * parametro. Es decir los registros en la tabla intermedia BpProyInvAporte
     *
     * @param idProyInversion Long que represente el identificado del proyecto al cual se le eliminaran todos lo apotes
     *                        ciudadanos cargados desde un archivo que esten relacionados.
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvAporteCargadosPorArchivoPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los BpProyInvEtnico por
     * idPoblacion
     *
     * @param idPoblacion Long que representa el identificador de la Poblacion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosBpProyInvEtnicoPorIdPoblacion(Long idPoblacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre appData y appCore para obtener los proyectos de inversion con la
     * inconsistencia numero 4
     *
     * @return una Lista de tipo Long con los identificadores de los proyectos de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarProyectosDeInversionConActividadesAsociadas() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre appData y appCore para obtener los proyectos de inversión con la
     * inconsistencia numero 14
     *
     * @return una Lista de tipo Long con los identificadores de los proyectos de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarInconsistenciasGruposEtarios() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre appData y appCore para obtener los proyectos de inversion con la
     * inconsistencia numero 3
     *
     * @return una Lista de Long con los identificadores de los proyectos de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarInconsistenciasUbicacionesSinAsociacion() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre appData y appCore para obtener los grupos etnicos por proyectos de
     * inversion
     *
     * @param idProyInv Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvEtnicoPorIdProyInv(Long idProyInv) throws SpddExceptions;

    /**
     * Metodo que permite consultar Inconsistencias Politicas Publicas
     *
     * @return una lista de tipo Long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarIncosistenciasPoliticasPublicas() throws SpddExceptions;

    /**
     * Metodo que permite consultar Inconsistencia Grupos Etnicos
     *
     * @return una lista de tipo Long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarInconsistenciaGruposEtnicos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Inconsistencia 01 Cus 046
     *
     * @return una lista de tipo Long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarInconsistencia01Cus046() throws SpddExceptions;

    /**
     * Metodo que permite consultar Inconsistencia 03 Cus 046
     *
     * @return una lista de tipo Long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarInconsistencia03Cus046() throws SpddExceptions;

    /**
     * Metodo que permite consultar Inconsistencia 06 Cus 046
     *
     * @return una lista de tipo Long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarInconsistencias06Cus046() throws SpddExceptions;

    /**
     * Metodo que permite crear el reporte de diferencias entre fichas EBI
     *
     * @param codigoEntidad  String que representa el codigo de la entidad
     * @param codigo         long que corresponde al codigo consultado
     * @param versionInicial String que representa la version inicial del proyecto
     * @param versionFinal   String que representa la version final del proyecto
     * @return un objeto de tipo boolean con la informacion correspondiente
     */
    boolean crearReporteDiferenciaFichaEbi(String codigoEntidad, Long codigo, String versionInicial, String versionFinal);

    GenericoDTO consultarUbicacionesInversionPorIdProyectoInversion(GeoLimitTxDTO geoLimitTxDTO) throws SpddExceptions;

    /**
     * Metodo que registra en BD los metadados del archivo UCM a enviar
     *
     * @param gestionArchivoUcmDTO objeto de tipo GestionArchivoUcmDTO que contiene la informacion para filtrar
     * @return un objeto de tipo boolean con la informacion correspondiente
     */
    boolean registrarArchivoUcmFichaEbi(GestionArchivoUcmDTO gestionArchivoUcmDTO);

    /**
     * Metodo que permite consultar archivos UCM a enviar
     *
     * @param estados Lista String que indica los estados del archivo Ucm
     * @return un objeto tipo archivoUcmRepo
     */
    Optional<List<ArchivoUcm>> consultarArchivoUcmFichaEbi(List<String> estados);

    /**
     * Metodo que permite actualizar Archivo Ucm Ficha Ebis
     *
     * @param ar Objeto de tipo ArchivoUcm que contiene la informacion para filtrar
     */
    void actualizarArchivoUcmFichaEbi(ArchivoUcm ar);

    /**
     * Metodo que obtiene un estudio by idEstudio
     *
     * @param idEstudio Long que representa el identificador estudio
     * @return un objeto de tipo BpProyInvFileEstudioDTO con la informacion correspondiente
     */
    BpProyInvFileEstudioDTO obtenerBpProyInvFileEstudio(Long idEstudio);

    /**
     * Metodo que permite consultar un registro en BpProyInvFileArbol por Id llave primaria
     *
     * @param idArchivoArbol Long que representa el id del Archivo Arbol
     * @return un objeto de tipo BpProyInvFileArbolDTO con la informacion correspondiente
     */
    BpProyInvFileArbolDTO obtenerBpProyInvFileArbolPorID(Long idArchivoArbol);

    /**
     * Metodo que permite guardar una lista de registros de archivo SDH
     *
     * @param listaArchivoSdh List que contien una lista de registros de archivo SDH
     */
    void guardarArchivoSdh(List<ArchivoSDH> listaArchivoSdh);

    /**
     * Metodo que permite obtiener todas las actividades vigentes de un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consutarTodosBpProyInvActividadPorIdProyInversionVigentes(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtiener todas las actividades vigentes de un proyecto de inversión ASOCIADA EN PA
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvActividadPorIdProyInversionAsociadasPA(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar los Bp Proyecto Inversion Posterior asociados a un proyecto de inversion
     *
     * @param peticion objeto de tipo BpProyInvPosteriorDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvPosteriorAsociadosAProyectoInversionEdit(
            BpProyInvPosteriorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtiener los proyectos de inversión con nombre poai diligenciado
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return una lista de tipo BpProyectoInversionDTO de proyectos de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<BpProyectoInversionDTO> consultarBpProyectoInversionConNombrePoai(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtiener los registros de BpProyInvMpInd por meta prod indicador
     *
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return una Lista de tipo BpProyInvMpIndDTO de registros encontrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<BpProyInvMpIndDTO> consultarBpProyInvMpIndPorIdMetaProdInd(Long idMetaProdInd) throws SpddExceptions;

    /**
     * Consulta los proyectos de inversión por codigo entidad, PDD y lista de estados
     *
     * @param codigoEntidad    codigo de entidad
     * @param pddId            ID plan desarrollo
     * @param idEstadoProyecto estados a filtrar
     * @return Generico con lista de proyectos obtenida
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyectoInversionParaArmonizacioPorEstadoProyecto(String codigoEntidad, Long pddId, List<Long> idEstadoProyecto) throws SpddExceptions;

    /**
     * Metodo que permite obtener el historico de ubicaciones de BP
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return una lista de tipo BpUbicacionHisDTO de datos encontrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<BpUbicacionHisDTO> obtenerHistoricoUbicacionesPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener las politicas publicas de BP asociadas a un proyecto de inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarBpProyInvPoliticaPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener las politicas en BP por proyecto y que no esten asociadas a la ubicacion enviada
     *
     * @param peticion objeto de tipo BpProyInvPoliticaDTO de Datos necesarios para la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarBpProyInvPoliticaPorProyectoNotInUbicacion(BpProyInvPoliticaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Condicion Poblacional por Identificador Poblacion
     *
     * @param idPoblacion     lista de tipo Long que representa el identificador de la Poblacion
     * @param idProyInversion lista de tipo Long que representa el identificador del proyecto inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosCondicionPoblacionalPorIdLsEtarioYProyectos(List<Long> idPoblacion, List<Long> idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener el ID_LS_ETNICO de condicion poblacional por id poblacion
     *
     * @param idPoblacion     lista de tipo Long que representa el identificador de la Poblacion
     * @param idProyInversion lista de tipo Long que representa el identificador del proyecto inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosArgumentoCondicionPoblacionalPorIdLsEtarioYProyectos(List<Long> idPoblacion, List<Long> idProyInversion) throws SpddExceptions;

    /**
     * Metodo que obtiene la ficha EBI en BP por idProyecto
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de segplan
     */
    List<co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm> consultarArchivoUcmFichaEbiPorIdProy(long idProyectoInversion) throws SpddExceptions;

    /**
     * Metodo que obtiene el proyecto de inversion asociado a la actividad en BP
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo Long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    Long consultarBpProyectoInversionPorIdActividad(Long idActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener los codigos de los proyectos de inversion
     *
     * @param idProyectos      lista de tipo Long que representa el identificador de los proyectos de inversion
     * @param codigoEntidad    codigo de la entidad
     * @param idPlanDesarrollo identificador del plan de desarrollo
     * @return una lista de tipo Long con los codigos de los proyectos de inversion
     */
    List<Long> obtenerCodigosPorIdProyectos(List<Long> idProyectos, String codigoEntidad, Long idPlanDesarrollo);


    /**
     * Metodo que permite obtener los identificadores de los proyectos de inversion historicos por el
     * codigo de proyecto, plan de desarrollo, entidad y fase PA(Plan de Apertura o Plan de Validacion)
     *
     * @param codigosProyecto    lista de tipo Long que contiene los codigos de los proyectos de inversion
     * @param idPlanDesarrollo   Long que representa el identificador del plan de desarrollo
     * @param codigoEntidad      Long que representa el identificador del codigo de la entidad
     * @param idPlanesApertura   lista de tipo Long que contiene los identificadores de los planes de apertura
     * @param idPlanesValidacion lista de tipo Long que contiene los identificadores de los planes de validacion
     * @return Lista de long con los identificadores de los proyectos de inversion historicos
     */
    List<Long> obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(List<Long> codigosProyecto, Long idPlanDesarrollo, String codigoEntidad, List<Long> idPlanesApertura, List<Long> idPlanesValidacion);

    /**
     * Consulta todas las actividades asociadas a la relacion entre objetivo especifico y meta plan
     *
     * @param idProyMetaPlan ID proy meta plan a filtrar
     * @return lista de actividades obtenidas
     * @throws SpddExceptions excepcion general de segplan
     */
    List<BpProyInvActividadDTO> consutarTodosBpProyInvActividadPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions;

    /**
     * Consulta todas las versiones registradas del proyecto consultado y los ordena ascendentemente
     *
     * @param idProyInversion  ID proyecto a filtrar
     * @param estadoRegistrado ID argumento Estado registrado
     * @return proyectos registrados encontrados
     * @throws SpddExceptions excepcion general
     */
    List<BpProyectoInversionDTO> consultarProyectosRegistradosPorProyectoAsc(Long idProyInversion, Long estadoRegistrado) throws SpddExceptions;

    /**
     * Obtiene las preguntas de viabilidad de BP asociadas a un dirigido de viabilidad
     *
     * @param idPregDirig ID dirigido a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<BpProyInvPreguntaViaDTO> obtenerPreguntasViabilidadPorIdPregDirig(Long idPregDirig) throws SpddExceptions;

    /**
     * Metodo que permite obtener los BpProyInvUpl por id
     *
     * @param idBpProyInvUpl identificador de la tabla BpProyInvUpl
     * @return BpProyInvUplDto con la informacion correspondiente
     * @throws SpddExceptions excepcion general segplan
     */
    BpProyInvUplDto obtenerBpProyInvUplPorId(Long idBpProyInvUpl) throws SpddExceptions;

    /**
     * Metodo que permite obtener los BpProyInvUpl asociados a un proyecto de inversion
     *
     * @param idProyecto identificador del proyecto de inversion
     * @return lista de BpProyInvUplDto con la informacion correspondiente
     * @throws SpddExceptions excepcion general segplan
     */
    List<BpProyInvUplDto> obtenerBpProyInvUplPorIdProyectoInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite obtener los BpProyInvUpl asociados a un proyecto de inversion
     *
     * @param idProyectoInversion identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general
     */
    void eliminarBpProyInvUplsPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

    /**
     * Metodo que permite guardar un BpProyInvUpl
     *
     * @param bpProyInvUplDto objeto de tipo BpProyInvUplDto que contiene la informacion a guardar
     * @return BpProyInvUplDto con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvUplDto guardarProyInvUpl(BpProyInvUplDto bpProyInvUplDto) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvEspecif por id
     *
     * @param idEspecif identificador del objetivo especifico
     * @throws SpddExceptions excepcion general
     */
    void eliminarBpProyInvEspecifPorId(Long idEspecif) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvMetaPlan por id
     *
     * @param idProyMetaPlan identificador del meta plan
     * @throws SpddExceptions excepcion general
     */
    void eliminarBpProyInvMetaPlanPorId(Long idProyMetaPlan) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un BpProyInvProducto por id
     *
     * @param idProducto identificador del producto
     * @throws SpddExceptions excepcion general
     */
    void eliminarBpProyInvProductoPorId(Long idProducto) throws SpddExceptions;

    /**
     * Metodo que permite modificar un BpProyInvProducto
     *
     * @param bpProyInvProductoDTO objeto de tipo BpProyInvProductoDTO que contiene la informacion a modificar
     * @return BpProyInvProductoDTO con la informacion modificada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvProductoDTO modificarBpProyInvProducto(BpProyInvProductoDTO bpProyInvProductoDTO) throws SpddExceptions;

    /**
     * Metodo que permite modificar un BpProyInvMetaPlan
     *
     * @param bpProyInvMetaPlanDTO objeto de tipo BpProyInvMetaPlanDTO que contiene la informacion a modificar
     * @return BpProyInvMetaPlanDTO con la informacion modificada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvMetaPlanDTO modificarBpProyInvMetaPlan(BpProyInvMetaPlanDTO bpProyInvMetaPlanDTO) throws SpddExceptions;

    /**
     * Metodo que permite modificar un BpProyInvMpInd
     *
     * @param bpProyInvIndDTO objeto de tipo BpProyInvMpIndDTO que contiene la informacion a modificar
     * @return BpProyInvMpIndDTO con la informacion modificada
     * @throws SpddExceptions excepcion general
     */
    BpProyInvMpIndDTO modificarBpProyInvMpInd(BpProyInvMpIndDTO bpProyInvIndDTO) throws SpddExceptions;

    /**
     * Elimina la actividad en BP
     *
     * @param idActividad ID actividad a eliminar
     * @throws SpddExceptions excepcion general
     */
    void eliminarBpProyInvActividad(Long idActividad) throws SpddExceptions;

    /**
     * Obtiene los componentes de inversión asociados a una actividad
     *
     * @param idActividad ID BP actividad a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<BpProyInvComponenteDTO> consultarBpProyInvComponentePorIdActividad(Long idActividad) throws SpddExceptions;

    /**
     * Obtiene las asociaciones de MP y objetivo descartando la que se envia por parámetro
     *
     * @param idProyObjEspecif ID objetivo especifico a filtrar
     * @param idMetaProducto   ID MP a filtrar
     * @param idProyMetaPlan   ID relacion a descartar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<BpProyInvMetaPlanDTO> consultarTodosBpProyInvMetaPlanPorIdProyObjEspecifYMP(
            Long idProyObjEspecif, Long idMetaProducto, Long idProyMetaPlan) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los BpProyInvProducto
     * correspondientes a un identificador Ls Denominacion
     *
     * @param idLsDenominacion Long que representa el id de la lista simple de denominacion de un producto
     * @param idProyInversion  Long que representa el ID proy inversion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvProductoPorIdLsDenominacionYProyecto(Long idLsDenominacion, Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los BpProyInvProducto
     * correspondientes a un identificador Ls Denominacion
     *
     * @param idLsDenominacion Long que representa el id de la lista simple de denominacion de un producto
     * @param idProyInversion  Long que representa el ID proy inversion a filtrar
     * @param idProducto       Long que representa el ID producto a descartar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarBpProyInvProductoPorIdLsDenominacionYProyectoDiferenteBPProducto(
            Long idLsDenominacion, Long idProyInversion, Long idProducto) throws SpddExceptions;

    /**
     * Obtiene los productos por denominacion, metaplan y que sean diferentes al id producto enviado
     *
     * @param idLsDenominacion ID denominación a filtrar
     * @param idProyMetaPlan   id meta plan a filtrar
     * @param idProducto       id producto a descartar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general segplan
     */
    List<BpProyInvProductoDTO> consultarProductoPorIdLsDenominacionYIdProyMetaPlanDiferenteBPProducto(
            Long idLsDenominacion, Long idProyMetaPlan, Long idProducto) throws SpddExceptions;

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña clasificacion
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Clasificacion diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    boolean pestaniaClasificacionDiligenciada(Long idProyecto) throws SpddExceptions;

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña identificacion del problema
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene datos de identificacion del problema diligenciados
     * @throws SpddExceptions excepcion general segplan
     */
    boolean pestaniaIdentificacionProblemaDiligenciada(Long idProyecto) throws SpddExceptions;

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña Fuentes de financiación
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Fuentes de financiación diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    boolean pestaniaFuentesFinanciaDiligenciada(Long idProyecto) throws SpddExceptions;

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña
     * Componentes de Inversion y Flujo Financiero
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Componentes de Inversion y Flujo Financiero diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    boolean pestaniaCompInversionFlujoDiligenciada(Long idProyecto) throws SpddExceptions;

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la pestaña Poblacion Objetivo
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Poblacion Objetivo diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    boolean pestaniaPoblacionObjetivoDiligenciada(Long idProyecto) throws SpddExceptions;

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a la Ubicacion de la Inversion
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de UI diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    boolean pestaniaUbicacionInversionoDiligenciada(Long idProyecto) throws SpddExceptions;

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a Formulacion y Estudio
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Formulacion y Estudio diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    boolean pestaniaFormulacionEstudioDiligenciada(Long idProyecto) throws SpddExceptions;

    /**
     * Valida si el proyecto tiene diligenciadas las tablas asociadas a Viabilidad
     *
     * @param idProyecto id proyecto a filtrar
     * @return true si tiene todas las tablas de Viabilidad diligenciadas
     * @throws SpddExceptions excepcion general segplan
     */
    boolean pestaniaViabilidadDiligenciada(Long idProyecto) throws SpddExceptions;

    /**
     * Consulta si el proyecto tiene adjunto un certificado POT
     *
     * @param idProyInversion Proyecto inversion a consultar
     * @return True si tiene certificado
     */
    boolean tieneCertificadoPot(Long idProyInversion);
}
