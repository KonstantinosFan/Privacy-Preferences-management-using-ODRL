
package mypackage.odrlEntities;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ConflictTerm.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ConflictTerm">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="http://www.w3.org/ns/odrl/2/perm"/>
 *     &lt;enumeration value="http://www.w3.org/ns/odrl/2/prohibit"/>
 *     &lt;enumeration value="http://www.w3.org/ns/odrl/2/invalid"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ConflictTerm", namespace = "http://www.w3.org/ns/odrl/2/")
@XmlEnum
public enum ConflictTerm {

    @XmlEnumValue("http://www.w3.org/ns/odrl/2/perm")
    HTTP_WWW_W_3_ORG_NS_ODRL_2_PERM("http://www.w3.org/ns/odrl/2/perm"),
    @XmlEnumValue("http://www.w3.org/ns/odrl/2/prohibit")
    HTTP_WWW_W_3_ORG_NS_ODRL_2_PROHIBIT("http://www.w3.org/ns/odrl/2/prohibit"),
    @XmlEnumValue("http://www.w3.org/ns/odrl/2/invalid")
    HTTP_WWW_W_3_ORG_NS_ODRL_2_INVALID("http://www.w3.org/ns/odrl/2/invalid");
    private final String value;

    ConflictTerm(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ConflictTerm fromValue(String v) {
        for (ConflictTerm c: ConflictTerm.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
