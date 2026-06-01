package com.moviecollection.movieapi.service;

import com.moviecollection.movieapi.dto.MovieDTO;
import com.moviecollection.movieapi.entity.Movie;
import com.moviecollection.movieapi.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Sort;


@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

/*
    public List<Movie>getAllMovies(){
        return movieRepository.findAll();
        //return ResponseEntity.ok(movieRepository.findAll());
    }*/
    public Page<Movie> getAllMovies(int page, int size, String sortBy){
        Pageable pageable=PageRequest.of(page,size,Sort.by(sortBy));
        return movieRepository.findAll(pageable);

    }


/*
    public Movie getMovieById(Long id){

        return movieRepository.findById(id).orElse(null);
    }*/

    public MovieDTO getMovieById(Long id){

        Movie movie =
                movieRepository
                        .findById(id)
                        .orElse(null);

        if(movie == null){
            return null;
        }

        return new MovieDTO(
                movie.getId(),
                movie.getTitle(),
                movie.getDirector(),
                movie.getGenre(),
                movie.getYear(),
                movie.getWatched()
        );

    }

    public Movie createMovie(Movie movie){
        return movieRepository.save(movie);


    }

    public Movie updateMovie(Long id, Movie updateMovie){
        Movie movie = movieRepository.findById(id).orElse(null);
        if(movie==null){
            return null;
        }
        movie.setTitle(updateMovie.getTitle());
        movie.setDirector(updateMovie.getDirector());
        movie.setGenre(updateMovie.getGenre());
        movie.setYear(updateMovie.getYear());
        movie.setWatched(updateMovie.getWatched());

        return movieRepository.save(movie);
    }

    public boolean deleteMovie(Long id){
        Movie movie = movieRepository.findById(id).orElse(null);
        if (movie==null){
            return false;

        }
        movieRepository.deleteById(id);
        return true;
    }

    public List<Movie> getMoviesByTitle(String title){

        return movieRepository.findByTitle(title);

    }

    public List<Movie> getMoviesByDirector(String director){
        return movieRepository.findByDirector(director);
    }

    public List<Movie> getMoviesByGenre(String genre){
        return movieRepository.findByGenre(genre);
    }
    public List<Movie> getMoviesByWatched(Boolean watched){
        return movieRepository.findByWatched(watched);
    }
}
