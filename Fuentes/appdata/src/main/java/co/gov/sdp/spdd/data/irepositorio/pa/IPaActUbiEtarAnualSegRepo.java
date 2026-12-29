package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarAnualSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioAnual;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Etario Anual que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/20
 */
@Transactional
@Repository
public interface IPaActUbiEtarAnualSegRepo extends PagingAndSortingRepository<PaActUbiEtarAnualSeg, Long>, Serializable {


	/**
	 * Método que consulta la anualización relacionada al grupo etario por vigencia y versión de seguimiento
	 *
	 * @param idUbiEtario ID grupo etario a filtrar
	 * @param version     ID version seguimiento a filtrar
	 * @param vigencia    Vigencia a filtrar
	 * @return Registro encontrado
	 */
	@Query("SELECT c FROM PaActUbiEtarAnualSeg c WHERE c.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario " +
			"AND c.idUbiEtario.idUbiEtario.version = :version AND c.idEtAnual.version = :version " +
			"AND c.vigencia = :vigencia")
	PaActUbiEtarAnualSeg obtenerAnualizacionPoblacionPorUbiEtarioVersionVigencia(
			@Param("idUbiEtario") Long idUbiEtario, @Param("version") Long version, @Param("vigencia") Long vigencia);
}
