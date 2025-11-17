public class Documento {
    public String id;
    public String nombre;
    public String tipo;
    public int version;
    public String estado;

    public Documento(String id, String nombre, String tipo, int version, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.version = version;
        this.estado = estado;
    }

    @Override
    public String toString() {
        return id + "," + nombre + "," + tipo + "," + version + "," + estado;
    }
}
