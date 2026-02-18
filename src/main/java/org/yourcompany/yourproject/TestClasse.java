package org.yourcompany.yourproject;

import java.util.ArrayList;

public class TestClasse {
   private ArrayList<Pregunta> preguntes;
    private int[] respostesUsuari;
    private int numPregunta;

    public TestClasse(ArrayList<Pregunta> preguntes) {
        this.preguntes = preguntes;
        this.respostesUsuari = new int[preguntes.size()];
        for (int i = 0; i < respostesUsuari.length; i++) {
            respostesUsuari[i] = -1;
        }
        this.numPregunta = 0;
    }

    public String getEnunciatPreguntaActual() {
        return preguntes.get(numPregunta).getEnunciat();
    }

    public String[] getRespostesPreguntaActual() {
        return preguntes.get(numPregunta).getRespostes();
    }

    public int getNumeroPregunta() {
        return numPregunta + 1;
    }

    public void respondre(int resposta) {
        respostesUsuari[numPregunta] = resposta;
    }

    public boolean anarEndavant() {
        if (numPregunta < preguntes.size() - 1) {
            numPregunta++;
            return true;
        }
        return false;
    }

    public boolean anarEndarrera() {
        if (numPregunta > 0) {
            numPregunta--;
            return true;
        }
        return false;
    }

    public double solucionarTest() {
        double puntuacioTotal = 0;
        double valorCorrecta = 10.0 / preguntes.size();

        for (int i = 0; i < preguntes.size(); i++) {
            if (respostesUsuari[i] != -1) {
                if (respostesUsuari[i] == preguntes.get(i).getCorrecta()) {
                    puntuacioTotal = puntuacioTotal + valorCorrecta;
                } else {
                    int numOpcions = preguntes.get(i).getRespostes().length;
                    puntuacioTotal = puntuacioTotal - (valorCorrecta / numOpcions);
                }
            }
        }
        if (puntuacioTotal < 0) puntuacioTotal = 0;
        return puntuacioTotal;
    }
}