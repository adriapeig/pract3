package excepcions;

/**
 * Es llança quan no hi ha cap pacient amb el codi buscat.
 *
 * @author Adria Peig
 * @author Arnau Vila
 */
public class PacientNoTrobatException extends Exception {

    /**
     * Crea l'excepció amb el seu missatge.
     *
     * @param codi codi que s'ha buscat
     */
    public PacientNoTrobatException(int codi) {
        super("No hi ha cap pacient amb el codi " + codi);
    }
}
