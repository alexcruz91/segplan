package co.gov.sdp.spdd.data.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;

/**
 * Clase de utilidades para el proyecto appdata
 *
 * @author Nicolas Zuluaga
 * @version 1.0 30/09/20
 */
@Component
public class AppDataUtil {

	/**
	 * Metodo que permite normalizar una fecha de cualquier formato al formato:
	 * dd/mm/yyyy
	 *
	 * @param fecha fecha a normalizar
	 * @return una cadena con la fecha en el formato: dd/mm/yyyy
	 */
	public String normalizarFechas(String fecha) {

		// formato que se requiere dd/mm/yyyy
		SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);

		// validación de congruencia
		Matcher match1 = NHSPDDConstantes.PATRONFECHA1.matcher(fecha);
		Matcher match2 = NHSPDDConstantes.PATRONFECHA2.matcher(fecha);
		Matcher match3 = NHSPDDConstantes.PATRONFECHA3.matcher(fecha);
		Matcher match4 = NHSPDDConstantes.PATRONFECHA4.matcher(fecha);

		// fecha auxiliar
		Date fechaAux = new Date();
		try {
			if (match1.matches()) {
				SimpleDateFormat dateAux = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_DASH_YMD);
				fechaAux = dateAux.parse(fecha);
			} else if (match2.matches()) {
				SimpleDateFormat dateAux = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_DASH_DMY);
				fechaAux = dateAux.parse(fecha);
			} else if (match3.matches()) {
				SimpleDateFormat dateAux = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH);
				fechaAux = dateAux.parse(fecha);
			} else if (match4.matches()) {
				SimpleDateFormat dateAux = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
				fechaAux = dateAux.parse(fecha);
			}
		} catch (ParseException e) {

			e.printStackTrace();
		}
		return date.format(fechaAux);

	}

	/**
	 * Metodo que permite limitar la cantidad de decimales
	 * @param numero Float que se quiere limitar los decimales
	 * @param numeroDecimales Integer que represneta la cantidad de decimales que se requieren en el numero
	 * @return numero float y un entero
	 */
	public Float formatearDecimales(Float numero, Integer numeroDecimales) {
		if(numero == null)
		{
			numero = new Float(0.0);
		}

		return new Float(Math.round(numero * Math.pow(10, numeroDecimales)) / Math.pow(10, numeroDecimales));
	}

	/**
	 * Metodo que permite limitar la cantidad de decimales
	 * @param numero Float que se quiere limitar los decimales
	 * @param numeroDecimales Integer que represneta la cantidad de decimales que se requieren en el numero
	 * @return numero float y un entero
	 */
    public BigDecimal formatearDecimalesBigDecimal(BigDecimal numero, Integer numeroDecimales) {
        if (numero == null) {
            numero = BigDecimal.ZERO;
        }

        // Utilizamos setScale para ajustar a los decimales especificados
        return numero.setScale(numeroDecimales, RoundingMode.HALF_UP);
    }

	/**
	 * Metodo que permite formatear el decimal con dos decimales
	 * @param decimal objeto de tipo Bigdecimal para soportar cualquier cantidad de enteros
	 * @return un String con el formato deseado
	 */
	public String formateadorDecimales(BigDecimal decimal)
	{
		String respuesta = "";
		String formatoDeseado = "###################0.00";
		DecimalFormat formateador = new DecimalFormat(formatoDeseado,DecimalFormatSymbols.getInstance(Locale.GERMANY));

		respuesta = formateador.format(decimal);
		respuesta = respuesta.toString().replace('.', ',');

		return respuesta;
	}

	/**
	 * Metodo que permite formatear el decimal con dos decimales y separadores de miles.
	 *
	 * Nota: el formato final de seria ##.###.###.###.###.###.###,00
	 * @param decimal objeto de tipo Bigdecimal para soportar cualquier cantidad de enteros
	 * @return un String con el formato deseado
	 */
	public String formateadorDecimalesConIdentificadorMiles(BigDecimal decimal)
	{
		String respuesta = "";
		String formatoDeseado = "##,###,###,###,###,###,###.00";
		DecimalFormat formateador = new DecimalFormat(formatoDeseado,DecimalFormatSymbols.getInstance(Locale.GERMANY));

		respuesta = formateador.format(decimal);
		return respuesta;
	}


	/**
	 * Metodo que permite formatear el decimal con dos decimales a un bigDecimal parasado como parametro
	 * @param decimal objeto de tipo Bigdecimal para soportar cualquier cantidad de enteros
	 * @return un BigDecimal con el formato deseado
	 */
	public BigDecimal formateadorDecimalesToBigDecimal(BigDecimal decimal)
	{
		String decimalString = formateadorDecimales(decimal).replace(",", ".");

		return new BigDecimal(decimalString);
	}

}
