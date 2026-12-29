--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVPOBL
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVPOBL" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    --Cursor de Bp_Proy_Inv_Poblacion
    c_BpProyInvPoblacion SYS_REFCURSOR;
    v_BpProyInvPoblacion SPDD_BP_PROY_INV_POBLACION%ROWTYPE;
    v_id_poblacion_nuevo SPDD_BP_PROY_INV_POBLACION.ID_POBLACION%TYPE;

    --Cursor de Bp_Proy_Inv_Etnico
    c_BpProyInvEtnico SYS_REFCURSOR;
    v_BpProyInvEtnico SPDD_BP_PROY_INV_ETNICO%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tablas relacionadas BpProyInvPoblacion y BpProyInvEtnico
    */
    OPEN c_BpProyInvPoblacion FOR SELECT * FROM SPDD_BP_PROY_INV_POBLACION WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvPoblacion INTO v_BpProyInvPoblacion;
    EXIT WHEN c_BpProyInvPoblacion%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_POBLACION(
        ID_POBLACION,
        ID_LS_ETARIO,
        NUMERO,
        DESCRIPCION,
        ID_PROY_INVERSION,
        ID_POBLACION_PADRE
        ) VALUES(
        NULL,            
        v_BpProyInvPoblacion.ID_LS_ETARIO,
        v_BpProyInvPoblacion.NUMERO,
        v_BpProyInvPoblacion.DESCRIPCION,
        p_idProyInversionNuevo,
        v_BpProyInvPoblacion.ID_POBLACION
        ) RETURNING ID_POBLACION INTO v_id_poblacion_nuevo;

        OPEN c_BpProyInvEtnico FOR SELECT * FROM SPDD_BP_PROY_INV_ETNICO WHERE ID_POBLACION = v_BpProyInvPoblacion.ID_POBLACION;
        LOOP
        FETCH c_BpProyInvEtnico INTO v_BpProyInvEtnico;
        EXIT WHEN c_BpProyInvEtnico%NOTFOUND;
            INSERT INTO SPDD_BP_PROY_INV_ETNICO(
            ID_ETNICO,
            ID_LS_ETNICO,
            NUMERO,
            DESCRIPCION,
            ID_POBLACION,
            ID_ETNICO_PADRE
            ) VALUES (
            NULL,
            v_BpProyInvEtnico.ID_LS_ETNICO,
            v_BpProyInvEtnico.NUMERO,
            v_BpProyInvEtnico.DESCRIPCION,
            v_id_poblacion_nuevo,
            v_BpProyInvEtnico.ID_ETNICO
            );            
        END LOOP;
        CLOSE c_BpProyInvEtnico;


    END LOOP;
    CLOSE c_BpProyInvPoblacion;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVPOBL" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVPOBL" TO "SPDD_CONSULTA"
