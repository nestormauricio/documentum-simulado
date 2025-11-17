public class Documento {
    public String tipo;
    public String estado;
    public String responsable;
    public int version;
    public String area;

    public Documento(String tipo, String estado, String responsable, int version, String area) {
        this.tipo = tipo;
        this.estado = estado;
        this.responsable = responsable;
        this.version = version;
        this.area = area;
    }

    @Override
    public String toString() {
        return tipo + "," + estado + "," + responsable + "," + version + "," + area;
    }
}

// public class Documento {
// public String id;
// public String nombre;
// public String tipo;
// public int version;
// public String estado;

// public Documento(String id, String nombre, String tipo, int version, String
// estado) {
// this.id = id;
// this.nombre = nombre;
// this.tipo = tipo;
// this.version = version;
// this.estado = estado;
// }

// @Override
// public String toString() {
// return id + "," + nombre + "," + tipo + "," + version + "," + estado;
// }
// }