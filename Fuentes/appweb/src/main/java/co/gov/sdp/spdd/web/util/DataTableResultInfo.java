package co.gov.sdp.spdd.web.util;

import org.springframework.data.domain.Page;

/**
 * Clase que maneja los metodos y las peticiones necesarias para DataTableResultInfo
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public class DataTableResultInfo {
	
    private Page<?> data;
    private int draw;//the NO.of requests
    private int length;
    private long recordsTotal;
    private long recordsFiltered;

	/**
	 * Metodo para obtener data
	 * @return data
	 */
	public Page<?> getData() {
		return data;
	}

	/**
	 * Metodo para agregar data
	 * @param data		Page que contiene la información de la data
	 */
	public void setData(Page<?> data) {
		this.data = data;
	}

	/**
	 * Metodo para obtener draw
	 * @return draw
	 */
	public int getDraw() {
		return draw;
	}

	/**
	 * Metodo para agregar draw
	 * @param draw		Int que contiene la información de draw
	 */
	public void setDraw(int draw) {
		this.draw = draw;
	}

	/**
	 * Metodo para obtener longitud
	 * @return length
	 */
	public int getLength() {
		return length;
	}

	/**
	 * Metodo para agregar longitud
	 * @param length		Int que contiene la información de la longitud
	 */
	public void setLength(int length) {
		this.length = length;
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
    
    
}