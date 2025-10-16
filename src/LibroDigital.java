public class LibroDigital extends Libro {

    private Double tamaño;
    private String disponibilidad;

    public LibroDigital(String t, String a, double p, int e, double tam) {
    }

    public LibroDigital(String titulo, String autor, String precio, Integer numEjemplares, String codigo, Double tamaño, String disponibilidad) {
        super(titulo, autor, precio, numEjemplares, codigo);
        this.tamaño = tamaño;
        this.disponibilidad = disponibilidad;
    }

    public Double getTamaño() {
        return tamaño;
    }

    public void setTamaño(Double tamaño) {
        this.tamaño = tamaño;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    @Override
    public String toString() {
        return "LibroDigital{" +
                "tamaño=" + tamaño +
                ", disponibilidad='" + disponibilidad + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", precio='" + precio + '\'' +
                ", numEjemplares=" + numEjemplares +
                ", codigo='" + codigo + '\'' +
                '}';
    }

    @Override
    public String mostrarlibro() {
        return "LIBRO DIGITAL" + "Titulo: " + titulo + "Autor: " + autor + "Precio: " + precio + "Numero de Ejemplares" + numEjemplares + "codigo" + codigo + "Tamaño: " + tamaño + "Disponibilidad: " + disponibilidad;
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
