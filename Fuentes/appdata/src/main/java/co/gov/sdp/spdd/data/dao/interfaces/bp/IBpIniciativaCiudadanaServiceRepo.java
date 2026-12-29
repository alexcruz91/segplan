package co.gov.sdp.spdd.data.dao.interfaces.bp;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpIniciativaCiudadana;
import co.gov.sdp.spdd.data.model.view.VistaBpIniciativaCiudadana;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.text.ParseException;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a BpAIniciativaCiudadana que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author bryanmunoz
 * @version 1.0 01/04/2020
 */
public interface IBpIniciativaCiudadanaServiceRepo extends IOperacionesBasicasFacade<BpIniciativaCiudadana, Long> {

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener la lista filtrada
     *
     * @param peticion objeto DTO de tipo BpIniciativaCiudadanaDTO que contiene la informacion para filtrar
     * @param inicio   Long que indentifica el inicio del filtro
     * @param limite   Integer que indentifica el final o limite del filtro
     * @return un objeto FiltroDTO con los elementos filtrados
     * @throws SpddExceptions Excepcion general de Segplan
     */
    public FiltroDTO obtenerTodosIniciativaPorFiltro(BpIniciativaCiudadanaDTO peticion, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las BpIniciativasCiudadanas que estan relacionadas con el proyecto de inversion especificado
     *
     * @param idProyecto Long que representa el identificador del proyecto por el cual se van a filtar o buscar las iniciativas
     * @return unas lista de objetos BpIniciativasCiudadanas
     */
    public List<BpIniciativaCiudadana> obtenerTodosRelacionadasConProyectoInversion(Long idProyecto);

    /**
     * Metodo que permite obtener todas las iniciativas ciudadanas de la tabla de iniciativas no de la vista. Tener en cuenta
     * que la vista puede generar registros repetidos debido a que se contruye la vista entre iniciativas ciudadanas y proyecto de inversion
     *
     * @param peticion objeto DTO de tipo BpIniciativaCiudadanaDTO con la informacion para filtrar
     * @param inicio   Long que indentifica el inicio del filtro
     * @param limite   Integer que indentifica el final o limite del filtro
     * @return un objeto FiltroDTO con los elementos filtrados
     * @throws SpddExceptions Excepcion general de Segplan
     * @throws ParseException excepción de conversión de fechas
     */
    public FiltroDTO obtenerTodosIniciativaDeTablaOriginalPorFiltro(
            BpIniciativaCiudadanaDTO peticion, Long inicio, Integer limite) throws SpddExceptions, ParseException;

    /**
     * Metodo que permite obtener todos los registros de la vista de iniciativa ciudadana
     *
     * @return una lista de VistaBpIniciativaCiudadana
     */
    public List<VistaBpIniciativaCiudadana> obtenerTodosDeVista();

    /**
     * Metodo que permite obtener todos los registros relacionados de la vista de iniciativa ciudadana
     *
     * @return una lista de VistaBpIniciativaCiudadana
     */
    public List<VistaBpIniciativaCiudadana> obtenerTodosRelacionados();
}
