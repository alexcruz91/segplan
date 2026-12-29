package co.gov.sdp.spdd.data.utils;

import java.util.Date;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.validador.NHSPDDValidadores;

/**
 * Clase con rango de fechas
 * @author Juan David
 * @version 1.0 10/03/20
 */
public class QueryUtils {
	/**
	 * Metodo para realizar filtro de fechas
	 * @param campo 	String que identifica en campo
	 * @param fecha		String que identifica fecha
	 * @param formato	String que identifa el formato
	 * @param cb		identifica CriteriaBuilder
	 * @param root		Identifica el permiso de usuario
	 * @return un conjunto de datos en un intervalo de fechas
	 * @param <T>		identifica el tipo de usuario
	 */
	public static <T> Predicate filtroFechas(String campo, String fecha, String formato, CriteriaBuilder cb,
			Root<T> root) {

		Date actual = NHSPDDValidadores.convertirCadenaAFecha(formato, fecha + NHSPDDConstantes.FECHA_HORA_INICIAL);

		Date finalFecha = NHSPDDValidadores.convertirCadenaAFecha(formato, fecha + NHSPDDConstantes.FECHA_HORA_FINAL);

		return cb.between(root.get(campo), actual, finalFecha);
	}
	

}
