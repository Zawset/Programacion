package palabraDia;

import java.util.Random;
import java.util.Scanner;

public class PalabraDia {
    static final int MAX_INTENTOS = 5;
    static final Scanner sc = new Scanner(System.in);
    static final String NEGRO = "\u001b[30m";
    static final String VERMELLO = "\u001b[31m";
    static final String VERDE = "\u001b[32m";
    static final String AMARELO = "\u001b[33m";
    static final String AZUL = "\u001b[34m";
    static final String MAGENTA = "\u001b[35m";
    static final String CYAN = "\u001b[36m";
    static final String BRANCO = "\u001b[37m";
    static final String RESET = "\u001B[0m";
    static final String[] diccionario = {
            "amigo", "amora", "anaco", "areal",
            "barco", "besta", "bicos", "bolsa",
            "bruxa", "burro", "cabra", "cacho",
            "campo", "canto", "carne", "carro",
            "casta", "chave", "choro", "cinco",
            "clase", "cocho", "costa", "cousa",
            "cravo", "dente", "doado", "droga",
            "dunha", "eiras", "foder", "farol",
            "ferro", "festa", "fillo", "fondo",
            "forno", "fraga", "frota", "gaita",
            "gando", "garfo", "gasto", "gordo",
            "herba", "horta", "lagoa", "leite",
            "libro", "longo", "lumes", "maior",
            "malta", "marea", "mesmo", "moeda",
            "moito", "monte", "morte", "homes",
            "nadal", "nesta", "noite", "norte",
            "oliva", "palla", "palma", "panza",
            "parte", "pedra", "peixe", "perna",
            "pesca", "piano", "pobre", "ponte",
            "porta", "praia", "prato", "preto",
            "pulga", "rabia", "radio", "ramal",
            "rapaz", "reino", "resto", "rocha",
            "sabio", "sabor", "salto", "santo",
            "selva", "senso", "serra", "sorte",
            "suave", "tarde", "teito", "terra",
            "torre", "traxe", "trigo", "troco",
            "vapor", "verde", "verme", "viaxe",
            "volta", "xente", "xordo"
    };

    public static void main(String[] args) {
        String[] taboleiro = new String[MAX_INTENTOS];
        String palabraSecreta, intento;
        int numIntentos = 0;

        palabraSecreta = escollerPalabra(diccionario);
        System.out.println(palabraSecreta);
        do {
            mostrarTaboleiro(taboleiro, palabraSecreta, numIntentos, false);
            intento = lerIntento(numIntentos);
            taboleiro[numIntentos] = intento;
            numIntentos++;
        }while (!xogoFinalizado(taboleiro, palabraSecreta, numIntentos));
    }

    /*
        Método que amosa o taboleiro en pantalla
     */
    private static boolean xogoFinalizado(String[] taboleiro, String palabraSecreta, int numIntentos){
        if (palabraSecreta.equals(taboleiro[numIntentos-1])) {
            mostrarTaboleiro(taboleiro, palabraSecreta, numIntentos, true);
            System.out.println("Gañaches");
            return true;
        }if (numIntentos == MAX_INTENTOS){
            mostrarTaboleiro(taboleiro, palabraSecreta, numIntentos, true);
            System.out.println("Panoco perdiches");
            return true;
        }
        return false;
    }

    private static void mostrarTaboleiro(String[] taboleiro, String palabraSecreta, int intentos, boolean juegoFinalizado) {
        System.out.println("\tADIVIÑA");
        System.out.println("A PALABRA DO DÍA");

        for (int i = 0; i < intentos; i++) {
            mostrarIntento(taboleiro[i], palabraSecreta);
        }
        if (!juegoFinalizado) {
            System.out.println("\t- - - - -");
        }
    }

    /*
        Método que amosa en pantalla un intento (palabra) introducido polo usuario
     */
    private static void mostrarIntento(String palabra, String palabraSecreta) {
        String color;
        char letra;

        System.out.print("\t");
        for (int i = 0; i < palabra.length(); i++) {
            letra = palabra.charAt(i);
            color = calcularColor(palabraSecreta, letra, i);
            System.out.print(color + letra + " " + RESET);
        }
        System.out.println();
    }
    private static String calcularColor(String palabraSecreta, char letra, int posicion){
        if (palabraSecreta.charAt(posicion) == letra) {
            return AZUL;
        }if (!palabraSecreta.contains(String.valueOf(letra))) {
            return RESET;
        }
        return AMARELO;
    }

    /*
        Método que retorna unha palabra escollida ao chou do diccionario.
        Retorna a palabra convertida a maiúsculas.
     */
    private static String escollerPalabra(String[] diccionario) {
        Random random = new Random();
        int pos = random.nextInt(0, diccionario.length);
        return diccionario[pos].toUpperCase();
    }

    private static String lerIntento(int numIntentos) {
        String intento;
        do {
            System.out.print("Intento " + (numIntentos+1) + "? ");
            intento = sc.nextLine();
        } while (intento.length() != 5);
        return intento.toUpperCase();
    }

}
