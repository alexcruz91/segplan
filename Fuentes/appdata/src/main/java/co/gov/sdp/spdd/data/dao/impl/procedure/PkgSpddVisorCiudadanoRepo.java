package co.gov.sdp.spdd.data.dao.impl.procedure;

import java.io.Serializable;

import co.gov.sdp.spdd.data.model.procedure.AdicionarAvanceRecursoProyVisorVC;
import co.gov.sdp.spdd.data.model.procedure.PkgVisorCiudadanoIndicadoresVisor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.irepositorio.procedure.IPkgSpddVisorCiudadanoRepo;
import co.gov.sdp.spdd.data.model.procedure.AdicionarAvanceRecursoProyVC;
import co.gov.sdp.spdd.data.model.procedure.PkgVisorCiudadanoIndicadores;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * de Repository de la entidad PkgSpddVisorCiudadano
 *
 * @author RCOSTA
 * @version 1.0 06/07/2021
 */
@Service
public class PkgSpddVisorCiudadanoRepo implements IPkgSpddVisorCiudadanoRepo, Serializable {
	
	@Autowired
	AdicionarAvanceRecursoProyVC adicionarAvanceRecurso;
	
	@Autowired
	PkgVisorCiudadanoIndicadores visorCiudadanoIndicadores;

	@Autowired
	AdicionarAvanceRecursoProyVisorVC adicionarAvanceRecursoVisor;

	@Autowired
	PkgVisorCiudadanoIndicadoresVisor visorCiudadanoIndicadoresVisor;

	@Override
	public void adicionarAvanceRecursoProyVC(Long idUbicacion) {
		adicionarAvanceRecurso.adicionarAvanceRecurso(idUbicacion);
	}
	
	@Override
	public void calcularIndicadores() {
		visorCiudadanoIndicadores.calculoIndicadores();
	}

	@Override
	public void adicionarAvanceRecursoProyVisorVC(Long idUbicacion) {
		adicionarAvanceRecursoVisor.adicionarAvanceRecursoVisor(idUbicacion);
	}

	@Override
	public void calcularIndicadoresVisor() {
		visorCiudadanoIndicadoresVisor.calculoIndicadoresVisor();
	}
}
