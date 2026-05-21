package com.example.hcmk24cntt1_caotatthanh.repository;

import com.example.hcmk24cntt1_caotatthanh.entity.Booking;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Query("""
            select distinct b from Booking b
            join fetch b.showtime st
            join fetch st.movie
            join fetch st.room
            left join fetch b.tickets t
            left join fetch t.seat
            where b.user.id = :userId
            order by b.createdAt desc
            """)
    List<Booking> findHistoryByUserId(Long userId);

    @Query("""
            select distinct b from Booking b
            join fetch b.user u
            left join fetch u.profile
            join fetch b.showtime st
            join fetch st.movie
            join fetch st.room
            left join fetch b.tickets t
            left join fetch t.seat
            where b.bookingCode = :code
            """)
    Optional<Booking> findByBookingCodeDetailed(String code);
}
