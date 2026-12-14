package CompositeIterator;
import java.util.Iterator;

public class Task extends WorkItemComponent {

    private String title;
    private boolean completed;
    private int estimatedHours;

    public Task(String title, int estimatedHours) {
        this.title = title;
        this.estimatedHours = estimatedHours;
        this.completed = false;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public boolean isCompleted() {
        return completed;
    }

    @Override
    public int getEstimatedHours() {
        return estimatedHours;
    }

    @Override
    public void print() {
        System.out.println("Task: " + title + " (Estimated Hours: " + estimatedHours + ")");
    }

    @Override
    public Iterator<WorkItemComponent> iterator() {
        return null;
    }
}
