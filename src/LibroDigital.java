public class LibroDigital extends Libro {

    private String tamaño;
    private String disponibilidad;

    public LibroDigital() {
    }

    public LibroDigital(String autor, int numEjemplares, String precio, String titulo, String disponibilidad, String tamaño) {
        super(autor, numEjemplares, precio, titulo);
        this.disponibilidad = disponibilidad;
        this.tamaño = tamaño;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    @Override
    public String toString() {
        return super.toString() + "LibroDigital{" +
                "disponibilidad='" + disponibilidad + '\'' +
                ", tamaño='" + tamaño + '\'' +
                '}';
    }

    @Override
    public String mostrarlibro() {
        return "Titulo: " + titulo + "Autor: " + autor + "Precio: " + precio + "Numero de Ejemplares" + numEjemplares + "Tamaño: " + tamaño + "Disponibilidad: " + disponibilidad;
    }

    public int prestar(int cant) {
        if (disponibilidad.equals("si")) {
            return numEjemplares -= cant;
        }
        return 0;
    }

    public int devolver ( int cant){
        if (disponibilidad.equals("si")) {
            return numEjemplares += cant;
        }
        return cant;
    }
}
