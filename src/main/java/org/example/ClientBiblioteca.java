package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientBiblioteca {

    private static final String HOST = "localhost";
    private static final int    PORT = 5001;

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket(HOST, PORT);
        System.out.println("[Client] Conectat la server.");

        BufferedReader serverIn  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter    serverOut = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

        // Serverul intreaba ce client esti
        System.out.println(serverIn.readLine());
        System.out.print("Alege (1 sau 2): ");
        String alegere = userInput.readLine();
        serverOut.println(alegere);

        // Mesaj de confirmare de la server
        System.out.println(serverIn.readLine());

        System.out.println();
        System.out.println("Exemple de comenzi:");
        System.out.println("  ADD:Morometii:Marin Preda:1955");
        System.out.println("  LIST");
        System.out.println("  EXIT");
        System.out.println();

        String comanda;
        while (true) {
            System.out.print("Tu: ");
            comanda = userInput.readLine();

            if (comanda == null) break;

            serverOut.println(comanda);

            String raspuns;
            while ((raspuns = serverIn.readLine()) != null) {
                System.out.println("Server: " + raspuns);
                if (!raspuns.startsWith("  [") && !raspuns.startsWith("---")) {
                    break;
                }
            }

            if (comanda.equalsIgnoreCase("EXIT")) break;
        }

        socket.close();
        System.out.println("[Client] Deconectat.");
    }
}
