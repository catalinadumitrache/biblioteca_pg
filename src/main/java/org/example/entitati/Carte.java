package org.example.entitati;

public class Carte {

    private int id;
    private String titlu;
    private String autor;
    private int anPublicare;
    private boolean disponibila;
    private int clientId; // FK -> clienti (relatia 1 la multe: un client are mai multe carti)

    public Carte() {
        this(0, "-", "-", 0, true, 0);
    }

    public Carte(int id, String titlu, String autor, int anPublicare, boolean disponibila, int clientId) {
        this.id = id;
        this.titlu = titlu;
        this.autor = autor;
        this.anPublicare = anPublicare;
        this.disponibila = disponibila;
        this.clientId = clientId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitlu() { return titlu; }
    public void setTitlu(String titlu) { this.titlu = titlu; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public int getAnPublicare() { return anPublicare; }
    public void setAnPublicare(int anPublicare) { this.anPublicare = anPublicare; }

    public boolean isDisponibila() { return disponibila; }
    public void setDisponibila(boolean disponibila) { this.disponibila = disponibila; }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Carte{");
        sb.append("id=").append(id);
        sb.append(", titlu='").append(titlu).append('\'');
        sb.append(", autor='").append(autor).append('\'');
        sb.append(", anPublicare=").append(anPublicare);
        sb.append(", disponibila=").append(disponibila);
        sb.append(", clientId=").append(clientId);
        sb.append('}');
        return sb.toString();
    }
}
