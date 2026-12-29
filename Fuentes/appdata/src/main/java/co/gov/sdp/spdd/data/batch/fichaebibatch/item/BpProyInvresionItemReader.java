package co.gov.sdp.spdd.data.batch.fichaebibatch.item;

import co.gov.sdp.spdd.data.dao.impl.bp.BpProyectoInversionRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyectoInversionRepo;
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
import org.springframework.beans.factory.annotation.Value;

/**
 * Clase que representa el lector de los proyecto de inversion. El origen de los datos proviene de 
 * la clase BpProyectoInversion
 * @author DANIEL
 * @version 1.0 18/08/2020
 */
public class BpProyInvresionItemReader implements ItemReader<BpProyectoInversion> {
	
//	@Autowired
//	BpProyectoInversionRepo bpProyectoInversionRepository;

	/**
	 * Inyeccion de IBpProyectoInversionRepo
	 */
	@Autowired
	IBpProyectoInversionRepo bpProyectoInversionRepository;
	
	private List<BpProyectoInversion> listaBpProyectosInversion;
	
	private Iterator<BpProyectoInversion> iterador;
	
//	@Value("#{jobParameters['idProyInversion']}")
//	private Long idProyInversion;

	/**
	 * Metodo que itera los priyectos de inversion
	 * @param stepExecution objeto de tipo StepExecution
	 */
	@BeforeStep
    public void before(StepExecution stepExecution) {
        //usersIterator = bpProyectoInversionRepository.obtener(id)
//		listaBpProyectosInversion = bpProyectoInversionRepository.obtenerTodos();
//		iterador = listaBpProyectosInversion.iterator();
		
		iterador = bpProyectoInversionRepository.findAll().iterator();
		
		
    }

	/**
	 * Metodo que permite imprimir los idProyInversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 */
	public BpProyInvresionItemReader(Long idProyInversion)
	{
		System.out.println("reader->"+idProyInversion);
	}

	/**
	 * Metodo que permite imprimir los idProyInversion
	 */
	public BpProyInvresionItemReader()
	{
	}

	@Override
	public BpProyectoInversion read() throws Exception, UnexpectedInputException, ParseException, NonTransientResourceException {
		return iterador != null && iterador.hasNext() ? iterador.next() : null;
		
	}

}
