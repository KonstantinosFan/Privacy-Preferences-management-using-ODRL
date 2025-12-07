
package mypackage.odrlEntities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAnyAttribute;
import javax.xml.bind.annotation.XmlAnyElement;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlElementRefs;
import javax.xml.bind.annotation.XmlType;
import javax.xml.namespace.QName;
import org.w3c.dom.Element;


/**
 * <p>Java class for Policy complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Policy">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence maxOccurs="unbounded" minOccurs="0">
 *         &lt;element ref="{http://www.w3.org/ns/odrl/2/}permission" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element ref="{http://www.w3.org/ns/odrl/2/}prohibition" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;any processContents='lax' namespace='##other' maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *       &lt;attribute name="uid" use="required" type="{http://www.w3.org/ns/odrl/2/}URIQnameQcode" />
 *       &lt;attribute name="type" use="required" type="{http://www.w3.org/ns/odrl/2/}URIQnameQcode" />
 *       &lt;attribute name="conflict" type="{http://www.w3.org/ns/odrl/2/}ConflictTerm" />
 *       &lt;attribute name="undefined" type="{http://www.w3.org/ns/odrl/2/}UndefinedTerm" />
 *       &lt;attribute name="inheritAllowed" type="{http://www.w3.org/2001/XMLSchema}boolean" />
 *       &lt;attribute name="inheritFrom" type="{http://www.w3.org/ns/odrl/2/}URIQnameQcode" />
 *       &lt;attribute name="inheritRelation" type="{http://www.w3.org/ns/odrl/2/}URIQnameQcode" />
 *       &lt;attribute name="profile" type="{http://www.w3.org/ns/odrl/2/}URIQnameQcode" />
 *       &lt;anyAttribute processContents='lax' namespace='##other'/>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Policy", namespace = "http://www.w3.org/ns/odrl/2/", propOrder = {
    "permissionAndProhibitionAndAny"
})
public class Policy {

    @XmlElementRefs({
        @XmlElementRef(name = "permission", namespace = "http://www.w3.org/ns/odrl/2/", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "prohibition", namespace = "http://www.w3.org/ns/odrl/2/", type = JAXBElement.class, required = false)
    })
    @XmlAnyElement(lax = true)
    protected List<Object> permissionAndProhibitionAndAny;
    @XmlAttribute(name = "uid", required = true)
    protected String uid;
    @XmlAttribute(name = "type", required = true)
    protected String type;
    @XmlAttribute(name = "conflict")
    protected ConflictTerm conflict;
    @XmlAttribute(name = "undefined")
    protected UndefinedTerm undefined;
    @XmlAttribute(name = "inheritAllowed")
    protected Boolean inheritAllowed;
    @XmlAttribute(name = "inheritFrom")
    protected String inheritFrom;
    @XmlAttribute(name = "inheritRelation")
    protected String inheritRelation;
    @XmlAttribute(name = "profile")
    protected String profile;
    @XmlAnyAttribute
    private Map<QName, String> otherAttributes = new HashMap<QName, String>();

    /**
     * Gets the value of the permissionAndProhibitionAndAny property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the permissionAndProhibitionAndAny property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPermissionAndProhibitionAndAny().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link JAXBElement }{@code <}{@link Permission }{@code >}
     * {@link JAXBElement }{@code <}{@link Prohibition }{@code >}
     * {@link Element }
     * {@link Object }
     * 
     * 
     */
    public List<Object> getPermissionAndProhibitionAndAny() {
        if (permissionAndProhibitionAndAny == null) {
            permissionAndProhibitionAndAny = new ArrayList<Object>();
        }
        return this.permissionAndProhibitionAndAny;
    }

    /**
     * Gets the value of the uid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUid() {
        return uid;
    }

    /**
     * Sets the value of the uid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUid(String value) {
        this.uid = value;
    }

    /**
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
    }

    /**
     * Gets the value of the conflict property.
     * 
     * @return
     *     possible object is
     *     {@link ConflictTerm }
     *     
     */
    public ConflictTerm getConflict() {
        return conflict;
    }

    /**
     * Sets the value of the conflict property.
     * 
     * @param value
     *     allowed object is
     *     {@link ConflictTerm }
     *     
     */
    public void setConflict(ConflictTerm value) {
        this.conflict = value;
    }

    /**
     * Gets the value of the undefined property.
     * 
     * @return
     *     possible object is
     *     {@link UndefinedTerm }
     *     
     */
    public UndefinedTerm getUndefined() {
        return undefined;
    }

    /**
     * Sets the value of the undefined property.
     * 
     * @param value
     *     allowed object is
     *     {@link UndefinedTerm }
     *     
     */
    public void setUndefined(UndefinedTerm value) {
        this.undefined = value;
    }

    /**
     * Gets the value of the inheritAllowed property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isInheritAllowed() {
        return inheritAllowed;
    }

    /**
     * Sets the value of the inheritAllowed property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setInheritAllowed(Boolean value) {
        this.inheritAllowed = value;
    }

    /**
     * Gets the value of the inheritFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInheritFrom() {
        return inheritFrom;
    }

    /**
     * Sets the value of the inheritFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInheritFrom(String value) {
        this.inheritFrom = value;
    }

    /**
     * Gets the value of the inheritRelation property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInheritRelation() {
        return inheritRelation;
    }

    /**
     * Sets the value of the inheritRelation property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInheritRelation(String value) {
        this.inheritRelation = value;
    }

    /**
     * Gets the value of the profile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProfile() {
        return profile;
    }

    /**
     * Sets the value of the profile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProfile(String value) {
        this.profile = value;
    }

    /**
     * Gets a map that contains attributes that aren't bound to any typed property on this class.
     * 
     * <p>
     * the map is keyed by the name of the attribute and 
     * the value is the string value of the attribute.
     * 
     * the map returned by this method is live, and you can add new attribute
     * by updating the map directly. Because of this design, there's no setter.
     * 
     * 
     * @return
     *     always non-null
     */
    public Map<QName, String> getOtherAttributes() {
        return otherAttributes;
    }

}
