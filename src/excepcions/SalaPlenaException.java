package excepcions;

/**
 * Es llança quan s'intenta afegir un pacient i la sala és plena.
 *
 * @author Adria Peig
 * @author Arnau Vila
 */
public class SalaPlenaException extends Exception {

    /**
     * Crea l'excepció amb el seu missatge.
     */
    public SalaPlenaException() {
        super("La sala d'espera és plena, no hi caben més pacients.");
    }
}