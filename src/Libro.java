public class Libro {

    protected String titulo;
    protected String autor;
    protected String precio;
    protected Integer numEjemplares;

    public Libro() {
    }

    public Libro(String autor, Integer numEjemplares, String precio, String titulo) {
        this.autor = autor;
        this.numEjemplares = numEjemplares;
        this.precio = precio;
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getNumEjemplares() {
        return numEjemplares;
    }

    public void setNumEjemplares(Integer numEjemplares) {
        this.numEjemplares = numEjemplares;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "autor='" + autor + '\'' +
                ", titulo='" + titulo + '\'' +
                ", precio='" + precio + '\'' +
                ", numEjemplares='" + numEjemplares + '\'' +
                '}';
    }
    public String mostrarlibro() {
        return "Titulo: " + titulo + "Autor: " + autor + "Precio: " + precio + "Numero de Ejemplares" + numEjemplares;
    }
}


