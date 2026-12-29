--------------------------------------------------------
--  DDL for Trigger TRG_SPDD_PDD_MR_PDL
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE TRIGGER "SPDD"."TRG_SPDD_PDD_MR_PDL" 
	BEFORE INSERT 
	ON SPDD."SPDD_PDD_MR_PDL" 
	FOR EACH ROW 
	BEGIN 
		SELECT SPDD."SEQ_SPDD_PDD_MR_PDL".NEXTVAL 
		INTO :NEW."ID_PDD_MR_PDL" 
		FROM DUAL; 
	END;




ALTER TRIGGER "SPDD"."TRG_SPDD_PDD_MR_PDL" ENABLE
