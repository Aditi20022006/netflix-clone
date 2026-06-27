package com.aditi.demo.service;

import com.aditi.demo.repository.MovieRepository;
import com.aditi.demo.entity.movie;
import org.springframework.stereotype.Service;
import java.util.List;
import com.aditi.demo.exception.MovieNotFoundException;
@Service
public class MovieService {

    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    public List<movie> getMovies() {
        return repository.findAll();
    }

    public movie getMovieById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new MovieNotFoundException("Movie not found"));
    }


    public movie addMovie(movie movie) {
        return repository.save(movie);
    }
    public movie updateMovie(Long id, movie updatedMovie) {
        movie existingMovie = repository.findById(id).orElse(null);
        if(existingMovie == null){
            return null;
        }
        existingMovie.setTitle(updatedMovie.getTitle());
        existingMovie.setGenre(updatedMovie.getGenre());
        existingMovie.setReleaseYear(updatedMovie.getReleaseYear());
        return repository.save(existingMovie);
    }
    public void deleteMovie(Long id) {
        repository.deleteById(id);
    }
    public List<movie> searchMovies(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }
}