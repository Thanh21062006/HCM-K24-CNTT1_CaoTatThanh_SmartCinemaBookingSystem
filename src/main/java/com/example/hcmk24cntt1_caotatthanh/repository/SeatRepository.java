package com.example.hcmk24cntt1_caotatthanh.repository;

import com.example.hcmk24cntt1_caotatthanh.entity.Seat;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByRoomIdOrderBySeatName(Long roomId);
}
