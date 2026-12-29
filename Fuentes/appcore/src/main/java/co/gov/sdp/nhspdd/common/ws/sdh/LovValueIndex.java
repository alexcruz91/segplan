//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.3.0 
// Visite <a href="https://javaee.github.io/jaxb-v2/">https://javaee.github.io/jaxb-v2/</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2026.08.25 a las 11:44:51 AM COT 
//


package co.gov.sdp.nhspdd.common.ws.sdh;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para LovValueIndex complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="LovValueIndex"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="valueofPrompt" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="index" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LovValueIndex", propOrder = {
    "valueofPrompt",
    "index"
})
public class LovValueIndex {

    @XmlElement(required = true)
    protected String valueofPrompt;
    @XmlElement(required = true)
    protected String index;

    /**
     * Obtiene el valor de la propiedad valueofPrompt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValueofPrompt() {
        return valueofPrompt;
    }

    /**
     * Define el valor de la propiedad valueofPrompt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValueofPrompt(String value) {
        this.valueofPrompt = value;
    }

    /**
     * Obtiene el valor de la propiedad index.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIndex() {
        return index;
    }

    /**
     * Define el valor de la propiedad index.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIndex(String value) {
        this.index = value;
    }

}
