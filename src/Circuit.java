
import java.util.Scanner; /*hier wird die funktion scanner aus der java library
importiert*/
public class Circuit { //Klasse "Circuit" anlegen
    public static void main(String[] args) { //main Methode initialisieren

        byte voltage = 5; //Variable als byte weil <127 und gegebene Ganzzahl
        double d1 = 0.003; /*Variablen umrechnen in m (SI) als double weil mehr
        als 1 Kommastelle*/
        double d2 = 0.004;
        double a1 = 0.097;
        double a2 = 0.051;
        short resistor1 = 1000; /*Variablen umrechnen in Ohm und short weil
         128<resistor<32K*/
        short resistor2 = 472;
        final double EPSILON_0 = 8.854 * Math.pow(10,-12); /*final weil es nicht
        veraenderbar ist math.pow fuer den exponenten und double weil es viele
        hat */
        final byte EPSILON_r = 1; /*eigentlich uennoetig weil es 1 ist aber zur
        Vollstaendigkeit*/

        System.out.println("Please pick setup for circuit:(res = resistances," +
                " cap=" + " kondensators," + " short = short circuit)");
        /*ausgabe des in anfuehrungszeichen gesetzten text mit vorherigem
        zeilenumbruch*/
        Scanner scanner = new Scanner(System.in); /*neuer scanner anlegen, um
        naechsten system input zu registrieren*/
        String module = scanner.nextLine();
        /*anweisung an den scanner, die naechste eingabe als String zu
         interpretieren, da es sich bei den erwarteten
         "cap" etc. um Strings handelt*/

        switch (module){ /*switch case oeffnen, um optionen zur
        inputbearbeitung zu deklarieren*/
            case "res": //definition des verfahrens, im falle von input= "res"
                System.out.println("intigrated resistances");
                /*ausgabe des in anfuehrungszeichen gesetzten text mit
                vorherigem zeilenumbruch*/
                double totalResistance = 1.0 / (1.0/resistor1 + 1.0/resistor2);
                /*Formel der Resistance veraendert, weil Summenzeichen nur fuer
                2 Werte gilt, und diese auch einfach addiert werden koennen
                (Vorrechnung), danach noch 1/ um die Rechnung abzuschliessen*/
                System.out.println("The total resistance is: "
                        + totalResistance + " Ohm");
                break;

            case "cap":
                System.out.println("intigrated condensators");
                /*ausgabe des in anfuehrungszeichen gesetzten text mit
                 vorherigem zeilenumbruch*/
                double capacity1 = (EPSILON_0 * EPSILON_r * a1) / d1;
                double capacity2 = (EPSILON_0 * EPSILON_r * a2) / d2;
                double totalCapacity = capacity1 + capacity2 ;
                /*Formeln gegeben, double um moeglichst genau zu sein und bei
                totalCapacity beide zusammenrechnen*/
                System.out.println("Capacity 1 = " + capacity1 + " Farad");
                System.out.println("Capacity 2 = " + capacity2 + " Farad");
                System.out.println("The total capacity is "
                        + totalCapacity + " Farad");
                break;

            case "short":
                System.out.println("Board shorted - No modules installed!");
                /*ausgabe des in anfuehrungszeichen gesetzten text mit
                 vorherigem zeilenumbruch*/
                break;

            default:
                System.err.println("Error - Please enter valid input!");
                /*fehlermeldungsausgabe des in anfuehrungszeichen gesetzten
                text mit vorherigem zeilenumbruch*/
                break;
        }

        System.out.println("Please enter the wanted R-pre resistance:");
        /*ausgabe des in anfuehrungszeichen gesetzten text mit
                 vorherigem zeilenumbruch*/
        double protectiveResistor = scanner.nextDouble(); /*scanner soll
        naechsten input als double interpretieren, wir benutzen auch nur einen
        Scanner weil es effektiver ist und code spart, so rufen wir ihn dann
        einfach 2 mal auf (anstatt scMod und scRes*/
        scanner.close();//scanner wird geschlossen

        if (protectiveResistor <= 0) /*Bedingung: bei Variable
        "protectiveResistor" kleiner/gleich null ausfuehren*/
            System.err.println("Error - Input has to be positive.");
            /*fehlermeldungsausgabe des in anfuehrungszeichen gesetzten text mit
                 vorherigem zeilenumbruch*/

        else {
            double current = voltage / protectiveResistor; /*variable "current"
            wird aus variable "voltage"
            geteilt durch "protectiveResistor"*/
            double power = Math.pow(current, 2) * protectiveResistor; /*variable
            "power" wird mit der formel (variable "current" hoch 2 in klammer
            mal variable "protectiveResistor") errechnet*/

            System.out.println("Current: " + current + " Ampere; Power: "
                    + power + " Watt");
        }
    }
}