import java.util.Scanner;

public class operation {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        // Demander le premier nombre
        System.out.print("Entrez le premier nombre : ");
        double nombre1 = scanner.nextDouble();
        
        // Demander le deuxième nombre
        System.out.print("Entrez le deuxième nombre : ");
        double nombre2 = scanner.nextDouble();
        
        // Demander l'opération
        System.out.print("Entrez l'opération (+, -, *, /) : ");
        char operation = scanner.next().charAt(0); // lire le premier caractère
        
        double resultat;
        
        // Calcul selon l'opération
        switch(operation) {
            case '+':
                resultat = nombre1 + nombre2;
                System.out.println("Résultat : " + resultat);
                break;
            case '-':
                resultat = nombre1 - nombre2;
                System.out.println("Résultat : " + resultat);
                break;
            case '*':
                resultat = nombre1 * nombre2;
                System.out.println("Résultat : " + resultat);
                break;
            case '/':
                if(nombre2 != 0) {
                    resultat = nombre1 / nombre2;
                    System.out.println("Résultat : " + resultat);
                } else {
                    System.out.println("Erreur : division par zéro !");
                }
                break;
            default:
                System.out.println("Opération non reconnue !");
        }
        
        scanner.close();
    }
}