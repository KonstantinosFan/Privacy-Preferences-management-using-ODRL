
package mypackage.odrlEntities;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for UndefinedTerm.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="UndefinedTerm">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="http://www.w3.org/ns/odrl/2/support"/>
 *     &lt;enumeration value="http://www.w3.org/ns/odrl/2/ignore"/>
 *     &lt;enumeration value="http://www.w3.org/ns/odrl/2/invalid"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "UndefinedTerm", namespace = "http://www.w3.org/ns/odrl/2/")
@XmlEnum
public enum UndefinedTerm {

    @XmlEnumValue("http://www.w3.org/ns/odrl/2/support")
    HTTP_WWW_W_3_ORG_NS_ODRL_2_SUPPORT("http://www.w3.org/ns/odrl/2/support"),
    @XmlEnumValue("http://www.w3.org/ns/odrl/2/ignore")
    HTTP_WWW_W_3_ORG_NS_ODRL_2_IGNORE("http://www.w3.org/ns/odrl/2/ignore"),
    @XmlEnumValue("http://www.w3.org/ns/odrl/2/invalid")
    HTTP_WWW_W_3_ORG_NS_ODRL_2_INVALID("http://www.w3.org/ns/odrl/2/invalid");
    private final String value;

    UndefinedTerm(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static UndefinedTerm fromValue(String v) {
        for (UndefinedTerm c: UndefinedTerm.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
