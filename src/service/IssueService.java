package service;

import model.Issue;
import java.util.ArrayList;

import enums.Priority;
import exception.IssueNotFoundException;
public class IssueService {

    private ArrayList<Issue> issues;

    public IssueService() {
        issues = new ArrayList<>();
    }

    public void addIssue(Issue issue) {
        issues.add(issue);
        System.out.println("Issue added successfully.");
    }

    public void viewIssues() {

        if (issues.isEmpty()) {
            System.out.println("No issues available.");
            return;
        }

        for (Issue issue : issues) {
            System.out.println(issue);
        }
    }

   public Issue searchIssue(int id) throws IssueNotFoundException {

    for (Issue issue : issues) {

        if (issue.getId() == id) {
            return issue;
        }
    }

    throw new IssueNotFoundException("Issue not found.");
}

   public void resolveIssue(int id) {

    try {

        Issue issue = searchIssue(id);

        issue.resolveIssue();

        System.out.println("Issue resolved successfully.");

    } catch (IssueNotFoundException e) {

        System.out.println(e.getMessage());

    }
}

    public void updateIssue(int id,
                        String title,
                        String description,
                        Priority priority) {

    try {

        Issue issue = searchIssue(id);

        issue.setTitle(title);
        issue.setDescription(description);
        issue.setPriority(priority);

        System.out.println("Issue updated successfully.");

    } catch (IssueNotFoundException e) {

        System.out.println(e.getMessage());

    }
}

   public void deleteIssue(int id) {

    try {

        Issue issue = searchIssue(id);

        issues.remove(issue);

        System.out.println("Issue deleted successfully.");

    } catch (IssueNotFoundException e) {

        System.out.println(e.getMessage());

    }
}

    public void viewResolvedIssues() {

        boolean found = false;

        for (Issue issue : issues) {

            if (issue.isResolved()) {

                System.out.println(issue);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No resolved issues.");
        }
    }

    public void viewOpenIssues() {

        boolean found = false;

        for (Issue issue : issues) {

            if (!issue.isResolved()) {

                System.out.println(issue);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No open issues.");
        }
    }

    public ArrayList<Issue> getAllIssues() {
        return issues;
    }
}
