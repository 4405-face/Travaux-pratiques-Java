import java.util.Scanner;

public class majeur {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        // Demander l'âge
        System.out.print("Entrez votre âge : ");
        int age = scanner.nextInt();
        
        // Vérification
        if (age >= 18) {
            System.out.println("Vous êtes majeur.");
        } else {
            System.out.println("Vous êtes mineur.");
        }
        
        scanner.close();
    }
}