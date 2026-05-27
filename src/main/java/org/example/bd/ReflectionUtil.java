package org.example.bd;

import org.example.entitati.Carte;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class ReflectionUtil {

    // Modifica campul privat "titlu" direct prin Reflection
    // fara a folosi setter-ul (ca in exemplul profesorului)

    public static void modificaTitluPrinReflection(Carte carte, String titluNou) {
        try {
            // 1. Obtinem obiectul Field pentru campul "titlu"
            Field campTitlu = carte.getClass().getDeclaredField("titlu");

            // 2. Facem campul accesibil
            campTitlu.setAccessible(true);

            System.out.printf("[Reflection] Camp gasit: %s %s %s | Valoare veche: %s%n",
                    Modifier.toString(campTitlu.getModifiers()),
                    campTitlu.getType().getName(),
                    campTitlu.getName(),
                    campTitlu.get(carte));

            // 3. Modificam valoarea direct, fara setter
            campTitlu.set(carte, titluNou);

            System.out.printf("[Reflection] Valoare noua setata: %s -> %s%n",
                    campTitlu.getName(), campTitlu.get(carte));

        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.out.println("[Reflection] Eroare la modificarea campului: " + e.getMessage());
        }
    }


    // Afiseaza toate campurile entitatii Carte

    public static void afiseazaCampuriCarte(Carte carte) {
        System.out.println("[Reflection] Campurile entitatii Carte:");
        for (Field camp : carte.getClass().getDeclaredFields()) {
            camp.setAccessible(true);
            try {
                System.out.printf("  %s %s %s = %s%n",
                        Modifier.toString(camp.getModifiers()),
                        camp.getType().getName(),
                        camp.getName(),
                        camp.get(carte));
            } catch (IllegalAccessException e) {
                System.out.println("  Nu s-a putut accesa campul: " + camp.getName());
            }
        }
    }
}
