package CompositeIterator;
import java.util.Iterator;

public abstract class WorkItemComponent {

    public void add(WorkItemComponent component) {
        throw new UnsupportedOperationException("This operation is not supported.");
    }

    public void remove(WorkItemComponent component) {
        throw new UnsupportedOperationException("This operation is not supported.");
    }

    public WorkItemComponent getChild(int index) {
        throw new UnsupportedOperationException("This operation is not supported.");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("This operation is not supported.");
    }

    public boolean isCompleted() {
        throw new UnsupportedOperationException("This operation is not supported.");
    }

    public int getEstimatedHours() {
        throw new UnsupportedOperationException("This operation is not supported.");
    }

    public void print() {
        throw new UnsupportedOperationException("This operation is not supported.");
    }

    public abstract Iterator<WorkItemComponent> iterator();

}
