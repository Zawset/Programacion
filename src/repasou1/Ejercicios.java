package repasou1;

import java.util.Scanner;

public class Ejercicios {

    public static void main(String[] args) {
//        ejercicio1();
//        ejercicio2();
//        ejercicio3();
//        ejercicio4();
//        ejercicio5();
//        ejercicio6();
//        ejercicio7();
//        ejercicio8();
        ejercicio9();
    }

    /*  EJERCICIO 1
    Unha persoa decide aforrar durante 30 días, gardando cada día 1 euro máis que o día anterior (día 1 → 1 €, día 2 → 2 €, día 3 → 3 €, …).
    Fai un programa en Java que calcule e mostre a cantidade aforrada cada día e o total aforrado ao final dos 30 días.
     */
    public static void ejercicio1() {
        System.out.println("\nEJERCICIO 1\n");
        int cont = 1;
        int dineros = 0;
        while (cont <= 30) {
            dineros += cont;
            cont++;
        }
        System.out.println(dineros + "€");
    }

    /*  EJERCICIO 2
    Un neno quere mercar un xoguete que custa 40€. Cada semana aforra 3 euros máis que a anterior (semana 1 → 3 €, semana 2 → 6 €, semana 3 → 9 €, …)
    ata que consiga xuntar o diñeiro suficiente. Fai un programa en Java que calcule e mostre a cantidade aforrada cada semana, o total acumulado e o
    número de semanas necesarias para poder mercar o xoguete.
     */
    public static void ejercicio2() {
        System.out.println("\nEJERCICIO 2\n");
        int cont = 1;
        int dineros = 0;
        while (dineros < 40) {
            dineros += (cont * 3);
            System.out.println("Dinero semana " + cont + ": " + dineros + "€");
            cont++;
        }
        System.out.println("Se compra el muñeco en la semana " + cont + "ahorrando: " + dineros + "€");
    }

    /* EJERCICIO 3
    Un grupo de xogadores participou en varios partidos de fútbol. Cada xogador marcou unha cantidade de goles en cada partido.
    Fai un programa en Java que pida o número de xogadores e o número de partidos. E despois pida o número de goles marcados por cada
    xogador en cada partido. Debe calcular e mostrar o total de goles marcados por todos os xogadores.
     */
    public static void ejercicio3() {
        System.out.println("\nEJERCICIO 3\n");
        Scanner sc = new Scanner(System.in);
        int xogadores, partidos, goles, total = 0;

        System.out.print("Xogadores: ");
        xogadores = sc.nextInt();
        System.out.print("\nPartidos: ");
        partidos = sc.nextInt();

        for (int p = 1; p <= partidos; p++) {
            for (int x = 1; x <= xogadores; x++) {
                System.out.print("\nJugador " + x + " en el partido " + p + ": ");
                goles = sc.nextInt();
                total += goles;
            }
        }
        System.out.println("Se marcaron " + total + " goles");
    }

    /* EJERCICIO 4
    Fai un programa en Java que lea números enteiros introducidos polo usuario, un de cada vez. O programa continuará
    lendo números ata que o usuario escriba 0. Para cada número lido, amosaranse todos os números dende o número introducido ata 0.
     */
    public static void ejercicio4() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nEJERCICIO 4\n");
        int num;

        do {
            System.out.print("Introduce un numero entero (0 para salir) ");
            num = sc.nextInt();
            for (int i = num; i >= 0; i--) {
                System.out.println(i);
            }
        } while (num != 0);
    }

    /*  EJERCICIO 5
    Crea un programa que, dado o seguinte código, amose en pantalla os produtos dos que hai máis cantidade.
     */
    public static void ejercicio5() {
        System.out.println("\nEJERCICIO 5\n");

        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 4, 4};
        // Completar…
        int mayor = Integer.MIN_VALUE;
        for (int i = 0; i < produtos.length; i++) {
            if (cantidades[i] > mayor) {
                mayor = cantidades[i];
            }
        }
        for (int i = 0; i < produtos.length; i++) {
            if (cantidades[i] == mayor) {
                System.out.println(produtos[i] + " tiene " + cantidades[i]);
            }
        }
        /*  EJERCICIO 6
        Crea un programa que, dado o seguinte código:

    1.  Solicite por teclado o nome dun produto.
    2.  Se o produto non existe amosarase unha advertencia “Produto non atopado”. E o programa rematará.
    3.  Será indiferente o uso de maiúsculas/minúsculas para buscar o produto.
    4.  Se o produto existe, solicitarase unha nova cantidade. A cantidade debe ser un número entre 0 e 100.
    5.  Se o usuario introduce un número menor que 0 ou maior que 100, volverase a pedir a cantidade.
    6.  Actualizarase no array “cantidades”  o número de unidades dispoñibles do produto, gardando o valor que o usuario introduciu por teclado.

        O programa debe funcionar con eses arrays pero tamén con outros (máis grandes, outras cantidades...).
         */
    }

    public static void ejercicio6() {
        System.out.println("\nEJERCICIO 6\n");
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};

        // Completar…
        Scanner sc = new Scanner(System.in);
        String busqueda;

        System.out.print("Que produto buscas: ");
        busqueda = sc.nextLine();
        int puesto = 0;
        while (puesto < produtos.length && !busqueda.equalsIgnoreCase(produtos[puesto])) {
            puesto++;
        }
        if (puesto == produtos.length) {
            System.out.println("Produto non atopado");
        } else {
            do {
                System.out.println("Nueva cantidad para " + produtos[puesto]);
                cantidades[puesto] = sc.nextInt();
            } while (cantidades[puesto] < 0 || cantidades[puesto] > 100);
            System.out.println("Cantidad modificada");
        }
    }

    /*  EJERCICIO 7
    Crea un programa, que dado o seguinte código:
    1.  Solicite o nome de varios produtos que se desexan mercar, (“FIN”) para rematar.
    2.  Para cada produto introducido, comprobarase se existe ou non. Será indiferente o uso de maiúsculas/minúsculas.
    3.  Se o produto non existe amosarase unha advertencia “Produto non atopado”.
    4.  Se o produto existe, solicitarse a cantidade que se desexa mercar.
    5.  A cantidade debe estar comprendida entre 1 e o número de unidades dispoñibles do produto elixido. Se non cumpre esa condición,
    amosará unha advertencia “Cantidade non válida”.
    6.  Se a cantidade é válida, restarase do array “cantidades” o valor introducido.
    7.  Ao final, o programa amosará a cantidade a pagar (o array “prezos” contén o prezo por unidade de cada produto).
    8.  O programa debe funcionar con eses arrays pero tamén con outros (máis grandes, outras cantidades...).
     */
    public static void ejercicio7() {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};
        double[] prezos = {1.05, 1.12, 0.35, 7.50};

// Completar...
        String busqueda;
        int puesto = 0, unidades;
        double total = 0;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Escriba el producto que desee (FIN para rematar): ");
            busqueda = sc.nextLine();
            if (!busqueda.equalsIgnoreCase("FIN")) {
                while (puesto < produtos.length && !busqueda.equalsIgnoreCase(produtos[puesto])) {
                    puesto++;
                }
                if (puesto == produtos.length) {
                    System.out.println("Produto non atopado");
                } else {
                    do {
                        System.out.println("Cuantas unidades quieres de: " + produtos[puesto] + " (0 para cancelar)");
                        unidades = sc.nextInt();
                        sc.nextLine();
                        if (unidades < 0 || unidades > cantidades[puesto]) {
                            System.out.println("Cantidade no válida");
                        }
                    } while (unidades < 0 || unidades > cantidades[puesto]);
                    cantidades[puesto] = cantidades[puesto] - unidades;
                    total += (prezos[puesto] * unidades);
                    System.out.println("Añadido al carrito");
                }
            }
        } while (!busqueda.equalsIgnoreCase("FIN"));
        System.out.println("Total a pagar: " + total + "€");
    }
    /*  EJERCICIO 8
    Dado o seguinte código, fai un programa que analice o String “listaClientes” e complete o array “tablaClientes”.

        1. O String “listaClientes” é unha cadea de texto, dunha soa liña onde aparecen os datos de varios clientes: nome,
        2. identificador e email. Para separar os clientes emprégase o carácter   ;   e para separar os datos de cada cliente, emprégase o carácter,
        3. O programa debe funcionar con ese String pero tamén con outros (máis clientes...).
        4. No array “tablaClientes” gardaranse os datos de cada cliente. Un cliente por fila, un dato por columna. Tantas filas como clientes, e 3 columnas (nome, identificador e email);
        5. O nome e os apelidos gardaranse na primeira columna, en maiúsculas. O identificador na segunda columna, e o email en minúsculas na terceira columna.
        6. Amosar o contido da táboa.
        7. Extra: no caso do nome e apelidos, gardar a primeira letra de cada palabra en maiúsculas e o resto en minúsculas. Pode haber nomes compostos e varios apelidos
     */
    public static void ejercicio8(){
        String listaClientes = "juan garcía, 1234, juan@gmail.com;" +
                "María pérez, 5678, maria@gmail.com";

        String[][] tablaClientes;

        // Completar...


    }
    /*  EJERCICIO 9
    Fai un programa que no método main declare un array de enteiros e chame a un método:
        1.O método recibirá dous parámetros: o array e un número enteiro (valor) .
        2.O método encherá o array con números aleatorios comprendidos entre o número 0 e o valor que recibiu por parámetro.
        3.O método tamén retornará o número de ceros que se gardaron no array.
        4.O main chamará a ese método e amosará en pantalla o valor retornado e o número de ceros que contén o array.

     */
    public static void ejercicio9(){
        int[] array = new int[10];
        int num = 20

        rellenarArray(array, num);
    }

    public static void rellenarArray(int[] array, int maximo){

    }
}
