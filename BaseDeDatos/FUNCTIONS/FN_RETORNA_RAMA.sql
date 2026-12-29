--------------------------------------------------------
--  DDL for Function FN_RETORNA_RAMA
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE FUNCTION "SPDD"."FN_RETORNA_RAMA" 
    (
         P_ID_NIVEL_POT INT
    )
    RETURN VARCHAR
    AS
        V_RESULTADO VARCHAR(500);
    BEGIN

SELECT 
    DISTINCT    
    SPDD_POT_NIVEL.DESCRIPCION INTO V_RESULTADO
    FROM SPDD_POT_NIVEL
WHERE
    ID_NIVEL_POT = P_ID_NIVEL_POT;
   RETURN V_RESULTADO;
    END;
  GRANT EXECUTE ON "SPDD"."FN_RETORNA_RAMA" TO "SPDD_ADMIN"
