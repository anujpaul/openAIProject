package com.paul.anuj.openAIProject.models;

public class MovieResponse {

    private String movie;
    private String rottenTomatoRating;
    private String year;

    public String getMovie() {
        return movie;
    }

    public void setMovie(String movie) {
        this.movie = movie;
    }

    public String getRottenTomatoRating() {
        return rottenTomatoRating;
    }

    public void setRottenTomatoRating(String rottenTomatoRating) {
        this.rottenTomatoRating = rottenTomatoRating;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }
}
