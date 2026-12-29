package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.ComponenteGasto;

/**
 * Interface de repo que esta relacionado a Componente Gasto que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IComponenteGastoRepo extends CrudRepository<ComponenteGasto, Long>, Serializable  {

	/**
	 * Metodo que sirve para obtener obtenerCodigo Y Nombre 
	 * @param codigo long que corresponde al codigo consultado
	 * @param nombre string que corresponde al nombre consultado
	 * @return un objeto de tipo ComponenteGasto con la informacion correspondiente
	 */
	@Query("SELECT cg FROM ComponenteGasto cg WHERE lower(cg.codigoComponente)= lower(:codigo) AND lower(cg.nombreComponente)= lower(:nombre)")
	public ComponenteGasto obtenerCodigoYNombre(@Param("codigo")Long codigo,@Param("nombre") String nombre);
}
