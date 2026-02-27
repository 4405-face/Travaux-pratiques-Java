import java.util.Scanner;

public class bienvenu {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        // Demander le prénom
        System.out.print("Entrez votre prénom : ");
        String prenom = scanner.nextLine();
        
        // Demander l'âge
        System.out.print("Entrez votre âge : ");
        int age = scanner.nextInt();
        
        // Afficher le message
        System.out.println("Bienvenue " + prenom + ", vous avez " + age + " ans.");
        
        scanner.close();
    }
}