package com.example.hcmk24cntt1_caotatthanh.repository;

import com.example.hcmk24cntt1_caotatthanh.entity.Ticket;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import jakarta.persistence.LockModeType;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    @Query("select t.seat.id from Ticket t where t.showtime.id = :showtimeId and t.ticketStatus = 'BOOKED'")
    List<Long> findBookedSeatIds(Long showtimeId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select t from Ticket t where t.showtime.id = :showtimeId and t.seat.id in :seatIds and t.ticketStatus = 'BOOKED'")
    List<Ticket> lockBookedTickets(Long showtimeId, Collection<Long> seatIds);

    long countByShowtimeIdAndTicketStatus(Long showtimeId, com.example.hcmk24cntt1_caotatthanh.entity.TicketStatus status);
}
