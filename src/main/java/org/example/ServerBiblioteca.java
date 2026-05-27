package org.example;

import org.example.bd.ConexiuneBD;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerBiblioteca {

    private static final int PORT = 5001;

    public static void pornesteServer() {
        new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(PORT)) {
                System.out.println("[Server] Pornit pe portul " + PORT + ", ruleaza ClientBiblioteca.java");

                while (true) {
                    Socket socket = serverSocket.accept();
                    System.out.println("[Server] Client conectat: " + socket.getInetAddress());
                    new Thread(new ClientHandler(socket)).start();
                }

            } catch (IOException e) {
                System.out.println("[Server] Eroare: " + e.getMessage());
            }
        }).start();
    }

    private static class ClientHandler implements Runnable {

        private final Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                    BufferedReader in  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    PrintWriter    out = new PrintWriter(socket.getOutputStream(), true)
            ) {
                // La conectare, serverul intreaba ce client esti
                out.println("Bine ai venit! Alege clientul: 1 = Cata Dumitrache | 2 = Alex Serban");
                String alegere = in.readLine();
                int clientId;

                if ("1".equals(alegere)) {
                    clientId = 1;
                    out.println("Conectat ca: Cata Dumitrache. Comenzi: ADD:titlu:autor:an | LIST | EXIT");
                } else if ("2".equals(alegere)) {
                    clientId = 2;
                    out.println("Conectat ca: Alex Serban. Comenzi: ADD:titlu:autor:an | LIST | EXIT");
                } else {
                    out.println("Client invalid. Deconectat.");
                    return;
                }

                String mesaj;
                while ((mesaj = in.readLine()) != null) {

                    System.out.println("[Server] Client " + clientId + " a trimis: " + mesaj);

                    if (mesaj.equalsIgnoreCase("EXIT")) {
                        out.println("La revedere!");
                        break;
                    }

                    if (mesaj.equalsIgnoreCase("LIST")) {
                        try {
                            var carti = ConexiuneBD.getCitireToateCartile();
                            out.println("--- Carti in biblioteca (" + carti.size() + ") ---");
                            for (var c : carti) {
                                String proprietar = c.getClientId() == 1 ? "Ion Popescu"
                                                  : c.getClientId() == 2 ? "Maria Ionescu"
                                                  : "fara client";
                                out.println("  [" + c.getId() + "] " + c.getTitlu()
                                        + " - " + c.getAutor()
                                        + " (" + c.getAnPublicare() + ")"
                                        + " | client: " + proprietar);
                            }
                        } catch (Exception e) {
                            out.println("Eroare BD: " + e.getMessage());
                        }
                        continue;
                    }

                    if (mesaj.startsWith("ADD:")) {
                        String[] parti = mesaj.split(":");
                        if (parti.length < 4) {
                            out.println("Format gresit! Foloseste: ADD:titlu:autor:an");
                            continue;
                        }
                        try {
                            String titlu = parti[1].trim();
                            String autor = parti[2].trim();
                            int    an    = Integer.parseInt(parti[3].trim());

                            // salvam cartea asociata clientului curent
                            ConexiuneBD.salveazaCarteNou(titlu, autor, an, clientId);
                            out.println("Carte adaugata cu succes: " + titlu + " - " + autor);

                        } catch (NumberFormatException e) {
                            out.println("Anul trebuie sa fie un numar!");
                        } catch (Exception e) {
                            out.println("Eroare la salvare: " + e.getMessage());
                        }
                        continue;
                    }

                    out.println("Comanda necunoscuta. Comenzi valide: ADD:titlu:autor:an | LIST | EXIT");
                }

            } catch (IOException e) {
                System.out.println("[Server] Client deconectat.");
            }
        }
    }
}
