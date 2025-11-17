import java.io.*;
import java.util.*;

public class DocumentoService {
    private final String ruta = "db/documentos.csv";

    public List<Documento> listarDocumentos() {
        List<Documento> documentos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("DEBUG → Línea leída: " + linea);
                String[] partes = linea.split(",");
                if (partes.length != 5) {
                    System.out.println("Línea inválida: " + linea);
                    continue;
                }

                for (int i = 0; i < partes.length; i++) {
                    System.out.println("  partes[" + i + "] = " + partes[i]);
                }

                Documento doc = new Documento(
                        partes[0].trim(), // tipo
                        partes[1].trim(), // estado
                        partes[2].trim(), // responsable
                        Integer.parseInt(partes[3].trim()), // versión
                        partes[4].trim() // área
                );

                System.out.println("→ Documento creado: tipo=" + doc.tipo + ", estado=" + doc.estado + ", responsable="
                        + doc.responsable + ", versión=" + doc.version + ", área=" + doc.area);
                documentos.add(doc);
            }
        } catch (IOException e) {
            System.out.println("Error al leer documentos: " + e.getMessage());
        }
        return documentos;
    }

    public void guardarDocumentos(List<Documento> documentos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            for (Documento doc : documentos) {
                bw.write(doc.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar documentos: " + e.getMessage());
        }
    }
}

// import java.io.*;
// import java.util.*;

// public class DocumentoService {
// private final String ruta = "db/documentos.csv";

// public void guardarDocumento(Documento doc) {
// // try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {
// try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, false))) {
// bw.write(doc.toString());
// bw.newLine();
// } catch (IOException e) {
// System.out.println("Error al guardar documento: " + e.getMessage());
// }
// }

// public void guardarDocumentos(List<Documento> documentos) {
// try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, false))) {
// for (Documento doc : documentos) {
// bw.write(doc.toString());
// bw.newLine();
// }
// } catch (IOException e) {
// System.out.println("Error al guardar documentos: " + e.getMessage());
// }
// }

// public List<Documento> listarDocumentos() {
// List<Documento> lista = new ArrayList<>();
// try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
// String linea;
// while ((linea = br.readLine()) != null) {
// String[] partes = linea.split(",");
// Documento doc = new Documento(partes[0], partes[1], partes[2],
// Integer.parseInt(partes[3]), partes[4]);
// lista.add(doc);
// }
// } catch (IOException e) {
// System.out.println("Error al leer documentos: " + e.getMessage());
// }

// return lista;
// }
// }