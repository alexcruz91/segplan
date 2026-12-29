package co.gov.sdp.spdd.data.serviciofacade.bp;

import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.*;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que representa el Facade para el servicio Eliminar del modulo BP
 *
 * @author Bryan Munoz
 * @version 1.0 01/04/20
 */
@Component
public class SessionEliminarBP extends SessionBP implements Serializable {

    /**
     * Metodo que permite eliminar de la BD todos los BpProyInvTipo que estan relacionados a un proyecto de inversion
     *
     * @param idBpProyectoInversion Long que representa el identificador del proyecto de inversion del cual se quiere
     *                              eliminar los BpProyInvTipo
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvTiposDeIdProyectoInversion(Long idBpProyectoInversion) throws SpddExceptions {
        List<BpProyInvTipo> listaTipos = bpProyInvTipoServiceRepo.obtenerPorIdProyectoInversion(idBpProyectoInversion);

        if (!listaTipos.isEmpty()) {
            bpProyInvTipoServiceRepo.eliminar(listaTipos);
        }
    }

    /**
     * Metodo que permite eliminar grupos etarios
     *
     * @param listaEtarios List que contiene los datos tipo BpIniciativaEtarioDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarGruposEtarios(List<BpIniciativaEtarioDTO> listaEtarios) throws SpddExceptions {
        bpIniciativaEtarioServiceRepo.eliminarTodos(bpIniciativaEtarioMapper.etarioDTOToEntities(listaEtarios));
    }

    /**
     * Metodo que permite eliminar todos los registros relacionados a las ubicaciones
     *
     * @param listaUbicaciones List que representa los elementos de BpIniciativaEtario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarUbicaciones(List<BpIniciativaUbicacionDTO> listaUbicaciones) throws SpddExceptions {
        bpIniciativaUbicacionServiceRepo.eliminarTodosUbicaciones(
                bpIniciativaUbicacionMapper.iniciativaUbicacionDTOToEntities(listaUbicaciones));
    }

    /**
     * Metodo que permite eliminar Iniciativa Ciudadana
     *
     * @param idIniciativa Long que representa el identificador de la iniciativa por la cual se quiere filtrar
     */
    public void eliminatIniciativaCiudadana(Long idIniciativa) {
        iniciativaCiudadanaServiceRepo.eliminar(idIniciativa);
    }

    /**
     * Metodo que permite eliminar un BpProyInvAporte por medio de su identificador
     *
     * @param idProyAporte Long que representa el identificador del BpProyInvAporte a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvAporte(Long idProyAporte) throws SpddExceptions {
        bpProyInvAporteServiceRepo.eliminar(idProyAporte);
    }

    /**
     * Metod que permite eliminar un BpAporteCiudadano por medio de su identificador
     *
     * @param idAporte Long que representa el identificador del BpAporteCiudadano a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpAporteCiudadano(Long idAporte) throws SpddExceptions {
        bpAporteCiudadanoServiceRepo.eliminar(idAporte);
    }

    /**
     * Metodo que permite eliminar todos los Aportes Ciudadanos que hayan sido cargados desde un archivo plano y que
     * esten relacionados con el proyecto de inversion pasado como parametro. Es decir los registros en la tabla
     * intermedia BpProyInvAporte
     *
     * @param idProyInversion Long que represente el identificado del proyecto al cual se le eliminaran todos lo apotes
     *                        ciudadanos cargados desde un archivo que esten relacionados.
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvAporteCargadosArchivoPorIdProyecto(Long idProyInversion) throws SpddExceptions {
        List<BpProyInvAporte> listaBpProyInvAporte = bpProyInvAporteServiceRepo
                .obtenerTodosCargadoArchivoPorIdProyInversion(idProyInversion);

        if (!listaBpProyInvAporte.isEmpty()) {
            bpProyInvAporteServiceRepo.eliminarTodos(listaBpProyInvAporte);
        }
    }

    /**
     * Metodo que permite eliminar todas las condiciones de las Iniciativas
     *
     * @param listaCondiciones List que representa los elementos de BpIniciativaCondicion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarIniciativaCondiciones(List<BpIniciativaCondicionDTO> listaCondiciones) throws SpddExceptions {
        bpIniciativaCondicionServiceRepo.eliminarTodasLasCondicionesInciativas(
                bpIniciativaCondicionMapper.iniciativaCondicionDTOToEntities(listaCondiciones));
    }

    /**
     * Metodo que permite elimnar todas las relaciones entre iniciativa ciudadana y
     * proyecto de inversion correspondientes al proyecto de inversion especificado
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion al cual se le va a elimnar los registros
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvIniciativaPorIdProyInversion(Long idProyecto) throws SpddExceptions {
        List<BpProyInvIniciativa> listaBpProyInvIniciativa = bpProyInvIniciativaServiceRepo
                .obtenerTodosPorIdProyInversion(idProyecto);

        if (!listaBpProyInvIniciativa.isEmpty()) {
            bpProyInvIniciativaServiceRepo.eliminarTodos(listaBpProyInvIniciativa);
        }
    }

    /**
     * Metodo que permite elimnar todas las relaciones entre territorializacion y
     * proyecto de inversion correspondientes al proyecto de inversion especificado
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion al cual se le va a elimnar los registros
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvLocalizaPorIdProyInversion(Long idProyecto) throws SpddExceptions {
        List<BpProyInvLocaliza> lstBpProyInvLocaliza = bpProyInvLocalizaServiceRepo
                .obtenerTodosPorIdProyInversion(idProyecto);
        if (!lstBpProyInvLocaliza.isEmpty()) {
            bpProyInvLocalizaServiceRepo.eliminarTodos(lstBpProyInvLocaliza);
        }
    }

    /**
     * Metoto que permite eliminar un BpProyInvPoblacion
     *
     * @param peticion bjeto de tipo BpProyInvPoblacionDTO que contiene la informacion a eliminar
     */
    public void eliminarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) {

        bpProyInvPoblacionServiceRepo.eliminar(peticion.getIdPoblacion());
        ;

    }

    /**
     * Metoto que permite eliminar un BpProyInvEtnico
     *
     * @param peticion bjeto de tipo BpProyInvEtnicoDTO que contiene la informacion a eliminar
     */
    public void eliminarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) {

        bpProyInvEtnicoServiceRepo.eliminar(peticion.getIdEtnico());

    }

    /**
     * Metodo que permite eliminar todos los ProyInvAnualiza por el Id de la fuente
     *
     * @param idFuente Long que representa el id de la fuente en cuestion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosProyInvAnualizaPorIdFuente(Long idFuente) throws SpddExceptions {

        List<BpProyInvAnualiza> listAnualiza = bpProyInvAnualizaServiceRepo
                .obtenerPorIdTodosProyInvAnualizacion(idFuente);

        if (!listAnualiza.isEmpty()) {

            bpProyInvAnualizaServiceRepo.eliminarTodosPorIdFUente(listAnualiza);
        }
    }

    /**
     * Metodo que permite eliminar Fuente de financición por ID
     *
     * @param idFuente Long que representa el id de la fuente de financiacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarProyInvFinanciaPorId(Long idFuente) throws SpddExceptions {

        bpProyInvFinanciaServiceRepo.eliminar(idFuente);
    }

    /**
     * Metodo que permite eliminar un BpProyInvPolitica de la BD
     *
     * @param idProyPolitica Long que representa el identificador de la relacion entre proyecto de inversion y politica publica
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvPolitica(Long idProyPolitica) throws SpddExceptions {
        bpProyInvPoliticaServiceRepo.eliminar(idProyPolitica);
    }

    /**
     * Metodo que permite eliminar un BpProyInvLinea de la BD
     *
     * @param idProyLinea Long que representa el identificador de la relacion entre proyecto de inversion y linea de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvLinea(Long idProyLinea) throws SpddExceptions {
        bpProyInvLineaServiceRepo.eliminar(idProyLinea);
    }

    /**
     * Metodo que permite eliminar un bpProyInvPmr de la BD
     *
     * @param idProyPmr Long que representa el identificador de bpProyInvPmr
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvPmr(Long idProyPmr) throws SpddExceptions {
        bpProyInvPmrServiceRepo.eliminar(idProyPmr);
    }

    /**
     * Metodo que permite eliminar un BpProyInvObraPot en la BD
     *
     * @param idPiObraPot Long que representa el id con la informacion a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvObraPot(Long idPiObraPot) throws SpddExceptions {
        bpProyInvObraPotServiceRepo.eliminar(idPiObraPot);
    }

    /**
     * Metodo que permite eliminar todos los BpProyInvAtribPdd por medio del proyecto de inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvAtribPddPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        List<BpProyInvAtribPdd> listaBpProyInvAtribPdd = bpProyInvAtribPddServiceRepo
                .obtenerTodosPorIdProyInversion(idProyInversion);

        if (!listaBpProyInvAtribPdd.isEmpty()) {
            bpProyInvAtribPddServiceRepo.eliminarTodos(listaBpProyInvAtribPdd);
        }
    }

    /**
     * Metodo que permite eliminar todos los BpProyInvAtribPdl por medio del proyecto de inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvAtribPdlPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        List<BpProyInvAtribPdl> listaBpProyInvAtribPdl = bpProyInvAtribPdlServiceRepo
                .obtenerTodosPorIdProyInversion(idProyInversion);

        if (!listaBpProyInvAtribPdl.isEmpty()) {
            bpProyInvAtribPdlServiceRepo.eliminarTodos(listaBpProyInvAtribPdl);
        }
    }

    /**
     * Metodo que permite eliminar todos los BpProyInvMpInd que se pasana en la lista
     *
     * @param idProyMetaPlan Long que representa el id que se desean eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvMpIndPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions {
        List<BpProyInvMpInd> listaBpProyInvMpInd = bpProyInvMpIndServiceRepo
                .obtenerTodosPorIdProyMetaPlan(idProyMetaPlan);

        if (!listaBpProyInvMpInd.isEmpty()) {
            bpProyInvMpIndServiceRepo.eliminarTodosPoridProyMetaPlan(listaBpProyInvMpInd);
        }
    }

    /**
     * Metodo que permite eliminar un BpProyInvComponente
     *
     * @param idComponenteInv Long que representa el id del BpProyInvComponente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvComponentePorId(Long idComponenteInv) throws SpddExceptions {
        bpProyInvComponenteServiceRepo.eliminar(idComponenteInv);
    }

    /**
     * Metodo que permite eliminar todos los BpProyInvFLujo asociados a un componenteInv
     *
     * @param idComponenteInv Long que representa el id del BpProyInvComponente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvFLujoPorIdComponenteInv(Long idComponenteInv) throws SpddExceptions {
        List<BpProyInvFlujo> listaFlujosAsociados = bpProyInvFlujoServiceRepo
                .obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(idComponenteInv);

        if (!listaFlujosAsociados.isEmpty()) {
            bpProyInvFlujoServiceRepo.eliminarTodos(listaFlujosAsociados);
        }
    }

    /**
     * Metodo que permite eliminar un BpProyInvPosterior por id
     *
     * @param idPosterior Long que representa el id del BpProyInvPosterior a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvPosteriorPorId(Long idPosterior) throws SpddExceptions {
        bpProyInvPosteriorServiceRepo.eliminar(idPosterior);
    }

    /**
     * Metodo que permite eliminar un BpProyInvFutura por id
     *
     * @param idFutura Long que representa el id del BpProyInvFutura a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvFuturaPorId(Long idFutura) throws SpddExceptions {
        bpProyInvFuturaServiceRepo.eliminar(idFutura);
    }

    /**
     * Metodo que permite eliminar un BpProyInvFileEstudio de BD
     *
     * @param IdBpProyInvFileEstudio Long que contiene el id del proyecto a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvFileEstudioPorId(Long IdBpProyInvFileEstudio) throws SpddExceptions {
        bpProyInvFileEstudioServiceRepo.eliminar(IdBpProyInvFileEstudio);
    }

    /**
     * Metodo que permite eliminar un BpProyFileResp por id
     *
     * @param idViabResp Long que representa el id del BpProyInvFileRespo a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvFileRespPorId(Long idViabResp) throws SpddExceptions {
        bpProyInvFileRespServiceRepo.eliminar(idViabResp);
    }

    /**
     * Metodo que permite eliminar un BpProyInvAporteDTO pasadas como parametro
     *
     * @param idProyInv Long que representa el proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvAportes(Long idProyInv) throws SpddExceptions {
        bpProyInvAporteServiceRepo
                .eliminarTodos(bpProyInvAporteServiceRepo.obtenerTodosDeArvhivosYPantallaPorIdProyInversion(idProyInv));
    }

    /**
     * Metodo que permite eliminar una lista de BpProyInvAporteDTO pasadas como parametro
     *
     * @param listaBpProyInvAporteDTO listo de tipo BpProyInvAporteDTO que se desea eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvAportesLista(List<BpProyInvAporteDTO> listaBpProyInvAporteDTO) throws SpddExceptions {
        List<BpProyInvAporte> listaBpProyInvAporte = bpProyInvAporteMapper.bpProyInvAporteDTOToEntities(listaBpProyInvAporteDTO);

        if (!listaBpProyInvAporte.isEmpty()) {
            bpProyInvAporteServiceRepo.eliminarTodos(listaBpProyInvAporte);
        }
    }

    /**
     * Metoodo que permite la comunicacion entre el appdata y el app core para eliminar todas las iniciativas ciudadanas
     * asociadas a un proyecto de inversion
     *
     * @param idProyInv Long que representa el proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvTodasIniciativasCiudadanas(Long idProyInv) throws SpddExceptions {
        bpProyInvIniciativaServiceRepo
                .eliminarTodos(bpProyInvIniciativaServiceRepo.obtenerTodosPorIdProyInversion(idProyInv));
    }

    /**
     * Metodo que permite Eliminar un BpProyInvCompApp por id
     *
     * @param idCompApp Long que representa el ID a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvCompApp(Long idCompApp) throws SpddExceptions {
        bpProyInvCompAppServiceRepo.eliminar(idCompApp);
    }

    /**
     * Metodo que permite elimnar todas las relaciones entre BpPreguntaViabilidad y proyecto de inversion
     * correspondientes al proyecto de inversion especificado
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion al cual se le va a elimnar los registros
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvPreguntaViaPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        List<BpProyInvPreguntaVia> lista = bpProyInvPreguntaViaServiceRepo
                .obtenerTodosPorIdProyInversion(idProyInversion);

        if (!lista.isEmpty()) {
            bpProyInvPreguntaViaServiceRepo.elminarTodos(lista);
        }
    }

    /**
     * Metodo que permite eliminar un BpProyInvFileFormulaPor por proyecto inversion
     *
     * @param idArchFormul Long que representa el identificador de Arch Formul para filtrar la eliminacion
     */
    public void eliminarBpProyInvFileFormulaPorIdProyInv(Long idArchFormul) {

        bpProyInvFileFormulaServiceRepo.eliminar(idArchFormul);

    }

    /**
     * Metodo que permite eliminar de la BD todos los BpProyInvPmr Por Id Proyecto de Inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvPmrPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        List<BpProyInvPmr> lista = bpProyInvPmrServiceRepo.obtenerTodosPorIdProyInversion(idProyInversion);

        if (!lista.isEmpty()) {
            bpProyInvPmrServiceRepo.eliminarTodos(lista);
        }
    }

    /**
     * Metodo que permite eliminar de la BD todos los BpProyInvObraPot Por Id Proyecto de Inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        List<BpProyInvObraPot> lista = bpProyInvObraPotServiceRepo.obtenerTodosPorIdProyInversion(idProyInversion);

        if (!lista.isEmpty()) {
            bpProyInvObraPotServiceRepo.eliminarTodos(lista);
        }
    }

    /**
     * Metodo que permite eliminar de la BD el archivo de identificacion del problema
     *
     * @param id Long que contiene el id para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvFileArbolPorId(Long id) throws SpddExceptions {
        bpProyectoInvFileArbolServiceRepo.eliminar(id);
    }

    /**
     * Metodo que permite eliminar de la BD las relaciones de Preguntas de viabilidad asociadas a un PI con un LsDirigido determinado
     *
     * @param idProyInversion Long que contiene el identificador del proyecto de inversion
     * @param idLsDirigido    Long que contiene el identificador de la LS Dirigido
     */
    public void eliminarTodosBpProyInvPreguntasViaPorIdProyInversionYLsDirigido(Long idProyInversion,
                                                                                Long idLsDirigido) {
        List<BpProyInvPreguntaVia> lista = bpProyInvPreguntaViaServiceRepo
                .obtenerTodosPorIdProyInversionYIdLsDirigido(idProyInversion, idLsDirigido);

        if (!lista.isEmpty()) {
            bpProyInvPreguntaViaServiceRepo.elminarTodos(lista);
        }
    }

    /**
     * Metodo que permite eliminar de la BD todos los BpProyInvUpl que estan relacionados a un proyecto de inversion
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion del cual se quiere
     *                            eliminar los BpProyInvUpl
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarBpProyInvUplsPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions {
        bpProyInvUplServiceRepo.eliminarPorIdProyectoInversion(idProyectoInversion);
    }

    /**
     * Metodo que permite eliminar de la BD un BpProyInvEspecif por id
     *
     * @param idEspecif Long que representa el identificador del BpProyInvEspecif a eliminar
     */
    public void eliminarBpProyInvEspecifPorId(Long idEspecif) {
        bpProyInvEspecifServiceRepo.eliminar(idEspecif);
    }

    /**
     * Metodo que permite eliminar de la BD un BpProyInvMetaPlan por id
     *
     * @param idProyMetaPlan Long que representa el identificador del BpProyInvMetaPlan a eliminar
     */
    public void eliminarBpProyInvMetaPlanPorId(Long idProyMetaPlan) {
        bpProyInvMetaPlanServiceRepo.eliminar(idProyMetaPlan);
    }

    /**
     * Metodo que permite eliminar de la BD un BpProyInvProducto por id
     *
     * @param idProducto Long que representa el identificador del BpProyInvProducto a eliminar
     */
    public void eliminarBpProyInvProductoPorId(Long idProducto) {
        bpProyInvProductoServiceRepo.eliminar(idProducto);
    }

    /**
     * Elimina la actividad en BP por su ID
     *
     * @param idActividad ID actividad a eliminar
     * @throws SpddExceptions excepcion general
     */
    public void eliminarBpProyInvActividad(Long idActividad) throws SpddExceptions {
        bpProyInvActividadServiceRepo.eliminar(idActividad);
    }
}
