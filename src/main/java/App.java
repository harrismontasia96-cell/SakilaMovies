

import data.DataManager;
import models.Actor;
import models.Film;

import java.util.List;
import java.util.Scanner;


public class App {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        DataManager dm = new DataManager();


        System.out.println("Search for an actor (first or last name):");
        String searchName = scanner.nextLine()
                .replaceAll("\\s+", " ")
                .trim();


        List<Actor> actors = dm.searchActors(searchName);

        if (actors.isEmpty()) {
            System.out.println("No actors found with that name.");
            return;
        }

        System.out.println("\n--- MATCHING ACTORS ---");
        actors.forEach(System.out::println);


        System.out.println("\nEnter the actor ID to view their movies:");
        int actorId = Integer.parseInt(scanner.nextLine());

        List<Film> films = dm.getFilmsByActorId(actorId);

        System.out.println("\n--- MOVIES FOR ACTOR ID " + actorId + " ---");
        if (films.isEmpty()) {
            System.out.println("No films found for this actor.");
        } else {
            films.forEach(System.out::println);
        }

        System.out.println("\nProgram completed.");
    }
}
