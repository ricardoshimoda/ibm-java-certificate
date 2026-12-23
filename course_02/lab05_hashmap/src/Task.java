public class Task {
    /* Static integers for priority */
	public static int HIGH = 3;
	public static int MEDIUM = 2;
	public static int LOW = 1;

    /* Static strings for status */
	public static String COMPLETED = "Completed";
	public static String IN_PROGRESS = "In Progress";
	public static String NEW = "New";

	private String taskName;
	private String taskDescription;
	private int priority = LOW;
	private String status = NEW;

	public Task(String taskName, String taskDescription, int priority) {
		this.taskName = taskName;
		this.taskDescription = taskDescription;
		this.priority = priority;
	}

	public Task(String taskName, int priority) {
		this.taskName = taskName;
		this.priority = priority;
	}

	public void setStatus(String status) {
        if(status.equalsIgnoreCase(Task.COMPLETED) || status.equalsIgnoreCase(Task.IN_PROGRESS) || status.equalsIgnoreCase(Task.NEW)) {
            this.status = status;
        } else {
            System.out.println("Invalid status! Status can only be 'Completed', 'In Progress', or 'New'.");
        }
		this.status = status;
	}

	public void setPriority(int priority) {
        if(priority < Task.LOW || priority > Task.HIGH) {
            System.out.println("Invalid priority! Priority can only be 1 (Low), 2 (Medium), or 3 (High).");
            return;
        }
		this.priority = priority;
	}

	public String getDescription() {
		return this.taskDescription;
	}

	public String getStatus() {
		return this.status;
	}

	public int getPriority() {
		return this.priority;
	}

	public String toString() {
		return "\nName: ".concat(taskName).concat("\nDescription: ").concat(taskDescription).concat("\nPriority: ").concat((priority+"")).concat("\nStatus: ").concat(status);
	}
}
