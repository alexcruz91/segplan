--------------------------------------------------------
--  DDL for View V_VC_DOMINIOS_ESTRUCTURA_PDD
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_VC_DOMINIOS_ESTRUCTURA_PDD" ("ID", "CODIGO", "NOMBRE", "FILTRO") AS SELECT id_plan_desarrollo, id_plan_desarrollo, nombre_plan, 'PDD' 
  FROM SPDD_PDD WHERE id_ls_estado_plan = (
            SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PDD_ESTADO_VIGENTE')
  
  UNION
  
  SELECT id_plan_local, consecutivo, nombre_plan, 'PDL' 
  FROM SPDD_PDL WHERE id_ls_estado_plan = (
    SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PDL_ESTADO_VIGENTE') AND 
    id_plan_desarrollo = (SELECT id_plan_desarrollo FROM SPDD_PDD WHERE id_ls_estado_plan = (
            SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PDD_ESTADO_VIGENTE'))
            
    UNION 
    
    SELECT ID_ATRIBUTO, NUMERO, DENOMINACION, 'NIVEL_1' FROM SPDD_PDD_NIVEL_ATRIBUTO WHERE ID_PDD_NIVEL = (
        SELECT ID_PDD_NIVEL FROM SPDD_PDD_NIVEL WHERE id_plan_desarrollo = (
            SELECT id_plan_desarrollo FROM SPDD_PDD WHERE id_ls_estado_plan = (
                SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PDD_ESTADO_VIGENTE'))
                AND COD_NIVEL = 1)
                
    UNION
    
    SELECT ID_ATRIBUTO, NUMERO, DENOMINACION, 'NIVEL_2' FROM SPDD_PDD_NIVEL_ATRIBUTO WHERE ID_PDD_NIVEL = (
        SELECT ID_PDD_NIVEL FROM SPDD_PDD_NIVEL WHERE id_plan_desarrollo = (
            SELECT id_plan_desarrollo FROM SPDD_PDD WHERE id_ls_estado_plan = (
                SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PDD_ESTADO_VIGENTE'))
                AND COD_NIVEL = 2)
    
    UNION
    
    SELECT ID_ATRIBUTO, NUMERO, DENOMINACION, 'NIVEL_PROYECTO' FROM SPDD_PDD_NIVEL_ATRIBUTO WHERE ID_PDD_NIVEL IN (
        SELECT ID_PDD_NIVEL FROM SPDD_PDD_NIVEL WHERE id_plan_desarrollo = (
            SELECT id_plan_desarrollo FROM SPDD_PDD WHERE id_ls_estado_plan = (
                SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PDD_ESTADO_VIGENTE'))
                ) AND PROYECTO_ESTRATEGICO = 1
  GRANT SELECT ON "SPDD"."V_VC_DOMINIOS_ESTRUCTURA_PDD" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_VC_DOMINIOS_ESTRUCTURA_PDD" TO "SPDD_CONSULTA"
