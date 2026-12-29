package co.gov.sdp.spdd.data.batch.fichaebibatch.item;

import java.util.List;

import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyectoInversionRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;

/**
 * Clase que representa el escritor de los proyecto de inversion. El origen de los datos proviene de
 * la clase BpProyectoInversion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 20/08/2020
 */
public class BpProyectoInversionItemWriter implements ItemWriter<BpProyectoInversion> {

//	@Autowired
//	BpProyectoInversionRepo bpProyectoInversionRepository;

    /**
     * Inyeccion de IBpProyectoInversionRepo
     */
    @Autowired
    IBpProyectoInversionRepo bpProyectoInversionRepository;

    @Override
    public void write(List<? extends BpProyectoInversion> items) throws Exception {
        bpProyectoInversionRepository.saveAll(items);
    }

}
