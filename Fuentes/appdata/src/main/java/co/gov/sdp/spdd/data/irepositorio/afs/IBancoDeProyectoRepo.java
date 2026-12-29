package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.BancoDeProyectos;

/**
 * Interface de repo que esta relacionado a Banco de Proyecto que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IBancoDeProyectoRepo extends CrudRepository<BancoDeProyectos, Long>, Serializable  {
	
	/**
	 * Metodo que permite obtener todos los registros de BancoDeProyectos ordenados ASC por el identificador
	 * @return una lista de tipo BancoDeProyectos con la informacion correspondiente
	 */
	@Query("SELECT bp FROM BancoDeProyectos bp ORDER BY bp.idBancoProyecto ASC")
	public List<BancoDeProyectos> obtenerTodosOrdenadoPorIdASC();

}
