package com.example.hcmk24cntt1_caotatthanh.repository;

import com.example.hcmk24cntt1_caotatthanh.entity.Movie;
import com.example.hcmk24cntt1_caotatthanh.entity.MovieStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByStatus(MovieStatus status);

    @Query("select distinct m from Movie m left join fetch m.genres order by m.createdAt desc")
    List<Movie> findAllWithGenres();

    @Query("select distinct m from Movie m left join fetch m.genres where m.id = :id")
    Optional<Movie> findWithGenresById(Long id);
}
