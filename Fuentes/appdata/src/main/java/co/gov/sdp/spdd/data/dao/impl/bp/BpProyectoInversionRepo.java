package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Collections;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.*;

import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitTxDTO;
import co.gov.sdp.spdd.data.model.afs.ProyectosInversionUsuario;
import co.gov.sdp.spdd.data.model.afs.ReglaNegocioLs;
import co.gov.sdp.spdd.data.model.bp.BpProyInvLinea;
import co.gov.sdp.spdd.data.model.bp.BpProyInvObraPot;
import co.gov.sdp.spdd.data.model.bp.BpProyInvTipo;
import co.gov.sdp.spdd.data.model.pa.GeoLimit;
import co.gov.sdp.spdd.data.model.pa.ReporteEntidad;
import co.gov.sdp.spdd.data.model.pa.ReporteSector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyectoInversionServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyectoInversionRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyectoInversion
 *
 * @author Bryan Muños
 * @version 1.0 01/04/2020
 */
@Service
public class BpProyectoInversionRepo extends OperacionesBasicasFacade<BpProyectoInversion, Long>
        implements IBpProyectoInversionServiceRepo, Serializable {

    /**
     * Inyeccion de IBpProyectoInversionRepo
     */
    @Autowired
    IBpProyectoInversionRepo bpProyectoInversionRepository;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<BpProyectoInversion, Long> getRepo() {
        return bpProyectoInversionRepository;
    }

    @Override
    public FiltroDTO filtrarPorCampo(BpProyectoInversionDTO bpProyectoInversionDTO, Long inicio, Integer limite)
            throws SpddExceptions {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BpProyectoInversion> cq = cb.createQuery(BpProyectoInversion.class);
        Root<BpProyectoInversion> proyecto = cq.from(BpProyectoInversion.class);
        List<Predicate> predicates = new ArrayList<>();

        if (bpProyectoInversionDTO.getIdProyInversion() != null) {
            predicates.add(cb.equal(proyecto.get("idProyInversion").as(String.class),
                    bpProyectoInversionDTO.getIdProyInversion()));
        }

        if (bpProyectoInversionDTO.getCodigoProyecto() != null) {
            predicates
                    .add(cb.equal(proyecto.get("codigo").as(String.class), bpProyectoInversionDTO.getCodigoProyecto()));
        }

        if (bpProyectoInversionDTO.getStringCodigoProyecto() != null && !bpProyectoInversionDTO.getStringCodigoProyecto().equals("")) {
            predicates.add(cb.like(proyecto.get("codigo").as(String.class), "%" + bpProyectoInversionDTO.getStringCodigoProyecto() + "%"));
        }

        if (bpProyectoInversionDTO.getNombreProyecto() != null
                && !"".equals(bpProyectoInversionDTO.getNombreProyecto())) {
            predicates.add(cb.like(cb.lower(proyecto.get("nombre").as(String.class)),
                    "%" + bpProyectoInversionDTO.getNombreProyecto().toLowerCase() + "%"));
        }

        if (bpProyectoInversionDTO.getCodigoBpin() != null && !"".equals(bpProyectoInversionDTO.getCodigoBpin())) {
            predicates.add(cb.like(cb.lower(proyecto.get("codigoBpin").as(String.class)),
                    "%" + bpProyectoInversionDTO.getCodigoBpin().toLowerCase() + "%"));
        }

        if (bpProyectoInversionDTO.getNombreBpin() != null && !"".equals(bpProyectoInversionDTO.getNombreBpin())) {
            predicates.add(cb.like(cb.lower(proyecto.get("nombreBpin").as(String.class)),
                    "%" + bpProyectoInversionDTO.getNombreBpin().toLowerCase() + "%"));
        }

        if (bpProyectoInversionDTO.getNombrePoai() != null && !"".equals(bpProyectoInversionDTO.getNombrePoai())) {
            predicates.add(cb.like(cb.lower(proyecto.get("nombrePoai").as(String.class)),
                    "%" + bpProyectoInversionDTO.getNombrePoai().toLowerCase() + "%"));
        }

        if (bpProyectoInversionDTO.getVersion() != null && !"".equals(bpProyectoInversionDTO.getVersion())) {
            predicates.add(
                    cb.like(proyecto.get("version").as(String.class), "%" + bpProyectoInversionDTO.getVersion() + "%"));
        }

        if (bpProyectoInversionDTO.getFechaVersion() != null && !"".equals(bpProyectoInversionDTO.getFechaVersion())) {
            predicates.add(cb.like(cb.function("TO_CHAR", String.class, proyecto.get("fechaVersion"), cb.literal("dd/MM/yyyy")),
                    "%" + bpProyectoInversionDTO.getFechaVersion() + "%"));
        }

        if (bpProyectoInversionDTO.getFechaEstado() != null && !"".equals(bpProyectoInversionDTO.getFechaEstado())) {
            predicates.add(cb.like(cb.function("TO_CHAR", String.class, proyecto.get("fechaEstado"), cb.literal("dd/MM/yyyy")),
                    "%" + bpProyectoInversionDTO.getFechaEstado() + "%"));
        }

        // LsEstado
        if (bpProyectoInversionDTO.getIdLsEstado() != null) {
            predicates.add(cb.equal(proyecto.get("idLsEstado").get("idArgumento").as(String.class),
                    bpProyectoInversionDTO.getIdLsEstado()));
        }

        if (bpProyectoInversionDTO.getIdLsEstadoConcatenado() != null
                && !"".equals(bpProyectoInversionDTO.getIdLsEstadoConcatenado())) {
            String[] arrayEstadosProy = bpProyectoInversionDTO.getIdLsEstadoConcatenado()
                    .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            if (arrayEstadosProy.length == 2) {
                predicates.add(cb.or(
                        cb.equal(proyecto.get("idLsEstado").get("idArgumento").as(String.class),
                                Long.parseLong(arrayEstadosProy[0])),
                        cb.equal(proyecto.get("idLsEstado").get("idArgumento").as(String.class),
                                Long.parseLong(arrayEstadosProy[1]))));
            } else if (arrayEstadosProy.length == 1) {
                predicates.add(cb.equal(proyecto.get("idLsEstado").get("idArgumento").as(String.class),
                        Long.parseLong(arrayEstadosProy[0])));
            }
        }

        if (bpProyectoInversionDTO.getStringLsEstado() != null
                && !"".equals(bpProyectoInversionDTO.getStringLsEstado())) {
            predicates.add(cb.like(cb.lower(proyecto.get("idLsEstado").get("resultado").as(String.class)),
                    "%" + bpProyectoInversionDTO.getStringLsEstado().toLowerCase() + "%"));
        }

        if (bpProyectoInversionDTO.getArgEstadoProy() != null
                && !"".equals(bpProyectoInversionDTO.getArgEstadoProy())) {

            String[] arrayEstadosProy = bpProyectoInversionDTO.getArgEstadoProy()
                    .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            if (arrayEstadosProy.length == 2) {
                predicates.add(cb.or(
                        cb.like(cb.lower(proyecto.get("idLsEstado").get("argumento").as(String.class)),
                                "%" + arrayEstadosProy[0].toLowerCase() + "%"),
                        cb.like(cb.lower(proyecto.get("idLsEstado").get("argumento").as(String.class)),
                                "%" + arrayEstadosProy[1].toLowerCase() + "%")));

            } else if (arrayEstadosProy.length == 1) {

                predicates.add(cb.like(cb.lower(proyecto.get("idLsEstado").get("argumento").as(String.class)),
                        "%" + arrayEstadosProy[0].toLowerCase() + "%"));
            }
        }

        if(bpProyectoInversionDTO.getIdLsEstadoNoAplica() != null){
            Subquery<BpProyectoInversion> subquery = cq.subquery(BpProyectoInversion.class);
            Root<BpProyectoInversion> subqueryProyecto = subquery.from(BpProyectoInversion.class);
            subquery.select(subqueryProyecto);
            subquery.where(cb.equal(subqueryProyecto.get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyecto.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                    cb.equal(subqueryProyecto.get("idLsEstado").get("idArgumento"), bpProyectoInversionDTO.getIdLsEstadoNoAplica()));
            predicates.add(cb.not(cb.exists(subquery)));
        }

        // Ultima version
        if(bpProyectoInversionDTO.getUltimaVersion() != null && bpProyectoInversionDTO.getUltimaVersion()){
            Subquery<Long> subquery = cq.subquery(Long.class);
            Root<BpProyectoInversion> subqueryProyecto = subquery.from(BpProyectoInversion.class);
            subquery.select(cb.max(subqueryProyecto.get("version")));
            subquery.where(cb.equal(subqueryProyecto.get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyecto.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad"))
            );
            Subquery<Long> subquery1 = cq.subquery(Long.class);
            Root<BpProyectoInversion> subqueryProyecto1 = subquery1.from(BpProyectoInversion.class);
            subquery1.select(cb.max(subqueryProyecto1.get("idPlanDesarrollo").get("idPlanDesarrollo")));
            subquery1.where(cb.equal(subqueryProyecto1.get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyecto1.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                    cb.equal(subqueryProyecto1.get("version"), subquery)
            );
            if(bpProyectoInversionDTO.getPantalla() != null && bpProyectoInversionDTO.getPantalla().equals(NHSPDDConstantes.PANTALLA_CONSULTAR_PROYECTO_INSCRIPCION)){
                predicates.add(cb.or(
                        cb.and(
                            cb.equal(proyecto.get("version") ,subquery),
                            cb.equal(proyecto.get("idPlanDesarrollo").get("idPlanDesarrollo"), subquery1)
                        ),
                        cb.isNull(proyecto.get("codigo"))
                ));
            }else{
                predicates.add(cb.and(
                        cb.equal(proyecto.get("version") ,subquery),
                        cb.equal(proyecto.get("idPlanDesarrollo").get("idPlanDesarrollo"), subquery1)
                ));
            }
        }

        if(bpProyectoInversionDTO.getVersionUltimaVersionOficialFichaEbi() != null){
            Subquery<Long> subquery = cq.subquery(Long.class);
            Root<BpProyectoInversion> subqueryProyecto = subquery.from(BpProyectoInversion.class);
            subquery.select(cb.max(subqueryProyecto.get("version")));
            subquery.where(
                    cb.equal(subqueryProyecto.get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyecto.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                    cb.equal(subqueryProyecto.get("idLsEstado").get("idArgumento"), proyecto.get("idLsEstado").get("idArgumento")),
                    cb.equal(subqueryProyecto.get("actualizado"), 0L)
            );
            predicates.add(cb.like(subquery.as(String.class), "%" + bpProyectoInversionDTO.getVersionUltimaVersionOficialFichaEbi() + "%"));
        }

        if (bpProyectoInversionDTO.getFechaVersionUltimaVersionOficialFichaEbi() != null && !"".equals(bpProyectoInversionDTO.getFechaVersionUltimaVersionOficialFichaEbi())) {
            Subquery<Long> subquery = cq.subquery(Long.class);
            Root<BpProyectoInversion> subqueryProyecto = subquery.from(BpProyectoInversion.class);
            subquery.select(cb.max(subqueryProyecto.get("version")));
            subquery.where(
                    cb.equal(subqueryProyecto.get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyecto.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                    cb.equal(subqueryProyecto.get("idLsEstado").get("idArgumento"), proyecto.get("idLsEstado").get("idArgumento")),
                    cb.equal(subqueryProyecto.get("actualizado"), 0L)
            );
            Subquery<String> subquery1 = cq.subquery(String.class);
            Root<BpProyectoInversion> subqueryProyecto1 = subquery1.from(BpProyectoInversion.class);
            subquery1.select(cb.function("TO_CHAR", String.class, subqueryProyecto1.get("fechaVersion"), cb.literal("dd/MM/yyyy")));
            subquery1.where(
                    cb.equal(subqueryProyecto1.get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyecto1.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                    cb.equal(subqueryProyecto1.get("idLsEstado").get("idArgumento"), proyecto.get("idLsEstado").get("idArgumento")),
                    cb.equal(subqueryProyecto1.get("version"), subquery),
                    cb.equal(subqueryProyecto1.get("actualizado"), 0L)
            );
            predicates.add(cb.in(subquery1).value(bpProyectoInversionDTO.getFechaVersionUltimaVersionOficialFichaEbi()));
        }

        // LsEtapa
        if (bpProyectoInversionDTO.getIdLsEtapa() != null) {
            predicates.add(cb.like(proyecto.get("idLsEtapa").get("idArgumento").as(String.class),
                    "%" + bpProyectoInversionDTO.getIdLsEtapa() + "%"));
        }

        if (bpProyectoInversionDTO.getStringLsEtapa() != null
                && !"".equals(bpProyectoInversionDTO.getStringLsEtapa())) {
            predicates.add(cb.like(cb.lower(proyecto.get("idLsEtapa").get("resultado").as(String.class)),
                    "%" + bpProyectoInversionDTO.getStringLsEtapa() + "%"));
        }

        // Sector
        if (bpProyectoInversionDTO.getStringSector() != null && !bpProyectoInversionDTO.getStringSector().equals("")) {
            Subquery<String> subquery = cq.subquery(String.class);
            Root<ReporteEntidad> rootEntidad = subquery.from(ReporteEntidad.class);
            subquery.select(rootEntidad.get("codigoSector"));
            subquery.where(cb.equal(rootEntidad.get("codigoDistrital"), proyecto.get("codigoEntidad").get("codigoEntidad")));
            Subquery<ReporteSector> subquery1 = cq.subquery(ReporteSector.class);
            Root<ReporteSector> subquerySector1 = subquery1.from(ReporteSector.class);
            subquery1.select(subquerySector1);
            subquery1.where(
                    cb.equal(subquery, subquerySector1.get("codigoSector")),
                    cb.like(cb.lower(subquerySector1.get("descripcion")), "%" + bpProyectoInversionDTO.getStringSector() + "%")
            );
            Subquery<BpProyInvLinea> subquery2 = cq.subquery(BpProyInvLinea.class);
            Root<BpProyInvLinea> subquerySector2 = subquery2.from(BpProyInvLinea.class);
            subquery2.select(subquerySector2);
            subquery2.where(
                    cb.equal(subquerySector2.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion")),
                    cb.like(cb.lower(subquerySector2.get("idLineaInversion").get("idLsSector").get("resultado")), "%" + bpProyectoInversionDTO.getStringSector() + "%")
            );
            predicates.add(cb.or(cb.exists(subquery1), cb.exists(subquery2)));
        }

        // Tipo Proyecto
        if (bpProyectoInversionDTO.getStringstipoProy() != null && !bpProyectoInversionDTO.getStringstipoProy().equals("")){
            Subquery<BpProyInvTipo> subquery = cq.subquery(BpProyInvTipo.class);
            Root<BpProyInvTipo> subqueryTipoProy = subquery.from(BpProyInvTipo.class);
            subquery.select(subqueryTipoProy);
            subquery.where(
                    cb.equal(subqueryTipoProy.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion")),
                    cb.like(cb.lower(subqueryTipoProy.get("idLsTipo").get("resultado")), "%" + bpProyectoInversionDTO.getStringstipoProy().toLowerCase() + "%")
            );
            predicates.add(cb.exists(subquery));
        }

        // PDD
        if (bpProyectoInversionDTO.getIdAtributoPdd() != null) {
            predicates.add(cb.equal(proyecto.get("idAtributoPdd").as(String.class),
                    bpProyectoInversionDTO.getIdAtributoPdd()));
        }

        if (bpProyectoInversionDTO.getIdPlanDesarrolloDistrital() != null) {
            predicates.add(cb.equal(proyecto.get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class),
                    bpProyectoInversionDTO.getIdPlanDesarrolloDistrital()));
        }

        if (bpProyectoInversionDTO.getStringPlanDesarrolloDistrital() != null
                && !"".equals(bpProyectoInversionDTO.getStringPlanDesarrolloDistrital())) {
            predicates.add(cb.like(cb.concat(
                        proyecto.get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class),
                        cb.concat( " - ", cb.lower(proyecto.get("idPlanDesarrollo").get("nombrePlan").as(String.class)))
                    ),
                    "%" + bpProyectoInversionDTO.getStringPlanDesarrolloDistrital().toLowerCase() + "%"));
        }

        // Entidad
        if (bpProyectoInversionDTO.getCodigoEntidad() != null
                && !"".equals(bpProyectoInversionDTO.getCodigoEntidad())) {
            predicates.add(cb.equal(proyecto.get("codigoEntidad").get("codigoEntidad").as(String.class),
                    bpProyectoInversionDTO.getCodigoEntidad()));
        }else if(bpProyectoInversionDTO.getEntidades() != null && !bpProyectoInversionDTO.getEntidades().isEmpty()){
            predicates.add(proyecto.get("codigoEntidad").get("codigoEntidad").in(bpProyectoInversionDTO.getEntidades()));
        }

        if (bpProyectoInversionDTO.getStringEntidad() != null
                && !"".equals(bpProyectoInversionDTO.getStringEntidad())) {
            predicates.add(cb.like(
                    cb.lower(proyecto.get("codigoEntidad").get("idLsClasificacion").get("resultado").as(String.class)),
                    "%" + bpProyectoInversionDTO.getStringEntidad().toLowerCase() + "%"));
        }

        if (bpProyectoInversionDTO.getNombreEntidad() != null
                && !"".equals(bpProyectoInversionDTO.getNombreEntidad())) {
            Subquery<String> subquery = cq.subquery(String.class);
            Root<ReporteEntidad> subqueryEntidad = subquery.from(ReporteEntidad.class);
            subquery.select(cb.concat(
                            subqueryEntidad.get("codigoDistrital"),
                            cb.concat( " - ", cb.lower(subqueryEntidad.get("nombre")))
                    ));
            subquery.where(cb.equal(subqueryEntidad.get("codigoDistrital"), proyecto.get("codigoEntidad").get("codigoEntidad")));
            predicates.add(cb.like(subquery, "%" + bpProyectoInversionDTO.getNombreEntidad().toLowerCase() + "%"));
        }

        if (bpProyectoInversionDTO.getActualizado() != null) {

            predicates.add(
                    cb.equal(proyecto.get("actualizado").as(String.class), bpProyectoInversionDTO.getActualizado()));
        }

        if (bpProyectoInversionDTO.getActualizadoDiferente() != null) {

            predicates.add(
                    cb.notEqual(proyecto.get("actualizado").as(String.class), bpProyectoInversionDTO.getActualizadoDiferente()));
        }

        if (bpProyectoInversionDTO.getActualizadoConcatenado() != null
                && !"".equals(bpProyectoInversionDTO.getActualizadoConcatenado())) {

            String[] arrayActualizados = bpProyectoInversionDTO.getActualizadoConcatenado()
                    .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            if (arrayActualizados.length == 2) {
                predicates.add(cb.or(
                        cb.equal(proyecto.get("actualizado").as(String.class), Long.parseLong(arrayActualizados[0])),
                        cb.equal(proyecto.get("actualizado").as(String.class), Long.parseLong(arrayActualizados[1]))));

            } else if (arrayActualizados.length == 1) {

                predicates.add(
                        cb.equal(proyecto.get("actualizado").as(String.class), Long.parseLong(arrayActualizados[0])));
            }
        }

        if (bpProyectoInversionDTO.getNombreParaValidarConEqualRepo() != null
                && !"".equals(bpProyectoInversionDTO.getNombreProyecto())) {
            Subquery<Long> subquery = cq.subquery(Long.class);
            Root<ReglaNegocioLs> subqueryReglaNegocio = subquery.from(ReglaNegocioLs.class);
            subquery.select(subqueryReglaNegocio.get("valor").get("idArgumento"));
            subquery.where(cb.equal(subqueryReglaNegocio.get("llave"), NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_ELIMINADO));
            predicates.add(cb.and(
                    cb.equal(cb.lower(proyecto.get("nombre").as(String.class)), bpProyectoInversionDTO.getNombreParaValidarConEqualRepo().toLowerCase()),
                    cb.notEqual(proyecto.get("idLsEstado").get("idArgumento"), subquery)
            ));
        }

        if(bpProyectoInversionDTO.getUsuarioAsociado() != null && !"".equals(bpProyectoInversionDTO.getUsuarioAsociado())){
            Subquery<ProyectosInversionUsuario> subquery = cq.subquery(ProyectosInversionUsuario.class);
            Root<ProyectosInversionUsuario> subqueryProyecto = subquery.from(ProyectosInversionUsuario.class);
            subquery.select(subqueryProyecto);
            subquery.where(
                    cb.equal(subqueryProyecto.get("idProyInversion").get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyecto.get("idProyInversion").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                    cb.like(cb.lower(subqueryProyecto.get("codigoUsuario")), "%" + bpProyectoInversionDTO.getUsuarioAsociado().toLowerCase() + "%" )
            );
            predicates.add(cb.exists(subquery));
        }

        //Si tiene proyectos POT
        if(bpProyectoInversionDTO.getTieneProyectosPOT() != null && bpProyectoInversionDTO.getTieneProyectosPOT()){
            Subquery<BpProyInvObraPot> subquery = cq.subquery(BpProyInvObraPot.class);
            Root<BpProyInvObraPot> subqueryObraPot = subquery.from(BpProyInvObraPot.class);
            subquery.select(subqueryObraPot);
            subquery.where(cb.equal(subqueryObraPot.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion")));
            predicates.add(cb.exists(subquery));
        }

        // Filtro capitulo 9
        if(NHSPDDConstantes.PANTALLA_CONSULTAR_PROYECTO_REGISTRO.equals(bpProyectoInversionDTO.getPantalla())){
            Subquery<Long> subqueryInscrito = cq.subquery(Long.class);
            Root<ReglaNegocioLs> subqueryReglaNegocioLsIns = subqueryInscrito.from(ReglaNegocioLs.class);
            subqueryInscrito.select(subqueryReglaNegocioLsIns.get("valor").get("idArgumento"));
            subqueryInscrito.where(cb.equal(subqueryReglaNegocioLsIns.get("llave"), NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO));
            Subquery<Long> subqueryRegistrado = cq.subquery(Long.class);
            Root<ReglaNegocioLs> subqueryReglaNegocioLsReg = subqueryRegistrado.from(ReglaNegocioLs.class);
            subqueryRegistrado.select(subqueryReglaNegocioLsReg.get("valor").get("idArgumento"));
            subqueryRegistrado.where(cb.equal(subqueryReglaNegocioLsReg.get("llave"), NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO));
            Subquery<BpProyectoInversion> subquery = cq.subquery(BpProyectoInversion.class);
            Root<BpProyectoInversion> subqueryProyecto = subquery.from(BpProyectoInversion.class);
            subquery.select(subqueryProyecto);
            subquery.where(
                    cb.equal(subqueryProyecto.get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyecto.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                    cb.equal(subqueryProyecto.get("idLsEstado").get("idArgumento"), subqueryRegistrado),
                    cb.equal(subqueryProyecto.get("idPlanDesarrollo").get("idPlanDesarrollo"), proyecto.get("idPlanDesarrollo").get("idPlanDesarrollo"))
            );
            Subquery<BpProyectoInversion> subqueryReg = cq.subquery(BpProyectoInversion.class);
            Root<BpProyectoInversion> subqueryProyectoReg = subqueryReg.from(BpProyectoInversion.class);
            subqueryReg.select(subqueryProyectoReg);
            subqueryReg.where(
                    cb.equal(subqueryProyectoReg.get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyectoReg.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                    cb.equal(subqueryProyectoReg.get("version"), proyecto.get("version")),
                    cb.notEqual(subqueryProyectoReg.get("actualizado"), proyecto.get("actualizado"))
            );
            predicates.add(
                    cb.and(
                        cb.or(
                                cb.and(cb.equal(proyecto.get("idLsEstado").get("idArgumento"), subqueryInscrito), cb.not(cb.exists(subquery))),
                                cb.equal(proyecto.get("idLsEstado").get("idArgumento"), subqueryRegistrado)
                        ),
                        cb.not(cb.exists(subqueryReg))
                    )
            );
        }// Filtro capitulo 10
        else if(NHSPDDConstantes.PANTALLA_CONSULTAR_PROYECTO_ACTUALIZACION.equals(bpProyectoInversionDTO.getPantalla())){
            Subquery<Long> subqueryInscrito = cq.subquery(Long.class);
            Root<ReglaNegocioLs> subqueryReglaNegocioLsIns = subqueryInscrito.from(ReglaNegocioLs.class);
            subqueryInscrito.select(subqueryReglaNegocioLsIns.get("valor").get("idArgumento"));
            subqueryInscrito.where(cb.equal(subqueryReglaNegocioLsIns.get("llave"), NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO));
            Subquery<Long> subqueryRegistrado = cq.subquery(Long.class);
            Root<ReglaNegocioLs> subqueryReglaNegocioLsReg = subqueryRegistrado.from(ReglaNegocioLs.class);
            subqueryRegistrado.select(subqueryReglaNegocioLsReg.get("valor").get("idArgumento"));
            subqueryRegistrado.where(cb.equal(subqueryReglaNegocioLsReg.get("llave"), NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO));
            Subquery<BpProyectoInversion> subquery = cq.subquery(BpProyectoInversion.class);
            Root<BpProyectoInversion> subqueryProyecto = subquery.from(BpProyectoInversion.class);
            subquery.select(subqueryProyecto);
            subquery.where(
                    cb.equal(subqueryProyecto.get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyecto.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                    cb.equal(subqueryProyecto.get("idLsEstado").get("idArgumento"), subqueryRegistrado),
                    cb.equal(subqueryProyecto.get("idPlanDesarrollo").get("idPlanDesarrollo"), proyecto.get("idPlanDesarrollo").get("idPlanDesarrollo"))
            );
            predicates.add(
                    cb.and(
                            cb.or(
                                cb.and(cb.equal(proyecto.get("idLsEstado").get("idArgumento"), subqueryInscrito), cb.not(cb.exists(subquery))),
                                cb.notEqual(proyecto.get("idLsEstado").get("idArgumento"), subqueryInscrito)
                            ),
                            cb.notEqual(proyecto.get("actualizado"), 2)
                    )
            );
        }else if(NHSPDDConstantes.PANTALLA_CONSULTAR_PROYECTO_VERSIONAMIENTO.equals(bpProyectoInversionDTO.getPantalla())){
            Subquery<BpProyectoInversion> subqueryReg = cq.subquery(BpProyectoInversion.class);
            Root<BpProyectoInversion> subqueryProyectoReg = subqueryReg.from(BpProyectoInversion.class);
            subqueryReg.select(subqueryProyectoReg);
            subqueryReg.where(
                    cb.equal(subqueryProyectoReg.get("codigo"), proyecto.get("codigo")),
                    cb.equal(subqueryProyectoReg.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                    cb.greaterThan(subqueryProyectoReg.get("version"), proyecto.get("version")),
                    cb.notEqual(subqueryProyectoReg.get("actualizado"), 0)
            );
            predicates.add(cb.not(cb.exists(subqueryReg)));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (bpProyectoInversionDTO.getColumnaOrdenar() != null) {
            if (bpProyectoInversionDTO.getTipoOrden().equalsIgnoreCase("asc")) {

                // ordenar por columnas que no hacen parte de la tabla
                if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("Tipo de Proyecto")
                        || bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("Sector")) {
                    // TODO: falta determinar como filtrara por estos campos ya que no hacen parte
                    // de la tabla en BD
                } else {
                    if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
                        cq.orderBy(cb.asc(proyecto.get("idPlanDesarrollo").get("idPlanDesarrollo")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar()
                            .equalsIgnoreCase("stringPlanDesarrolloDistrital")) {
                        cq.orderBy(cb.asc(proyecto.get("idPlanDesarrollo").get("nombrePlan")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar()
                            .equalsIgnoreCase("idLsClasificacionEntidad")) {
                        cq.orderBy(cb.asc(proyecto.get("codigoEntidad").get("idLsClasificacion").get("idArgumento")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("stringEntidad")) {
                        cq.orderBy(cb.asc(proyecto.get("codigoEntidad").get("idLsClasificacion").get("resultado")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("codigoEntidad")) {
                        cq.orderBy(cb.asc(proyecto.get("codigoEntidad").get("codigoEntidad")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("codigoProyecto")) {
                        cq.orderBy(cb.asc(cb.coalesce(proyecto.get("codigo"), -1)));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("nombreProyecto")) {
                        cq.orderBy(cb.asc(proyecto.get("nombre")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstado")) {
                        cq.orderBy(cb.asc(proyecto.get("idLsEstado").get("idArgumento")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("stringLsEstado")) {
                        cq.orderBy(cb.asc(proyecto.get("idLsEstado").get("resultado")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaEstado")) {
                        cq.orderBy(cb.asc(proyecto.get("fechaEstado")), cb.desc(proyecto.get("codigo")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaVersion")) {
                        cq.orderBy(cb.asc(proyecto.get("fechaVersion")), cb.desc(proyecto.get("codigo")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEtapa")) {
                        cq.orderBy(cb.asc(proyecto.get("idLsEtapa").get("idArgumento")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("stringLsEtapa")) {
                        cq.orderBy(cb.asc(proyecto.get("idLsEtapa").get("resultado")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("version")) {
                        cq.orderBy(cb.asc(cb.coalesce(proyecto.get("version"), -1)), cb.desc(proyecto.get("codigo")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("actualizado")) {
                        cq.orderBy(cb.asc(proyecto.get("actualizado")), cb.desc(proyecto.get("codigo")));
                    } else if(bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("stringSector")){
                        Subquery<String> subquery = cq.subquery(String.class);
                        Root<ReporteEntidad> rootEntidad = subquery.from(ReporteEntidad.class);
                        subquery.select(rootEntidad.get("codigoSector"));
                        subquery.where(
                                cb.equal(rootEntidad.get("codigoDistrital"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                                cb.notLike(rootEntidad.get("codigoDistrital"), "00__")
                        );
                        Subquery<String> subquery1 = cq.subquery(String.class);
                        Root<ReporteSector> subquerySector1 = subquery1.from(ReporteSector.class);
                        subquery1.select(subquerySector1.get("descripcion"));
                        subquery1.where(cb.equal(subquery, subquerySector1.get("codigoSector")));
                        Subquery<Long> subquery2a = cq.subquery(Long.class);
                        Root<BpProyInvLinea> subquerySector2a = subquery2a.from(BpProyInvLinea.class);
                        subquery2a.select(cb.min(subquerySector2a.get("idLineaInversion").get("idLineaInversion")));
                        subquery2a.where(cb.equal(subquerySector2a.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion")));
                        Subquery<String> subquery2 = cq.subquery(String.class);
                        Root<BpProyInvLinea> subquerySector2 = subquery2.from(BpProyInvLinea.class);
                        subquery2.select(subquerySector2.get("idLineaInversion").get("idLsSector").get("resultado"));
                        subquery2.where(
                                cb.equal(subquerySector2.get("idLineaInversion").get("idLineaInversion"), subquery2a),
                                cb.equal(subquerySector2.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion"))
                        );
                        cq.orderBy(cb.asc(cb.concat(cb.coalesce(subquery2, ""), cb.coalesce(subquery1, "-"))));
                    } else if(bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("stringstipoProy")){
                        Subquery<Long> subquery1 = cq.subquery(Long.class);
                        Root<BpProyInvTipo> subqueryTipoProy1 = subquery1.from(BpProyInvTipo.class);
                        subquery1.select(cb.min(subqueryTipoProy1.get("idLsTipo").get("idArgumento")));
                        subquery1.where(cb.equal(subqueryTipoProy1.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion")));
                        Subquery<String> subquery = cq.subquery(String.class);
                        Root<BpProyInvTipo> subqueryTipoProy = subquery.from(BpProyInvTipo.class);
                        subquery.select(subqueryTipoProy.get("idLsTipo").get("resultado"));
                        subquery.where(
                                cb.equal(subqueryTipoProy.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion")),
                                cb.equal(subqueryTipoProy.get("idLsTipo").get("idArgumento"), subquery1)
                        );
                        cq.orderBy(cb.asc(cb.coalesce(subquery, "-")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("versionUltimaVersionOficialFichaEbi")) {
                        Subquery<Long> subquery = cq.subquery(Long.class);
                        Root<BpProyectoInversion> subqueryProyecto = subquery.from(BpProyectoInversion.class);
                        subquery.select(cb.max(subqueryProyecto.get("version")));
                        subquery.where(
                                cb.equal(subqueryProyecto.get("codigo"), proyecto.get("codigo")),
                                cb.equal(subqueryProyecto.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                                cb.equal(subqueryProyecto.get("idLsEstado").get("idArgumento"), proyecto.get("idLsEstado").get("idArgumento")),
                                cb.equal(subqueryProyecto.get("actualizado"), 0L)
                        );
                        cq.orderBy(cb.asc(cb.coalesce(subquery, -1)), cb.desc(proyecto.get("codigo")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaVersionUltimaVersionOficialFichaEbi")) {
                        Subquery<Long> subquery = cq.subquery(Long.class);
                        Root<BpProyectoInversion> subqueryProyecto = subquery.from(BpProyectoInversion.class);
                        subquery.select(cb.max(subqueryProyecto.get("version")));
                        subquery.where(
                                cb.equal(subqueryProyecto.get("codigo"), proyecto.get("codigo")),
                                cb.equal(subqueryProyecto.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                                cb.equal(subqueryProyecto.get("idLsEstado").get("idArgumento"), proyecto.get("idLsEstado").get("idArgumento")),
                                cb.equal(subqueryProyecto.get("actualizado"), 0L)
                        );
                        Subquery<Timestamp> subquery1 = cq.subquery(Timestamp.class);
                        Root<BpProyectoInversion> subqueryProyecto1 = subquery1.from(BpProyectoInversion.class);
                        subquery1.select(cb.greatest(subqueryProyecto1.<Timestamp>get("fechaVersion")));
                        subquery1.where(
                                cb.equal(subqueryProyecto1.get("codigo"), proyecto.get("codigo")),
                                cb.equal(subqueryProyecto1.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                                cb.equal(subqueryProyecto1.get("idLsEstado").get("idArgumento"), proyecto.get("idLsEstado").get("idArgumento")),
                                cb.equal(subqueryProyecto1.get("version"), subquery),
                                cb.equal(subqueryProyecto1.get("actualizado"), 0L)
                        );
                        cq.orderBy(cb.asc(cb.coalesce(subquery1, new Timestamp(0L))));
                    } else {
                        cq.orderBy(cb.asc(proyecto.get(bpProyectoInversionDTO.getColumnaOrdenar())));
                    }
                }
            } else {
                if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("Tipo de Proyecto")
                        || bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("Sector")) {
                    // TODO: falta determinar como filtrara por estos campos ya que no hacen parte
                    // de la tabla en BD
                } else {
                    if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
                        cq.orderBy(cb.desc(proyecto.get("idPlanDesarrollo").get("idPlanDesarrollo")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar()
                            .equalsIgnoreCase("stringPlanDesarrolloDistrital")) {
                        cq.orderBy(cb.desc(proyecto.get("idPlanDesarrollo").get("nombrePlan")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar()
                            .equalsIgnoreCase("idLsClasificacionEntidad")) {
                        cq.orderBy(cb.desc(proyecto.get("codigoEntidad").get("idLsClasificacion").get("idArgumento")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("stringEntidad")) {
                        cq.orderBy(cb.desc(proyecto.get("codigoEntidad").get("idLsClasificacion").get("resultado")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("codigoEntidad")) {
                        cq.orderBy(cb.desc(proyecto.get("codigoEntidad").get("codigoEntidad")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("codigoProyecto")) {
                        cq.orderBy(cb.desc(cb.coalesce(proyecto.get("codigo"), -1)));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("nombreProyecto")) {
                        cq.orderBy(cb.desc(proyecto.get("nombre")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstado")) {
                        cq.orderBy(cb.desc(proyecto.get("idLsEstado").get("idArgumento")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("stringLsEstado")) {
                        cq.orderBy(cb.desc(proyecto.get("idLsEstado").get("resultado")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaEstado")) {
                        cq.orderBy(cb.desc(proyecto.get("fechaEstado")), cb.desc(proyecto.get("codigo")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaVersion")) {
                        cq.orderBy(cb.desc(proyecto.get("fechaVersion")), cb.desc(proyecto.get("codigo")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEtapa")) {
                        cq.orderBy(cb.desc(proyecto.get("idLsEtapa").get("idArgumento")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("stringLsEtapa")) {
                        cq.orderBy(cb.desc(proyecto.get("idLsEtapa").get("resultado")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("version")) {
                        cq.orderBy(cb.desc(cb.coalesce(proyecto.get("version"), -1)), cb.desc(proyecto.get("codigo")),
                                cb.desc(proyecto.get("idPlanDesarrollo").get("idPlanDesarrollo")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("actualizado")) {
                        cq.orderBy(cb.desc(proyecto.get("actualizado")), cb.desc(proyecto.get("codigo")));
                    } else if(bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("stringSector")){
                        Subquery<String> subquery = cq.subquery(String.class);
                        Root<ReporteEntidad> rootEntidad = subquery.from(ReporteEntidad.class);
                        subquery.select(rootEntidad.get("codigoSector"));
                        subquery.where(
                                cb.equal(rootEntidad.get("codigoDistrital"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                                cb.notLike(rootEntidad.get("codigoDistrital"), "00__")
                        );
                        Subquery<String> subquery1 = cq.subquery(String.class);
                        Root<ReporteSector> subquerySector1 = subquery1.from(ReporteSector.class);
                        subquery1.select(subquerySector1.get("descripcion"));
                        subquery1.where(cb.equal(subquery, subquerySector1.get("codigoSector")));
                        Subquery<Long> subquery2a = cq.subquery(Long.class);
                        Root<BpProyInvLinea> subquerySector2a = subquery2a.from(BpProyInvLinea.class);
                        subquery2a.select(cb.min(subquerySector2a.get("idLineaInversion").get("idLineaInversion")));
                        subquery2a.where(cb.equal(subquerySector2a.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion")));
                        Subquery<String> subquery2 = cq.subquery(String.class);
                        Root<BpProyInvLinea> subquerySector2 = subquery2.from(BpProyInvLinea.class);
                        subquery2.select(subquerySector2.get("idLineaInversion").get("idLsSector").get("resultado"));
                        subquery2.where(
                                cb.equal(subquerySector2.get("idLineaInversion").get("idLineaInversion"), subquery2a),
                                cb.equal(subquerySector2.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion"))
                        );
                        cq.orderBy(cb.desc(cb.concat(cb.coalesce(subquery2, ""), cb.coalesce(subquery1, "-"))));
                    } else if(bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("stringstipoProy")){
                        Subquery<Long> subquery1 = cq.subquery(Long.class);
                        Root<BpProyInvTipo> subqueryTipoProy1 = subquery1.from(BpProyInvTipo.class);
                        subquery1.select(cb.min(subqueryTipoProy1.get("idLsTipo").get("idArgumento")));
                        subquery1.where(cb.equal(subqueryTipoProy1.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion")));
                        Subquery<String> subquery = cq.subquery(String.class);
                        Root<BpProyInvTipo> subqueryTipoProy = subquery.from(BpProyInvTipo.class);
                        subquery.select(subqueryTipoProy.get("idLsTipo").get("resultado"));
                        subquery.where(
                                cb.equal(subqueryTipoProy.get("idProyInversion").get("idProyInversion"), proyecto.get("idProyInversion")),
                                cb.equal(subqueryTipoProy.get("idLsTipo").get("idArgumento"), subquery1)
                        );
                        cq.orderBy(cb.desc(cb.coalesce(subquery, "-")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("versionUltimaVersionOficialFichaEbi")) {
                        Subquery<Long> subquery = cq.subquery(Long.class);
                        Root<BpProyectoInversion> subqueryProyecto = subquery.from(BpProyectoInversion.class);
                        subquery.select(cb.max(subqueryProyecto.get("version")));
                        subquery.where(
                                cb.equal(subqueryProyecto.get("codigo"), proyecto.get("codigo")),
                                cb.equal(subqueryProyecto.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                                cb.equal(subqueryProyecto.get("idLsEstado").get("idArgumento"), proyecto.get("idLsEstado").get("idArgumento")),
                                cb.equal(subqueryProyecto.get("actualizado"), 0L)
                        );
                        cq.orderBy(cb.desc(cb.coalesce(subquery, -1)), cb.desc(proyecto.get("codigo")));
                    } else if (bpProyectoInversionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaVersionUltimaVersionOficialFichaEbi")) {
                        Subquery<Long> subquery = cq.subquery(Long.class);
                        Root<BpProyectoInversion> subqueryProyecto = subquery.from(BpProyectoInversion.class);
                        subquery.select(cb.max(subqueryProyecto.get("version")));
                        subquery.where(
                                cb.equal(subqueryProyecto.get("codigo"), proyecto.get("codigo")),
                                cb.equal(subqueryProyecto.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                                cb.equal(subqueryProyecto.get("idLsEstado").get("idArgumento"), proyecto.get("idLsEstado").get("idArgumento")),
                                cb.equal(subqueryProyecto.get("actualizado"), 0L)
                        );
                        Subquery<Timestamp> subquery1 = cq.subquery(Timestamp.class);
                        Root<BpProyectoInversion> subqueryProyecto1 = subquery1.from(BpProyectoInversion.class);
                        subquery1.select(cb.greatest(subqueryProyecto1.<Timestamp>get("fechaVersion")));
                        subquery1.where(
                                cb.equal(subqueryProyecto1.get("codigo"), proyecto.get("codigo")),
                                cb.equal(subqueryProyecto1.get("codigoEntidad").get("codigoEntidad"), proyecto.get("codigoEntidad").get("codigoEntidad")),
                                cb.equal(subqueryProyecto1.get("idLsEstado").get("idArgumento"), proyecto.get("idLsEstado").get("idArgumento")),
                                cb.equal(subqueryProyecto1.get("version"), subquery),
                                cb.equal(subqueryProyecto1.get("actualizado"), 0L)
                        );
                        cq.orderBy(cb.desc(cb.coalesce(subquery1, new Timestamp(0L))));
                    } else {
                        cq.orderBy(cb.desc(proyecto.get(bpProyectoInversionDTO.getColumnaOrdenar())));
                    }
                }
            }
        } else {
            cq.orderBy(cb.desc(proyecto.get("idProyInversion")));
        }

        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(BpProyectoInversion.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public List<BpProyectoInversion> consultarTodosBpProyectoInversionPorEstado(String resultado,
                                                                                String codigoEntidad) {

        return bpProyectoInversionRepository.obtenerTodosBpProyectoInversionPorEstado(resultado, codigoEntidad);
    }

    @Override
    public List<BpProyectoInversion> consultarTodosBpProyectoInversionActualizar(Long idLsEstado1, Long idLsEstado2) {
        return bpProyectoInversionRepository.obtenerTodosBpProyectoInversionActualizar(idLsEstado1, idLsEstado2);
    }

    @Override
    public List<BpProyectoInversion> consultarTodosBpProyectoInversionPorEntidad(String codigoEntidad) {
        return bpProyectoInversionRepository.obtenerTodosBpProyectoInversionPorEntidad(codigoEntidad);
    }

    @Override
    public List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorEntidadNoActualizados(String codigoEntidad) {
        return bpProyectoInversionRepository.obtenerTodosBpProyectoInversionPorEntidadNoActualizados(codigoEntidad);
    }

    @Override
    public List<BpProyectoInversion> obtenerPorNombre(String nombre) {
        return bpProyectoInversionRepository.obtenerPorNombre(nombre);
    }

    @Override
    public List<BpProyectoInversion> consultarTodosBpProyectoInversionPorCodigoyIdPdd(Long codigo,
                                                                                      Long idPlanDesarrollo) throws SpddExceptions {
        return bpProyectoInversionRepository.obtenerPorCodigoYPDD(codigo, idPlanDesarrollo);
    }

    @Override
    public List<BpProyectoInversion> obtenerTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(String nombreUsuario) {
        return bpProyectoInversionRepository.obtenerTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(nombreUsuario);
    }

    @Override
    public Long realizarVersionamientoDeBpProyectoInversion(Long idProyInversion) {
        return bpProyectoInversionRepository.realizarVersionamientoDeBpProyectoInversion(idProyInversion);
    }

    @Override
    public void realizarCopiaCronogramaTareasVersionamiento(Long idProyInversion, Long idProyInversionNuevo) {
        bpProyectoInversionRepository.realizarCopiaCronogramaTareasVersionamiento(idProyInversion, idProyInversionNuevo);
    }

    @Override
    public List<BpProyectoInversion> consultarTodosBpProyectoInversioPorActualizado(Long idLsEstado1, Long idLsEstado2,
                                                                                    Long actualizado, String codigoEntidad) {
        return bpProyectoInversionRepository.obtenerTodosBpProyectoInversionPorActualizado(idLsEstado1, idLsEstado2,
                actualizado, codigoEntidad);
    }

    @Override
    public BpProyectoInversion consultarBpProyectoInversionPorNombrePOAI(String nombrePoai, Long idProyInversion) {

        return bpProyectoInversionRepository.obtenerPorNombrePOAI(nombrePoai, idProyInversion);
    }

    @Override
    public List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorCodigoEntidadYIdPdd(String codigoEntidad,
                                                                                           Long idPlanDesarrollo) {
        return bpProyectoInversionRepository.obtenerTodosBpProyectoInversionPorCodigoEntidadYIdPdd(codigoEntidad,
                idPlanDesarrollo);
    }

    @Override
    public List<BpProyectoInversion> consultarTodosBpProyectoInversionParaArmonizacion(String codigoEntidad,
                                                                                       Long idPddSaliente) {
        return bpProyectoInversionRepository.obtenerTodosParaArmonizacion(codigoEntidad, idPddSaliente);
    }

    @Override
    public List<BpProyectoInversion> consultarTodosBpProyectoInversionParaArmonizacionPorEstadoProyecto(
            String codigoEntidad, Long pddId, List<Long> idEstadoProyecto) {
        return bpProyectoInversionRepository.obtenerTodosBpProyectoInversionParaArmonizacionPorEstadoProyecto(
                codigoEntidad, pddId, idEstadoProyecto);
    }

    @Override
    public List<BpProyectoInversion> obtenerUltimaVersionProyectoInversionPorCodigoEntidadIdPdd(String codigoEntidad, Long idPlanDesarrollo) {
        return bpProyectoInversionRepository.obtenerUltimaVersionProyectoInversionPorCodigoEntidadIdPdd(codigoEntidad, idPlanDesarrollo);
    }

    @Override
    public Long consultarBpProyectoInversionPorIdActividad(Long idActividad) {
        return bpProyectoInversionRepository.consultarBpProyectoInversionPorIdActividad(idActividad);
    }

    @Override
    public List<BpProyectoInversion> consultarTodosBpProyectoInversionPorIdPlanDesarrollo(Long idPlanDesarrollo) {
        return bpProyectoInversionRepository.obtenerTodosPorIdPlanDesarrollo(idPlanDesarrollo);
    }

    @Override
    public BpProyectoInversion obtenerPorCodigoEntidadYCodigo(String codigoEntidad, Long codigoProyecto) {
        return bpProyectoInversionRepository.obtenerPorCodigoEntidadYCodigo(codigoEntidad, codigoProyecto);
    }

    @Override
    public List<BpProyectoInversion> obtenerTodosPorCodigoEntidadYCodigo(String codigoEntidad, Long codigoProyecto) {
        return bpProyectoInversionRepository.obtenerTodosPorCodigoEntidadYCodigo(codigoEntidad, codigoProyecto);
    }

    @Override
    public List<BpProyectoInversion> actualizarTodosBpProyectoInversion(List<BpProyectoInversion> lista) {
        return (List<BpProyectoInversion>) bpProyectoInversionRepository.saveAll(lista);
    }

    @Override
    public List<Long> consultarInconsitenciaSinActividadesAsociadas() {
        return bpProyectoInversionRepository.consultarInconsitenciaSinActividadesAsociadas();
    }

    @Override
    public List<Long> consultarInconsistenciasGruposEtarios() {

        return bpProyectoInversionRepository.consultarInconsistenciasGruposEtarios();
    }

    @Override
    public List<Long> consultarInconsistenciasUbicacionesSinAsociacion() {

        return bpProyectoInversionRepository.consultarInconsistenciasUbicacionesSinAsociacion();
    }

    @Override
    public List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(
            Long idPlanDesarrollo, String codigoEntidad, Long idLsEstado) {

        return bpProyectoInversionRepository.obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(
                idPlanDesarrollo, codigoEntidad, idLsEstado);
    }

    @Override
    public List<Long> consultarIncosistenciasPoliticasPublicas() {

        return bpProyectoInversionRepository.consultarIncosistenciasPoliticasPublicas();
    }

    @Override
    public List<Long> consultarInconsistenciaGruposEtnicos() {

        return bpProyectoInversionRepository.consultarInconsistenciaGruposEtnicos();
    }

    @Override
    public List<Long> consultarInconsistencia01Cus046() {

        return bpProyectoInversionRepository.consultarInconsistencia01Cus046();
    }

    @Override
    public List<Long> consultarInconsistencia03Cus046() {

        return bpProyectoInversionRepository.consultarInconsistencia03Cus046();
    }

    @Override
    public List<Long> consultarInconsistencias06Cus046() {

        return bpProyectoInversionRepository.consultarInconsistencias06Cus046();
    }

    @Override
    public List<GeoLimit> consultarUbicacionesInversionPorIdProyectoInversion(GeoLimitTxDTO geoLimitTxDTO) {
        return bpProyectoInversionRepository.consultarUbicacionesInversionPorIdProyectoInversion(geoLimitTxDTO.getIdProyInversion());
    }

    @Override
    public List<BpProyectoInversion> consultarBpProyectoInversionConNombrePoai(Long idPlanDesarrollo) {
        return bpProyectoInversionRepository.consultarBpProyectoInversionConNombrePoai(idPlanDesarrollo);
    }

    @Override
    public List<Long> obtenerCodigosPorIdProyectos(List<Long> idProyectos, String codigoEntidad, Long idPlanDesarrollo) {
        return bpProyectoInversionRepository.obtenerCodigosPorIdProyectos(idProyectos, codigoEntidad, idPlanDesarrollo);
    }

    @Override
    public List<Long> obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(List<Long> codigosProyecto, Long idPlanDesarrollo, String codigoEntidad, List<Long> idPlanesApertura, List<Long> idPlanesValidacion) {
        return bpProyectoInversionRepository.obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(codigosProyecto, idPlanDesarrollo, codigoEntidad, idPlanesApertura, idPlanesValidacion);
    }

    @Override
    public List<BpProyectoInversion> consultarProyectosRegistradosPorProyectoAsc(Long idProyInversion, Long estadoRegistrado) {
        return bpProyectoInversionRepository.consultarProyectosRegistradosPorProyectoAsc(idProyInversion, estadoRegistrado);
    }

    @Override
    public List<BpProyectoInversion> obtenerProyectosPOAIHistoricosPorIdApertura(Long idPlanApertura) {
        return bpProyectoInversionRepository.obtenerProyectosPOAIHistoricosPorIdApertura(idPlanApertura);
    }
}
