package com.aditi.demo.repository;
import java.util.List;
import com.aditi.demo.entity.Watchlist;
import org.springframework.data.jpa.repository.JpaRepository;
import com.aditi.demo.entity.User;
public interface WatchlistRepository
        extends JpaRepository<Watchlist, Long> {
    List<Watchlist> findByUserId(Long userId);
    List<Watchlist> findByUser(User user);
}

