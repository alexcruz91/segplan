package co.gov.sdp.nhspdd.common.dto.pa;

import lombok.Getter;
import lombok.Setter;

/**
 * Clase que representa el DTO de la entidad UbiDetalleLocalidad
 *
 * @author Freddy Sabogal
 * @version 1.0 27/07/2022
 */
@Getter
@Setter
public class UbiDetalleLocalidadDTO {

    private String codLocalidad;
    private String nomLocalidad;
    private String codUPZ;
    private String nomUPZ;
    private String codBarrio;
    private String nomBarrio;
    private String codUPR;
    private String nomUPR;
    private String codVereda;
    private String nomVereda;
    private String direccion;
    private String nombre;


    /**
     * Metodo constructor que permite la inicializacion de un UbiDetalleLocalidad con los datos indicados en la parametrizacion
     *
     * @param codLocalidad valor para la variable codLocalidad
     * @param nomLocalidad valor para la variable nomLocalidad
     * @param codUPZ       valor para la variable codUPZ
     * @param nomUPZ       valor para la variable nomUPZ
     * @param codBarrio    valor para la variable codBarrio
     * @param nomBarrio    valor para la variable nomBarrio
     * @param codUPR       valor para la variable codUPR
     * @param nomUPR       valor para la variable nomUPR
     * @param codVereda    valor para la variable codVereda
     * @param nomVereda    valor para la variable nomVereda
     * @param direccion    direccion asociada
     * @param nombre       nombre ubicacion asociado
     */
    @SuppressWarnings("squid:S00107")
    public UbiDetalleLocalidadDTO(
            String codLocalidad, String nomLocalidad, String codUPZ, String nomUPZ,
            String codBarrio, String nomBarrio, String codUPR, String nomUPR, String codVereda, String nomVereda,
            String direccion, String nombre) {
        super();
        this.codLocalidad = codLocalidad;
        this.nomLocalidad = nomLocalidad;
        this.codUPZ = codUPZ;
        this.nomUPZ = nomUPZ;
        this.codBarrio = codBarrio;
        this.nomBarrio = nomBarrio;
        this.codUPR = codUPR;
        this.nomUPR = nomUPR;
        this.codVereda = codVereda;
        this.nomVereda = nomVereda;
        this.direccion = direccion;
        this.nombre = nombre;
    }

    /**
     * Metodo constructor que permite la inicializacion de un UbiDetalleLocalidad sin ningun parametro.
     */
    public UbiDetalleLocalidadDTO() {
        super();
    }

    @Override
    public String toString() {
        return "UbiDetalleLocalidadDTO [codLocalidad=" + codLocalidad + ", nomLocalidad=" + nomLocalidad + ", codUPZ="
                + codUPZ + ", nomUPZ=" + nomUPZ + ", codBarrio=" + codBarrio + ", nomBarrio=" + nomBarrio + ", codUPR="
                + codUPR + ", nomUPR=" + nomUPR + ", codVereda=" + codVereda + ", nomVereda=" + nomVereda + "]";
    }

}
