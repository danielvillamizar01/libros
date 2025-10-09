public class LibroImpreso extends Libro{

    private String peso;


    public LibroImpreso() {
    }

    public LibroImpreso(String autor, String numEjemplares, String precio, String titulo, String peso) {
        super(autor, numEjemplares, precio, titulo);
        this.peso = peso;
    }

    public String getPeso() {
        return peso;
    }

    public void setPeso(String peso) {
        this.peso = peso;
    }

    @Override
    public String toString() {
        return super.toString() + "LibroImpreso{" +
                "peso='" + peso + '\'' +
                '}';
    }
    @Override
    public String mostrarlibro() {
        return "Titulo: " + titulo + "Autor: " + autor + "Precio: " + precio + "Numero de Ejemplares" + numEjemplares + "Peso: " + peso;
    }

    public String prestar() {
        return "Disponibilidad " + disponi;
    }

    public String devolver() {
        return "";
    }
}
