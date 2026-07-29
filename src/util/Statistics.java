package util;

import service.DeveloperService;
import service.TaskService;
import service.IssueService;
import service.JournalService;

public class Statistics {

    private DeveloperService developerService;
    private TaskService taskService;
    private IssueService issueService;
    private JournalService journalService;

    public Statistics(DeveloperService developerService,
                      TaskService taskService,
                      IssueService issueService,
                      JournalService journalService) {

        this.developerService = developerService;
        this.taskService = taskService;
        this.issueService = issueService;
        this.journalService = journalService;
    }

    public void showStatistics() {

        System.out.println("\n========== PROJECT STATISTICS ==========");

        System.out.println("Total Developers : "
                + developerService.getAllDevelopers().size());

        System.out.println("Total Tasks : "
                + taskService.getAllTasks().size());

        System.out.println("Completed Tasks : "
                + taskService.getAllTasks()
                             .stream()
                             .filter(task -> task.isCompleted())
                             .count());

        System.out.println("Pending Tasks : "
                + taskService.getAllTasks()
                             .stream()
                             .filter(task -> !task.isCompleted())
                             .count());

        System.out.println("Total Issues : "
                + issueService.getAllIssues().size());

        System.out.println("Resolved Issues : "
                + issueService.getAllIssues()
                              .stream()
                              .filter(issue -> issue.isResolved())
                              .count());

        System.out.println("Open Issues : "
                + issueService.getAllIssues()
                              .stream()
                              .filter(issue -> !issue.isResolved())
                              .count());

        System.out.println("Journal Entries : "
                + journalService.getAllJournals().size());

        System.out.println("========================================");
    }
}
