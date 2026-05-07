package org.example;

import java.sql.*;

import org.h2.tools.Server;

public class JdbcDemo {

    private static final String URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static void main(String[] args) {
        try {
            //pornire consola H2 pentru vizualizare in browser
            Server webServer = Server.createWebServer("-webPort", "9090", "-tcpAllowOthers").start();
            System.out.println("H2 Console started at: http://localhost:9090");

            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
                System.out.println("Connected to H2 Movies database.\\n");

                createTable(connection);

                insertMovie(connection, "Inception", "Christopher Nolan",2010);
                insertMovie(connection, "The Godfather", "Francis Ford Coppola",1972);
                insertMovie(connection, "The Matrix", "Lana Wachowski",1999);


                System.out.println("=== Filme dupa inserare ===");
                printMovies(connection);

                updateMovieDirector(connection, 1, "C.Nolan");
                System.out.println("\n=== Toate filmele dupa update regizor ===");
                printMovies(connection);


                deleteMovie(connection, 2);
                System.out.println("\n=== Filme dupa stergere ===");
                printMovies(connection);


                System.out.println("\nOpen the H2 console in your browser!");
                System.out.println("JDBC URL: " + URL);
                System.out.println("User: sa (no password)");
                System.out.println("\nPress ENTER to exit...");
                System.in.read();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void createTable(Connection connection) throws SQLException {
        String sql = """
            CREATE TABLE movies (
                id INT AUTO_INCREMENT PRIMARY KEY,
                title VARCHAR(150) NOT NULL,
                director VARCHAR(100) NOT NULL,
                release_year INT NOT NULL
            )
            """;

        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
            System.out.println("Table 'movies' created.");
        }
    }

    private static void insertMovie(Connection connection, String title, String director, int year) throws SQLException {
        String sql = "INSERT INTO movies (title, director, release_year) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, director);
            ps.setInt(3, year);

            ps.executeUpdate();
            System.out.println("Inserted: " + title);
        }
    }

    private static void printMovies(Connection connection) throws SQLException {
        String sql = "SELECT id, title, director, release_year FROM movies ORDER BY id";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("director") + " | " +
                                rs.getInt("release_year")
                );
            }
        }
    }

    private static void updateMovieDirector(Connection connection, int id, String newDirector) throws SQLException {
        String sql = "UPDATE movies SET director = ? WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, newDirector);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Updated movie id " + id);
        }
    }

    private static void deleteMovie(Connection connection, int id) throws SQLException {
        String sql = "DELETE FROM movies WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Deleted movie id " + id);
        }
    }
}
