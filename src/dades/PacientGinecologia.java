package dades;

/**
 * Pacient de ginecologia: +0.3 si és el primer fill i +0.5 si té diabetis
 * gestacional.
 *
 * @author Adria Peig
 * @author Arnau Vila
 */
public class PacientGinecologia extends Pacient {

    private boolean primerFill;
    private boolean diabetis;

    /**
     * Crea una pacient de ginecologia.
     *
     * @param nom        nom i cognoms
     * @param edat       edat en anys
     * @param alergia    true si té al·lèrgia
     * @param primerFill true si és el primer fill
     * @param diabetis   true si té diabetis gestacional
     */
    public PacientGinecologia(String nom, int edat, boolean alergia, boolean primerFill, boolean diabetis) {
        super(nom, edat, alergia);
        this.primerFill = primerFill;
        this.diabetis = diabetis;
    }

    /**
     * Grau per edat més els punts de ginecologia.
     *
     * @return grau calculat
     */

    public double calcularGrau() {
        double g = super.calcularGrau();
        if (primerFill) {
            g = g + 0.3;
        }
        if (diabetis) {
            g = g + 0.5;
        }
        return g;
    }

    /** @return true si és el primer fill */
    public boolean getPrimerFill() {
        return primerFill;
    }

    /** @return true si té diabetis gestacional */
    public boolean getDiabetis() {
        return diabetis;
    }

    /** @return GINECOLOGIA */

    public String getEspecialitat() {
        return "GINECOLOGIA";
    }

    /** @return dades de la pacient */

    public String toString() {
        return super.toString() + " | primer fill: " + primerFill + ", diabetis: " + diabetis;
    }
}