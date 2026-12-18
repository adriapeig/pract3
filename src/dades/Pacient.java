package dades;

import java.io.Serializable;

/**
 * Pacient de la sala d'urgències. Classe pare de les quatre especialitats.
 *
 * @author Adria Peig
 * @author Arnau Vila
 */
public abstract class Pacient implements Serializable {

    private static int comptador = 0; // per donar un codi diferent a cada pacient

    private int codi;
    private String nom;
    private int edat;
    private boolean alergia;
    private double grau; // -1 vol dir que encara no té grau assignat

    /**
     * Crea un pacient nou amb un codi automàtic i sense grau.
     *
     * @param nom     nom i cognoms
     * @param edat    edat en anys
     * @param alergia true si té al·lèrgia a algun medicament
     */
    public Pacient(String nom, int edat, boolean alergia) {
        comptador++;
        this.codi = comptador;
        this.nom = nom;
        this.edat = edat;
        this.alergia = alergia;
        this.grau = -1;
    }

    /**
     * Calcula el grau segons l'edat. Les subclasses hi sumen els seus punts.
     *
     * @return grau calculat
     */
    public double calcularGrau() {
        return edat / 20.0;
    }

    /**
     * Assigna el grau d'urgència al pacient (màxim 5).
     */
    public void assignarGrau() {
        grau = calcularGrau();
        if (grau > 5) {
            grau = 5;
        }
    }

    /**
     * Suma x punts al grau (màxim 5). Si encara no té grau, no fa res.
     *
     * @param x punts a sumar
     */
    public void incrementarGrau(double x) {
        if (grau != -1) {
            grau = grau + x;
            if (grau > 5) {
                grau = 5;
            }
        }
    }

    /**
     * Retorna l'especialitat del pacient.
     *
     * @return nom de l'especialitat
     */
    public abstract String getEspecialitat();

    /**
     * Posa el comptador al dia després de carregar el fitxer serialitzat,
     * perquè els atributs static no es guarden.
     *
     * @param codiMaxim codi més gran que hi ha a la llista
     */
    public static void setComptador(int codiMaxim) {
        comptador = codiMaxim;
    }

    /** @return codi del pacient */
    public int getCodi() {
        return codi;
    }

    /** @return nom del pacient */
    public String getNom() {
        return nom;
    }

    /** @return edat del pacient */
    public int getEdat() {
        return edat;
    }

    /** @return true si té al·lèrgia */
    public boolean getAlergia() {
        return alergia;
    }

    /** @return grau d'urgència, o -1 si no en té */
    public double getGrau() {
        return grau;
    }

    /**
     * Retorna les dades comunes del pacient.
     *
     * @return text amb les dades
     */

    public String toString() {
        String text = codi + " - " + getEspecialitat() + " - " + nom + ", " + edat + " anys";
        if (alergia) {
            text = text + ", amb al·lèrgia";
        } else {
            text = text + ", sense al·lèrgia";
        }
        if (grau == -1) {
            text = text + ", grau pendent";
        } else {
            text = text + ", grau " + Math.round(grau * 100) / 100.0; // arrodonit a 2 decimals
        }
        return text;
    }
}