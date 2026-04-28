package app;

import java.util.ArrayList;
import java.util.List;

public class UserModel {
    private final List<User> users = new ArrayList<>();
    private final List<UserObserver> observers = new ArrayList<>();

    public void addUser(String name, int age) {
        users.add(new User(name, age));
        notifyObservers();
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public void sortUsers(SortStrategy strategy) {
        strategy.sort(users);
        notifyObservers();
    }

    public void addObserver(UserObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(UserObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (UserObserver observer : observers) {
            observer.onUsersChanged();
        }
    }
}
