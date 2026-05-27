package org.example.bd;

import org.example.entitati.Carte;
import org.example.entitati.Client;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConexiuneBD {

    // Configurare PostgreSQL
    private static final String URL      = "jdbc:postgresql://localhost:5432/biblioteca";
    private static final String USER     = "postgres";
    private static final String PAROLA   = "BloonsTowerDefense";

    // Obtine o conexiune la baza de date
    public static Connection getConexiune() throws SQLException {
        return DriverManager.getConnection(URL, USER, PAROLA);
    }


    // Creeaza tabelele si insereaza datele initiale
    // Relatia 1 la multe: 1 client -> multe carti (client_id FK in carti)

    public static void initializeazaBD() throws SQLException {

        try (Connection conn = getConexiune();
             Statement stmt = conn.createStatement()) {

            // Stergem si recreem tabelele (pentru demo curat)
            stmt.executeUpdate("DROP TABLE IF EXISTS carti");
            stmt.executeUpdate("DROP TABLE IF EXISTS clienti");

            // Tabela clienti (partea "1" din relatia 1-to-many)
            stmt.executeUpdate("""
                    CREATE TABLE clienti (
                        id        SERIAL PRIMARY KEY,
                        nume      VARCHAR(100) NOT NULL,
                        email     VARCHAR(100) NOT NULL
                    )
                    """);

            // Tabela carti (partea "many" - are FK catre clienti)
            stmt.executeUpdate("""
                    CREATE TABLE carti (
                        id           SERIAL PRIMARY KEY,
                        titlu        VARCHAR(200) NOT NULL,
                        autor        VARCHAR(100) NOT NULL,
                        an_publicare INT,
                        disponibila  BOOLEAN DEFAULT TRUE,
                        client_id    INT REFERENCES clienti(id) ON DELETE SET NULL
                    )
                    """);

            System.out.println("[BD] Tabele create cu succes.");

            //Salvam 2 clienti
            salveazaClient(conn, "Cata Dumitrache",   "cata@email.com");
            salveazaClient(conn, "Alex Serban",  "dambu@email.com");
            System.out.println("[BD] 2 clienti salvati.");

            // Salvam 3 carti (primele 2 asociate la client 1 si 2 -> 1-to-many)
            salveazaCarte(conn, "Clean Code",               "Robert C. Martin", 2008, true,  1);
            salveazaCarte(conn, "Effective Java",            "Joshua Bloch",     2018, true,  1);
            salveazaCarte(conn, "Design Patterns",           "Gang of Four",     1994, true,  2);
            System.out.println("[BD] 3 carti salvate.");
        }
    }

    // INSERT client - folosim PreparedStatement cu ?
    private static void salveazaClient(Connection conn, String nume, String email) throws SQLException {
        String sql = "INSERT INTO clienti (nume, email) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nume);
            ps.setString(2, email);
            ps.executeUpdate();
        }
    }


    // INSERT carte - cu PreparedStatement
    public static void salveazaCarte(Connection conn,
                                     String titlu, String autor,
                                     int an, boolean disponibila, int clientId) throws SQLException {
        String sql = "INSERT INTO carti (titlu, autor, an_publicare, disponibila, client_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, titlu);
            ps.setString(2, autor);
            ps.setInt(3, an);
            ps.setBoolean(4, disponibila);
            ps.setInt(5, clientId);
            ps.executeUpdate();
        }
    }

    // Adaugare carte cu client asociat (din TCP client)
    public static void salveazaCarteNou(String titlu, String autor, int an, int clientId) throws SQLException {
        try (Connection conn = getConexiune()) {
            String sql = "INSERT INTO carti (titlu, autor, an_publicare, disponibila, client_id) VALUES (?, ?, ?, TRUE, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, titlu);
                ps.setString(2, autor);
                ps.setInt(3, an);
                ps.setInt(4, clientId);
                ps.executeUpdate();
                System.out.println("[BD] Carte adaugata: " + titlu + " - " + autor + " (client " + clientId + ")");
            }
        }
    }

    // SELECT toate cartile - returneaza List<Carte>
    public static List<Carte> getCitireToateCartile() throws SQLException {
        List<Carte> carti = new ArrayList<>();
        String sql = "SELECT id, titlu, autor, an_publicare, disponibila, client_id FROM carti";

        try (Connection conn = getConexiune();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Carte c = new Carte(
                        rs.getInt("id"),
                        rs.getString("titlu"),
                        rs.getString("autor"),
                        rs.getInt("an_publicare"),
                        rs.getBoolean("disponibila"),
                        rs.getInt("client_id")
                );
                carti.add(c);
            }
        }
        return carti;
    }

    // SELECT toti clientii
        public static List<Client> getCitireToatiClientii() throws SQLException {
        List<Client> clienti = new ArrayList<>();
        String sql = "SELECT id, nume, email FROM clienti";

        try (Connection conn = getConexiune();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                clienti.add(new Client(
                        rs.getInt("id"),
                        rs.getString("nume"),
                        rs.getString("email")
                ));
            }
        }
        return clienti;
    }
}
