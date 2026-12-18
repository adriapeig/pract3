package dades;

/**
 * Pacient de cardiologia: +0.1 per cada 5 minuts des de l'inici dels símptomes.
 *
 * @author Adria Peig
 * @author Arnau Vila
 */
public class PacientCardiologia extends Pacient {

    private int minuts;

    /**
     * Crea un pacient de cardiologia.
     *
     * @param nom     nom i cognoms
     * @param edat    edat en anys
     * @param alergia true si té al·lèrgia
     * @param minuts  minuts des de l'inici dels símptomes
     */
    public PacientCardiologia(String nom, int edat, boolean alergia, int minuts) {
        super(nom, edat, alergia);
        this.minuts = minuts;
    }

    /**
     * Grau per edat més 0.1 per cada 5 minuts (ex: 22 minuts = 4 cops = +0.4).
     *
     * @return grau calculat
     */

    public double calcularGrau() {
        return super.calcularGrau() + (minuts / 5) * 0.1;
    }

    /** @return minuts des de l'inici dels símptomes */
    public int getMinuts() {
        return minuts;
    }

    /** @return CARDIOLOGIA */

    public String getEspecialitat() {
        return "CARDIOLOGIA";
    }

    /** @return dades del pacient */

    public String toString() {
        return super.toString() + " | minuts: " + minuts;
    }
}