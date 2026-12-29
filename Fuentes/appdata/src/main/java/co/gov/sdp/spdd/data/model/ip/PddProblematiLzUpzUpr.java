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
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Problemati Lz Upz Upr
 * @author Nicolas Zuluaga
 * @version 1.0 01/02/21
 */
@Data
@Entity
@Table(name = "SPDD_PDD_PROBLEMATI_LZ_UPZ_UPR")
public class PddProblematiLzUpzUpr {
	
	@Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PROBLEMATI_LZ_UPZ_UPR")
	public Long idProblematiLzUpzUpr;
	
	@JoinColumn(name = "ID_PROBLEMATICA_SUBLOCAL", referencedColumnName = "ID_PROBLEMATICA_SUBLOCAL")
    @ManyToOne(optional = true)
	public PddProblematicaSubLocal idProblematicaSubLocal;
	
	@JoinColumn(name = "ID_LS_LZ_UPZ_UPR", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = true)
	public ArgumentoListaSimple idLsUprUpz;

}
