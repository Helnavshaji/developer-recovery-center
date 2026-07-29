package service;

import model.Developer;
import exception.DeveloperNotFoundException;
import java.util.ArrayList;

public class DeveloperService {

    private ArrayList<Developer> developers;

    public DeveloperService() {
        developers = new ArrayList<>();
    }

    public void addDeveloper(Developer developer) {
        developers.add(developer);
        System.out.println("Developer added successfully.");
    }

    public void viewDevelopers() {

        if (developers.isEmpty()) {
            System.out.println("No developers found.");
            return;
        }

        for (Developer developer : developers) {
            System.out.println(developer);
        }
    }

    public Developer searchDeveloper(int id) throws DeveloperNotFoundException {

        for (Developer developer : developers) {
            if (developer.getId() == id) {
                return developer;
            }
        }

        throw new DeveloperNotFoundException("Developer not found.");
    }

    public void updateDeveloper(int id, String email, String role) {

        try {

            Developer developer = searchDeveloper(id);

            developer.setEmail(email);
            developer.setRole(role);

            System.out.println("Developer updated successfully.");

        } catch (DeveloperNotFoundException e) {

            System.out.println(e.getMessage());

        }
    }

    public void deleteDeveloper(int id) {

        try {

            Developer developer = searchDeveloper(id);

            developers.remove(developer);

            System.out.println("Developer deleted successfully.");

        } catch (DeveloperNotFoundException e) {

            System.out.println(e.getMessage());

        }
    }

    public ArrayList<Developer> getAllDevelopers() {
        return developers;
    }
}