package DOM;

import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class Ej1 {

    public static void main(String[] args) throws ParserConfigurationException, IOException, DOMException, TransformerException, SAXException {

        //Creal el factory y el builder
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        //Cargar el archivo XML
        Document document = builder.parse("catalogo.xml");
        document.getDocumentElement().normalize();

        //Modificar el autor del libro con ID 2
        NodeList listaProductos = document.getElementsByTagName("producto");
        for (int i =0; i < listaProductos.getLength(); i++){
            Element producto = (Element) listaProductos.item(i);
            if(producto.getAttribute("codigo").equals("A100")){
                producto.getElementsByTagName("disponibilidad").item(0).setTextContent("Agotado");
                System.out.println("Cambio de disponibilidad:  "+
                        producto.getElementsByTagName("disponibilidad").item(0).getTextContent());
            break;
            }
        }

        for(int i =0; i< listaProductos.getLength(); i++){
            Element producto = (Element) listaProductos.item(i);
            System.out.println("Codigo: " +producto.getAttribute("codigo")+"\n" +
                    "Nombre: "+producto.getElementsByTagName("nombre").item(0).getTextContent()+" \n" +
                    "Precio: "+producto.getElementsByTagName("precio").item(0).getTextContent()+" \n" +
                    "Disponibilidad: "+producto.getElementsByTagName("disponibilidad").item(0).getTextContent());
        }


        //Serializar DOM
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();

        DOMSource source = new DOMSource(document);
        StreamResult result = new StreamResult(new File("catalogo.xml"));
        transformer.transform(source, result);
        System.out.println("Modificados los datos en catalogo.xml");
    }
}
