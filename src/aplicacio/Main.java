package aplicacio;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.InputMismatchException;
import java.util.Scanner;

import dades.LlistaPacients;
import dades.Pacient;
import dades.PacientAltres;
import dades.PacientCardiologia;
import dades.PacientGinecologia;
import dades.PacientTraumatologia;
import excepcions.PacientNoTrobatException;
import excepcions.SalaPlenaException;

/**
 * Programa principal de la sala d'espera d'urgències. Només s'ocupa del menú
 * i de l'entrada/sortida de dades; la feina la fa la llista de pacients.
 *
 * @author Nom1 Cognom1
 * @author Nom2 Cognom2
 */
public class Main {

    /**
     * Mostra el menú i executa l'opció triada fins que l'usuari surt.
     *
     * @param args arguments del programa (no s'utilitzen)
     */
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        LlistaPacients llista = new LlistaPacients();
        int opcio = -1;

        while (opcio != 0) {
            mostrarMenu();
            try {
                opcio = teclat.nextInt();
                teclat.nextLine();

                switch (opcio) {
                    case 1: { // Afegir un pacient nou
                        String especialitat = demanarEspecialitat(teclat);
                        System.out.print("Nom i cognoms: ");
                        String nom = teclat.nextLine();
                        System.out.print("Edat: ");
                        int edat = teclat.nextInt();
                        teclat.nextLine();
                        boolean alergia = demanarSiNo(teclat, "Té al·lèrgia a algun medicament? (s/n): ");

                        Pacient pacient = null;
                        switch (especialitat) {
                            case "CARDIOLOGIA":
                                System.out.print("Minuts des de l'inici dels símptomes: ");
                                int minuts = teclat.nextInt();
                                teclat.nextLine();
                                pacient = new PacientCardiologia(nom, edat, alergia, minuts);
                                break;
                            case "TRAUMATOLOGIA":
                                System.out.print("Zona del cos de la lesió: ");
                                String zona = teclat.nextLine();
                                pacient = new PacientTraumatologia(nom, edat, alergia, zona);
                                break;
                            case "GINECOLOGIA":
                                boolean primerFill = demanarSiNo(teclat, "És el primer fill? (s/n): ");
                                boolean diabetis = demanarSiNo(teclat, "Té diabetis gestacional? (s/n): ");
                                pacient = new PacientGinecologia(nom, edat, alergia, primerFill, diabetis);
                                break;
                            default: // ALTRES
                                System.out.print("Descripció del que li passa: ");
                                String descripcio = teclat.nextLine();
                                pacient = new PacientAltres(nom, edat, alergia, descripcio);
                                break;
                        }

                        try {
                            llista.afegir(pacient);
                            System.out.println("Pacient afegit amb el codi " + pacient.getCodi() + ".");
                        } catch (SalaPlenaException e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    }

                    case 2: { // Assignar el grau d'urgència (cribratge)
                        if (llista.getNElem() == 0) {
                            System.out.println("No hi ha cap pacient a la sala.");
                        } else {
                            for (int i = 0; i < llista.getNElem(); i++) {
                                System.out.println(llista.getPacient(i));
                            }
                            System.out.print("Codi del pacient: ");
                            int codi = teclat.nextInt();
                            teclat.nextLine();
                            try {
                                llista.assignarGrau(codi);
                                for (int i = 0; i < llista.getNElem(); i++) {
                                    if (llista.getPacient(i).getCodi() == codi) {
                                        System.out.println(llista.getPacient(i));
                                    }
                                }
                            } catch (PacientNoTrobatException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        break;
                    }

                    case 3: { // Incrementar el grau a tots els pacients
                        System.out.print("Quants punts vols sumar a tots? ");
                        double x = teclat.nextDouble();
                        teclat.nextLine();
                        if (x <= 0) {
                            System.out.println("Els punts han de ser positius.");
                        } else {
                            llista.incrementarGrauTots(x);
                            System.out.println("Grau incrementat als pacients que ja en tenien.");
                        }
                        break;
                    }

                    case 4: { // Treure el pacient més urgent
                        Pacient pacient = llista.treureMesUrgent();
                        if (pacient == null) {
                            System.out.println("No hi ha cap pacient amb grau assignat.");
                        } else {
                            System.out.println("Pacient que entra a tractament:");
                            System.out.println(pacient);
                            try {
                                FileWriter fitxer = new FileWriter("atesos.txt", true);
                                fitxer.write(pacient.toString() + "\n");
                                fitxer.close();
                                System.out.println("Dades guardades a atesos.txt.");
                            } catch (IOException e) {
                                System.out.println("Error en guardar el pacient a atesos.txt.");
                            }
                        }
                        break;
                    }

                    case 5: { // Mostrar tots els pacients
                        if (llista.getNElem() == 0) {
                            System.out.println("No hi ha cap pacient a la sala.");
                        } else {
                            for (int i = 0; i < llista.getNElem(); i++) {
                                System.out.println(llista.getPacient(i));
                            }
                        }
                        break;
                    }

                    case 6: { // Consultes
                        System.out.println("1. Quants pacients hi ha d'una especialitat");
                        System.out.println("2. Grau més alt d'una especialitat");
                        System.out.println("3. Quants pacients amb al·lèrgies hi ha");
                        System.out.println("4. Quantes dones amb diabetis gestacional hi ha");
                        System.out.println("5. Pacients de cardiologia amb més de x minuts de símptomes");
                        System.out.println("0. Tornar al menú principal");
                        System.out.print("Opció: ");
                        int opcioConsulta = teclat.nextInt();
                        teclat.nextLine();

                        switch (opcioConsulta) {
                            case 1: {
                                String especialitat = demanarEspecialitat(teclat);
                                System.out.println("Hi ha " + llista.comptarEspecialitat(especialitat)
                                        + " pacients de " + especialitat + ".");
                                break;
                            }
                            case 2: {
                                String especialitat = demanarEspecialitat(teclat);
                                double grau = llista.grauMesAlt(especialitat);
                                if (grau == -1) {
                                    System.out.println("No hi ha cap pacient de " + especialitat + " amb grau.");
                                } else {
                                    System.out.println("El grau més alt de " + especialitat + " és "
                                            + Math.round(grau * 100) / 100.0 + ".");
                                }
                                break;
                            }
                            case 3:
                                System.out.println("Hi ha " + llista.comptarAlergies()
                                        + " pacients amb al·lèrgia.");
                                break;
                            case 4:
                                System.out.println("Hi ha " + llista.comptarDiabetis()
                                        + " dones amb diabetis gestacional.");
                                break;
                            case 5: {
                                System.out.print("Més de quants minuts? ");
                                int minuts = teclat.nextInt();
                                teclat.nextLine();
                                System.out.println("Hi ha " + llista.comptarCardiologiaMesDe(minuts)
                                        + " pacients de cardiologia amb més de " + minuts + " minuts.");
                                break;
                            }
                            case 0:
                                break;
                            default:
                                System.out.println("Opció no vàlida.");
                                break;
                        }
                        break;
                    }

                    case 7: { // Carregar pacients del fitxer de text
                        int carregats = 0;
                        try {
                            BufferedReader fitxer = new BufferedReader(new FileReader("pacients.txt"));
                            String linia = fitxer.readLine();
                            while (linia != null) {
                                if (!linia.equals("")) {
                                    String[] camps = linia.split(";");
                                    String nom = camps[1];
                                    int edat = Integer.parseInt(camps[2]);
                                    boolean alergia = Boolean.parseBoolean(camps[3]);

                                    Pacient pacient = null;
                                    switch (camps[0]) {
                                        case "CARDIOLOGIA":
                                            pacient = new PacientCardiologia(nom, edat, alergia,
                                                    Integer.parseInt(camps[4]));
                                            break;
                                        case "TRAUMATOLOGIA":
                                            pacient = new PacientTraumatologia(nom, edat, alergia, camps[4]);
                                            break;
                                        case "GINECOLOGIA":
                                            pacient = new PacientGinecologia(nom, edat, alergia,
                                                    Boolean.parseBoolean(camps[4]),
                                                    Boolean.parseBoolean(camps[5]));
                                            break;
                                        default: // ALTRES
                                            pacient = new PacientAltres(nom, edat, alergia, camps[4]);
                                            break;
                                    }
                                    llista.afegir(pacient);
                                    carregats++;
                                }
                                linia = fitxer.readLine();
                            }
                            fitxer.close();
                            System.out.println(carregats + " pacients carregats de pacients.txt.");
                        } catch (FileNotFoundException e) {
                            System.out.println("No s'ha trobat el fitxer pacients.txt.");
                        } catch (SalaPlenaException e) {
                            System.out.println(e.getMessage());
                            System.out.println("S'han pogut carregar " + carregats + " pacients.");
                        } catch (NumberFormatException e) {
                            System.out.println("Hi ha una dada mal escrita a pacients.txt.");
                        } catch (IOException e) {
                            System.out.println("Error en llegir pacients.txt.");
                        }
                        break;
                    }

                    case 8: { // Guardar la sala en un fitxer serialitzat
                        try {
                            ObjectOutputStream fitxer = new ObjectOutputStream(
                                    new FileOutputStream("pacients.ser"));
                            fitxer.writeObject(llista);
                            fitxer.close();
                            System.out.println("Sala guardada a pacients.ser.");
                        } catch (IOException e) {
                            System.out.println("Error en guardar la sala a pacients.ser.");
                        }
                        break;
                    }

                    case 9: { // Carregar la sala del fitxer serialitzat
                        try {
                            ObjectInputStream fitxer = new ObjectInputStream(
                                    new FileInputStream("pacients.ser"));
                            llista = (LlistaPacients) fitxer.readObject();
                            fitxer.close();
                            llista.actualitzarComptador();
                            System.out.println("Sala carregada amb " + llista.getNElem() + " pacients.");
                        } catch (FileNotFoundException e) {
                            System.out.println("No s'ha trobat el fitxer pacients.ser.");
                        } catch (IOException e) {
                            System.out.println("Error en llegir pacients.ser.");
                        } catch (ClassNotFoundException e) {
                            System.out.println("Error en llegir pacients.ser.");
                        }
                        break;
                    }

                    case 0:
                        System.out.println("Fins aviat!");
                        break;

                    default:
                        System.out.println("Opció no vàlida.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: has d'introduir un número.");
                teclat.nextLine();
                opcio = -1;
            }
        }
        teclat.close();
    }

    /**
     * Mostra les opcions del menú principal.
     */
    public static void mostrarMenu() {
        System.out.println();
        System.out.println("--- SALA D'ESPERA D'URGÈNCIES ---");
        System.out.println("1. Afegir un pacient");
        System.out.println("2. Assignar grau d'urgència (cribratge)");
        System.out.println("3. Incrementar el grau a tots els pacients");
        System.out.println("4. Treure el pacient més urgent");
        System.out.println("5. Mostrar tots els pacients");
        System.out.println("6. Consultes");
        System.out.println("7. Carregar pacients de pacients.txt");
        System.out.println("8. Guardar la sala (fitxer serialitzat)");
        System.out.println("9. Carregar la sala (fitxer serialitzat)");
        System.out.println("0. Sortir");
        System.out.print("Opció: ");
    }

    /**
     * Demana l'especialitat amb un menú de números, per no haver-la
     * d'escriure a mà.
     *
     * @param teclat scanner per llegir de teclat
     * @return nom de l'especialitat triada
     */
    public static String demanarEspecialitat(Scanner teclat) {
        int opcio = 0;
        while (opcio < 1 || opcio > 4) {
            System.out.println("1. Cardiologia");
            System.out.println("2. Traumatologia");
            System.out.println("3. Ginecologia");
            System.out.println("4. Altres");
            System.out.print("Especialitat: ");
            opcio = teclat.nextInt();
            teclat.nextLine();
            if (opcio < 1 || opcio > 4) {
                System.out.println("Opció no vàlida.");
            }
        }
        switch (opcio) {
            case 1:
                return "CARDIOLOGIA";
            case 2:
                return "TRAUMATOLOGIA";
            case 3:
                return "GINECOLOGIA";
            default:
                return "ALTRES";
        }
    }

    /**
     * Fa una pregunta de sí o no fins que l'usuari respon s o n.
     *
     * @param teclat   scanner per llegir de teclat
     * @param pregunta pregunta que es mostra per pantalla
     * @return true si ha respost s, false si ha respost n
     */
    public static boolean demanarSiNo(Scanner teclat, String pregunta) {
        String resposta = "";
        while (!resposta.equalsIgnoreCase("s") && !resposta.equalsIgnoreCase("n")) {
            System.out.print(pregunta);
            resposta = teclat.nextLine();
            if (!resposta.equalsIgnoreCase("s") && !resposta.equalsIgnoreCase("n")) {
                System.out.println("Respon s o n.");
            }
        }
        return resposta.equalsIgnoreCase("s");
    }
}
