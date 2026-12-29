package co.gov.sdp.spdd.data.model.ip;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Problematica Sub Local
 * @author eleal@sumset.com
 * @version 1.0 29/01/21
 */
@Data
@Entity
@Table(name = "SPDD_PDD_PROBLEMATICA_SUBLOCAL")
public class PddProblematicaSubLocal {
	
	@Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PROBLEMATICA_SUBLOCAL")
	public Long idProblematicaSubLocal;
	
	@JoinColumn(name = "ID_PROBLEMATICA", referencedColumnName = "ID_PROBLEMATICA")
    @ManyToOne(optional = true)
	public PddProblematica idProblematica;
	
	@JoinColumn(name = "ID_LS_SUBLOCALIZACION", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = true)
	public ArgumentoListaSimple idLsSublocalizacion;
}
