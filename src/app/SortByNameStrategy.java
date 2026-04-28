package app;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortByNameStrategy implements SortStrategy {
    @Override
    public void sort(List<User> users) {
        Collections.sort(users, Comparator.comparing(User::getName, String.CASE_INSENSITIVE_ORDER));
    }
}
