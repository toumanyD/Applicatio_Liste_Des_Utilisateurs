package app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserModel model = new UserModel();
        UserView view = new UserView(model);
        UserController controller = new UserController(model, view);
        model.addObserver(view);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Gestion des utilisateurs ===");
            System.out.println("1. Ajouter un utilisateur");
            System.out.println("2. Afficher les utilisateurs");
            System.out.println("3. Trier par nom");
            System.out.println("4. Trier par âge");
            System.out.println("5. Quitter");
            System.out.print("Choix : ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> {
                    System.out.print("Nom : ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Âge : ");
                    int age = Integer.parseInt(scanner.nextLine().trim());
                    controller.addUser(name, age);
                }
                case "2" -> controller.showUsers();
                case "3" -> controller.sortUsersByName();
                case "4" -> controller.sortUsersByAge();
                case "5" -> running = false;
                default -> System.out.println("Choix invalide.");
            }
        }

        System.out.println("Au revoir !");
        scanner.close();
    }
}
