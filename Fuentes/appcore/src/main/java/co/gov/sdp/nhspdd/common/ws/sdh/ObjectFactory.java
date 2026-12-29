//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.3.0 
// Visite <a href="https://javaee.github.io/jaxb-v2/">https://javaee.github.io/jaxb-v2/</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2026.08.25 a las 11:44:51 AM COT 
//


package co.gov.sdp.nhspdd.common.ws.sdh;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the co.gov.sdp.nhspdd.common.ws.sdh package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _GetReportBlockSEGPLANLogin_QNAME = new QName("WS_SEGPLAN", "login");
    private final static QName _GetReportBlockSEGPLANPassword_QNAME = new QName("WS_SEGPLAN", "password");
    private final static QName _DrillSEGPLANResetState_QNAME = new QName("WS_SEGPLAN", "resetState");
    private final static QName _DrillSEGPLANRefresh_QNAME = new QName("WS_SEGPLAN", "refresh");
    private final static QName _DrillSEGPLANGetFromLatestDocumentInstance_QNAME = new QName("WS_SEGPLAN", "getFromLatestDocumentInstance");
    private final static QName _DrillSEGPLANGetFromUserInstance_QNAME = new QName("WS_SEGPLAN", "getFromUserInstance");
    private final static QName _DrillSEGPLANTurnOutputToVTable_QNAME = new QName("WS_SEGPLAN", "turnOutputToVTable");
    private final static QName _DrillSEGPLANCloseDocument_QNAME = new QName("WS_SEGPLAN", "closeDocument");
    private final static QName _DrillSEGPLANStartRow_QNAME = new QName("WS_SEGPLAN", "startRow");
    private final static QName _DrillSEGPLANEndRow_QNAME = new QName("WS_SEGPLAN", "endRow");
    private final static QName _QaaWSHeaderSessionID_QNAME = new QName("WS_SEGPLAN", "sessionID");
    private final static QName _QaaWSHeaderSerializedSession_QNAME = new QName("WS_SEGPLAN", "serializedSession");
    private final static QName _QaaWSHeaderClientType_QNAME = new QName("WS_SEGPLAN", "ClientType");
    private final static QName _QaaWSHeaderAuditingObjectID_QNAME = new QName("WS_SEGPLAN", "AuditingObjectID");
    private final static QName _QaaWSHeaderAuditingObjectName_QNAME = new QName("WS_SEGPLAN", "AuditingObjectName");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: co.gov.sdp.nhspdd.common.ws.sdh
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link GetReportBlockSEGPLAN }
     * 
     */
    public GetReportBlockSEGPLAN createGetReportBlockSEGPLAN() {
        return new GetReportBlockSEGPLAN();
    }

    /**
     * Create an instance of {@link DrillSEGPLAN }
     * 
     */
    public DrillSEGPLAN createDrillSEGPLAN() {
        return new DrillSEGPLAN();
    }

    /**
     * Create an instance of {@link DrillPath }
     * 
     */
    public DrillPath createDrillPath() {
        return new DrillPath();
    }

    /**
     * Create an instance of {@link DrillFilter }
     * 
     */
    public DrillFilter createDrillFilter() {
        return new DrillFilter();
    }

    /**
     * Create an instance of {@link LovValueIndex }
     * 
     */
    public LovValueIndex createLovValueIndex() {
        return new LovValueIndex();
    }

    /**
     * Create an instance of {@link GetReportBlockSEGPLANResponse }
     * 
     */
    public GetReportBlockSEGPLANResponse createGetReportBlockSEGPLANResponse() {
        return new GetReportBlockSEGPLANResponse();
    }

    /**
     * Create an instance of {@link TTable }
     * 
     */
    public TTable createTTable() {
        return new TTable();
    }

    /**
     * Create an instance of {@link THeader }
     * 
     */
    public THeader createTHeader() {
        return new THeader();
    }

    /**
     * Create an instance of {@link TFooter }
     * 
     */
    public TFooter createTFooter() {
        return new TFooter();
    }

    /**
     * Create an instance of {@link DrillSEGPLANResponse }
     * 
     */
    public DrillSEGPLANResponse createDrillSEGPLANResponse() {
        return new DrillSEGPLANResponse();
    }

    /**
     * Create an instance of {@link QaaWSHeader }
     * 
     */
    public QaaWSHeader createQaaWSHeader() {
        return new QaaWSHeader();
    }

    /**
     * Create an instance of {@link FilterCondition }
     * 
     */
    public FilterCondition createFilterCondition() {
        return new FilterCondition();
    }

    /**
     * Create an instance of {@link TRow }
     * 
     */
    public TRow createTRow() {
        return new TRow();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "login", scope = GetReportBlockSEGPLAN.class)
    public JAXBElement<String> createGetReportBlockSEGPLANLogin(String value) {
        return new JAXBElement<String>(_GetReportBlockSEGPLANLogin_QNAME, String.class, GetReportBlockSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "password", scope = GetReportBlockSEGPLAN.class)
    public JAXBElement<String> createGetReportBlockSEGPLANPassword(String value) {
        return new JAXBElement<String>(_GetReportBlockSEGPLANPassword_QNAME, String.class, GetReportBlockSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "login", scope = DrillSEGPLAN.class)
    public JAXBElement<String> createDrillSEGPLANLogin(String value) {
        return new JAXBElement<String>(_GetReportBlockSEGPLANLogin_QNAME, String.class, DrillSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "password", scope = DrillSEGPLAN.class)
    public JAXBElement<String> createDrillSEGPLANPassword(String value) {
        return new JAXBElement<String>(_GetReportBlockSEGPLANPassword_QNAME, String.class, DrillSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "resetState", scope = DrillSEGPLAN.class)
    public JAXBElement<Boolean> createDrillSEGPLANResetState(Boolean value) {
        return new JAXBElement<Boolean>(_DrillSEGPLANResetState_QNAME, Boolean.class, DrillSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "refresh", scope = DrillSEGPLAN.class)
    public JAXBElement<Boolean> createDrillSEGPLANRefresh(Boolean value) {
        return new JAXBElement<Boolean>(_DrillSEGPLANRefresh_QNAME, Boolean.class, DrillSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "getFromLatestDocumentInstance", scope = DrillSEGPLAN.class)
    public JAXBElement<Boolean> createDrillSEGPLANGetFromLatestDocumentInstance(Boolean value) {
        return new JAXBElement<Boolean>(_DrillSEGPLANGetFromLatestDocumentInstance_QNAME, Boolean.class, DrillSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "getFromUserInstance", scope = DrillSEGPLAN.class)
    public JAXBElement<Boolean> createDrillSEGPLANGetFromUserInstance(Boolean value) {
        return new JAXBElement<Boolean>(_DrillSEGPLANGetFromUserInstance_QNAME, Boolean.class, DrillSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "turnOutputToVTable", scope = DrillSEGPLAN.class)
    public JAXBElement<Boolean> createDrillSEGPLANTurnOutputToVTable(Boolean value) {
        return new JAXBElement<Boolean>(_DrillSEGPLANTurnOutputToVTable_QNAME, Boolean.class, DrillSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "closeDocument", scope = DrillSEGPLAN.class)
    public JAXBElement<Boolean> createDrillSEGPLANCloseDocument(Boolean value) {
        return new JAXBElement<Boolean>(_DrillSEGPLANCloseDocument_QNAME, Boolean.class, DrillSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "startRow", scope = DrillSEGPLAN.class)
    public JAXBElement<Integer> createDrillSEGPLANStartRow(Integer value) {
        return new JAXBElement<Integer>(_DrillSEGPLANStartRow_QNAME, Integer.class, DrillSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "endRow", scope = DrillSEGPLAN.class)
    public JAXBElement<Integer> createDrillSEGPLANEndRow(Integer value) {
        return new JAXBElement<Integer>(_DrillSEGPLANEndRow_QNAME, Integer.class, DrillSEGPLAN.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "sessionID", scope = QaaWSHeader.class)
    public JAXBElement<String> createQaaWSHeaderSessionID(String value) {
        return new JAXBElement<String>(_QaaWSHeaderSessionID_QNAME, String.class, QaaWSHeader.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "serializedSession", scope = QaaWSHeader.class)
    public JAXBElement<String> createQaaWSHeaderSerializedSession(String value) {
        return new JAXBElement<String>(_QaaWSHeaderSerializedSession_QNAME, String.class, QaaWSHeader.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "ClientType", scope = QaaWSHeader.class)
    public JAXBElement<String> createQaaWSHeaderClientType(String value) {
        return new JAXBElement<String>(_QaaWSHeaderClientType_QNAME, String.class, QaaWSHeader.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "AuditingObjectID", scope = QaaWSHeader.class)
    public JAXBElement<String> createQaaWSHeaderAuditingObjectID(String value) {
        return new JAXBElement<String>(_QaaWSHeaderAuditingObjectID_QNAME, String.class, QaaWSHeader.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "WS_SEGPLAN", name = "AuditingObjectName", scope = QaaWSHeader.class)
    public JAXBElement<String> createQaaWSHeaderAuditingObjectName(String value) {
        return new JAXBElement<String>(_QaaWSHeaderAuditingObjectName_QNAME, String.class, QaaWSHeader.class, value);
    }

}
