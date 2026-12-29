package co.gov.sdp.nhspdd.common.dto.pa;

import lombok.Getter;
import lombok.Setter;

/**
 * Clase que representa el DTO de la entidad UbiDetalleDepartamen
 *
 * @author Alexander Chiran
 * @version 1.0 21/02/2021
 */
@Getter
@Setter
public class UbiDetalleDepartamenDTO {

    private String codDepartamento;
    private String nomDepartamento;
    private String codMunicipio;
    private String nomMunicipio;
    private String direccion;
    private String nombre;


    /**
     * Metodo constructor que permite la inicializacion de un UbiDetalleDepartamen con los datos indicados en la parametrizacion
     *
     * @param codDepartamento valor para la variable codDepartamento
     * @param nomDepartamento valor para la variable nomDepartamento
     * @param codMunicipio    valor para la variable codMunicipio
     * @param nomMunicipio    valor para la variable nomMunicipio
     * @param direccion       direccion asociada
     * @param nombre          nombre de ubicacion asociado
     */
    public UbiDetalleDepartamenDTO(String codDepartamento, String nomDepartamento, String codMunicipio,
                                   String nomMunicipio, String direccion, String nombre) {
        super();
        this.codDepartamento = codDepartamento;
        this.nomDepartamento = nomDepartamento;
        this.codMunicipio = codMunicipio;
        this.nomMunicipio = nomMunicipio;
        this.direccion = direccion;
        this.nombre = nombre;
    }

    /**
     * Metodo constructor que permite la inicializacion de un UbiDetalleDepartamen sin ningun parametro.
     */
    public UbiDetalleDepartamenDTO() {
        super();
    }


}
