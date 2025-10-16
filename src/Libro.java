public class Libro {

    protected String titulo;
    protected String autor;
    protected String precio;
    protected Integer numEjemplares;
    protected String codigo;

    public Libro() {
    }

    public Libro(String titulo, String autor, String precio, Integer numEjemplares, String codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
        this.numEjemplares = numEjemplares;
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public Integer getNumEjemplares() {
        return numEjemplares;
    }

    public void setNumEjemplares(Integer numEjemplares) {
        this.numEjemplares = numEjemplares;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", precio='" + precio + '\'' +
                ", numEjemplares=" + numEjemplares +
                ", codigo='" + codigo + '\'' +
                '}';
    }



    public String mostrarlibro() {
        return "Titulo: " + titulo + "Autor: " + autor + "Precio: " + precio + "Numero de Ejemplares" + numEjemplares + "Codigo: " + codigo;
    }

    public void mostrarLibro() {
    }
}


