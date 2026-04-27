package tasks;

import java.util.ArrayList;
import java.util.List;

public class TaskFilter {

    public List<Task> filterBy(List<Task> tasks, Difficulty d) {
        List<Task> tulos = new ArrayList<>();
        if (tasks == null || d == null) {
            return tulos;
        }
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            if (t != null && t.getDifficulty() == d) {
                tulos.add(t);
            }
        }
        return tulos;
    }
}
