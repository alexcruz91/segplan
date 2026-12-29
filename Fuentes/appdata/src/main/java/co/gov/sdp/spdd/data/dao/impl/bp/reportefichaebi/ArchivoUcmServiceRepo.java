package co.gov.sdp.spdd.data.dao.impl.bp.reportefichaebi;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.GestionArchivoUcmDTO;
import co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi.IArchivoUcmServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.reporteebi.IArchivoUcmRepo;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene los metodos y servicios de repositorio para
 * el Archivo Ucm
 *
 * @author Alexander Chiran
 * @version 1.0 16/05/2021
 */
@Service
public class ArchivoUcmServiceRepo extends OperacionesBasicasFacade<ArchivoUcm, Long> implements IArchivoUcmServiceRepo, Serializable {

    private static final long serialVersionUID = 1L;
    @Autowired
    IArchivoUcmRepo archivoUcmRepo;

    @Override
    public CrudRepository<ArchivoUcm, Long> getRepo() {
        return archivoUcmRepo;
    }

    @Override
    public boolean registrarArchivoUcmFichaEbi(GestionArchivoUcmDTO ga) {
        try {
            ArchivoUcm archivoUcm = new ArchivoUcm(null, ga.getRutaDocumento(), ga.getTipoDocumento(), ga.getIdDocumento(), ga.getNombreDocumento(), ga.getCodigoEntidad(),
                    ga.getNombreEntidadAL(), ga.getCodigoProyecto(), ga.getNombreProyecto(), ga.getCategoria(), ga.getConsecutivoArchivo(), ga.getNombreEntidadA(),
                    ga.getVerFichaEvi(), ga.getIdUcm(), "PENDIENTE", new Date(), ga.getIdProyInversion(), ga.getIdEstudio(), ga.getIdArchivoArbol(), ga.getIdArchivoFormula(),
                    ga.getIdViabilidaResponsable(), "", 0);
            archivoUcmRepo.save(archivoUcm);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Optional<List<ArchivoUcm>> consultarArchivoUcmFichaEbi(List<String> estados) {
        return archivoUcmRepo.consultarArchivoUcmFichaEbi(estados);
    }
    
    @Override
    public List<ArchivoUcm> consultarArchivoUcmFichaEbiPorIdProy(long idProyectoInversion) {
        return archivoUcmRepo.consultarArchivoUcmFichaEbiPorIdProy(idProyectoInversion);
    }
}
