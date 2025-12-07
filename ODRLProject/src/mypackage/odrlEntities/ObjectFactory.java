
package mypackage.odrlEntities;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the mypackage.odrlEntities package. 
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

    private final static QName _Policy_QNAME = new QName("http://www.w3.org/ns/odrl/2/", "Policy");
    private final static QName _Permission_QNAME = new QName("http://www.w3.org/ns/odrl/2/", "permission");
    private final static QName _Constraint_QNAME = new QName("http://www.w3.org/ns/odrl/2/", "constraint");
    private final static QName _Prohibition_QNAME = new QName("http://www.w3.org/ns/odrl/2/", "prohibition");
    private final static QName _Duty_QNAME = new QName("http://www.w3.org/ns/odrl/2/", "duty");
    private final static QName _Action_QNAME = new QName("http://www.w3.org/ns/odrl/2/", "action");
    private final static QName _Party_QNAME = new QName("http://www.w3.org/ns/odrl/2/", "party");
    private final static QName _Asset_QNAME = new QName("http://www.w3.org/ns/odrl/2/", "asset");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: mypackage.odrlEntities
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Policy }
     * 
     */
    public Policy createPolicy() {
        return new Policy();
    }

    /**
     * Create an instance of {@link Prohibition }
     * 
     */
    public Prohibition createProhibition() {
        return new Prohibition();
    }

    /**
     * Create an instance of {@link Duty }
     * 
     */
    public Duty createDuty() {
        return new Duty();
    }

    /**
     * Create an instance of {@link Action }
     * 
     */
    public Action createAction() {
        return new Action();
    }

    /**
     * Create an instance of {@link Permission }
     * 
     */
    public Permission createPermission() {
        return new Permission();
    }

    /**
     * Create an instance of {@link Constraint }
     * 
     */
    public Constraint createConstraint() {
        return new Constraint();
    }

    /**
     * Create an instance of {@link Asset }
     * 
     */
    public Asset createAsset() {
        return new Asset();
    }

    /**
     * Create an instance of {@link Party }
     * 
     */
    public Party createParty() {
        return new Party();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Policy }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.w3.org/ns/odrl/2/", name = "Policy")
    public JAXBElement<Policy> createPolicy(Policy value) {
        return new JAXBElement<Policy>(_Policy_QNAME, Policy.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Permission }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.w3.org/ns/odrl/2/", name = "permission")
    public JAXBElement<Permission> createPermission(Permission value) {
        return new JAXBElement<Permission>(_Permission_QNAME, Permission.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Constraint }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.w3.org/ns/odrl/2/", name = "constraint")
    public JAXBElement<Constraint> createConstraint(Constraint value) {
        return new JAXBElement<Constraint>(_Constraint_QNAME, Constraint.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Prohibition }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.w3.org/ns/odrl/2/", name = "prohibition")
    public JAXBElement<Prohibition> createProhibition(Prohibition value) {
        return new JAXBElement<Prohibition>(_Prohibition_QNAME, Prohibition.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Duty }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.w3.org/ns/odrl/2/", name = "duty")
    public JAXBElement<Duty> createDuty(Duty value) {
        return new JAXBElement<Duty>(_Duty_QNAME, Duty.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Action }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.w3.org/ns/odrl/2/", name = "action")
    public JAXBElement<Action> createAction(Action value) {
        return new JAXBElement<Action>(_Action_QNAME, Action.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Party }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.w3.org/ns/odrl/2/", name = "party")
    public JAXBElement<Party> createParty(Party value) {
        return new JAXBElement<Party>(_Party_QNAME, Party.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Asset }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.w3.org/ns/odrl/2/", name = "asset")
    public JAXBElement<Asset> createAsset(Asset value) {
        return new JAXBElement<Asset>(_Asset_QNAME, Asset.class, null, value);
    }

}
