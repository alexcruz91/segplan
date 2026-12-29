--------------------------------------------------------
--  DDL for Trigger TRG_SPDD_PA_CRP_ID_CRP
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE TRIGGER "SPDD"."TRG_SPDD_PA_CRP_ID_CRP" 
	BEFORE INSERT 
	ON SPDD."SPDD_PA_CRP" 
	FOR EACH ROW 
	BEGIN 
		SELECT SPDD."SEQ_SPDD_PA_CRP_ID_CRP".NEXTVAL 
		INTO :NEW."ID_CRP" 
		FROM DUAL; 
	END;



ALTER TRIGGER "SPDD"."TRG_SPDD_PA_CRP_ID_CRP" ENABLE
