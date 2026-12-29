--  1 | VC_AVANCE_RECURSOS_PROYECTO_PG
        --1.1 |FK_VC_AVAN_REC_PG_PDD_GEO_01    | ID_GEO_UBI_PG
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG
            ADD CONSTRAINT FK_VC_AVAN_REC_PG_PDD_GEO_01 FOREIGN KEY
            (
              ID_GEO_UBIC_PG 
            )
            REFERENCES SPDD_GEO_UBICACION_PG
            (
              OBJECTID 
            )
            ENABLE;
        --1.2 |FK_VC_AVAN_REC_SPDD_PDD_01        | ID_PDD
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG
            ADD CONSTRAINT FK_VC_AVAN_REC_SPDD_PDD_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDD
            (
            ID_PLAN_DESARROLLO 
            )
            ENABLE; 
        --1.3 |FK_VC_AVAN_REC_SPDD_PDL_01        | ID_PDL.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG
            ADD CONSTRAINT FK_VC_AVAN_REC_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDL 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;
        --1.5 |FK_VC_AVAN_REC_SPDD_PRO_ACT_01    | ID_ACTIVIDAD.           
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG
            ADD CONSTRAINT FK_VC_AVAN_REC_SPDD_PRO_ACT_01 FOREIGN KEY
            (
            ID_ACTIVIDAD 
            )
            REFERENCES SPDD_BP_PROY_INV_ACTIVIDAD
            (
            ID_ACTIVIDAD 
            )
            ENABLE;
        --1.9 |FK_VC_AVAN_REC_SPDD_ENT_01        | ID_ENTIDAD.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG
            ADD CONSTRAINT FK_VC_AVAN_REC_SPDD_ENT_01 FOREIGN KEY
            (
            ID_ENTIDAD 
            )
            REFERENCES SPDD_ENTIDAD
            (
            CODIGO_ENTIDAD 
            )
            ENABLE;
        --1.10|FK_VC_AVAN_REC_SPDD_SEC_01        | ID_SECTOR.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG
            ADD CONSTRAINT FK_VC_AVAN_REC_SPDD_SEC_01 FOREIGN KEY
            (
            ID_SECTOR 
            )
            REFERENCES SPDD_REPORTE_SECTOR
            (
            CODIGO_SECTOR 
            )
            ENABLE;
        --1.24|FK_VC_AVAN_REC_SPDD_PDD_TEM_01    | ID_TEMA
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG
            ADD CONSTRAINT FK_VC_AVAN_REC_SPDD_PDD_TEM_01 FOREIGN KEY
            (
            ID_TEMA 
            )
            REFERENCES SPDD_PDD_TEMA_TRANSVERSAL
            (
            ID_TEMA 
            )
            ENABLE;
-------------------------------------------------------------------------------------
-- 2 | VC_AVANCE_RECURSOS_PROYECTO_PG_VISOR
        --2.01|FK_VC_AVAN_REC_V_PG_PDD_GEO_01         | ID_GEO_UBI_PG
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG_VISOR
            ADD CONSTRAINT FK_VC_AVAN_REC_V_PG_PDD_GEO_01 FOREIGN KEY
            (
              ID_GEO_UBIC_PG 
            )
            REFERENCES SPDD_GEO_UBICACION_PG
            (
              OBJECTID 
            )
            ENABLE;
        
        --2.05|FK_VC_AVAN_REC_V_SPDD_PRO_ACT_01     | ID_ACTIVIDAD.           
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG_VISOR
            ADD CONSTRAINT FK_VC_AVAN_REC_V_SPDD_PRO_ACT_01 FOREIGN KEY
            (
            ID_ACTIVIDAD 
            )
            REFERENCES SPDD_BP_PROY_INV_ACTIVIDAD
            (
            ID_ACTIVIDAD 
            )
            ENABLE;
        --2.09|FK_VC_AVAN_REC_V_SPDD_ENT_01          | ID_ENTIDAD.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG_VISOR
            ADD CONSTRAINT FK_VC_AVAN_REC_V_SPDD_ENT_01 FOREIGN KEY
            (
            ID_ENTIDAD 
            )
            REFERENCES SPDD_ENTIDAD
            (
            CODIGO_ENTIDAD 
            )
            ENABLE;
        --2.10|FK_VC_AVAN_REC_V_SPDD_SEC_01           | ID_SECTOR.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG_VISOR
            ADD CONSTRAINT FK_VC_AVAN_REC_V_SPDD_SEC_01 FOREIGN KEY
            (
            ID_SECTOR 
            )
            REFERENCES SPDD_REPORTE_SECTOR
            (
            CODIGO_SECTOR 
            )
            ENABLE;
 
        --2.24|FK_VC_AVAN_REC_V_SPDD_PDD_TEM_01     | ID_TEMA
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PG_VISOR
            ADD CONSTRAINT FK_VC_AVAN_REC_V_SPDD_PDD_TEM_01 FOREIGN KEY
            (
            ID_TEMA 
            )
            REFERENCES SPDD_PDD_TEMA_TRANSVERSAL
            (
            ID_TEMA 
            )
            ENABLE;
-------------------------------------------------------------------------------------
-- 3 | VC_AVANCE_RECURSOS_PROYECTO_PL
        --3.01|FK_VC_AVAN_R_PRO_PL_PDD_GEO_01         | ID_GEO_UBI_PG
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL
            ADD CONSTRAINT FK_VC_AVAN_R_PRO_PL_PDD_GEO_01 FOREIGN KEY
            (
              ID_GEO_UBIC_PL
            )
            REFERENCES SPDD_GEO_UBICACION_PL
            (
              OBJECTID 
            )
            ENABLE;

        --3.02|FK_VC_AVAN_R_PRO_SPDD_PDD_01           | ID_PDD
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL
            ADD CONSTRAINT FK_VC_AVAN_R_PRO_SPDD_PDD_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDD
            (
            ID_PLAN_DESARROLLO 
            )
            ENABLE; 
        --3.03 |FK_VC_AVAN_R_PRO_SPDD_PDL_01          | ID_PDL.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL
            ADD CONSTRAINT FK_VC_AVAN_R_PRO_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDL 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;
        

        --3.05|FK_VC_AVAN_R_PRO_SPDD_PRO_ACT_01       | ID_ACTIVIDAD.           
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL
            ADD CONSTRAINT FK_VC_AVAN_R_PRO_SPDD_PRO_ACT_01 FOREIGN KEY
            (
            ID_ACTIVIDAD 
            )
            REFERENCES SPDD_BP_PROY_INV_ACTIVIDAD
            (
            ID_ACTIVIDAD 
            )
            ENABLE;

        --3.09|FK_VC_AVAN_R_PRO_SPDD_ENT_01           | ID_ENTIDAD.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL
            ADD CONSTRAINT FK_VC_AVAN_R_PRO_SPDD_ENT_01 FOREIGN KEY
            (
            ID_ENTIDAD 
            )
            REFERENCES SPDD_ENTIDAD
            (
            CODIGO_ENTIDAD 
            )
            ENABLE;
        --3.10|FK_VC_AVAN_R_PRO_SPDD_SEC_01           | ID_SECTOR.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL
            ADD CONSTRAINT FK_VC_AVAN_R_PRO_SPDD_SEC_01 FOREIGN KEY
            (
            ID_SECTOR 
            )
            REFERENCES SPDD_REPORTE_SECTOR
            (
            CODIGO_SECTOR 
            )
            ENABLE;
        --3.24|FK_VC_AVAN_R_PRO_SPDD_PDD_TEM_01       | ID_TEMA
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL
            ADD CONSTRAINT FK_VC_AVAN_R_PRO_SPDD_PDD_TEM_01 FOREIGN KEY
            (
            ID_TEMA 
            )
            REFERENCES SPDD_PDD_TEMA_TRANSVERSAL
            (
            ID_TEMA 
            )
            ENABLE;

        --3.25|FK_VC_AVAN_R_PRO_SPDD_PDD_PRO_01       | ID_PROY_INVERSION.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL
            ADD CONSTRAINT FK_VC_AVAN_R_PRO_SPDD_PDD_PRO_01 FOREIGN KEY
            (
            ID_PROY_INVERSION
            )
            REFERENCES SPDD_BP_PROYECTO_INVERSION
            (
            ID_PROY_INVERSION 
            )
            ENABLE;     
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL
            ADD CONSTRAINT FK_VC_AVAN_R_PRO_SPDD_PDD_PRO_01 FOREIGN KEY
            (
            ID_PROY_INVERSION
            )
            REFERENCES SPDD_BP_PROYECTO_INVERSION
            (
            ID_PROY_INVERSION 
            )
            ENABLE;
-- 4 | VC_AVANCE_RECURSOS_PROYECTO_PL_VISOR
        --4.01|FK_VC_AVAN_R_VIS_PDD_GEO_01            | ID_GEO_UBI_PG
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL_VISOR
            ADD CONSTRAINT FK_VC_AVAN_R_VIS_PDD_GEO_01 FOREIGN KEY
            (
              ID_GEO_UBIC_PL 
            )
            REFERENCES SPDD_GEO_UBICACION_PL
            (
              OBJECTID 
            )
            ENABLE;        
        --4.05|FK_VC_AVAN_R_VIS_SPDD_PRO_ACT_01       | ID_ACTIVIDAD.           
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL_VISOR
            ADD CONSTRAINT FK_VC_AVAN_R_VIS_SPDD_PRO_ACT_01 FOREIGN KEY
            (
            ID_ACTIVIDAD 
            )
            REFERENCES SPDD_BP_PROY_INV_ACTIVIDAD
            (
            ID_ACTIVIDAD 
            )
            ENABLE;
        --4.09|FK_VC_AVA_REC_PL_V_SPDD_ENT_01         | ID_ENTIDAD.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL_VISOR
            ADD CONSTRAINT FK_VC_AVA_REC_PL_V_SPDD_ENT_01 FOREIGN KEY
            (
            ID_ENTIDAD 
            )
            REFERENCES SPDD_ENTIDAD
            (
            CODIGO_ENTIDAD 
            )
            ENABLE;        
        --4.10|FK_VC_AVAN_R_VIS_SPDD_SEC_01           | ID_SECTOR.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL_VISOR
            ADD CONSTRAINT FK_VC_AVAN_R_VIS_SPDD_SEC_01 FOREIGN KEY
            (
            ID_SECTOR 
            )
            REFERENCES SPDD_REPORTE_SECTOR
            (
            CODIGO_SECTOR 
            )
            ENABLE;
        --4.24|FK_VC_AVAN_R_VIS_SPDD_PDD_TEM_01       | ID_TEMA
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PL_VISOR
            ADD CONSTRAINT FK_VC_AVAN_R_VIS_SPDD_PDD_TEM_01 FOREIGN KEY
            (
            ID_TEMA 
            )
            REFERENCES SPDD_PDD_TEMA_TRANSVERSAL
            (
            ID_TEMA 
            )
            ENABLE;
-- 5 | VC_AVANCE_RECURSOS_PROYECTO_PT
        --5.01|FK_VC_AVAN_PRO_PT_PL_PDD_GEO_01         | ID_GEO_UBI_PG
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_PL_PDD_GEO_01 FOREIGN KEY
            (
              ID_GEO_UBIC_PT
            )
            REFERENCES SPDD_GEO_UBICACION_PT
            (
              OBJECTID 
            )
            ENABLE;        
        --5.02|FK_VC_AVAN_PRO_PT_PDD_01                | ID_PDD
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_PDD_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDD
            (
            ID_PLAN_DESARROLLO 
            )
            ENABLE; 

        --5.03|FK_VC_AVAN_PRO_PT_SPDD_PDL_01          | ID_PDL.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDL 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;
        

        --5.05|FK_VC_AVAN_PRO_PT_PRO_ACT_01            | ID_ACTIVIDAD.           
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_PRO_ACT_01 FOREIGN KEY
            (
            ID_ACTIVIDAD 
            )
            REFERENCES SPDD_BP_PROY_INV_ACTIVIDAD
            (
            ID_ACTIVIDAD 
            )
            ENABLE;

        --5.09|FK_VC_AVAN_PRO_PT_SPDD_ENT_01           | ID_ENTIDAD.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_SPDD_ENT_01 FOREIGN KEY
            (
            ID_ENTIDAD 
            )
            REFERENCES SPDD_ENTIDAD
            (
            CODIGO_ENTIDAD 
            )
            ENABLE;
        --5.10|FK_VC_AVAN_PRO_PT_SPDD_SEC_01           | ID_SECTOR.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_SPDD_SEC_01 FOREIGN KEY
            (
            ID_SECTOR 
            )
            REFERENCES SPDD_REPORTE_SECTOR
            (
            CODIGO_SECTOR 
            )
            ENABLE;
        --5.24|FK_VC_AVAN_PRO_PT_PDD_TEM_01            | ID_TEMA
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_PDD_TEM_01 FOREIGN KEY
            (
            ID_TEMA 
            )
            REFERENCES SPDD_PDD_TEMA_TRANSVERSAL
            (
            ID_TEMA 
            )
            ENABLE;

        --5.25|FK_VC_AVAN_PRO_PT_SPDD_PRO_01       | ID_PROY_INVERSION.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_SPDD_PRO_01 FOREIGN KEY
            (
            ID_PROY_INVERSION
            )
            REFERENCES SPDD_BP_PROYECTO_INVERSION
            (
            ID_PROY_INVERSION 
            )
            ENABLE;
-------------------------------------------------------------------------------------
-- 6 | VC_AVANCE_RECURSOS_PROYECTO_PT_VISOR
        --6.01|FK_VC_AVAN_PRO_PT_V_PDD_GEO_1            | ID_GEO_UBI_PG
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT_VISOR
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_V_PDD_GEO_1 FOREIGN KEY
            (
              ID_GEO_UBIC_PT 
            )
            REFERENCES SPDD_GEO_UBICACION_PT
            (
              OBJECTID 
            )
            ENABLE;              
        --6.05|FK_VC_AVAN_PRO_PT_V_PRO_ACT_01          | ID_ACTIVIDAD.           
             ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT_VISOR
                ADD CONSTRAINT FK_VC_AVAN_PRO_PT_V_PRO_ACT_01 FOREIGN KEY
                (
                ID_ACTIVIDAD 
                )
                REFERENCES SPDD_BP_PROY_INV_ACTIVIDAD
                (
                ID_ACTIVIDAD 
                )
                ENABLE;
        --6.09|FK_VC_AVAN_PRO_PT_V_SPDD_ENT_01           | ID_ENTIDAD.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT_VISOR
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_V_SPDD_ENT_01 FOREIGN KEY
            (
            ID_ENTIDAD 
            )
            REFERENCES SPDD_ENTIDAD
            (
            CODIGO_ENTIDAD 
            )
            ENABLE;
        --6.10|FK_VC_AVAN_PRO_PT_V_SPDD_SEC_01           | ID_SECTOR.        
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT_VISOR
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_V_SPDD_SEC_01 FOREIGN KEY
            (
            ID_SECTOR 
            )
            REFERENCES SPDD_REPORTE_SECTOR
            (
            CODIGO_SECTOR 
            )
            ENABLE;
        
        --6.24|FK_VC_AVAN_PRO_PT_V_PDD_TEM_01          | ID_TEMA
            ALTER TABLE VC_AVANCE_RECURSOS_PROYECTO_PT_VISOR
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_V_PDD_TEM_01 FOREIGN KEY
            (
            ID_TEMA 
            )
            REFERENCES SPDD_PDD_TEMA_TRANSVERSAL
            (
            ID_TEMA 
            )
            ENABLE;
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------
-- 7 | V_PLAN_DESARROLLO_NIVEL
        --1.3|FK_V_PLAN_DES_NIVEL_SPDD_PDD_01   | ID_PLAN_DESARROLLO 
            ALTER TABLE V_PLAN_DESARROLLO_NIVEL
            ADD CONSTRAINT FK_V_PLAN_DES_NIVEL_SPDD_PDD_01 FOREIGN KEY
            (
                ID_PLAN_DESARROLLO 
            )
            REFERENCES SPDD_PDD
            (
                ID_PLAN_DESARROLLO 
            )
            ENABLE;
        --1.4|FK_V_PLAN_DES_N_SPDD_PDD_NIV_01   | ID_PDD_NIVEL 
            ALTER TABLE V_PLAN_DESARROLLO_NIVEL
            ADD CONSTRAINT FK_V_PLAN_DES_N_SPDD_PDD_NIV_01 FOREIGN KEY
            (
                ID_PDD_NIVEL 
            )
            REFERENCES SPDD_PDD_NIVEL
            (
                ID_PDD_NIVEL 
            )
            ENABLE;
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------
-- 9 | SPDD_PA_AVANCE_RECURSO_PROY_PG_VISOR
        --1.1|FK_VC_AVAN_PRO_PG_V_PDD_GEO_01    | ID_GEO_UBIC_PG
            ALTER TABLE SPDD_PA_AVANCE_RECURSO_PROY_PG_VISOR
            ADD CONSTRAINT FK_VC_AVAN_PRO_PG_V_PDD_GEO_01 FOREIGN KEY
            (
              ID_GEO_UBI_PG 
            )
            REFERENCES SPDD_GEO_UBICACION_PG
            (
              OBJECTID 
            )
            ENABLE;
-- 10| SPDD_PA_AVANCE_RECURSO_PROY_PL
        --1.1|FK_VC_AVAN_PRO_PL_V_PDD_GEO_01    | ID_GEO_UBIC_PL
            ALTER TABLE SPDD_PA_AVANCE_RECURSO_PROY_PL
            ADD CONSTRAINT FK_VC_AVAN_PRO_PL_PDD_GEO_01 FOREIGN KEY
            (
              ID_GEO_UBI_PL 
            )
            REFERENCES SPDD_GEO_UBICACION_PL
            (
              OBJECTID 
            )
            ENABLE;
-- 11| SPDD_PA_AVANCE_RECURSO_PROY_PL_VISOR
        --1.1|FK_VC_AVAN_PRO_PL_V_PDD_GEO_01    | ID_GEO_UBIC_PL
            ALTER TABLE SPDD_PA_AVANCE_RECURSO_PROY_PL_VISOR
            ADD CONSTRAINT FK_VC_AVAN_PRO_PL_V_PDD_GEO_01 FOREIGN KEY
            (
              ID_GEO_UBI_PL 
            )
            REFERENCES SPDD_GEO_UBICACION_PL
            (
              OBJECTID 
            )
            ENABLE;
-- 12| SPDD_PA_AVANCE_RECURSO_PROY_PT
        --1.1|FK_VC_AVAN_PRO_PL_V_PDD_GEO_01    | ID_GEO_UBIC_PT
            ALTER TABLE SPDD_PA_AVANCE_RECURSO_PROY_PT
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_PDD_GEO_01 FOREIGN KEY
            (
              ID_GEO_UBI_PT 
            )
            REFERENCES SPDD_GEO_UBICACION_PT
            (
              OBJECTID
            );
-- 13| SPDD_PA_AVANCE_RECURSO_PROY_PT_VISOR
        --1.1|FK_VC_AVAN_PRO_PT_V_PDD_GEO_01    | ID_GEO_UBIC_PT
            ALTER TABLE SPDD_PA_AVANCE_RECURSO_PROY_PT_VISOR
            ADD CONSTRAINT FK_VC_AVAN_PRO_PT_V_PDD_GEO_01 FOREIGN KEY
            (
              ID_GEO_UBI_PT 
            )
            REFERENCES SPDD_GEO_UBICACION_PT
            (
              OBJECTID
            )
            ENABLE;
----------------------------------------------------------------------------------
-- 14| SPDD_AVANCE_FINANCIE_PLAN_DESA
        --1.1|FK_VC_AVAN_FIN_PL_SPDD_PDD_01        | ID_PDD
            ALTER TABLE SPDD_AVANCE_FINANCIE_PLAN_DESA
            ADD CONSTRAINT FK_VC_AVAN_FIN_PL_SPDD_PDD_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDD
            (
            ID_PLAN_DESARROLLO 
            )
            ENABLE; 
        --1.2|FK_VC_AVAN_FIN_PL_SPDD_PDL_01        | ID_PDL
            ALTER TABLE SPDD_AVANCE_FINANCIE_PLAN_DESA
            ADD CONSTRAINT FK_VC_AVAN_FIN_PL_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;   
-- 15| SPDD_AVANCE_FINANCIE_PLAN_DESA_VISOR
        --1.2|FK_VC_AVAN_FIN_PL_SPDD_PDL_01        | ID_PDL
            ALTER TABLE SPDD_AVANCE_FINANCIE_PLAN_DESA_VISOR
            ADD CONSTRAINT FK_VC_AVAN_FIN_PL_V_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;    
-- 16| SPDD_AVANCE_FISICO_PLAN_DESA
        --1.1|FK_VC_AVAN_FIS_PL_V_SPDD_PDD_01      | ID_PDD
            ALTER TABLE SPDD_AVANCE_FISICO_PLAN_DESA
            ADD CONSTRAINT FK_VC_AVAN_FIS_PL_SPDD_PDD_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDD
            (
            ID_PLAN_DESARROLLO 
            )
            ENABLE; 
        --1.2|FK_VC_AVAN_FIN_PL_SPDD_PDL_01        | ID_PDL
            ALTER TABLE SPDD_AVANCE_FISICO_PLAN_DESA
            ADD CONSTRAINT FK_VC_AVAN_FIS_PL_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;    
----------------------------------------------------------------------------------
-- 17| SPDD_AVANCE_FISICO_PLAN_DESA_VISOR
        --1.2|FK_VC_AVAN_FIN_PL_SPDD_PDL_01        | ID_PDL
            ALTER TABLE SPDD_AVANCE_FISICO_PLAN_DESA_VISOR
            ADD CONSTRAINT FK_VC_AVAN_FIS_PL_V_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;    
-- 18| SPDD_AVAN_FINAN_X_SEC_PLAN_DES
        --1.1|FK_VC_AVAN_X_SEC_SPDD_PDD_01        | ID_PDD
            ALTER TABLE SPDD_AVAN_FINAN_X_SEC_PLAN_DES
            ADD CONSTRAINT FK_VC_AVAN_X_SEC_SPDD_PDD_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDD
            (
            ID_PLAN_DESARROLLO 
            )
            ENABLE; 

        --1.2|FK_VC_AVAN_X_SEC_SPDD_PDL_01        | ID_PDL
            ALTER TABLE SPDD_AVAN_FINAN_X_SEC_PLAN_DES
            ADD CONSTRAINT FK_VC_AVAN_X_SEC_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;    
-- 19| SPDD_AVAN_FINAN_X_SEC_PLAN_DES_VISOR

        --1.1|FK_VC_AVAN_X_SEC_V_SPDD_PDD_01        | ID_PDD
            ALTER TABLE SPDD_AVAN_FINAN_X_SEC_PLAN_DES_VISOR
            ADD CONSTRAINT FK_VC_AVAN_X_SEC_V_SPDD_PDD_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDD
            (
            ID_PLAN_DESARROLLO 
            )
            ENABLE; 

        --1.2|FK_VC_AVAN_X_SEC_V_SPDD_PDL_01        | ID_PDL
            ALTER TABLE SPDD_AVAN_FINAN_X_SEC_PLAN_DES_VISOR
            ADD CONSTRAINT FK_VC_AVAN_X_SEC_V_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;    
-- 20| SPDD_AVAN_FISI_X_ENTI_PLAN_DES
        --1.1|FK_VC_AVAN_X_ENT_SPDD_PDD_01        | ID_PDD
            ALTER TABLE SPDD_AVAN_FISI_X_ENTI_PLAN_DES
            ADD CONSTRAINT FK_VC_AVAN_X_ENT_SPDD_PDD_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDD
            (
            ID_PLAN_DESARROLLO 
            )
            ENABLE; 

        --1.2|FK_VC_AVAN_X_ENT_SPDD_PDL_01        | ID_PDL
            ALTER TABLE SPDD_AVAN_FISI_X_ENTI_PLAN_DES
            ADD CONSTRAINT FK_VC_AVAN_X_ENT_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;    
-- 21| SPDD_AVAN_FISI_X_ENTI_PLAN_DES_VISOR
        --1.2|FK_VC_AVAN_X_ENT_V_SPDD_PDL_01        | ID_PDL
            ALTER TABLE SPDD_AVAN_FISI_X_ENTI_PLAN_DES_VISOR
            ADD CONSTRAINT FK_VC_AVAN_X_ENT_V_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;    
-- 22| SPDD_AVAN_FISI_X_NIV1_PLAN_DES
        --1.1|FK_VC_AVAN_X_NIV_SPDD_PDD_01        | ID_PDD
            ALTER TABLE SPDD_AVAN_FISI_X_NIV1_PLAN_DES
            ADD CONSTRAINT FK_VC_AVAN_X_NIV_SPDD_PDD_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDD
            (
            ID_PLAN_DESARROLLO 
            )
            ENABLE; 

        --1.2|FK_VC_AVAN_X_NIV_SPDD_PDL_01        | ID_PDL
            ALTER TABLE SPDD_AVAN_FISI_X_NIV1_PLAN_DES
            ADD CONSTRAINT FK_VC_AVAN_X_NIV_SPDD_PDL_01 FOREIGN KEY
            (
            ID_PDD 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;    
-- 23| SPDD_AVAN_FISI_X_NIV1_PLAN_DES_VISOR
        --1.2|FK_VC_AVAN_X_NIV_SPDD_PDL_V_01        | ID_PDL
            ALTER TABLE SPDD_AVAN_FISI_X_NIV1_PLAN_DES_VISOR
            ADD CONSTRAINT FK_VC_AVAN_X_NIV_SPDD_PDL_V_01 FOREIGN KEY
            (
            ID_PDL 
            )
            REFERENCES SPDD_PDL
            (
            ID_PLAN_LOCAL 
            )
            ENABLE;    