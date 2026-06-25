package ro.techparts.efactura.service;

import org.springframework.stereotype.Service;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class ValidareXmlService {

    public List<String> valideaza(String xml) {
        List<String> erori = new ArrayList<>();
        try {
            SchemaFactory factory =
                    SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new File("scheme/UBL-Invoice-2.1.xsd"));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new StringReader(xml)));
        } catch (SAXException e) {
            erori.add(e.getMessage());
        } catch (IOException e) {
            erori.add("Eroare la citirea documentului: " + e.getMessage());
        }
        return erori;
    }
}