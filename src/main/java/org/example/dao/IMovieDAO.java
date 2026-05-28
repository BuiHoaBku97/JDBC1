package org.example.dao;

import org.example.model.Movie;

import java.util.List;

public interface IMovieDAO {
    int addMovie(String title, String director, int year);
    List<Movie> listMovies();
    boolean updateMovie(int id, String title, String director, int year);
    boolean deleteMovie(int id);
}
