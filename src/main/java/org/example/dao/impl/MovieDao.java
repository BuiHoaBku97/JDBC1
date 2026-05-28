package org.example.dao.impl;

import org.example.config.DBConfig;
import org.example.dao.IMovieDAO;
import org.example.model.Movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MovieDao implements IMovieDAO {

    private static final String ADD_MOVIE_PROC = "{ call add_movie(?, ?, ?) }";
    private static final String UPDATE_MOVIE_PROC = "{ call update_movie(?, ?, ?, ?) }";
    private static final String DELETE_MOVIE_PROC = "{ call delete_movie(?) }";
    private static final String LIST_MOVIES_FN = "select * from list_movies()";

    @Override
    public int addMovie(String title, String director, int year) {
        try (Connection connection = DBConfig.getConnection();
             java.sql.CallableStatement statement = connection.prepareCall(ADD_MOVIE_PROC)) {
            statement.setString(1, title);
            statement.setString(2, director);
            statement.setInt(3, year);
            statement.execute();
            // The procedure does not return an id, so use 1 as a success marker.
            return 1;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add movie", e);
        }
    }

    @Override
    public List<Movie> listMovies() {
        List<Movie> movies = new ArrayList<>();
        try (Connection connection = DBConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(LIST_MOVIES_FN);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                movies.add(mapMovie(resultSet));
            }
            return movies;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to list movies", e);
        }
    }

    @Override
    public boolean updateMovie(int id, String title, String director, int year) {
        try (Connection connection = DBConfig.getConnection();
             java.sql.CallableStatement statement = connection.prepareCall(UPDATE_MOVIE_PROC)) {
            statement.setInt(1, id);
            statement.setString(2, title);
            statement.setString(3, director);
            statement.setInt(4, year);
            statement.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update movie", e);
        }
    }

    @Override
    public boolean deleteMovie(int id) {
        try (Connection connection = DBConfig.getConnection();
             java.sql.CallableStatement statement = connection.prepareCall(DELETE_MOVIE_PROC)) {
            statement.setInt(1, id);
            statement.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete movie", e);
        }
    }

    private Movie mapMovie(ResultSet resultSet) throws SQLException {
        Movie movie = new Movie();
        movie.setId(resultSet.getInt(1));
        movie.setTitle(resultSet.getString(2));
        movie.setDirector(resultSet.getString(3));
        movie.setYear(resultSet.getInt(4));
        return movie;
    }
}
