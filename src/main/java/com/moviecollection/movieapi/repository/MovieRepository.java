package com.moviecollection.movieapi.repository;
import java.util.List;
import com.moviecollection.movieapi.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie,Long> {
    List<Movie> findByTitle(String title);

}
