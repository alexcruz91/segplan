--------------------------------------------------------
--  DDL for Procedure SP_SPDD_CAL_POND_MPINDENT
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_CAL_POND_MPINDENT" (p_idMetaProdIndicador IN NUMBER) AS
    c_mpIndicadorEntidad SYS_REFCURSOR;
    v_mpIndicadorEntidad SPDD_PDD_MP_INDICADOR_ENTIDAD%ROWTYPE;
    v_total_magnitud NUMBER(30,2);
BEGIN
    /*
     * Procedimiento que permite caluclar la ponderacion de la tabla MpIndicadorEntidad dependiendo de la magnitud. Este procedimiento se
     * ejecuta cuando el padre de un MpIndicadorEntidad tiene la opcion de "No Agrega"
     */
    SELECT sum(magnitud) INTO v_total_magnitud FROM SPDD_PDD_MP_INDICADOR_ENTIDAD WHERE id_meta_prod_ind = p_idMetaProdIndicador;


    OPEN c_mpIndicadorEntidad FOR SELECT * FROM SPDD_PDD_MP_INDICADOR_ENTIDAD WHERE id_meta_prod_ind = p_idMetaProdIndicador;
    LOOP
    FETCH c_mpIndicadorEntidad INTO v_mpIndicadorEntidad;
    EXIT WHEN c_mpIndicadorEntidad%NOTFOUND;

        UPDATE SPDD_PDD_MP_INDICADOR_ENTIDAD SET PONDERACION = (v_mpIndicadorEntidad.MAGNITUD / v_total_magnitud) *100 WHERE ID_MP_IND_ENTIDAD = v_mpIndicadorEntidad.ID_MP_IND_ENTIDAD;

       --Se actualizar el historico
      	UPDATE SPDD_PDD_MP_INDICADOR_ENTIDAD_HIS_ 
        SET PONDERACION = (v_mpIndicadorEntidad.MAGNITUD / v_total_magnitud) *100
        WHERE ID_MP_IND_ENTIDAD = v_mpIndicadorEntidad.ID_MP_IND_ENTIDAD
        AND VIGENCIA >= (SELECT spg.ARGUMENTO  from  SPDD_PARAMETRO_GENERAL spg where spg.NOMBRE = 'ANIO_VIGENTE');

    END LOOP;
    CLOSE c_mpIndicadorEntidad;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_CAL_POND_MPINDENT" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_CAL_POND_MPINDENT" TO "SPDD_CONSULTA"
