package CompositeIterator;

public class ProjectRunner {
    private WorkItemComponent rootProject;

    public ProjectRunner(WorkItemComponent rootProject) {
        this.rootProject = rootProject;
    }

    public void printAll() {
        rootProject.print();
    }

    public void printPendingTasks() {
        Iterator<WorkItemComponent> itr = rootProject.iterator();
        while (itr.hasNext()) {
            WorkItemComponent component = itr.next();
            if (component instanceof Task) {
                Task task = (Task) component;
                if (!task.isCompleted()) {
                    task.print();
                }
            }
        }
    }
    
}
