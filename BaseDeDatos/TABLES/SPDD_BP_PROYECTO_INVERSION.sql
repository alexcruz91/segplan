--------------------------------------------------------
--  DDL for Table SPDD_BP_PROYECTO_INVERSION
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_BP_PROYECTO_INVERSION" ("ID_PROY_INVERSION" NUMBER(10,0), "CODIGO" NUMBER(10,0), "NOMBRE" VARCHAR2(500 BYTE), "CODIGO_BPIN" VARCHAR2(20 BYTE), "CODIGO_ENTIDAD" VARCHAR2(5 BYTE), "NOMBRE_BPIN" VARCHAR2(500 BYTE), "ID_LS_ETAPA" NUMBER(5,0), "NOMBRE_POAI" VARCHAR2(500 BYTE), "ANTECEDENTE" VARCHAR2(4000 BYTE), "SITUACION" VARCHAR2(2000 BYTE), "DESCRIPCION_UNIVERSO" VARCHAR2(1000 BYTE), "CUANTIFICACION" NUMBER(22,2), "ID_LS_UNIDAD" NUMBER(5,0), "DESCRIPCION" CLOB, "OBJETIVO" VARCHAR2(1500 BYTE), "OBSERVACION" VARCHAR2(1000 BYTE), "NOMBRE_GERENTE" VARCHAR2(50 BYTE), "CORREO" VARCHAR2(50 BYTE), "TELEFONO" VARCHAR2(15 BYTE), "CARGO" VARCHAR2(50 BYTE), "AREA" VARCHAR2(50 BYTE), "FECHA_RESPONSABLE" DATE, "OBSERACION_REG" VARCHAR2(1000 BYTE), "VERSION" NUMBER(5,0), "APORTE_CIUDADANO" NUMBER(1,0), "BLOQUEO" NUMBER(1,0) DEFAULT '0', "ID_LS_ESTADO" NUMBER(5,0), "FECHA_ESTADO" DATE, "FECHA_VERSION" DATE, "ID_ARCH_UCM" VARCHAR2(50 BYTE), "PESO" NUMBER(8,2), "ENFOQUE_GENERO" VARCHAR2(2000 BYTE), "ID_LS_SECTOR_AL" NUMBER(5,0), "ID_PLAN_DESARROLLO" NUMBER(5,0), "ID_PLAN_LOCAL" NUMBER(5,0), "VIG_FUTURAS" NUMBER(1,0), "ACTUALIZADO" NUMBER(1,0), "PESTANA" VARCHAR2(50 BYTE), "USUARIO_INSCRIPCION" VARCHAR2(100 BYTE), "APLICA_PMR" NUMBER(1,0), "APLICA_POT" NUMBER(1,0), "FECHA_INSCRITO" DATE DEFAULT SYSDATE) SEGMENT CREATION IMMEDIATE PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT) TABLESPACE "USERS"  LOB ("DESCRIPCION") STORE AS SECUREFILE ( TABLESPACE "USERS" ENABLE STORAGE IN ROW CHUNK 8192 NOCACHE LOGGING  NOCOMPRESS  KEEP_DUPLICATES  STORAGE(INITIAL 106496 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT)) 

   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ID_PROY_INVERSION" IS 'Identificador único del registro. Llave autogenerada.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."CODIGO" IS 'Código del proyecto de inversión generado por la secuencia que aplique según la tabla SPDD_CONSECUTIVO.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."NOMBRE" IS 'Campo donde se almacena el nombre del proyecto, Campo único por banco de cada entidad o AL.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."CODIGO_BPIN" IS 'Codigo del proyecto en BPIN'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."CODIGO_ENTIDAD" IS 'Codigo de la entidad a la cual está asociado el proyecto de inversion'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."NOMBRE_BPIN" IS 'Nombre del proyecto en BPIN'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ID_LS_ETAPA" IS 'Identificador del argumento de la lista simple seleccionado para la etapa del proyecto de inversión.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."NOMBRE_POAI" IS 'Nombre del proyecto de POAI, lo ingresa el Admins de AFS por una actualización.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ANTECEDENTE" IS 'Antecedentes de la identificación del problema o necesidad.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."SITUACION" IS 'Situación actual del problema o necesidad.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."DESCRIPCION_UNIVERSO" IS 'Descripción del universo del problema o necesidad'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."CUANTIFICACION" IS 'Cuantificación del universo'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ID_LS_UNIDAD" IS 'Identificador de la lista simple unidad de medida'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."DESCRIPCION" IS 'Descripción del proyecto de inversión. Su tamaño máximo es de 5000 y debe ser controlado por la aplicación.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."OBJETIVO" IS 'Objetivo general del proyecto de inversión'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."OBSERVACION" IS 'Observaciones relacionadas con los componentes de inversión y el flujo financiero.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."NOMBRE_GERENTE" IS 'Nombre del gerente responsable del proyecto.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."CORREO" IS 'Correo del gerente responsable del proyecto.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."TELEFONO" IS 'Telefono del gerente responsable del proyecto'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."CARGO" IS 'Cargo del responsable del proyecto'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."AREA" IS 'Area del responsable del proyecto'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."FECHA_RESPONSABLE" IS 'Fecha en la cual se asigna el responsable del proyecto.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."OBSERACION_REG" IS 'Campo donde se almacenan las observaciones relacionadas con el registro del proyecto de inversión.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."VERSION" IS 'Versión en la cual se encuentra el proyecto de inversión.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."APORTE_CIUDADANO" IS 'Campo en el cual se almacena la selección de los aportes ciudadanos, 0 no aplica, 1 si aplica, 2 otras fuentes.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."BLOQUEO" IS 'Campo que permite validar si el registro se encuentra bloqueado para eliminación o edición. 1 Bloqueado 0 Desbloqueado'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ID_LS_ESTADO" IS 'Estado del proyecto de inversión relacionado con la lista simple.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."FECHA_ESTADO" IS 'Fecha en la cual se modifica el estado del proyecto de inversión.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."FECHA_VERSION" IS 'Fecha en la cual se realizó la versión actual del proyecto de inversión.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ID_ARCH_UCM" IS 'Identificador en el UCM donde ha sido almacenado el archivo'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."PESO" IS 'Peso del archivo en kilobytes.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ENFOQUE_GENERO" IS 'Campo diligenciado en la pestana poblacion, dedicado a el enfoque de genero que se dara al proyecto'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ID_LS_SECTOR_AL" IS 'Identificador del sector al cual se asocia el proyecto de inversión cuando la entidad es alcaldía local'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ID_PLAN_DESARROLLO" IS 'Identificador del Plan de Desarrollo Vigente'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ID_PLAN_LOCAL" IS 'Identificador del plan de desarrollo local'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."VIG_FUTURAS" IS 'Campo bandera donde el Admin AFS indicará si el proyecto tiene vigencias futuras. 1 si 0 no'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."ACTUALIZADO" IS 'Bandera que especifica que el proyecto se encuentra en proceso de actualización o modificación. 1 SI 0 NO'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."PESTANA" IS 'Campo en el cual se almacena la pestana en la que se encuentra el proyecto en el momento de la inscripcion o del registro o de la actualizacion, ademas de registrar las pesta?as que se encuentren incompletas.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."USUARIO_INSCRIPCION" IS 'Codigo del usuario que realiza la inscripción del proyecto de inversión.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."APLICA_PMR" IS 'Aplica PMR'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."APLICA_POT" IS 'Aplica POT'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROYECTO_INVERSION"."FECHA_INSCRITO" IS 'Fecha de inscripcion del proyecto de inversion'
   COMMENT ON TABLE "SPDD"."SPDD_BP_PROYECTO_INVERSION"  IS 'Tabla en la cual se almacena la Identificación del proyecto de inversión que permite establecer, a que Alcaldía local o Entidad pertenece el proyecto, el banco al que corresponde, el sector al que pertenece la Entidad, el número del proyecto, nombre del proyecto, tipo de proyecto, la etapa en que se encuentra, el estado del proyecto, la fecha de ese estado, el número de la versión vigente del proyecto y la fecha de esa versión. (NHSPDD_BP_CUS005_Agregar Identificación del proyecto)'
  GRANT SELECT ON "SPDD"."SPDD_BP_PROYECTO_INVERSION" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_BP_PROYECTO_INVERSION" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_BP_PROYECTO_INVERSION" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_BP_PROYECTO_INVERSION" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_BP_PROYECTO_INVERSION" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_BP_PROYECTO_INVERSION" TO "SPDD_CONSULTA"
