package com.example.hcmk24cntt1_caotatthanh.service;

import com.example.hcmk24cntt1_caotatthanh.dto.ShowtimeForm;
import com.example.hcmk24cntt1_caotatthanh.entity.Movie;
import com.example.hcmk24cntt1_caotatthanh.entity.Room;
import com.example.hcmk24cntt1_caotatthanh.entity.Showtime;
import com.example.hcmk24cntt1_caotatthanh.entity.ShowtimeStatus;
import com.example.hcmk24cntt1_caotatthanh.repository.MovieRepository;
import com.example.hcmk24cntt1_caotatthanh.repository.RoomRepository;
import com.example.hcmk24cntt1_caotatthanh.repository.ShowtimeRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShowtimeService {
    private static final int CLEANUP_MINUTES = 15;
    private final ShowtimeRepository showtimeRepository;
    private final MovieRepository movieRepository;
    private final RoomRepository roomRepository;

    public ShowtimeService(ShowtimeRepository showtimeRepository, MovieRepository movieRepository, RoomRepository roomRepository) {
        this.showtimeRepository = showtimeRepository;
        this.movieRepository = movieRepository;
        this.roomRepository = roomRepository;
    }

    public List<Showtime> visible() { return showtimeRepository.findVisible(LocalDateTime.now()); }
    public List<Showtime> allDetailed() { return showtimeRepository.findAllDetailed(); }
    public Showtime get(Long id) { return showtimeRepository.findDetailedById(id).orElseThrow(); }

    @Transactional
    public void save(ShowtimeForm form) {
        Movie movie = movieRepository.findById(form.getMovieId()).orElseThrow();
        Room room = roomRepository.findById(form.getRoomId()).orElseThrow();
        LocalDateTime end = form.getStartTime().plusMinutes(movie.getDuration() + CLEANUP_MINUTES);
        long conflicts = showtimeRepository.countConflicts(room.getId(), form.getStartTime(), end, form.getId() == null ? 0L : form.getId());
        if (conflicts > 0) {
            throw new IllegalArgumentException("Phòng chiếu bị trùng lịch. Cần cách suất trước tối thiểu 15 phút dọn phòng.");
        }
        Showtime showtime = form.getId() == null ? new Showtime() : showtimeRepository.findById(form.getId()).orElseThrow();
        showtime.setMovie(movie);
        showtime.setRoom(room);
        showtime.setStartTime(form.getStartTime());
        showtime.setEndTime(end);
        showtime.setPrice(form.getPrice());
        showtime.setStatus(ShowtimeStatus.AVAILABLE);
        showtimeRepository.save(showtime);
    }

    public ShowtimeForm toForm(Showtime showtime) {
        ShowtimeForm form = new ShowtimeForm();
        form.setId(showtime.getId());
        form.setMovieId(showtime.getMovie().getId());
        form.setRoomId(showtime.getRoom().getId());
        form.setStartTime(showtime.getStartTime());
        form.setPrice(showtime.getPrice());
        return form;
    }

    @Transactional
    public void cancel(Long id) {
        Showtime showtime = showtimeRepository.findById(id).orElseThrow();
        showtime.setStatus(ShowtimeStatus.CANCELLED);
    }

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void markFinished() {
        showtimeRepository.markStartedAs(LocalDateTime.now(), ShowtimeStatus.FINISHED);
    }
}
