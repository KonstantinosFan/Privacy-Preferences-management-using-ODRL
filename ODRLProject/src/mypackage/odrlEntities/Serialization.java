package mypackage.odrlEntities;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;


public class Serialization{

    public static String convertToXML(Object obj, String rootElementName,String namespace) throws JAXBException{
        JAXBContext context = JAXBContext.newInstance(obj.getClass());
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marshaller.marshal(new JAXBElement<>(new QName( namespace , rootElementName), (Class<Object>)obj.getClass(), null, obj), System.out);
        return null;
    }

}
