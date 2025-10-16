public class LibroImpreso extends Libro{

    private String peso;

    public LibroImpreso(String t, String a, double p, int e, double peso) {
    }

    public LibroImpreso(String titulo, String autor, String precio, Integer numEjemplares, String codigo, String peso) {
        super(titulo, autor, precio, numEjemplares, codigo);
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
        return "LibroImpreso{" +
                "peso='" + peso + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", precio='" + precio + '\'' +
                ", numEjemplares=" + numEjemplares +
                ", codigo='" + codigo + '\'' +
                '}';
    }

    @Override
    public String mostrarlibro() {
        return "Titulo: " + titulo + "Autor: " + autor + "Precio: " + precio + "Numero de Ejemplares" + numEjemplares + "codigo" +  codigo + "Peso: " + peso;
    }
}
