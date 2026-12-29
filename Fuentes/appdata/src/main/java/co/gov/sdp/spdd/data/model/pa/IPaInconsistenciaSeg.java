package co.gov.sdp.spdd.data.model.pa;

public interface IPaInconsistenciaSeg {
        Long getIdInconsistencia();
        String getModulo();
        String getSubModulo();
        Long getTipo();
        Long getBloqueante();
        Long getConsecutivo();
        String getDescripcion();
        Long getIdLsEstadoInc();
        String getStringLsEstadoInc();
        String getJustificacion();
        Long getVigencia();
        Long getIdProyInversion();


        default String getStringTipo() {
            return getTipo() == 0 ? "Inconsistencia" : "Alerta";
        }

        default String getStringBloqueante() {
            return getBloqueante() == 0 ? "No" : "Si";
        }

        default String toCustomString() {
            return String.format(
                    "IPaInconsistencia{idInconsistencia=%d, modulo='%s', subModulo='%s', tipo=%d, " +
                            "stringTipo='%s', bloqueante=%d, stringBloqueante='%s', consecutivo=%d, " +
                            "descripcion='%s', idLsEstadoInc=%d, stringLsEstadoInc='%s', justificacion='%s', " +
                            "vigencia=%d, idProyInversion=%d}",
                    getIdInconsistencia(), getModulo(), getSubModulo(), getTipo(),
                    getStringTipo(), getBloqueante(), getStringBloqueante(), getConsecutivo(),
                    getDescripcion(), getIdLsEstadoInc(), getStringLsEstadoInc(), getJustificacion(),
                    getVigencia(), getIdProyInversion()
            );
        }
}
