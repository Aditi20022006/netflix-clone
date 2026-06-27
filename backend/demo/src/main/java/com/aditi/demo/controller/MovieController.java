package com.aditi.demo.controller;
import org.springframework.web.bind.annotation.RequestParam;
import com.aditi.demo.entity.movie;
import com.aditi.demo.service.MovieService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;
@RestController
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/movies")
    public List<movie> getMovies() {
        return movieService.getMovies();
    }
    @GetMapping("/movies/{id}")
    public movie getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }
    @PostMapping("/movies")
    public movie addMovie(@Valid @RequestBody movie movie) {
        return movieService.addMovie(movie);
    }
    @PutMapping("/movies/{id}")
    public movie updateMovie(
            @PathVariable Long id,
            @RequestBody movie movie) {

        return movieService.updateMovie(id, movie);
    }
    @DeleteMapping("/movies/{id}")
    public void deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
    }
    @GetMapping("/movies/search")
    public List<movie> searchMovies(
            @RequestParam String title) {

        return movieService.searchMovies(title);
    }
}
