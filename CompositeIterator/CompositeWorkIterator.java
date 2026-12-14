package CompositeIterator;

import java.util.Iterator;
import java.util.Stack;

public class CompositeWorkIterator implements Iterator<WorkItemComponent>{
    private Stack<Iterator<WorkItemComponent>> stack = new Stack<>();

    public CompositeWorkIterator(Iterator<WorkItemComponent> rootIterator) {
        stack.push(rootIterator);
    }
    
    @Override
    public boolean hasNext() {
        if (stack.isEmpty()) {
            return false;
        }
        Iterator<WorkItemComponent> currentIterator = stack.peek();
        if (currentIterator.hasNext()) {
            return true;
        } else {
            stack.pop();
            return hasNext();
        }
    }

    @Override
    public WorkItemComponent next() {
        if (!hasNext()) {
            return null;
        }
        Iterator<WorkItemComponent> currentIterator = stack.peek();
        WorkItemComponent component = currentIterator.next();

        if (component instanceof Project) {
            Project subProject = (Project) component;
            stack.push(subProject.iterator());
        }
        return component;
    }
    
}
