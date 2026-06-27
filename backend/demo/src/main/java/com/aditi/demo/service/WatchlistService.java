package com.aditi.demo.service;
import java.util.List;
import com.aditi.demo.dto.WatchlistRequest;
import com.aditi.demo.entity.User;
import com.aditi.demo.entity.Watchlist;
import com.aditi.demo.entity.movie;
import com.aditi.demo.repository.MovieRepository;
import com.aditi.demo.repository.UserRepository;
import com.aditi.demo.repository.WatchlistRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public WatchlistService(
            WatchlistRepository watchlistRepository,
            UserRepository userRepository,
            MovieRepository movieRepository) {

        this.watchlistRepository = watchlistRepository;
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    public Watchlist addToWatchlist(WatchlistRequest request) {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        User user = userRepository
                .findByEmail(email)
                .orElse(null);

        movie movie = movieRepository
                .findById(request.getMovieId())
                .orElse(null);

        if(user == null || movie == null) {
            return null;
        }

        Watchlist watchlist =
                new Watchlist(user, movie);

        return watchlistRepository.save(watchlist);
    }
    public List<Watchlist> getUserWatchlist(Long userId) {
        return watchlistRepository.findByUserId(userId);
    }
    public void deleteWatchlistItem(Long id) {
        watchlistRepository.deleteById(id);
    }
    public List<Watchlist> getMyWatchlist() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        User user = userRepository
                .findByEmail(email)
                .orElse(null);

        if(user == null) {
            return List.of();
        }

        return watchlistRepository.findByUser(user);
    }

}