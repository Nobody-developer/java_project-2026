import java.util.ArrayList;
import java.util.Scanner;

class Task {
    String title;
    boolean done;

    Task(String title) {
        this.title = title;
        this.done = false;
    }
}

public class ToDo {

    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            displayMenu();
            System.out.println(" Enter Your Choice : ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewTask();
                    break;
                case "2":
                    addTask();
                    break;
                case "3":
                    updateTask();
                    break;
                case "4":
                    markTaskDone();
                    break;
                case "5":
                    deleteTask();
                    break;
                case "6":
                    System.out.println(" Exiting To-Do List. Goodbye👋");
                    return;
                default:
                    System.out.println(" Invalid choice. Please try again.");

            }

        }
    }

    static void displayMenu() {
        System.out.println("\n-----TO-Do LIST MENU-----");
        System.out.println(" 1.  VIEW TASKS");
        System.out.println(" 2.  ADD TASK");
        System.out.println(" 3.  UPDATE TASK");
        System.out.println(" 4.  MARK TASK AS DONE ");
        System.out.println(" 5.  DELETE TASK ");
        System.out.println(" 6.  EXIT");
    }

    static void viewTask() {
        if (tasks.isEmpty()) {
            System.out.println("\n No Tasks Available.");
        } else {
            System.out.println("\n Your Tasks :");
            for (int i = 0; i < tasks.size(); i++) {
                Task task = tasks.get(i); // get function returns element at given index in arraylist
                String status = task.done ? "✔️ Done" : "❌ Pending";
                System.out.println((i + 1) + "." + task.title + " [" + status + "]");
            }
        }
    }

    static void addTask() {
        System.out.println(" Enter Task Name : ");
        String title = scanner.nextLine().trim();

        if (!title.isEmpty()) {
            tasks.add(new Task(title));
            System.out.println("Task added Successfully !");
        } else {
            System.out.println(" Task name can;t be empty.");
        }
    }

    static void updateTask() {
        viewTask();
        System.out.println(" Enter task number to update : ");
        try {
            int taskNo = Integer.parseInt(scanner.nextLine());
            if (taskNo >= 1 && taskNo <= tasks.size()) {
                System.out.println("Enter new Task name : ");
                String newTitle = scanner.nextLine();
                tasks.get(taskNo - 1).title = newTitle;
                System.out.println(" Task updated Successfully !");

            } else {
                System.out.println(" Invalid task number.");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Please enter a valid Number.");
        }
    }

    static void markTaskDone() {
        viewTask();
        System.out.println(" Enter task number to mark as done !");
        try {
            int taskNo = Integer.parseInt(scanner.nextLine());
            if (taskNo >= 1 && taskNo <= tasks.size()) {
                tasks.get(taskNo - 1).done = true;
                System.out.println(" Task marked as Done !");
            } else {
                System.out.println(" Invalid Task  Number ");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Please Enter  a valid Number.");
        }
    }

    static void deleteTask() {
        viewTask();
        System.out.println(" Enter task number to delete. ");
        try {
            int taskNo = Integer.parseInt(scanner.nextLine());
            if (taskNo >= 1 && taskNo <= tasks.size()) {
                tasks.remove(taskNo - 1);
            } else {
                System.out.println(" Invalid Task number.");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Please Enter valid number ! ");
        }
    }

}