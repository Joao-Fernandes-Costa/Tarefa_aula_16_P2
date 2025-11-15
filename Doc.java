// Arquivo: Documento.java
public class Doc {
    private int id;
    private String tipo;
    private int paginas;

    // Construtor
    public Doc(int id, String tipo, int paginas) {
        this.id = id;
        this.tipo = tipo;
        this.paginas = paginas;
    }

    // Getters para que a fila possa ler os dados
    public int getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPaginas() {
        return paginas;
    }

    // Sobrescreve o método toString() para facilitar a visualização
    @Override
    public String toString() {
        return "Documento [ID: " + id + ", Tipo: " + tipo + ", Páginas: " + paginas + "]";
    }
}