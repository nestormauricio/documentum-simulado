import java.util.*;

public class FlujoTrabajo {
    private DocumentoService servicio = new DocumentoService();
    private ReglaService reglaService = new ReglaService();

    public void ejecutar() {
        List<Documento> documentos = servicio.listarDocumentos();
        int aprobados = 0;
        int revisados = 0;

        for (Documento doc : documentos) {
            System.out.println("Documento: " + doc.tipo + " | Estado: " + doc.estado);

            Optional<String> accion = reglaService.obtenerAccion(doc.tipo, doc.estado);

            if (accion.isPresent()) {
                switch (accion.get()) {
                    case "Aprobar":
                        aprobarDocumento(doc);
                        aprobados++;
                        break;
                    case "Revisar":
                        System.out.println("Enviando a revisión: " + doc.tipo);
                        doc.estado = "En Revisión";
                        revisados++;
                        break;
                    default:
                        System.out.println("Acción no reconocida: " + accion.get());
                }
            } else {
                System.out.println("No hay regla para este documento.");
            }
        }

        servicio.guardarDocumentos(documentos); // ✅ guarda todos al final

        // Resumen final
        System.out.println("\nResumen del flujo:");
        System.out.println("Documentos aprobados: " + aprobados);
        System.out.println("Documentos enviados a revisión: " + revisados);
        System.out.println("Total procesados: " + documentos.size());
    }

    public void aprobarDocumento(Documento doc) {
        System.out.println("Aprobando documento: " + doc.tipo);
        doc.estado = "Aprobado";
        doc.version += 1;
    }
}

// import java.util.*;

// public class FlujoTrabajo {
// private DocumentoService servicio = new DocumentoService();
// private ReglaService reglaService = new ReglaService();

// public void ejecutar() {
// List<Documento> documentos = servicio.listarDocumentos();

// for (Documento doc : documentos) {
// System.out.println("Documento: " + doc.nombre + " | Estado: " + doc.estado);

// Optional<String> accion = reglaService.obtenerAccion(doc.tipo, doc.estado);

// if (accion.isPresent()) {
// switch (accion.get()) {
// case "Aprobar":
// aprobarDocumento(doc);
// break;
// case "Revisar":
// System.out.println("Enviando a revisión: " + doc.nombre);
// doc.estado = "En Revisión";
// break;
// default:
// System.out.println("Acción no reconocida: " + accion.get());
// }
// } else {
// System.out.println("No hay regla para este documento.");
// }
// }

// servicio.guardarDocumentos(documentos); // ✅ guarda todos al final
// }

// public void aprobarDocumento(Documento doc) {
// System.out.println("Aprobando documento: " + doc.nombre);
// doc.estado = "Aprobado";
// doc.version += 1;
// }
// }

// import java.util.*;

// public class FlujoTrabajo {
// private DocumentoService servicio = new DocumentoService();
// private ReglaService reglaService = new ReglaService();

// public void ejecutar() {
// List<Documento> documentos = servicio.listarDocumentos();

// for (Documento doc : documentos) {
// System.out.println("Documento: " + doc.nombre + " | Estado: " + doc.estado);

// Optional<String> accion = reglaService.obtenerAccion(doc.tipo, doc.estado);

// if (accion.isPresent()) {
// switch (accion.get()) {
// case "Aprobar":
// aprobarDocumento(doc);
// break;
// case "Revisar":
// System.out.println("Enviando a revisión: " + doc.nombre);
// doc.estado = "En Revisión";
// break;
// default:
// System.out.println("Acción no reconocida: " + accion.get());
// }
// } else {
// System.out.println("No hay regla para este documento.");
// }
// }

// servicio.guardarDocumentos(documentos); // guarda todos juntos
// }

// public void aprobarDocumento(Documento doc) {
// System.out.println("Aprobando documento: " + doc.nombre);
// doc.estado = "Aprobado";
// doc.version += 1;
// }
// }

// public class FlujoTrabajo {
// public void aprobarDocumento(Documento doc) {
// System.out.println("Aprobando documento: " + doc.nombre);
// doc.estado = "Aprobado";
// doc.version += 1;
// }
// }
