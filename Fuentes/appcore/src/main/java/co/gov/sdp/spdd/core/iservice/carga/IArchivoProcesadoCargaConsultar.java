package co.gov.sdp.spdd.core.iservice.carga;

import co.gov.sdp.nhspdd.common.dto.ArchivoProcesadoDTO;
import co.gov.sdp.nhspdd.common.dto.CarguePlanoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de modificicacion para el
 * modulo de administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 03/07/2020
 */
public interface IArchivoProcesadoCargaConsultar {

    /**
     * Metodo para obtener la lista de todos las informacion presupuestal
     *
     * @return Objeto Generico que contiene la lista de todas las informacion
     * presupuestal
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerArchivosProcesadosTodos() throws SpddExceptions;

    /**
     * Metodo para obtener el paginado
     *
     * @param peticion contiene informacion necesaria para realizar la consulta
     * @return un dto que contiene el paginado del metodo
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPaginado(ArchivoProcesadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para consultar los registros que fueron cargados por medio de un
     * archivo plano, este metodo es generico para todos los archivos planos ya que lo primero que se realiza es cargar la estructura del
     * archivo gracias a la configuracion del XML relacionado, y con respecto a esta config se realiza la consultar de los correspondientes
     * registros en las correspondientes tablas.
     *
     * @param archivo objeto de tipo ArchivoProcesadoDTO con la informacion necesaria (idLsTema, idLsModulo y idArchivo)
     * @return un objeto de tipo CarguePlanoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    CarguePlanoDTO consultarRegistrosCargadosDeArchivoPlano(ArchivoProcesadoDTO archivo) throws SpddExceptions;
}
