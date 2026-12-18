package dades;

import java.io.Serializable;

import excepcions.PacientNoTrobatException;
import excepcions.SalaPlenaException;

/**
 * Llista de pacients de la sala d'espera d'urgències (taula + nElem, sense
 * ArrayList).
 *
 * @author Nom1 Cognom1
 * @author Nom2 Cognom2
 */
public class LlistaPacients implements Serializable {

    private static final int CAPACITAT = 30;

    private Pacient[] llista;
    private int nElem;

    /**
     * Crea una sala d'espera buida amb capacitat per a 30 pacients.
     */
    public LlistaPacients() {
        llista = new Pacient[CAPACITAT];
        nElem = 0;
    }

    /**
     * Afegeix un pacient al final de la llista.
     *
     * @param p pacient que arriba a la sala
     * @throws SalaPlenaException si la sala ja està plena
     */
    public void afegir(Pacient p) throws SalaPlenaException {
        if (nElem == CAPACITAT) {
            throw new SalaPlenaException();
        }
        llista[nElem] = p;
        nElem++;
    }

    /**
     * Assigna el grau d'urgència al pacient amb el codi indicat (cribratge).
     *
     * @param codi codi del pacient
     * @throws PacientNoTrobatException si no hi ha cap pacient amb aquest codi
     */
    public void assignarGrau(int codi) throws PacientNoTrobatException {
        int i = 0;
        boolean trobat = false;
        while (i < nElem && !trobat) {
            if (llista[i].getCodi() == codi) {
                trobat = true;
            } else {
                i++;
            }
        }
        if (!trobat) {
            throw new PacientNoTrobatException(codi);
        }
        llista[i].assignarGrau();
    }

    /**
     * Suma x punts al grau de tots els pacients que ja en tenen un.
     *
     * @param x punts a sumar a cadascú
     */
    public void incrementarGrauTots(double x) {
        for (int i = 0; i < nElem; i++) {
            llista[i].incrementarGrau(x);
        }
    }

    /**
     * Treu de la llista el pacient amb el grau més alt, perquè ja entra a
     * tractament. Si hi ha empat, surt el primer dels empatats.
     *
     * @return el pacient més urgent, o null si no n'hi ha cap amb grau
     */
    public Pacient treureMesUrgent() {
        int posicio = -1;
        double grauMaxim = -1;
        for (int i = 0; i < nElem; i++) {
            if (llista[i].getGrau() > grauMaxim) {
                grauMaxim = llista[i].getGrau();
                posicio = i;
            }
        }
        if (posicio == -1) {
            return null;
        }
        Pacient pacient = llista[posicio];
        for (int i = posicio; i < nElem - 1; i++) {
            llista[i] = llista[i + 1];
        }
        nElem--;
        llista[nElem] = null;
        return pacient;
    }

    /**
     * Compta quants pacients hi ha d'una especialitat.
     *
     * @param especialitat especialitat que es vol comptar
     * @return nombre de pacients d'aquesta especialitat
     */
    public int comptarEspecialitat(String especialitat) {
        int total = 0;
        for (int i = 0; i < nElem; i++) {
            if (llista[i].getEspecialitat().equals(especialitat)) {
                total++;
            }
        }
        return total;
    }

    /**
     * Busca el grau més alt dels pacients d'una especialitat.
     *
     * @param especialitat especialitat que es vol consultar
     * @return grau més alt, o -1 si no hi ha cap pacient amb grau
     */
    public double grauMesAlt(String especialitat) {
        double maxim = -1;
        for (int i = 0; i < nElem; i++) {
            if (llista[i].getEspecialitat().equals(especialitat) && llista[i].getGrau() > maxim) {
                maxim = llista[i].getGrau();
            }
        }
        return maxim;
    }

    /**
     * Compta quants pacients tenen al·lèrgia a algun medicament.
     *
     * @return nombre de pacients amb al·lèrgia
     */
    public int comptarAlergies() {
        int total = 0;
        for (int i = 0; i < nElem; i++) {
            if (llista[i].getAlergia()) {
                total++;
            }
        }
        return total;
    }

    /**
     * Compta quantes pacients de ginecologia tenen diabetis gestacional.
     *
     * @return nombre de dones amb diabetis gestacional
     */
    public int comptarDiabetis() {
        int total = 0;
        for (int i = 0; i < nElem; i++) {
            if (llista[i] instanceof PacientGinecologia) {
                PacientGinecologia pacient = (PacientGinecologia) llista[i];
                if (pacient.getDiabetis()) {
                    total++;
                }
            }
        }
        return total;
    }

    /**
     * Compta els pacients de cardiologia que fa més de x minuts que tenen
     * símptomes.
     *
     * @param minuts minuts mínims que han de superar
     * @return nombre de pacients de cardiologia amb més de x minuts
     */
    public int comptarCardiologiaMesDe(int minuts) {
        int total = 0;
        for (int i = 0; i < nElem; i++) {
            if (llista[i] instanceof PacientCardiologia) {
                PacientCardiologia pacient = (PacientCardiologia) llista[i];
                if (pacient.getMinuts() > minuts) {
                    total++;
                }
            }
        }
        return total;
    }

    /**
     * Posa el comptador de codis al dia després de carregar el fitxer
     * serialitzat, perquè els pacients nous no repeteixin cap codi.
     */
    public void actualitzarComptador() {
        int maxim = 0;
        for (int i = 0; i < nElem; i++) {
            if (llista[i].getCodi() > maxim) {
                maxim = llista[i].getCodi();
            }
        }
        Pacient.setComptador(maxim);
    }

    /**
     * Retorna quants pacients hi ha a la sala.
     *
     * @return nombre de pacients
     */
    public int getNElem() {
        return nElem;
    }

    /**
     * Retorna el pacient que hi ha en una posició de la llista.
     *
     * @param posicio posició del pacient (de 0 a nElem - 1)
     * @return pacient d'aquesta posició
     */
    public Pacient getPacient(int posicio) {
        return llista[posicio];
    }
}