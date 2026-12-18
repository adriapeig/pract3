package dades;

/**
 * Pacient d'altres especialitats. No suma punts extra al grau.
 *
 * @author Adria Peig
 * @author Arnau Vila
 */
public class PacientAltres extends Pacient {

    private String descripcio;

    /**
     * Crea un pacient d'altres.
     *
     * @param nom        nom i cognoms
     * @param edat       edat en anys
     * @param alergia    true si té al·lèrgia
     * @param descripcio breu explicació del pacient
     */
    public PacientAltres(String nom, int edat, boolean alergia, String descripcio) {
        super(nom, edat, alergia);
        this.descripcio = descripcio;
    }

    /** @return descripció del pacient */
    public String getDescripcio() {
        return descripcio;
    }

    /** @return ALTRES */

    public String getEspecialitat() {
        return "ALTRES";
    }

    /** @return dades del pacient */

    public String toString() {
        return super.toString() + " | descripció: " + descripcio;
    }
}