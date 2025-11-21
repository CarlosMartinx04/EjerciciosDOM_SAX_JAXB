package JAXB;

import java.io.File;

public class Ejercicio3 {

    public static <JAXBContext> void main(String[] args){

        File file = new File("libros.xml");
        JAXBContext jaxbContext = JAXBContext.newInstance(Libros.class);

        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Libros libros =  unmarshaller.unmarshal(file);


        File outputfile = new File("librosmodificados.xml");

        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT,true);
        marshaller.marshal(libros,file);
        System.out.println("Archivo guardado como librosmodificados.xml");

    }

}
