public class PersonalTask extends Task {
    public PersonalTask(String description) {
        super(description);
    }

    // Implementing the abstract method from the parent class Task
    @Override
    public String getTaskType() {
        return "Personal";
    }
}
