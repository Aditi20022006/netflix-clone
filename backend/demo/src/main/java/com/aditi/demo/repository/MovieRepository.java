package com.aditi.demo.repository;
import java.util.List;
import com.aditi.demo.entity.movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository
        extends JpaRepository<movie, Long> {
    List<movie> findByTitleContainingIgnoreCase(String title);
}
