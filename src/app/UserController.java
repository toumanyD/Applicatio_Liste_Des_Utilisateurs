package app;

public class UserController {
    private final UserModel model;
    private final UserView view;

    public UserController(UserModel model, UserView view) {
        this.model = model;
        this.view = view;
    }

    public void addUser(String name, int age) {
        model.addUser(name, age);
    }

    public void sortUsersByName() {
        model.sortUsers(new SortByNameStrategy());
    }

    public void sortUsersByAge() {
        model.sortUsers(new SortByAgeStrategy());
    }

    public void showUsers() {
        view.displayUsers();
    }
}
