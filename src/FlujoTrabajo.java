public class FlujoTrabajo {
    public void aprobarDocumento(Documento doc) {
        System.out.println("Aprobando documento: " + doc.nombre);
        doc.estado = "Aprobado";
        doc.version += 1;
    }
}
