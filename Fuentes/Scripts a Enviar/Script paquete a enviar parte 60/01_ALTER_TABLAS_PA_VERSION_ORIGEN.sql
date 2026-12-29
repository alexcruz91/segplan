ALTER TABLE SPDD.SPDD_PA_ACT_UBI_EQUIPAMENTO ADD VERSION_ORIGEN NUMBER(5,0);
ALTER TABLE SPDD.SPDD_PA_ACT_UBI_POLITICA ADD VERSION_ORIGEN NUMBER(5,0);
ALTER TABLE SPDD.SPDD_PA_ACT_UBI_POT_OBRA ADD VERSION_ORIGEN NUMBER(5,0);
ALTER TABLE SPDD.SPDD_PA_ACT_UBI_POT_OBRA_INSTR ADD VERSION_ORIGEN NUMBER(5,0);
ALTER TABLE SPDD.SPDD_PA_ACT_UBI_TRANSV ADD VERSION_ORIGEN NUMBER(5,0);

COMMENT ON COLUMN SPDD.SPDD_PA_ACT_UBI_EQUIPAMENTO.VERSION_ORIGEN IS 'Planificación origen donde se ingresó la información para que se pueda eliminar a pesar de que la ubicación tenga un seguimiento previo';
COMMENT ON COLUMN SPDD.SPDD_PA_ACT_UBI_POLITICA.VERSION_ORIGEN IS 'Planificación origen donde se ingresó la información para que se pueda eliminar a pesar de que la ubicación tenga un seguimiento previo';
COMMENT ON COLUMN SPDD.SPDD_PA_ACT_UBI_POT_OBRA.VERSION_ORIGEN IS 'Planificación origen donde se ingresó la información para que se pueda eliminar a pesar de que la ubicación tenga un seguimiento previo';
COMMENT ON COLUMN SPDD.SPDD_PA_ACT_UBI_POT_OBRA_INSTR.VERSION_ORIGEN IS 'Planificación origen donde se ingresó la información para que se pueda eliminar a pesar de que la ubicación tenga un seguimiento previo';
COMMENT ON COLUMN SPDD.SPDD_PA_ACT_UBI_TRANSV.VERSION_ORIGEN IS 'Planificación origen donde se ingresó la información para que se pueda eliminar a pesar de que la ubicación tenga un seguimiento previo';