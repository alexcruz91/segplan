package co.gov.sdp.spdd.web.util;

import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para DataTable
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public class DataTable<T> {

    private int draw;
    private int start;
    private long recordsTotal;
    private long recordsFiltered;
    private Float totalPonderacion;
    private long numConsecutivo;
    private String apropiacionDefinitiva;
    private String ejecucionVigencia;
    private String girosVigencia;
    private String recursosSuspendidos;
    private String constitucionReserva;
    private String apropiacionReserva;
    private String ejecucionReserva;
    private String mensajeRespuesta; 
    private List<T> data;

	/**
	 * Metodo para obtener draw
	 * @return draw
	 */
	public int getDraw() {
		return draw;
	}

	/**
	 * Metodo para obtener inicio
	 * @return start
	 */
	public int getStart() {
		return start;
	}

	/**
	 * Metodo para agregar inicio
	 * @param start		Int que contiene la información del inicio
	 */
	public void setStart(int start) {
		this.start = start;
	}

	/**
	 * Metodo para obtener total de registros
	 * @return recordsTotal
	 */
	public long getRecordsTotal() {
		return recordsTotal;
	}

	/**
	 * Metodo para agregar total de registros
	 * @param recordsTotal		Long que contiene la información del total de registros
	 */
	public void setRecordsTotal(long recordsTotal) {
		this.recordsTotal = recordsTotal;
	}

	/**
	 * Metodo para obtener registros filtrados
	 * @return recordsFiltered
	 */
	public long getRecordsFiltered() {
		return recordsFiltered;
	}

	/**
	 * Metodo para agregar registros filtrados
	 * @param recordsFiltered		Long que contiene la información de los registros filtrados
	 */
	public void setRecordsFiltered(long recordsFiltered) {
		this.recordsFiltered = recordsFiltered;
	}

	/**
	 * Metodo para obtener data
	 * @return data
	 */
	public List<T> getData() {
		return data;
	}

	/**
	 * Metodo para agregar data
	 * @param data		lista T que contiene la información de la data
	 */
	public void setData(List<T> data) {
		this.data = data;
	}

	/**
	 * Metodo para obtener total ponderacion
	 * @return totalPonderacion
	 */
	public Float getTotalPonderacion() {
		return totalPonderacion;
	}

	/**
	 * Metodo para agregar total ponderacion
	 * @param totalPonderacion		Float que contiene la información del total ponderacion
	 */
	public void setTotalPonderacion(Float totalPonderacion) {
		this.totalPonderacion = totalPonderacion;
	}

	/**
	 * Metodo para obtener num consecutivo
	 * @return numConsecutivo
	 */
	public long getNumConsecutivo() {
		return numConsecutivo;
	}

	/**
	 * Metodo para agregar num consecutivo
	 * @param numConsecutivo		Long que contiene la información de num consecutivo
	 */
	public void setNumConsecutivo(long numConsecutivo) {
		this.numConsecutivo = numConsecutivo;
	}

	/**
	 * Metodo para obtener mensaje respuesta
	 * @return mensajeRespuesta
	 */
	public String getMensajeRespuesta() {
		return mensajeRespuesta;
	}

	/**
	 * Metodo para agregar mensaje respuesta
	 * @param mensajeRespuesta		String que contiene la información del mensaje respuesta
	 */
	public void setMensajeRespuesta(String mensajeRespuesta) {
		this.mensajeRespuesta = mensajeRespuesta;
	}

	/**
	 * Metodo para obtener apropiacion definitiva
	 * @return apropiacionDefinitiva
	 */
	public String getApropiacionDefinitiva() {
		return apropiacionDefinitiva;
	}

	/**
	 * Metodo para agregar apropiacion definitiva
	 * @param apropiacionDefinitiva		String que contiene la información de la apropiacion definitiva
	 */
	public void setApropiacionDefinitiva(String apropiacionDefinitiva) {
		this.apropiacionDefinitiva = apropiacionDefinitiva;
	}

	/**
	 * Metodo para agregar draw
	 * @param draw		Int que contiene la información de draw
	 */
	public void setDraw(int draw) {
		this.draw = draw;
	}

	/**
	 * Metodo para obtener ejecucion vigencia
	 * @return ejecucionVigencia
	 */
	public String getEjecucionVigencia() {
		return ejecucionVigencia;
	}

	/**
	 * Metodo para agregar ejecucion vigencia
	 * @param ejecucionVigencia		String que contiene la información de la ejecucion vigencia
	 */
	public void setEjecucionVigencia(String ejecucionVigencia) {
		this.ejecucionVigencia = ejecucionVigencia;
	}

	/**
	 * Metodo para obtener giros vigencia
	 * @return girosVigencia
	 */
	public String getGirosVigencia() {
		return girosVigencia;
	}

	/**
	 * Metodo para agregar giros vigencia
	 * @param girosVigencia		String que contiene la información de los giros vigencia
	 */
	public void setGirosVigencia(String girosVigencia) {
		this.girosVigencia = girosVigencia;
	}

	/**
	 * Metodo para obtener recursos suspendidos
	 * @return recursosSuspendidos
	 */
	public String getRecursosSuspendidos() {
		return recursosSuspendidos;
	}

	/**
	 * Metodo para agregar recursos suspendidos
	 * @param recursosSuspendidos		String que contiene la información de los recursos suspendidos
	 */
	public void setRecursosSuspendidos(String recursosSuspendidos) {
		this.recursosSuspendidos = recursosSuspendidos;
	}

	/**
	 * Metodo para obtener constitucion reserva
	 * @return constitucionReserva
	 */
	public String getConstitucionReserva() {
		return constitucionReserva;
	}

	/**
	 * Metodo para agregar constitucion reserva
	 * @param constitucionReserva		String que contiene la información de la constitucion reserva
	 */
	public void setConstitucionReserva(String constitucionReserva) {
		this.constitucionReserva = constitucionReserva;
	}

	/**
	 * Metodo para obtener apropiacion reserva
	 * @return apropiacionReserva
	 */
	public String getApropiacionReserva() {
		return apropiacionReserva;
	}

	/**
	 * Metodo para agregar apropiacion reserva
	 * @param apropiacionReserva		String que contiene la información de la apropiación de la reserve
	 */
	public void setApropiacionReserva(String apropiacionReserva) {
		this.apropiacionReserva = apropiacionReserva;
	}

	/**
	 * Metodo para obtener ejecución reserva
	 * @return ejecucionReserva
	 */
	public String getEjecucionReserva() {
		return ejecucionReserva;
	}

	/**
	 * Metodo para agregar ejecución reserva
	 * @param ejecucionReserva		String que contiene la información de la ejecución de la reserve
	 */
	public void setEjecucionReserva(String ejecucionReserva) {
		this.ejecucionReserva = ejecucionReserva;
	}

   
    // setter and getter ...

}
