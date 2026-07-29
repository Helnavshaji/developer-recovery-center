package service;

import model.Journal;
import java.util.ArrayList;
import exception.JournalNotFoundException;

public class JournalService {

    private ArrayList<Journal> journals;

    public JournalService() {
        journals = new ArrayList<>();
    }

    public void addJournal(Journal journal) {

        journals.add(journal);

        System.out.println("Journal entry added successfully.");
    }

    public void viewJournals() {

        if (journals.isEmpty()) {

            System.out.println("No journal entries found.");
            return;
        }

        for (Journal journal : journals) {

            System.out.println(journal);
        }
    }

    public Journal searchJournal(int id) throws JournalNotFoundException {

        for (Journal journal : journals) {

            if (journal.getId() == id) {
                return journal;
            }
        }

        throw new JournalNotFoundException("Journal not found.");
    }

    public void updateJournal(int id,
            String title,
            String content) {

        try {

            Journal journal = searchJournal(id);

            journal.setTitle(title);
            journal.setContent(content);

            System.out.println("Journal updated successfully.");

        } catch (JournalNotFoundException e) {

            System.out.println(e.getMessage());

        }
    }

    public void deleteJournal(int id) {

        try {

            Journal journal = searchJournal(id);

            journals.remove(journal);

            System.out.println("Journal deleted successfully.");

        } catch (JournalNotFoundException e) {

            System.out.println(e.getMessage());

        }
    }

    public ArrayList<Journal> getAllJournals() {
        return journals;
    }
}