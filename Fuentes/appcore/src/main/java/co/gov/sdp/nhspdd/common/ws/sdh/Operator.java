//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.3.0 
// Visite <a href="https://javaee.github.io/jaxb-v2/">https://javaee.github.io/jaxb-v2/</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2026.08.25 a las 11:44:51 AM COT 
//


package co.gov.sdp.nhspdd.common.ws.sdh;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Operator.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <p>
 * <pre>
 * &lt;simpleType name="Operator"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="EQUAL"/&gt;
 *     &lt;enumeration value="GREATER"/&gt;
 *     &lt;enumeration value="GREATER_OR_EQUAL"/&gt;
 *     &lt;enumeration value="LESS"/&gt;
 *     &lt;enumeration value="LESS_OR_EQUAL"/&gt;
 *     &lt;enumeration value="NOT_EQUAL"/&gt;
 *     &lt;enumeration value="INLIST"/&gt;
 *     &lt;enumeration value="NOT_INLIST"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "Operator")
@XmlEnum
public enum Operator {

    EQUAL,
    GREATER,
    GREATER_OR_EQUAL,
    LESS,
    LESS_OR_EQUAL,
    NOT_EQUAL,
    INLIST,
    NOT_INLIST;

    public String value() {
        return name();
    }

    public static Operator fromValue(String v) {
        return valueOf(v);
    }

}
