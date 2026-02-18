package org.yourcompany.yourproject;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        
        ArrayList<Pregunta> preguntes = inicialitzarPreguntes();
        
        TestClasse test = new TestClasse(preguntes);

        boolean finalitzar = false;
        while (!finalitzar) {
            System.out.println("Pregunta " + test.getNumeroPregunta() + ": " + test.getEnunciatPreguntaActual());
            String[] opcions = test.getRespostesPreguntaActual();
            
            for (int i = 0; i < opcions.length; i++) {
                System.out.println((i + 1) + ". " + opcions[i]);
            }

            System.out.println("Tria una opció: (1)Endarrera - (2)Respondre - (3)Endavant - (4)Finalitzar");
            int opcio = teclat.nextInt();

            if (opcio == 1) {
                if (!test.anarEndarrera()) {
                    System.out.println("No es pot anar més enrere.");
                }
            } else if (opcio == 2) {
                System.out.print("La teva resposta: ");
                int resp = teclat.nextInt();
                test.respondre(resp - 1);
                if (!test.anarEndavant()) {
                    System.out.println("Has arribat a l'última pregunta.");
                }
            } else if (opcio == 3) {
                if (!test.anarEndavant()) {
                    System.out.println("No es pot anar més endavant.");
                }
            } else if (opcio == 4) {
                finalitzar = true;
                System.out.println("Has aconseguit un " + test.solucionarTest());
            } else {
                System.out.println("Opció no vàlida.");
            }
        }
    }

    public static ArrayList<Pregunta> inicialitzarPreguntes() {
        ArrayList<Pregunta> preguntes = new ArrayList<>();
        
        preguntes.add(new Pregunta("Qui va pintar el Guernica",
                new String[]{"Velàzquez", "Goya", "Picasso"}, 2));
        preguntes.add(new Pregunta("Qui va escriure Alicia al país de les meravelles",
                new String[]{"Grimm", "Stevenson", "Carrol"}, 2));
        preguntes.add(new Pregunta("Quina és la magnitud que relaciona espai i temps",
                new String[]{"velocitat", "temperatura", "pes"}, 0));
        preguntes.add(new Pregunta("Si el radi d'una circumferència és 4, el seu diàmetre és",
                new String[]{"4", "8", "12", "14"}, 1));
        preguntes.add(new Pregunta("Quants segons té 1 hora",
                new String[]{"420", "760", "3600"}, 2));
        preguntes.add(new Pregunta("Quin no és un llenguatge de programació",
                new String[]{"java", "php", "samsung"}, 2));
        preguntes.add(new Pregunta("Dins un termòmetre hi trobem",
                new String[]{"aigua", "aigua amb gas", "mercuri"}, 2));
        preguntes.add(new Pregunta("L'Acropolis es troba a",
                new String[]{"Atenes", "Roma", "París"}, 0));
        preguntes.add(new Pregunta("L'element químic amb símbol Fe és ",
                new String[]{"Estronci", "Ferro", "Feril·li"}, 1));
        preguntes.add(new Pregunta("La capital d'Estats Units és",
                new String[]{"Georgetown", "New York", "Washington"}, 2));
        
        return preguntes;
    }
}