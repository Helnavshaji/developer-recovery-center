import model.*;
import service.*;
import util.*;
import auth.LoginService;
import java.util.Scanner;
import java.time.LocalDate;
import enums.Priority;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LoginService loginService = new LoginService();

        if (!loginService.login()) {
            return;
        }
        DeveloperService developerService = new DeveloperService();
        TaskService taskService = new TaskService();
        IssueService issueService = new IssueService();
        JournalService journalService = new JournalService();

        Statistics statistics = new Statistics(
                developerService,
                taskService,
                issueService,
                journalService);

        int choice;

        do {

            Menu.displayMenu();
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Developer ID: ");
                    int devId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Role: ");
                    String role = sc.nextLine();

                    developerService.addDeveloper(
                            new Developer(devId, name, email, role));

                    break;

                case 2:

                    developerService.viewDevelopers();
                    break;

                case 3:

                    System.out.print("Task ID: ");
                    int taskId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String taskTitle = sc.nextLine();

                    System.out.print("Description: ");
                    String taskDesc = sc.nextLine();

                    System.out.print("Developer ID: ");
                    int developerId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Due Date (yyyy-mm-dd): ");
                    LocalDate dueDate = LocalDate.parse(sc.nextLine());

                    taskService.addTask(
                            new Task(
                                    taskId,
                                    taskTitle,
                                    taskDesc,
                                    developerId,
                                    dueDate));
                    break;

                case 4:

                    taskService.viewTasks();
                    break;

                case 5:

                    System.out.print("Task ID: ");
                    int completeId = sc.nextInt();

                    taskService.completeTask(completeId);

                    break;

                case 6:

                    System.out.print("Issue ID: ");
                    int issueId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String issueTitle = sc.nextLine();

                    System.out.print("Description: ");
                    String issueDesc = sc.nextLine();
                    System.out.println("Priority:");
                    System.out.println("1. LOW");
                    System.out.println("2. MEDIUM");
                    System.out.println("3. HIGH");
                    System.out.println("4. CRITICAL");

                    int priorityChoice = sc.nextInt();
                    sc.nextLine();

                    Priority priority;

                    switch (priorityChoice) {

                        case 1:
                            priority = Priority.LOW;
                            break;

                        case 2:
                            priority = Priority.MEDIUM;
                            break;

                        case 3:
                            priority = Priority.HIGH;
                            break;

                        case 4:
                            priority = Priority.CRITICAL;
                            break;

                        default:
                            priority = Priority.LOW;
                    }
                    issueService.addIssue(
                            new Issue(issueId,
                                    issueTitle,
                                    issueDesc,
                                    priority));

                    break;

                case 7:

                    issueService.viewIssues();
                    break;

                case 8:

                    System.out.print("Issue ID: ");
                    int resolveId = sc.nextInt();

                    issueService.resolveIssue(resolveId);

                    break;

                case 9:

                    System.out.print("Journal ID: ");
                    int journalId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String journalTitle = sc.nextLine();

                    System.out.print("Content: ");
                    String journalContent = sc.nextLine();

                    journalService.addJournal(
                            new Journal(journalId,
                                    journalTitle,
                                    journalContent));

                    break;

                case 10:

                    journalService.viewJournals();
                    break;

                case 11:

                    statistics.showStatistics();
                    break;
                case 12:

                    System.out.print("Developer ID: ");
                    int id = sc.nextInt();

                    taskService.viewTasksByDeveloper(id);

                    break;
                case 13:

                    taskService.viewOverdueTasks();

                    break;
                case 0:

                    System.out.println("Goodbye!");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        sc.close();
    }
}