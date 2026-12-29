package co.gov.sdp.spdd.core.icontroller.carga;

import org.springframework.dao.DataAccessException;
import org.springframework.web.multipart.MultipartFile;

import co.gov.sdp.nhspdd.common.dto.ArchivoProcesadoDTO;
import co.gov.sdp.nhspdd.common.dto.CarguePlanoDTO;
import co.gov.sdp.nhspdd.common.dto.ConfiguracionCargueArchivoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface para definir los endpoints de las informacion presupuestal para el
 * modulo de administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface IArchivoProcesadoCargaController {

    /**
     * Metodo para cargar un archivo procesado
     *
     * @param archivo    Archivo a cargar
     * @param tema       tema seleccionado para carga
     * @param usuario    usuario que cargo el archivo
     * @param modulo     modulo seleccionado para carga
     * @param planAccion modulo de plan de accion a que corresponde el cargue
     * @return Objeto DTO que contiene la informacion del archivo procesado creado
     * si la peticion se realiza satisfactoriamente, sino, se enviara el
     * objeto vacio con el respectivo mensaje de error
     * @throws SpddExceptions excepcion general excepcion general
     */
    CarguePlanoDTO crearArchivoProcesado(MultipartFile archivo, Long tema, String usuario, Long modulo, String planAccion) throws SpddExceptions;

    /**
     * Metodo que trae la lista completa de archivos procesados que el usuario puede
     * ver
     *
     * @param peticion DTO con datos necesarios para el cargue
     * @return Objeto DTO generico que contiene la lista de archivos procesados que
     * el usuario puede ver
     * @throws SpddExceptions      excepcion general excepcion general
     * @throws DataAccessException excepcion acceso a datos
     */
    GenericoDTO obtenerArchivoProcesadoTodos(ArchivoProcesadoDTO peticion) throws SpddExceptions, DataAccessException;

    /**
     * Consulta la configuracion del archivo procesado
     *
     * @param id ID a consultar
     * @return configuracion obtenida
     * @throws SpddExceptions      excepcion general
     * @throws DataAccessException excepcion de acceso a datos
     */
    ConfiguracionCargueArchivoDTO consultarConfigCargueArchivoProcesado(Long id) throws SpddExceptions, DataAccessException;

    /**
     * Metodo que permite consultar los registros que fueron cargados por medio de un
     * archivo plano, este metodo es generico para todos los archivos planos ya que lo primero que se realiza es cargar la estructura del
     * archivo gracias a la configuracion del XML relacionado, y con respecto a esta config se realiza la consultar de los correspondientes
     * registros en las correspondientes tablas.
     *
     * @param archivo objeto de tipo ArchivoProcesadoDTO con la informacion necesaria (idLsTema, idLsModulo y idArchivo)
     * @return un objeto de tipo CarguePlanoDTO con la informacion correspondiente
     */
    CarguePlanoDTO consultarRegistrosCargadosDeArchivoPlano(ArchivoProcesadoDTO archivo);
}
