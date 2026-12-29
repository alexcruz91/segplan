package co.gov.sdp.spdd.data.model.procedure;

import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
 
import javax.sql.DataSource;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;
import org.springframework.stereotype.Service;

/**
 * Clase que ejecuta el PKG asociado a los datos de Visor Ciudadano para individualizarlo del mapa de PA
 * @author R Costa
 * @version 1.0 28/10/21
 */
@Service
public class PkgVisorCiudadanoIndicadores extends StoredProcedure {

	public static final String CALCULO_INDICADORES = "PKG_VISOR_CIUDADANO_INDICADORE.CALCULO_INDICADORES";

	/**
	 * Metodo que permite a ejecutar el avance recurso para las tablas de Visor Ciudadano
	 * @param ds Objeto de tipo DataSource que representa los indicadores
	 */
	@Autowired
	public PkgVisorCiudadanoIndicadores(DataSource ds) {
		super(ds, CALCULO_INDICADORES);
		
		compile();
	}

	/**
	 * Método que permite realizar el calculo de los indicadores para el mapa de PA
	 */
	public void calculoIndicadores() {
		execute(new HashMap<>());
	}
}
