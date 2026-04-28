package app;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortByAgeStrategy implements SortStrategy {
    @Override
    public void sort(List<User> users) {
        Collections.sort(users, Comparator.comparingInt(User::getAge));
    }
}
