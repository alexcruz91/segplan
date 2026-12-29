--------------------------------------------------------
--  DDL for Package Body SPDD_PK_CREACION_LISTA
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE PACKAGE BODY "SPDD"."SPDD_PK_CREACION_LISTA" 
AS

    PROCEDURE ADICIO_VALIDAR_LISTA_SIMPLE(P_NOMBRELISTA VARCHAR2, P_DESCRIPCION VARCHAR2, P_IDLISTA OUT NUMBER)
    AS
    BEGIN
        SELECT ID_LISTA_SIMPLE
        INTO P_IDLISTA
        FROM SPDD_LISTA_SIMPLE
        WHERE TRIM(UPPER(NOMBRE)) = TRIM(UPPER(P_NOMBRELISTA));

    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            INSERT INTO SPDD_LISTA_SIMPLE(NOMBRE, DESCRIPCION)
            VALUES (P_NOMBRELISTA, P_DESCRIPCION);

            SELECT ID_LISTA_SIMPLE
            INTO P_IDLISTA
            FROM SPDD_LISTA_SIMPLE
            WHERE TRIM(UPPER(NOMBRE)) = TRIM(UPPER(P_NOMBRELISTA));
    END;

    PROCEDURE ADICIO_VALIDAR_ARGUMENTO(P_ARGUMENTO VARCHAR2, 
                                       P_ESTADO VARCHAR2, 
                                       P_RESULTADO VARCHAR2,
                                       P_IDLISTA NUMBER,  
                                       P_IDARGUMENTO OUT NUMBER)
    AS
    BEGIN
        SELECT ID_ARGUMENTO
        INTO P_IDARGUMENTO
        FROM SPDD_ARGUMENTO_LISTA_SIMPLE
        WHERE ID_LISTA_SIMPLE = P_IDLISTA
            AND ARGUMENTO = P_ARGUMENTO;

    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            INSERT INTO SPDD_ARGUMENTO_LISTA_SIMPLE(ARGUMENTO, ESTADO, RESULTADO, ID_LISTA_SIMPLE)
            VALUES (P_ARGUMENTO, P_ESTADO, P_RESULTADO, P_IDLISTA);

            SELECT ID_ARGUMENTO
            INTO P_IDARGUMENTO
            FROM SPDD_ARGUMENTO_LISTA_SIMPLE
            WHERE ID_LISTA_SIMPLE = P_IDLISTA
                AND ARGUMENTO = P_ARGUMENTO;
    END;

    PROCEDURE VALIDACION_CREACION_LISTA
    AS
        CURSOR C_LISTAS 
        IS
            SELECT NEG.LLAVE,
                NEG.VALOR,
                arg.argumento,
                arg.estado,
                arg.id_argumento,
                arg.id_lista_simple,
                arg.resultado,
                ls.descripcion,
                --ls.id_lista_simple,
                ls.nombre AS NOMBRE_LISTA
            FROM  SPDD.SPDD_REGLA_NEGOCIO_LS NEG,
                 SPDD.SPDD_ARGUMENTO_LISTA_SIMPLE ARG,
                 SPDD.SPDD_LISTA_SIMPLE LS
            WHERE NEG.VALOR = ARG.ID_ARGUMENTO
                AND LS.ID_LISTA_SIMPLE = ARG.ID_LISTA_SIMPLE;

        vEXISTE INTEGER;
        vVALOR NUMBER;
        vIDLISTASIMPLE NUMBER;
    BEGIN
        FOR R_LISTAS IN C_LISTAS LOOP
            SELECT COUNT(*)
            INTO vEXISTE
            FROM SPDD_REGLA_NEGOCIO_LS
            WHERE LLAVE = R_LISTAS.LLAVE;

            IF vEXISTE = 0 THEN
                BEGIN
                    SELECT ARG.ID_ARGUMENTO
                    INTO vVALOR
                    FROM SPDD_ARGUMENTO_LISTA_SIMPLE ARG,
                        SPDD_LISTA_SIMPLE LS
                    WHERE LS.NOMBRE = R_LISTAS.NOMBRE_LISTA
                        AND ARG.ID_LISTA_SIMPLE = LS.ID_LISTA_SIMPLE
                        AND ARG.ARGUMENTO = R_LISTAS.ARGUMENTO;

                    INSERT INTO SPDD_REGLA_NEGOCIO_LS
                    VALUES (R_LISTAS.LLAVE, vVALOR);

                EXCEPTION
                    WHEN NO_DATA_FOUND THEN
                        ADICIO_VALIDAR_LISTA_SIMPLE(R_LISTAS.NOMBRE_LISTA, R_LISTAS.DESCRIPCION, vIDLISTASIMPLE);

                        ADICIO_VALIDAR_ARGUMENTO(R_LISTAS.ARGUMENTO, R_LISTAS.ESTADO, R_LISTAS.RESULTADO,
                                       vIDLISTASIMPLE, vVALOR);

                        INSERT INTO SPDD_REGLA_NEGOCIO_LS
                        VALUES (R_LISTAS.LLAVE, vVALOR);
                END;
            ELSE   
                -- El resgistro existe, pero solo se va hacer actualización sobre aquellos que tiene VALOR=-1
                SELECT COUNT(*)
                INTO vEXISTE
                FROM SPDD_REGLA_NEGOCIO_LS
                WHERE LLAVE = R_LISTAS.LLAVE
                    AND VALOR = -1;

                IF vEXISTE > 0 THEN
                    BEGIN
                        SELECT ARG.ID_ARGUMENTO
                        INTO vVALOR
                        FROM SPDD_ARGUMENTO_LISTA_SIMPLE ARG,
                            SPDD_LISTA_SIMPLE LS
                        WHERE LS.NOMBRE = R_LISTAS.NOMBRE_LISTA
                            AND ARG.ID_LISTA_SIMPLE = LS.ID_LISTA_SIMPLE
                            AND ARG.ARGUMENTO = R_LISTAS.ARGUMENTO;

                        UPDATE SPDD_REGLA_NEGOCIO_LS
                        SET VALOR = vVALOR
                        WHERE LLAVE = R_LISTAS.LLAVE;

                    EXCEPTION
                        WHEN NO_DATA_FOUND THEN
                            ADICIO_VALIDAR_LISTA_SIMPLE(R_LISTAS.NOMBRE_LISTA, R_LISTAS.DESCRIPCION, vIDLISTASIMPLE);

                            ADICIO_VALIDAR_ARGUMENTO(R_LISTAS.ARGUMENTO, R_LISTAS.ESTADO, R_LISTAS.RESULTADO,
                                        vIDLISTASIMPLE, vVALOR);

                            UPDATE SPDD_REGLA_NEGOCIO_LS
                            SET VALOR = vVALOR
                            WHERE LLAVE = R_LISTAS.LLAVE;
                    END;
                END IF;
            END IF;
        END LOOP;
    END;
END;
  GRANT EXECUTE ON "SPDD"."SPDD_PK_CREACION_LISTA" TO "SPDD_ADMIN"
