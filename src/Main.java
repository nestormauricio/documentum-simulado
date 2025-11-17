public class Main {
	public static void main(String[] args) {
		FlujoTrabajo flujo = new FlujoTrabajo();
		flujo.ejecutar(); // ✅ solo ejecuta el flujo
	}
}

// import java.util.*;

// public class Main {
// public static void main(String[] args) {
// DocumentoService servicio = new DocumentoService();
// FlujoTrabajo flujo = new FlujoTrabajo();

// Documento nuevo = new Documento("001", "Contrato", "Legal", 1, "Pendiente");
// servicio.guardarDocumento(nuevo);

// List<Documento> docs = servicio.listarDocumentos();
// for (Documento d : docs) {
// System.out.println("Documento: " + d.nombre + " | Estado: " + d.estado);
// flujo.aprobarDocumento(d);
// System.out.println("Nuevo estado: " + d.estado + " | Versión: " + d.version);
// }
// }
// }

// public class Main {

// public static void main(String[] args) {
// // TODO Auto-generated method stub

// }

// }
