package co.gov.sdp.spdd.data.model.procedure;

import java.util.HashMap;

import javax.sql.DataSource;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.object.StoredProcedure;
import org.springframework.stereotype.Service;

/**
 * Clase que ejecuta el PKG asociado a los datos de Visor Ciudadano para individualizarlo del mapa de PA
 * @author Freddy Sabogal
 * @version 1.0 05/07/2022
 */
@Service
public class PkgVisorCiudadanoIndicadoresVisor extends StoredProcedure {

	public static final String CALCULO_INDICADORES = "PKG_VISOR_CIUDADANO_INDICADORE_VISOR.CALCULO_INDICADORES";

	/**
	 * Metodo que permite a ejecutar el avance recurso para las tablas de Visor Ciudadano
	 * @param ds Objeto de tipo DataSource que representa los indicadores
	 */
	@Autowired
	public PkgVisorCiudadanoIndicadoresVisor(DataSource ds) {
		super(ds, CALCULO_INDICADORES);
		
		compile();
	}

	/**
	 * Método que permite realizar el calculo de los indicadores para el mapa de PA
	 */
	public void calculoIndicadoresVisor() {
		execute(new HashMap<>());
	}
}
