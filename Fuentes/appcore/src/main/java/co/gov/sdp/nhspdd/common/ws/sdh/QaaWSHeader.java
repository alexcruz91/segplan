//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.3.0 
// Visite <a href="https://javaee.github.io/jaxb-v2/">https://javaee.github.io/jaxb-v2/</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2026.08.25 a las 11:44:51 AM COT 
//


package co.gov.sdp.nhspdd.common.ws.sdh;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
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
 *         &lt;element name="sessionID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="serializedSession" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ClientType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AuditingObjectID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AuditingObjectName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
    "sessionID",
    "serializedSession",
    "clientType",
    "auditingObjectID",
    "auditingObjectName"
})
@XmlRootElement(name = "QaaWSHeader")
public class QaaWSHeader {

    @XmlElementRef(name = "sessionID", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<String> sessionID;
    @XmlElementRef(name = "serializedSession", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<String> serializedSession;
    @XmlElementRef(name = "ClientType", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<String> clientType;
    @XmlElementRef(name = "AuditingObjectID", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<String> auditingObjectID;
    @XmlElementRef(name = "AuditingObjectName", namespace = "WS_SEGPLAN", type = JAXBElement.class, required = false)
    protected JAXBElement<String> auditingObjectName;

    /**
     * Obtiene el valor de la propiedad sessionID.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getSessionID() {
        return sessionID;
    }

    /**
     * Define el valor de la propiedad sessionID.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setSessionID(JAXBElement<String> value) {
        this.sessionID = value;
    }

    /**
     * Obtiene el valor de la propiedad serializedSession.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getSerializedSession() {
        return serializedSession;
    }

    /**
     * Define el valor de la propiedad serializedSession.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setSerializedSession(JAXBElement<String> value) {
        this.serializedSession = value;
    }

    /**
     * Obtiene el valor de la propiedad clientType.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getClientType() {
        return clientType;
    }

    /**
     * Define el valor de la propiedad clientType.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setClientType(JAXBElement<String> value) {
        this.clientType = value;
    }

    /**
     * Obtiene el valor de la propiedad auditingObjectID.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuditingObjectID() {
        return auditingObjectID;
    }

    /**
     * Define el valor de la propiedad auditingObjectID.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuditingObjectID(JAXBElement<String> value) {
        this.auditingObjectID = value;
    }

    /**
     * Obtiene el valor de la propiedad auditingObjectName.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuditingObjectName() {
        return auditingObjectName;
    }

    /**
     * Define el valor de la propiedad auditingObjectName.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuditingObjectName(JAXBElement<String> value) {
        this.auditingObjectName = value;
    }

}
