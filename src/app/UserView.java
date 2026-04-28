package app;

import java.util.List;

public class UserView implements UserObserver {
    private final UserModel model;

    public UserView(UserModel model) {
        this.model = model;
    }

    public void displayUsers() {
        List<User> users = model.getUsers();
        System.out.println("\n--- Liste des utilisateurs ---");
        if (users.isEmpty()) {
            System.out.println("Aucun utilisateur.");
        } else {
            for (int i = 0; i < users.size(); i++) {
                System.out.println((i + 1) + ". " + users.get(i));
            }
        }
    }

    @Override
    public void onUsersChanged() {
        displayUsers();
    }
}
