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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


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
 *         &lt;element name="table" type="{WS_SEGPLAN}TTable"/&gt;
 *         &lt;element name="headers" type="{WS_SEGPLAN}THeader"/&gt;
 *         &lt;element name="footers" type="{WS_SEGPLAN}TFooter"/&gt;
 *         &lt;element name="user" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="documentation" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="documentname" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="lastrefreshdate" type="{http://www.w3.org/2001/XMLSchema}dateTime"/&gt;
 *         &lt;element name="creationdate" type="{http://www.w3.org/2001/XMLSchema}dateTime"/&gt;
 *         &lt;element name="creator" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="isScheduled" type="{http://www.w3.org/2001/XMLSchema}boolean"/&gt;
 *         &lt;element name="scheduleStartTime" type="{http://www.w3.org/2001/XMLSchema}dateTime"/&gt;
 *         &lt;element name="scheduleEndTime" type="{http://www.w3.org/2001/XMLSchema}dateTime"/&gt;
 *         &lt;element name="tableType" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="nbColumns" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="nbLines" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="message" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
    "table",
    "headers",
    "footers",
    "user",
    "documentation",
    "documentname",
    "lastrefreshdate",
    "creationdate",
    "creator",
    "isScheduled",
    "scheduleStartTime",
    "scheduleEndTime",
    "tableType",
    "nbColumns",
    "nbLines",
    "message"
})
@XmlRootElement(name = "GetReportBlock_SEGPLANResponse")
public class GetReportBlockSEGPLANResponse {

    @XmlElement(required = true)
    protected TTable table;
    @XmlElement(required = true)
    protected THeader headers;
    @XmlElement(required = true)
    protected TFooter footers;
    @XmlElement(required = true)
    protected String user;
    @XmlElement(required = true)
    protected String documentation;
    @XmlElement(required = true)
    protected String documentname;
    @XmlElement(required = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar lastrefreshdate;
    @XmlElement(required = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar creationdate;
    @XmlElement(required = true)
    protected String creator;
    protected boolean isScheduled;
    @XmlElement(required = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar scheduleStartTime;
    @XmlElement(required = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar scheduleEndTime;
    @XmlElement(required = true)
    protected String tableType;
    protected int nbColumns;
    protected int nbLines;
    @XmlElement(required = true)
    protected String message;

    /**
     * Obtiene el valor de la propiedad table.
     * 
     * @return
     *     possible object is
     *     {@link TTable }
     *     
     */
    public TTable getTable() {
        return table;
    }

    /**
     * Define el valor de la propiedad table.
     * 
     * @param value
     *     allowed object is
     *     {@link TTable }
     *     
     */
    public void setTable(TTable value) {
        this.table = value;
    }

    /**
     * Obtiene el valor de la propiedad headers.
     * 
     * @return
     *     possible object is
     *     {@link THeader }
     *     
     */
    public THeader getHeaders() {
        return headers;
    }

    /**
     * Define el valor de la propiedad headers.
     * 
     * @param value
     *     allowed object is
     *     {@link THeader }
     *     
     */
    public void setHeaders(THeader value) {
        this.headers = value;
    }

    /**
     * Obtiene el valor de la propiedad footers.
     * 
     * @return
     *     possible object is
     *     {@link TFooter }
     *     
     */
    public TFooter getFooters() {
        return footers;
    }

    /**
     * Define el valor de la propiedad footers.
     * 
     * @param value
     *     allowed object is
     *     {@link TFooter }
     *     
     */
    public void setFooters(TFooter value) {
        this.footers = value;
    }

    /**
     * Obtiene el valor de la propiedad user.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUser() {
        return user;
    }

    /**
     * Define el valor de la propiedad user.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUser(String value) {
        this.user = value;
    }

    /**
     * Obtiene el valor de la propiedad documentation.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentation() {
        return documentation;
    }

    /**
     * Define el valor de la propiedad documentation.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentation(String value) {
        this.documentation = value;
    }

    /**
     * Obtiene el valor de la propiedad documentname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumentname() {
        return documentname;
    }

    /**
     * Define el valor de la propiedad documentname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumentname(String value) {
        this.documentname = value;
    }

    /**
     * Obtiene el valor de la propiedad lastrefreshdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLastrefreshdate() {
        return lastrefreshdate;
    }

    /**
     * Define el valor de la propiedad lastrefreshdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLastrefreshdate(XMLGregorianCalendar value) {
        this.lastrefreshdate = value;
    }

    /**
     * Obtiene el valor de la propiedad creationdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCreationdate() {
        return creationdate;
    }

    /**
     * Define el valor de la propiedad creationdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCreationdate(XMLGregorianCalendar value) {
        this.creationdate = value;
    }

    /**
     * Obtiene el valor de la propiedad creator.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreator() {
        return creator;
    }

    /**
     * Define el valor de la propiedad creator.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreator(String value) {
        this.creator = value;
    }

    /**
     * Obtiene el valor de la propiedad isScheduled.
     * 
     */
    public boolean isIsScheduled() {
        return isScheduled;
    }

    /**
     * Define el valor de la propiedad isScheduled.
     * 
     */
    public void setIsScheduled(boolean value) {
        this.isScheduled = value;
    }

    /**
     * Obtiene el valor de la propiedad scheduleStartTime.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getScheduleStartTime() {
        return scheduleStartTime;
    }

    /**
     * Define el valor de la propiedad scheduleStartTime.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setScheduleStartTime(XMLGregorianCalendar value) {
        this.scheduleStartTime = value;
    }

    /**
     * Obtiene el valor de la propiedad scheduleEndTime.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getScheduleEndTime() {
        return scheduleEndTime;
    }

    /**
     * Define el valor de la propiedad scheduleEndTime.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setScheduleEndTime(XMLGregorianCalendar value) {
        this.scheduleEndTime = value;
    }

    /**
     * Obtiene el valor de la propiedad tableType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTableType() {
        return tableType;
    }

    /**
     * Define el valor de la propiedad tableType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTableType(String value) {
        this.tableType = value;
    }

    /**
     * Obtiene el valor de la propiedad nbColumns.
     * 
     */
    public int getNbColumns() {
        return nbColumns;
    }

    /**
     * Define el valor de la propiedad nbColumns.
     * 
     */
    public void setNbColumns(int value) {
        this.nbColumns = value;
    }

    /**
     * Obtiene el valor de la propiedad nbLines.
     * 
     */
    public int getNbLines() {
        return nbLines;
    }

    /**
     * Define el valor de la propiedad nbLines.
     * 
     */
    public void setNbLines(int value) {
        this.nbLines = value;
    }

    /**
     * Obtiene el valor de la propiedad message.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMessage() {
        return message;
    }

    /**
     * Define el valor de la propiedad message.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMessage(String value) {
        this.message = value;
    }

}
