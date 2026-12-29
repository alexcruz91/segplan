package co.gov.sdp.spdd.data.batch.fichaebibatch.item;

import co.gov.sdp.spdd.data.dao.impl.bp.BpProyectoInversionRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;

import java.util.Iterator;
import java.util.List;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.NonTransientResourceException;
import org.springframework.batch.item.ParseException;
import org.springframework.batch.item.UnexpectedInputException;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Clase que representa el lector de los proyecto de inversion. El origen de los datos proviene de 
 * la clase BpProyectoInversion
 * @author DANIEL
 * @version 1.0 18/08/2020
 */
public class BpProyectoInversionItemReader implements ItemReader<BpProyectoInversion> {

	/**
	 * Inyeccion de BpProyectoInversionRepo
	 */
	@Autowired
	BpProyectoInversionRepo bpProyectoInversionRepository;
	
	private List<BpProyectoInversion> listaBpProyectosInversion;
	
	private Iterator<BpProyectoInversion> iterador;
	
	@BeforeStep
    public void before(StepExecution stepExecution) {
        //usersIterator = bpProyectoInversionRepository.obtener(id)
		listaBpProyectosInversion = bpProyectoInversionRepository.obtenerTodos();
		iterador = listaBpProyectosInversion.iterator();
    }

	@Override
	public BpProyectoInversion read() throws Exception, UnexpectedInputException, ParseException, NonTransientResourceException {
		return iterador != null && iterador.hasNext() ? iterador.next() : null;
	}

}
