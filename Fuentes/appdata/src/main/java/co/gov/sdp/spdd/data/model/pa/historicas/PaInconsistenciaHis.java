package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanApertura;
import co.gov.sdp.spdd.data.model.pa.PaInconsistencia;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Inconsistencia
 * @author Nestor Rodriguez
 * @version 1.0 18/08/20
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "SPDD_PA_INCONSISTENCIA_HIS")
public class PaInconsistenciaHis extends PaInconsistencia implements Serializable{


    private static final long serialVersionUID = 1L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "VERSION", referencedColumnName = "ID_APERTURA", insertable = false, updatable = false)
    private PaAfsPlanApertura planApertura;
}

