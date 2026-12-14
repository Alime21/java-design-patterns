package CompositeIterator;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class Project extends WorkItemComponent {
    
    private List<WorkItemComponent> items = new ArrayList<>();
    private String title;

    public Project(String title) {
        this.title = title;
    }

    @Override
    public void add(WorkItemComponent component) {
        items.add(component);
    }

    @Override
    public void remove(WorkItemComponent component) {
        items.remove(component);
    }

    @Override
    public WorkItemComponent getChild(int index) {
        return items.get(index);    
    }
    
    @Override
    public String getTitle() {
        return title;               
    }
    
    @Override
    public void print() {
        System.out.println("Project: " + title);
        for (WorkItemComponent item : items) {
            item.print();
        }
    }

    @Override
    public Iterator<WorkItemComponent> iterator() {
        return new CompositeWorkIterator(items.iterator());
    }

    
}
