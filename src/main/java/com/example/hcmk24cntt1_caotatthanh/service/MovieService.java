package com.example.hcmk24cntt1_caotatthanh.service;

import com.example.hcmk24cntt1_caotatthanh.dto.MovieForm;
import com.example.hcmk24cntt1_caotatthanh.entity.Genre;
import com.example.hcmk24cntt1_caotatthanh.entity.Movie;
import com.example.hcmk24cntt1_caotatthanh.entity.MovieStatus;
import com.example.hcmk24cntt1_caotatthanh.repository.GenreRepository;
import com.example.hcmk24cntt1_caotatthanh.repository.MovieRepository;
import java.util.LinkedHashSet;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovieService {
    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;

    public MovieService(MovieRepository movieRepository, GenreRepository genreRepository) {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
    }

    public List<Movie> allMovies() { return movieRepository.findAllWithGenres(); }
    public List<Movie> nowShowing() { return movieRepository.findByStatus(MovieStatus.NOW_SHOWING); }
    public List<Genre> genres() { return genreRepository.findAll(); }
    public Movie get(Long id) { return movieRepository.findWithGenresById(id).orElseThrow(); }

    @Transactional
    public void save(MovieForm form) {
        Movie movie = form.getId() == null ? new Movie() : movieRepository.findById(form.getId()).orElseThrow();
        movie.setTitle(form.getTitle());
        movie.setDescription(form.getDescription());
        movie.setDuration(form.getDuration());
        movie.setReleaseDate(form.getReleaseDate());
        movie.setPoster(form.getPoster());
        movie.setTrailerUrl(form.getTrailerUrl());
        movie.setLanguage(form.getLanguage());
        movie.setAgeRating(form.getAgeRating());
        movie.setStatus(form.getStatus());
        movie.setGenres(new LinkedHashSet<>(genreRepository.findAllById(form.getGenreIds())));
        movieRepository.save(movie);
    }

    @Transactional
    public void delete(Long id) { movieRepository.deleteById(id); }

    public MovieForm toForm(Movie movie) {
        MovieForm form = new MovieForm();
        form.setId(movie.getId());
        form.setTitle(movie.getTitle());
        form.setDescription(movie.getDescription());
        form.setDuration(movie.getDuration());
        form.setReleaseDate(movie.getReleaseDate());
        form.setPoster(movie.getPoster());
        form.setTrailerUrl(movie.getTrailerUrl());
        form.setLanguage(movie.getLanguage());
        form.setAgeRating(movie.getAgeRating());
        form.setStatus(movie.getStatus());
        form.setGenreIds(movie.getGenres().stream().map(Genre::getId).toList());
        return form;
    }
}
