package com.moviecollection.movieapi.controller;
import com.moviecollection.movieapi.dto.MovieDTO;
import com.moviecollection.movieapi.repository.MovieRepository;
import com.moviecollection.movieapi.repository.*;
import com.moviecollection.movieapi.entity.Movie;
import com.moviecollection.movieapi.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private MovieService movieService;

    @PostMapping
    public Movie createMovie(@Valid @RequestBody Movie movie) {

        return movieService.createMovie(movie);
    }
/*
    @GetMapping
    public List<Movie> getAllMovies(){return movieService.getAllMovies();}
*/
    @GetMapping
    public Page<Movie> getAllMovies(@RequestParam(defaultValue = "0")int page, @RequestParam(defaultValue = "5") int size,  @RequestParam(defaultValue = "year") String sortBy){
        return movieService.getAllMovies(page,size,sortBy);
    }

    /*
    @GetMapping("/{id}")
    public ResponseEntity <Movie> getMovieById(@PathVariable Long id){
        Movie movie=movieService.getMovieById(id);

        if (movie==null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(movie);
    //return movieService.getMovieById(id);
         }*/
    @GetMapping("/{id}")
    public ResponseEntity<MovieDTO>
    getMovieById(@PathVariable Long id){

        MovieDTO movie =
                movieService.getMovieById(id);

        if(movie == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(movie);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(@PathVariable Long id, @Valid @RequestBody Movie updateMovie){
        Movie movie = movieService.updateMovie(id,updateMovie);
        if (movie == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(movie);
       //return movieService.updateMovie(id,updateMovie);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMovie(@PathVariable Long id){
        boolean deleted =movieService.deleteMovie(id);
        if (!deleted){
            return ResponseEntity.notFound().build();
        }
return ResponseEntity.ok("Pelicula ELiminada");
//return movieService.deleteMovie(id);
    }
    @GetMapping("/title/{title}")
    public ResponseEntity<List<Movie>>
    getMoviesByTitle(@PathVariable String title){

        List<Movie> movies =
                movieService.getMoviesByTitle(title);

        if(movies.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(movies);

    }

    @GetMapping("director/{director}")
    public ResponseEntity<List<Movie>> getMoviesByDirector(@PathVariable String director){
        List<Movie> movies=movieService.getMoviesByDirector(director);
        if(movies.isEmpty()){
           return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(movies);
    }
    @GetMapping("genre/{genre}")
    public ResponseEntity<List<Movie>> getMoviesByGenre(@PathVariable String genre){
            List<Movie> movies=movieService.getMoviesByGenre(genre);
            if (movies.isEmpty()){
                return ResponseEntity.notFound().build();
        }
            return ResponseEntity.ok(movies);
    }

    @GetMapping("watched/{watched}")
    public ResponseEntity<List<Movie>> getMoviesByWatched(@PathVariable Boolean watched){
        List<Movie> movies=movieService.getMoviesByWatched(watched);
        if (movies.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
       return ResponseEntity.ok(movies);

    }
}
