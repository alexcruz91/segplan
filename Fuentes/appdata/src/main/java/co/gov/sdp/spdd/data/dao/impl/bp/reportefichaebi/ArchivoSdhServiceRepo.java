package co.gov.sdp.spdd.data.dao.impl.bp.reportefichaebi;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi.IArchivoSdhServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.reporteebi.IArchivoSdhRepo;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoSDH;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene los metodos y servicios de repositorio para
 * el Archivo Sdh
 *
 * @author Alexander Chiran
 * @version 1.0 25/05/2021
 */
@Service
public class ArchivoSdhServiceRepo extends OperacionesBasicasFacade<ArchivoSDH, Long> implements IArchivoSdhServiceRepo, Serializable {

    private static final long serialVersionUID = 1L;

    @Autowired
    IArchivoSdhRepo archivoSdh;

    @Override
    public CrudRepository<ArchivoSDH, Long> getRepo() {
        return archivoSdh;
    }

    @Override
    public void guardarAll(List<ArchivoSDH> listaArchivoSdh) {
        archivoSdh.saveAll(listaArchivoSdh);
    }

}
