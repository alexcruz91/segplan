package co.gov.sdp.spdd.data.utils;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

/** Calse de  interaccion de la entidad por medio de consulta SQL
 * @author Jose Alvaro Rodriguez
 * @version 1.0 05/03/20
 */
@Component
public class EntidadBdMapper <T> {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	/**
	 * Metodo para buscar po medio de consulta
	 * @param strQuery 	String de consulta
	 * @param entidad	Repŕesenta la entidad
	 * @return	Una lista con los daatos de consulta
	 */
	public List<T> buscarSQL(String strQuery, Class<T> entidad ) {
		return jdbcTemplate.query(strQuery, new BeanPropertyRowMapper<>(entidad));
	}
	
}
