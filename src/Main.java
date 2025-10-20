import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("n:=");
        int n = sc.nextInt();

        int[] zahlen = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Gib eine Zahl ein:");
            zahlen[i] = sc.nextInt();
        }
        //1-ter Unterpunkt
        System.out.println("Maximum diser Zahlen ist: "+aufgabe2.maximum(zahlen));
        //2-ter Unterpunkt
        System.out.println("Minimum diser Zahlen ist: "+aufgabe2.minimum(zahlen));
        //3-ter Unterpunkt
        System.out.println("Maximale Summe von n-1 Zahlen ist :"+aufgabe2.maximalesumme(zahlen));
        //4-ter Unterpunkt
        System.out.println("Minimale Summe von n-1 Zahlen ist :"+aufgabe2.minimalesumme(zahlen));
    }
}