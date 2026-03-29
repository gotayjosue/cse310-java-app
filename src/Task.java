public abstract class Task {
    protected String description;
    protected boolean isCompleted;

    public Task(String description) {
        this.description = description;
        this.isCompleted = false;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void markAsCompleted() {
        this.isCompleted = true;
    }

    // Abstract method to demonstrate abstract classes and inheritance
    public abstract String getTaskType();

    @Override
    public String toString() {
        String status = isCompleted ? "[X]" : "[ ]";
        return status + " " + description + " (" + getTaskType() + ")";
    }
}
