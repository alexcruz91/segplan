--------------------------------------------------------
--  DDL for Trigger TRG_SPDD_POT_ID_POT
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE TRIGGER "SPDD"."TRG_SPDD_POT_ID_POT" 
	BEFORE INSERT 
	ON SPDD."SPDD_POT" 
	FOR EACH ROW 
	BEGIN 
		SELECT SPDD."SEQ_SPDD_POT_ID_POT".NEXTVAL 
		INTO :NEW."ID_POT" 
		FROM DUAL; 
	END;




ALTER TRIGGER "SPDD"."TRG_SPDD_POT_ID_POT" ENABLE
