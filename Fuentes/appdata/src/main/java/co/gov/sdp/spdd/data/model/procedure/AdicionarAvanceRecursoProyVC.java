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
 * @version 1.0 06/07/21
 */
@Service
public class AdicionarAvanceRecursoProyVC extends StoredProcedure {

	public static final String ADD_AVANCE_RECURSO_PROY_VC = "PKG_SPDD_VISOR_CIUDADANO.ADD_AVANCE_RECURSO_PROY_VC";

	/**
	 * Metodo que permite a ejecutar el avance recurso para las tablas del mapa de PA
	 * @param ds Objeto de tipo DataSource que representa el identificador de la ubicación
	 */
	@Autowired
	public AdicionarAvanceRecursoProyVC(DataSource ds) {
		super(ds, ADD_AVANCE_RECURSO_PROY_VC);
		
		//Declaramos los parametros del procedimiento
		declareParameter(new SqlParameter("P_IDUBICACION", Types.DECIMAL));
		//setFunction(true);
		compile();
	}

	/**
	 * Metodo que permite a ejecutar el avance recurso para las tablas del mapa de PA
	 * @param idUbicacion Long que representa el identificador de la ubicación
	 */
	public void adicionarAvanceRecurso(Long idUbicacion) {
		
		//Map<String, Object> result;
		Map<String, Object> paramsEntrada = new HashMap<String, Object>();
		paramsEntrada.put("P_IDUBICACION", idUbicacion);
		
		//result = execute(paramsEntrada);
		execute(paramsEntrada);
	}
}
