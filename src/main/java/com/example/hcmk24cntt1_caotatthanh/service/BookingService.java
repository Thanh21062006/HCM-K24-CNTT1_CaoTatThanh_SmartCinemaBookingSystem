package com.example.hcmk24cntt1_caotatthanh.service;

import com.example.hcmk24cntt1_caotatthanh.entity.*;
import com.example.hcmk24cntt1_caotatthanh.repository.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {
    private static final int CANCEL_BEFORE_HOURS = 24;
    private final BookingRepository bookingRepository;
    private final TicketRepository ticketRepository;
    private final ShowtimeRepository showtimeRepository;
    private final SeatRepository seatRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, TicketRepository ticketRepository, ShowtimeRepository showtimeRepository,
                          SeatRepository seatRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.ticketRepository = ticketRepository;
        this.showtimeRepository = showtimeRepository;
        this.seatRepository = seatRepository;
        this.userRepository = userRepository;
    }

    public List<Seat> seatsForShowtime(Long showtimeId) {
        Showtime showtime = showtimeRepository.findById(showtimeId).orElseThrow();
        return seatRepository.findByRoomIdOrderBySeatName(showtime.getRoom().getId());
    }

    public Set<Long> bookedSeatIds(Long showtimeId) {
        return new HashSet<>(ticketRepository.findBookedSeatIds(showtimeId));
    }

    @Transactional
    public Booking book(Long userId, Long showtimeId, List<Long> seatIds) {
        if (seatIds == null || seatIds.isEmpty()) {
            throw new IllegalArgumentException("Vui lòng chọn ít nhất một ghế.");
        }
        Showtime showtime = showtimeRepository.findById(showtimeId).orElseThrow();
        if (showtime.getStartTime().isBefore(LocalDateTime.now()) || showtime.getStatus() != ShowtimeStatus.AVAILABLE) {
            throw new IllegalArgumentException("Suất chiếu không còn nhận đặt vé.");
        }
        List<Ticket> conflicts = ticketRepository.lockBookedTickets(showtimeId, seatIds);
        if (!conflicts.isEmpty()) {
            throw new IllegalArgumentException("Một số ghế vừa được người khác đặt. Vui lòng chọn lại.");
        }
        User user = userRepository.findById(userId).orElseThrow();
        List<Seat> seats = seatRepository.findAllById(seatIds);
        if (seats.size() != new HashSet<>(seatIds).size()) {
            throw new IllegalArgumentException("Danh sách ghế không hợp lệ.");
        }
        boolean wrongRoom = seats.stream().anyMatch(seat -> !seat.getRoom().getId().equals(showtime.getRoom().getId()));
        if (wrongRoom) {
            throw new IllegalArgumentException("Ghế không thuộc phòng của suất chiếu.");
        }
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShowtime(showtime);
        booking.setBookingCode("SCB" + System.currentTimeMillis());
        booking.setTotalAmount(showtime.getPrice().multiply(BigDecimal.valueOf(seats.size())));
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        booking.setPaymentStatus(PaymentStatus.PAID);
        for (Seat seat : seats) {
            Ticket ticket = new Ticket();
            ticket.setBooking(booking);
            ticket.setShowtime(showtime);
            ticket.setSeat(seat);
            ticket.setTicketPrice(showtime.getPrice());
            ticket.setTicketStatus(TicketStatus.BOOKED);
            booking.getTickets().add(ticket);
        }
        Booking saved = bookingRepository.save(booking);
        long booked = ticketRepository.countByShowtimeIdAndTicketStatus(showtimeId, TicketStatus.BOOKED);
        if (booked >= showtime.getRoom().getTotalSeats()) {
            showtime.setStatus(ShowtimeStatus.SOLD_OUT);
        }
        return saved;
    }

    public List<Booking> history(Long userId) {
        return bookingRepository.findHistoryByUserId(userId);
    }

    public Optional<Booking> findByCode(String code) {
        return bookingRepository.findByBookingCodeDetailed(code == null ? "" : code.trim());
    }

    @Transactional
    public void cancel(Long userId, Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow();
        if (!booking.getUser().getId().equals(userId)) {
            throw new IllegalArgumentException("Không thể hủy đơn của người dùng khác.");
        }
        if (booking.getBookingStatus() == BookingStatus.CANCELLED) {
            return;
        }
        if (booking.getShowtime().getStartTime().minusHours(CANCEL_BEFORE_HOURS).isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Chỉ được hủy vé trước giờ chiếu tối thiểu 24 giờ.");
        }
        booking.setBookingStatus(BookingStatus.CANCELLED);
        booking.setPaymentStatus(PaymentStatus.REFUNDED);
        booking.getTickets().clear();
        if (booking.getShowtime().getStatus() == ShowtimeStatus.SOLD_OUT) {
            booking.getShowtime().setStatus(ShowtimeStatus.AVAILABLE);
        }
    }
}
