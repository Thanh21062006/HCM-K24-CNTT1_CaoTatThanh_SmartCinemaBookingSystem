package com.example.hcmk24cntt1_caotatthanh.repository;

import com.example.hcmk24cntt1_caotatthanh.entity.Showtime;
import com.example.hcmk24cntt1_caotatthanh.entity.ShowtimeStatus;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
    @Query("""
            select s from Showtime s
            join fetch s.movie
            join fetch s.room
            where s.startTime > :now and s.status <> 'CANCELLED'
            order by s.startTime
            """)
    List<Showtime> findVisible(LocalDateTime now);

    @Query("""
            select s from Showtime s
            join fetch s.movie
            join fetch s.room
            order by s.startTime desc
            """)
    List<Showtime> findAllDetailed();

    @Query("""
            select s from Showtime s
            join fetch s.movie
            join fetch s.room
            where s.id = :id
            """)
    Optional<Showtime> findDetailedById(Long id);

    @Query("""
            select count(s) from Showtime s
            where s.room.id = :roomId and s.status <> 'CANCELLED'
            and s.id <> :ignoreId
            and s.startTime < :endTime and s.endTime > :startTime
            """)
    long countConflicts(@Param("roomId") Long roomId, @Param("startTime") LocalDateTime startTime,
                        @Param("endTime") LocalDateTime endTime, @Param("ignoreId") Long ignoreId);

    @Modifying
    @Query("update Showtime s set s.status = :status where s.startTime <= :now and s.status = 'AVAILABLE'")
    int markStartedAs(@Param("now") LocalDateTime now, @Param("status") ShowtimeStatus status);
}
