package org.example;

import org.example.dao.IMovieDAO;
import org.example.dao.impl.MovieDao;
import org.example.model.Movie;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final IMovieDAO movieDAO = new MovieDao();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                printMenu();
                int choice = readInt(scanner, "Choose a function: ");

                switch (choice) {
                    case 1 -> addMovie(scanner);
                    case 2 -> listMovies();
                    case 3 -> updateMovie(scanner);
                    case 4 -> deleteMovie(scanner);
                    case 0 -> {
                        System.out.println("Exiting the program.");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }

                System.out.println();
            }
        }
    }

    private static void printMenu() {
        System.out.println("===== MOVIE MANAGEMENT =====");
        System.out.println("1. Add movie");
        System.out.println("2. List movies");
        System.out.println("3. Update movie");
        System.out.println("4. Delete movie");
        System.out.println("0. Exit");
    }

    private static void addMovie(Scanner scanner) {
        String title = readText(scanner, "Enter title: ");
        String director = readText(scanner, "Enter director: ");
        int year = readInt(scanner, "Enter year: ");

        int result = movieDAO.addMovie(title, director, year);
        if (result > 0) {
            System.out.println("Movie added successfully.");
        } else {
            System.out.println("Failed to add movie.");
        }
    }

    private static void listMovies() {
        List<Movie> movies = movieDAO.listMovies();
        if (movies.isEmpty()) {
            System.out.println("No movies found.");
            return;
        }

        System.out.println("ID | Title | Director | Year");
        for (Movie movie : movies) {
            System.out.printf("%d | %s | %s | %d%n",
                    movie.getId(),
                    movie.getTitle(),
                    movie.getDirector(),
                    movie.getYear());
        }
    }

    private static void updateMovie(Scanner scanner) {
        int id = readInt(scanner, "Enter movie ID to update: ");
        String title = readText(scanner, "Enter new title: ");
        String director = readText(scanner, "Enter new director: ");
        int year = readInt(scanner, "Enter new year: ");

        boolean updated = movieDAO.updateMovie(id, title, director, year);
        System.out.println(updated ? "Movie updated successfully." : "Failed to update movie.");
    }

    private static void deleteMovie(Scanner scanner) {
        int id = readInt(scanner, "Enter movie ID to delete: ");

        boolean deleted = movieDAO.deleteMovie(id);
        System.out.println(deleted ? "Movie deleted successfully." : "Failed to delete movie.");
    }

    private static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        while (value.isBlank()) {
            System.out.print("Value cannot be blank. " + prompt);
            value = scanner.nextLine().trim();
        }
        return value;
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
}
