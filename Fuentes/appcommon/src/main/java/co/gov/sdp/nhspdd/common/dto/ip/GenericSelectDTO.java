package co.gov.sdp.nhspdd.common.dto.ip;

import java.io.Serializable;

/**
 * Clase que persiste la tabla COMPROMISO_ESTRATEGICO de la BD
 * @author Fernando Manjarres
 * @version 1.0 03/08/2021
 */

public class GenericSelectDTO implements Serializable{
	private Long valor;	
	private String nombre;
	private String valor2;

    /**
     * Metodo constructor que permite la inicializacion de un GenericSelect con los con los datos indicados en la parametrizacion
     * @param valor  Long que corresponde al identificador
     * @param nombre String con el nombre del elemento
     */
	public GenericSelectDTO(Long valor, String nombre) {
        this.valor = valor;
        this.nombre = nombre;
    }

    /**
     * Metodo constructor que permite la inicializacion de un GenericSelect con los con los datos indicados en la parametrizacion
     * @param valor2  Long que corresponde al identificador
     * @param nombre String con el nombre del elemento
     */
	public GenericSelectDTO(String valor2, String nombre) {
        this.valor2 = valor2;
        this.nombre = nombre;
    }


 
    public Long getValor() {
        return valor;
    }
 
    public String getNombre() {
        return nombre;
    }	
    
    public String getValor2() {
        return valor2;
    }	
}