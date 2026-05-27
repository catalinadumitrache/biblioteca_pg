package org.example;

import org.example.bd.ConexiuneBD;
import org.example.bd.ReflectionUtil;
import org.example.entitati.Carte;
import org.example.entitati.Client;

import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        System.out.println("========================================");
        System.out.println("   Management Biblioteca - Pornire");
        System.out.println("========================================");

        // 1. Initializare PostgreSQL + salvare 3 carti si 2 clienti
        System.out.println("\n--- Initializare baza de date PostgreSQL ---");
        ConexiuneBD.initializeazaBD();

        // 2. Afisam ce avem in BD
        System.out.println("\n--- Date salvate in BD ---");
        List<Client> clienti = ConexiuneBD.getCitireToatiClientii();
        for (Client cl : clienti) {
            System.out.println("  " + cl);
        }
        List<Carte> carti = ConexiuneBD.getCitireToateCartile();
        for (Carte c : carti) {
            System.out.println("  " + c);
        }

        // 3. Demo Reflection: afisam toate campurile entitatii Carte
        System.out.println("\n--- Demo Reflection: campurile entitatii Carte ---");
        Carte carteDemo = carti.get(0);
        ReflectionUtil.afiseazaCampuriCarte(carteDemo);

        // 4. Demo Reflection: modificam campul privat "titlu" FARA setter
        System.out.println("\n--- Demo Reflection: modificare camp 'titlu' fara setter ---");
        System.out.println("Inainte: " + carteDemo);
        ReflectionUtil.modificaTitluPrinReflection(carteDemo, "Clean Code (Editia Revizuita)");
        System.out.println("Dupa:    " + carteDemo);

        // 5. Pornim serverul TCP intr-un thread separat (nu mai blocheaza Main)
        System.out.println("\n--- Pornire Server TCP ---");
        ServerBiblioteca.pornesteServer();
    }
}
