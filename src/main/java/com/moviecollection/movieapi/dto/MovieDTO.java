package com.moviecollection.movieapi.dto;

public class MovieDTO {

    private Long id;
    private String title;
    private String director;
    private String genre;
    private Integer year;
    private Boolean watched;

    public MovieDTO(Long id, String title, String director, String genre, Integer year, Boolean watched) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.genre = genre;
        this.year = year;
        this.watched = watched;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }

    public String getGenre() {
        return genre;
    }

    public Integer getYear() {
        return year;
    }

    public Boolean getWatched() {
        return watched;
    }
}