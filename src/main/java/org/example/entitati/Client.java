package org.example.entitati;

import java.util.ArrayList;
import java.util.List;

public class Client {

    private int id;
    private String nume;
    private String email;
    private List<Carte> cartiImprumutate; // relatia 1-to-many: un client -> mai multe carti

    public Client() {
        this(0, "-", "-");
    }

    public Client(int id, String nume, String email) {
        this.id = id;
        this.nume = nume;
        this.email = email;
        this.cartiImprumutate = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNume() { return nume; }
    public void setNume(String nume) { this.nume = nume; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<Carte> getCartiImprumutate() { return cartiImprumutate; }
    public void setCartiImprumutate(List<Carte> carti) { this.cartiImprumutate = carti; }

    public void adaugaCarte(Carte carte) {
        cartiImprumutate.add(carte);
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Client{");
        sb.append("id=").append(id);
        sb.append(", nume='").append(nume).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", cartiImprumutate=").append(cartiImprumutate.size());
        sb.append('}');
        return sb.toString();
    }
}
