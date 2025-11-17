import java.io.File;
import java.util.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;

public class ReglaService {
    private final String ruta = "config/reglas.xml";

    public List<Regla> cargarReglas() {
        List<Regla> reglas = new ArrayList<>();
        try {
            File archivo = new File(ruta);
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(archivo);
            doc.getDocumentElement().normalize();

            NodeList lista = doc.getElementsByTagName("regla");
            for (int i = 0; i < lista.getLength(); i++) {
                Element e = (Element) lista.item(i);
                String tipo = e.getAttribute("tipo");
                String estado = e.getAttribute("estado");
                String accion = e.getAttribute("accion");
                reglas.add(new Regla(tipo, estado, accion));
            }
        } catch (Exception e) {
            System.out.println("Error al leer reglas: " + e.getMessage());
        }
        return reglas;
    }

    public Optional<String> obtenerAccion(String tipo, String estado) {
        return cargarReglas().stream()
                .filter(r -> r.tipo.equals(tipo) && r.estado.equals(estado))
                .map(r -> r.accion)
                .findFirst();
    }
}