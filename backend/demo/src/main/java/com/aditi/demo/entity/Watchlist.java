package com.aditi.demo.entity;

import jakarta.persistence.*;

@Entity
public class Watchlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private movie movie;

    public Watchlist() {
    }

    public Watchlist(User user, movie movie) {
        this.user = user;
        this.movie = movie;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public movie getMovie() {
        return movie;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setMovie(movie movie) {
        this.movie = movie;
    }
}

