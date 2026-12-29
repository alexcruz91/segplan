package co.gov.sdp.spdd.data.model.view;

import lombok.Data;
import org.springframework.data.annotation.Immutable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte V localidades EVW
 * @author Freddy Sabogal
 * @version 1.0 31/05/22
 */
@Entity
@Immutable
@Data
@Table(name = "V_LOCALIDADES_EVW")
public class VLocalidadesEVW implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "COD_LOCALIDAD")
    private Long codLocalidad;

    @Id
    @Column(name = "NOMBRE")
    private String nombre;
}
