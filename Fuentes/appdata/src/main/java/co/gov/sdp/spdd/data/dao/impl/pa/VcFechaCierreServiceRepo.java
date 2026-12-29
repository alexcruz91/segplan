package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IVcFechaCierreServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IVcFechaCierreRepo;
import co.gov.sdp.spdd.data.model.pa.VcFechaCierre;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.Date;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  VC_FECHA_CIERRE
 *
 * @author Freddy Sabogal
 * @version 1.0 30/05/2023
 */
@Service
public class VcFechaCierreServiceRepo extends OperacionesBasicasFacade<VcFechaCierre, Long>
        implements IVcFechaCierreServiceRepo, Serializable {

    @Autowired
    private IVcFechaCierreRepo iVcFechaCierreRepo;

    @Override
    public void actualizarFechaCierre(Date fechaCierre) {
        iVcFechaCierreRepo.actualizarFechaCierre(fechaCierre);
    }

    @Override
    public CrudRepository<VcFechaCierre, Long> getRepo() {
        return iVcFechaCierreRepo;
    }
}
