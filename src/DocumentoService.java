import java.io.*;
import java.util.*;

public class DocumentoService {
    private final String ruta = "db/documentos.csv";

    public void guardarDocumento(Documento doc) {
        // try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, false))) {
            bw.write(doc.toString());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error al guardar documento: " + e.getMessage());
        }
    }

    public List<Documento> listarDocumentos() {
        List<Documento> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                Documento doc = new Documento(partes[0], partes[1], partes[2], Integer.parseInt(partes[3]), partes[4]);
                lista.add(doc);
            }
        } catch (IOException e) {
            System.out.println("Error al leer documentos: " + e.getMessage());
        }
        return lista;
    }
}
