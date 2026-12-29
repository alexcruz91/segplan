package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.bp.BpProyInvEtnico;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.ListaSimple;

/**
 * Interface de repo que esta relacionado a Lista Simple que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IListaSimpleRepo extends PagingAndSortingRepository<ListaSimple, Long>, Serializable  {

    /**
     * Metodo que permite obtener IListas simple
     * @param nombre String que representa el nombre de la lista simple
     * @return Lista de IListaSimpleRepo con la inforacion requerida
     */
    ListaSimple findFirstByNombre(String nombre);

}
