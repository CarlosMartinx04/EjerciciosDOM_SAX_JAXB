package SAX;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Ejercicio2 {
    public static void main(String[] args) throws Exception {
        //Crear instancia SAXParserFactory
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();

        //Definir el handler para manejar los eventos de SAX
        DefaultHandler handler = new DefaultHandler(){
        boolean nombre, precio, disponibilidad;
            @Override
            public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
                super.startElement(uri, localName, qName, attributes);

                    if(qName.equals("producto")){
                    String codigo = attributes.getValue("codigo");
                    System.out.println("Codigo: "+codigo);
                }

                if(qName.equals("nombre")){nombre=true;}

                if(qName.equals("precio")){precio=true;}

                if(qName.equals("disponibilidad")){disponibilidad=true;}

            }

            @Override
            public void endElement(String uri, String localName, String qName) throws SAXException {
                if(qName.equals("nombre")){nombre=false;}

                if(qName.equals("precio")){precio=false;}

                if(qName.equals("disponibilidad")){disponibilidad=false;}
            }

            @Override
            public void characters(char[] ch, int start, int length) throws SAXException {
                super.characters(ch, start, length);

                if(nombre){
                    System.out.println("Nombre: "+ new String(ch, start, length));
                }

                if(precio){
                    System.out.println("Precio: "+ new String(ch, start, length));
                }

                if(disponibilidad){
                    System.out.println("Disponibilidad: "+ new String(ch, start, length)+"\n");
                }


            }
        };
        saxParser.parse("catalogo.xml",handler);
    }
}
