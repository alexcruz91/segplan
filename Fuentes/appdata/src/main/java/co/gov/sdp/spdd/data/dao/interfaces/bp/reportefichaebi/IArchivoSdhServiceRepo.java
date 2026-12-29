package co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoSDH;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

 /**
 * Interface de service repo que esta relacionado a ArchivoSdh que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 25/05/2021
 */
public interface IArchivoSdhServiceRepo  extends IOperacionesBasicasFacade<ArchivoSDH, Long>, Serializable {

	 /**
	  * Metodo que permite guardar toda los elementos SDH
	  * @param listaArchivoSdh List que contien una lista de registros de archivo SDH
	  */
	void guardarAll(List<ArchivoSDH> listaArchivoSdh);

}
