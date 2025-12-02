import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {


        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://127.0.0.1:3306/sakila");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a last name of an actor you like:");
        String lastName = scanner.nextLine();

        searchActorsByLastName(dataSource, lastName);

        System.out.println("\nEnter first name of actor you want to see movies of:");
        String firstName = scanner.nextLine();

        System.out.println("Enter last name of that actor:");
        String lastName2 = scanner.nextLine();

        listMoviesByActor(dataSource, firstName, lastName2);

        System.out.println("\nProgram finished.");
    }


    public static void searchActorsByLastName(BasicDataSource dataSource, String lastName) {

        String query = """
                SELECT actor_id, first_name, last_name
                FROM actor
                WHERE last_name LIKE ?
                ORDER BY first_name
                """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, lastName);

            try (ResultSet rs = stmt.executeQuery()) {

                System.out.println("\n--- ACTORS FOUND WITH LAST NAME '" + lastName + "' ---");

                boolean foundAny = false;

                while (rs.next()) {
                    foundAny = true;
                    System.out.printf("%d: %s %s%n",
                            rs.getInt("actor_id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"));
                }

                if (!foundAny) {
                    System.out.println("No actors found with that last name.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error while searching actors:");
            e.printStackTrace();
        }
    }

    public static void listMoviesByActor(BasicDataSource dataSource, String firstName, String lastName) {

        String query = """
                SELECT f.title
                FROM film f
                INNER JOIN film_actor fa ON f.film_id = fa.film_id
                INNER JOIN actor a ON a.actor_id = fa.actor_id
                WHERE a.first_name = ? AND a.last_name = ?
                ORDER BY f.title;
                """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, firstName);
            stmt.setString(2, lastName);

            try (ResultSet rs = stmt.executeQuery()) {

                System.out.println("\n--- MOVIES FEATURING " + firstName + " " + lastName + " ---");

                boolean hasMovies = false;

                while (rs.next()) {
                    hasMovies = true;
                    System.out.println(rs.getString("title"));
                }

                if (!hasMovies) {
                    System.out.println("No movies found for that actor.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error while listing movies:");
            e.printStackTrace();
        }
    }
}

