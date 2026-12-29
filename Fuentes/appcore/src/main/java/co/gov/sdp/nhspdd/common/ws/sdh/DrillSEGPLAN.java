//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.3.0 
// Visite <a href="https://javaee.github.io/jaxb-v2/">https://javaee.github.io/jaxb-v2/</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2026.08.25 a las 11:44:51 AM COT 
//


package co.gov.sdp.nhspdd.common.ws.sdh;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="login" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="password" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drillPath" type="{WS_SEGPLAN}DrillPath" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="filter" type="{WS_SEGPLAN}DrillFilter" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="_Vigencia" type="{WS_SEGPLAN}LovValueIndex" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="_Periodo_hasta" type="{WS_SEGPLAN}LovValueIndex" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="resetState" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="refresh" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="getFromLatestDocumentInstance" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="getFromUserInstance" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="turnOutputToVTable" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="closeDocument" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="startRow" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="endRow" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "login",
    "password",
    "drillPath",
    "filter",
    "vigencia",
    "periodoHasta",
    "resetState",
    "refresh",
    "getFromLatestDocumentInstance",
    "getFromUserInstance",
    "turnOutputToVTable",
    "closeDocument",
    "startRow",
    "endRow"
})
@XmlRootElement(name = "Drill_SEGPLAN")
public class DrillSEGPLAN {

    @XmlElementRef(name = "login", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<String> login;
    @XmlElementRef(name = "password", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<String> password;
    @XmlElement(nillable = true)
    protected List<DrillPath> drillPath;
    @XmlElement(nillable = true)
    protected List<DrillFilter> filter;
    @XmlElement(name = "_Vigencia", nillable = true)
    protected List<LovValueIndex> vigencia;
    @XmlElement(name = "_Periodo_hasta", nillable = true)
    protected List<LovValueIndex> periodoHasta;
    @XmlElementRef(name = "resetState", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> resetState;
    @XmlElementRef(name = "refresh", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> refresh;
    @XmlElementRef(name = "getFromLatestDocumentInstance", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> getFromLatestDocumentInstance;
    @XmlElementRef(name = "getFromUserInstance", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> getFromUserInstance;
    @XmlElementRef(name = "turnOutputToVTable", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> turnOutputToVTable;
    @XmlElementRef(name = "closeDocument", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> closeDocument;
    @XmlElementRef(name = "startRow", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> startRow;
    @XmlElementRef(name = "endRow", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> endRow;

    /**
     * Obtiene el valor de la propiedad login.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getLogin() {
        return login;
    }

    /**
     * Define el valor de la propiedad login.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setLogin(JAXBElement<String> value) {
        this.login = value;
    }

    /**
     * Obtiene el valor de la propiedad password.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPassword() {
        return password;
    }

    /**
     * Define el valor de la propiedad password.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPassword(JAXBElement<String> value) {
        this.password = value;
    }

    /**
     * Gets the value of the drillPath property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the drillPath property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDrillPath().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DrillPath }
     * 
     * 
     */
    public List<DrillPath> getDrillPath() {
        if (drillPath == null) {
            drillPath = new ArrayList<DrillPath>();
        }
        return this.drillPath;
    }

    /**
     * Gets the value of the filter property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the filter property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFilter().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DrillFilter }
     * 
     * 
     */
    public List<DrillFilter> getFilter() {
        if (filter == null) {
            filter = new ArrayList<DrillFilter>();
        }
        return this.filter;
    }

    /**
     * Gets the value of the vigencia property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the vigencia property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getVigencia().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LovValueIndex }
     * 
     * 
     */
    public List<LovValueIndex> getVigencia() {
        if (vigencia == null) {
            vigencia = new ArrayList<LovValueIndex>();
        }
        return this.vigencia;
    }

    /**
     * Gets the value of the periodoHasta property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the periodoHasta property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPeriodoHasta().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LovValueIndex }
     * 
     * 
     */
    public List<LovValueIndex> getPeriodoHasta() {
        if (periodoHasta == null) {
            periodoHasta = new ArrayList<LovValueIndex>();
        }
        return this.periodoHasta;
    }

    /**
     * Obtiene el valor de la propiedad resetState.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getResetState() {
        return resetState;
    }

    /**
     * Define el valor de la propiedad resetState.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setResetState(JAXBElement<Boolean> value) {
        this.resetState = value;
    }

    /**
     * Obtiene el valor de la propiedad refresh.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getRefresh() {
        return refresh;
    }

    /**
     * Define el valor de la propiedad refresh.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setRefresh(JAXBElement<Boolean> value) {
        this.refresh = value;
    }

    /**
     * Obtiene el valor de la propiedad getFromLatestDocumentInstance.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getGetFromLatestDocumentInstance() {
        return getFromLatestDocumentInstance;
    }

    /**
     * Define el valor de la propiedad getFromLatestDocumentInstance.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setGetFromLatestDocumentInstance(JAXBElement<Boolean> value) {
        this.getFromLatestDocumentInstance = value;
    }

    /**
     * Obtiene el valor de la propiedad getFromUserInstance.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getGetFromUserInstance() {
        return getFromUserInstance;
    }

    /**
     * Define el valor de la propiedad getFromUserInstance.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setGetFromUserInstance(JAXBElement<Boolean> value) {
        this.getFromUserInstance = value;
    }

    /**
     * Obtiene el valor de la propiedad turnOutputToVTable.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getTurnOutputToVTable() {
        return turnOutputToVTable;
    }

    /**
     * Define el valor de la propiedad turnOutputToVTable.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setTurnOutputToVTable(JAXBElement<Boolean> value) {
        this.turnOutputToVTable = value;
    }

    /**
     * Obtiene el valor de la propiedad closeDocument.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getCloseDocument() {
        return closeDocument;
    }

    /**
     * Define el valor de la propiedad closeDocument.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setCloseDocument(JAXBElement<Boolean> value) {
        this.closeDocument = value;
    }

    /**
     * Obtiene el valor de la propiedad startRow.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getStartRow() {
        return startRow;
    }

    /**
     * Define el valor de la propiedad startRow.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setStartRow(JAXBElement<Integer> value) {
        this.startRow = value;
    }

    /**
     * Obtiene el valor de la propiedad endRow.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getEndRow() {
        return endRow;
    }

    /**
     * Define el valor de la propiedad endRow.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setEndRow(JAXBElement<Integer> value) {
        this.endRow = value;
    }

}
