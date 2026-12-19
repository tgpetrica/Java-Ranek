import java.util.Scanner;

public class ScannerHelper{
    static public void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        /* System.out.print("Introdu-ti anul nasterii: ");
        int anulNasterii = scanner.nextInt(); // InputMismatchException daca introduc String, de exemplu


        String a = scanner.next();
        String b = scanner.next();

        System.out.println(a+b); */

        /* System.out.println("Pretul produsul P este: ");
        double price = scanner.nextDouble();
        System.out.println("Pretul lui P afisat: " + price); */

        /* char c = scanner.next().charAt(0);
        c = Character.toUpperCase(c); */

        /* char c = Character.toUpperCase(scanner.next().charAt(0));
        System.out.println(c); */

        /* System.out.print("Introdu un numar: ");
        if (scanner.hasNextInt()) {
            int numar = scanner.nextInt();
            System.out.println("Numar: " + numar);
        } else {
            System.out.println(scanner.hasNextInt());
            System.out.println("Valoare invalida.");
        } */

        /* int elemente = scanner.nextInt();
        int[] vector = new int [elemente];

        for (int i = 0; i < vector.length; i++) {
            System.out.print("vector[" + i + "]=");
            vector[i] = scanner.nextInt();
        }

        for (int i : vector) {
            System.out.print(i + " ");
        } */

        //scanner.close();
        /* Scanner sc = new Scanner("10 20 30 40 50 60 70 80");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println(a + " " + b + " " + c);

        while(sc.hasNextInt()) {
            System.out.println(sc.nextInt());
        }

        sc.close(); */

        /* int x = sc.nextInt(); // NoSuchElementException pt ca Scanner era deschis in format Param String si nu mai exista elemente de citit
        int y = sc.nextInt(); */

        /* int x = scanner.nextInt(); // IllegalStateException pentru ca Scanner a fost inchis (closed) anterior acestei linii
        int y = scanner.nextInt(); */

        /* Scanner c = new Scanner(System.in);
        int nr1 = c.nextInt();
        int nr2 = c.nextInt();
        System.out.println(nr1 + " " + nr2); */

        /* Scanner d = new Scanner("Ana-Bianca Camelia-Daniela");
        d.useDelimiter(" ");

        while(d.hasNext()) {
            System.out.println(d.next());
        } */
    }
}