package co.gov.sdp.spdd.data.model.afs;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Regla Negocio Ls
 * @author Nicolas Zuluaga
 * @version 1.0 09/09/20
 */
@Data
@Entity
@Table(name = "SPDD_REGLA_NEGOCIO_LS")
public class ReglaNegocioLs implements Serializable {
	
	@Id
	@Basic(optional = false)
	@Column(name = "LLAVE")
    private String llave;
	
	@JoinColumn(name = "VALOR", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple valor;
}
