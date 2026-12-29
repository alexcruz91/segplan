package co.gov.sdp.spdd.data.utils;

import lombok.Data;

/**
 * Clase que hace referencia a los campos a ser usados para ejecutar los SP.
 * @author RCOSTA
 * @version 1.0 10/05/21
 */

@Data
public class CampoSP {
	private String nombreCampo;
	private Object valor;
	private TipoDato tipoDato;
	private ClaseParametro claseParametro;


	public enum TipoDato{
		LONG,
		STRING,
		FECHA
	}


	public enum ClaseParametro{
		ENTRADA,
		SALIDA
	}
}
