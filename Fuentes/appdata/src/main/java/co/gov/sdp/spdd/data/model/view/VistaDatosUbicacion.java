package co.gov.sdp.spdd.data.model.view;

import lombok.Data;
import org.springframework.data.annotation.Immutable;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Vista Datos Ubicacion
 * @author Freddy Sabogal
 * @version 1.0 31/05/21
 */
@Entity
@Immutable
@Data
@Table(name = "V_DATOS_UBICACION")
public class VistaDatosUbicacion implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "ID_PA_UBICACION")
    private Long idPaUbicacion;

    @Id
    @Column(name = "DENOMINACION")
    private String denominacion;

    @Id
    @Column(name = "META_PLAN")
    private String metaPlan;

    @Id
    @Column(name = "CAPA_DE_REFERENCIA")
    private String capaDeReferencia;

    @Id
    @Column(name = "NOMBRE")
    private String nombre;

    @Id
    @Column(name = "DIRECCION")
    private String direccion;

    @Id
    @Column(name = "COORDENADAS")
    private String coordenadas;

    @Id
    @Column(name = "LOCALIDAD")
    private String localidad;

    @Id
    @Column(name = "UPR")
    private String upr;

    @Id
    @Column(name = "UPZ")
    private String upz;

    @Id
    @Column(name = "BARRIO")
    private String barrio;

    @Id
    @Column(name = "VEREDA")
    private String vereda;

    @Id
    @Column(name = "DEP_MUNI")
    private String depMuni;

    @Id
    @Column(name = "NIVEL_GEOGRAFICO")
    private String nivelGeografico;

    @Id
    @Column(name = "TIPO_GEOMETRIA")
    private String tipoGeometria;

}
