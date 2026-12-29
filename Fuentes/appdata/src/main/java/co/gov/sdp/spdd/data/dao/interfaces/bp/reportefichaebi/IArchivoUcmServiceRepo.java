package co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

import co.gov.sdp.nhspdd.common.dto.GestionArchivoUcmDTO;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a ArchivoUcm que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 16/05/2021
 */
public interface IArchivoUcmServiceRepo extends IOperacionesBasicasFacade<ArchivoUcm, Long>, Serializable {

	/**
	 * Metodo que registra en BD los metadados del archivo UCM a enviar
	 * @param gestionArchivoUcmDTO objeto DTO de tipo GestionArchivoUcmDTO que contiene la informacion para filtrar
	 * @return un valor booleano dependiendo si se registro el archivo Ucm
	 */
	boolean registrarArchivoUcmFichaEbi(GestionArchivoUcmDTO gestionArchivoUcmDTO);

	/**
     * Metodo que permite consultar archivos UCM a enviar
     *
     * @param estados String que indica el estado del archivo Ucm
     * @return un objeto tipo archivoUcmRepo
     */
	Optional<List<ArchivoUcm>> consultarArchivoUcmFichaEbi(List<String> estados);
        /**
	 * Metodo que permite consultar archivos UCM
	 * @param idProyectoInversion long que indica el identificador unico del proyecto de inversion
	 * @return una lista de tipo ArchivoUcm
	 */
        List<ArchivoUcm> consultarArchivoUcmFichaEbiPorIdProy(long idProyectoInversion);

}
