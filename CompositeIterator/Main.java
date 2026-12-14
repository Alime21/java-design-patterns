public class Main {
    public static void main(String[] args) {
        WorkItemComponent rootProject = new Project("Root Project");

        WorkItemComponent backendProject = new Project("backend");
        WorkItemComponent frontendProject = new Project("frontend");
        WorkItemComponent authSubProject = new Project("Auth Module");

        rootProject.add(backendProject);
        rootProject.add(frontendProject);
        
        backendProject.add(new Task("Implement API", 10));
        backendProject.add(authSubProject);

        authSubProject.add(new Task("Implement Login", 5));
        authSubProject.add(new Task("Implement Registration", 8));

        frontendProject.add(new Task("Implement UI", 12));
        frontendProject.add(new Task("Implement Dashboard", 15));

        ProjectRunner runner = new ProjectRunner(rootProject);
        runner.printAll();
        runner.printPendingTasks();
    }
}