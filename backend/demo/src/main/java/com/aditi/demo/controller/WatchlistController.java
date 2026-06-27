package com.aditi.demo.controller;
import java.util.List;
import com.aditi.demo.dto.WatchlistRequest;
import com.aditi.demo.entity.Watchlist;
import com.aditi.demo.service.WatchlistService;
import org.springframework.web.bind.annotation.*;

@RestController
public class WatchlistController {

    private final WatchlistService watchlistService;

    public WatchlistController(
            WatchlistService watchlistService) {

        this.watchlistService = watchlistService;
    }

    @PostMapping("/watchlist")
    public Watchlist addToWatchlist(
            @RequestBody WatchlistRequest request) {

        return watchlistService.addToWatchlist(request);
    }
    @GetMapping("/users/{id}/watchlist")
    public List<Watchlist> getUserWatchlist(
            @PathVariable Long id) {

        return watchlistService.getUserWatchlist(id);
    }
    @DeleteMapping("/watchlist/{id}")
    public void deleteWatchlistItem(
            @PathVariable Long id) {

        watchlistService.deleteWatchlistItem(id);
    }
    @GetMapping("/watchlist")
    public List<Watchlist> getMyWatchlist() {

        return watchlistService.getMyWatchlist();
    }

}