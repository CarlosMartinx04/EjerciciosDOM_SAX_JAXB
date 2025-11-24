package JAXB;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import java.io.File;

public class Ejercicio3 {

    public static void main(String[] args) throws JAXBException {

        File file = new File("catalogo.xml");
        JAXBContext jaxbContext = JAXBContext.newInstance(Catalogo.class);

        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Catalogo catalogo = (Catalogo) unmarshaller.unmarshal(file);


        catalogo.getCatalogo().forEach(producto->{
            System.out.println("Codigo: "+producto.getCodigo());
            System.out.println("Nombre: "+producto.getNombre());
            System.out.println("Disponibilidad: "+producto.getDisponibilidad());
            System.out.println("Precio: "+producto.getPrecio());
        });


        File outputfile = new File("catalogo_modificado.xml");

        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT,true);
        marshaller.marshal(catalogo, outputfile);
        System.out.println("Archivo guardado como catalogo_modificado.xml");

    }
}
