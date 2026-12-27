package modelo;

/** Una incidencia del aula: una fila de la tabla incidencia convertida en objeto. */
public class Incidencia {

    private int id;
    private String titulo;
    private String aula;
    

    public void setAula(String aula) {
        this.aula = aula;
    }

    public String getAula() {
        return aula;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    
   
   
}

