package dades;

/**
 * Pacient de traumatologia. No suma punts extra al grau.
 *
 * @author Adria Peig
 * @author Arnau Vila
 */
public class PacientTraumatologia extends Pacient {

    private String zona;

    /**
     * Crea un pacient de traumatologia.
     *
     * @param nom     nom i cognoms
     * @param edat    edat en anys
     * @param alergia true si té al·lèrgia
     * @param zona    zona del cos on té la lesió
     */
    public PacientTraumatologia(String nom, int edat, boolean alergia, String zona) {
        super(nom, edat, alergia);
        this.zona = zona;
    }

    /** @return zona de la lesió */
    public String getZona() {
        return zona;
    }

    /** @return TRAUMATOLOGIA */

    public String getEspecialitat() {
        return "TRAUMATOLOGIA";
    }

    /** @return dades del pacient */

    public String toString() {
        return super.toString() + " | zona: " + zona;
    }
}