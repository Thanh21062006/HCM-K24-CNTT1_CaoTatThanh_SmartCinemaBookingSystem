package com.example.hcmk24cntt1_caotatthanh.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.ArrayList;
import java.util.List;

public class BookingRequest {
    @NotEmpty
    private List<Long> seatIds = new ArrayList<>();

    public List<Long> getSeatIds() { return seatIds; }
    public void setSeatIds(List<Long> seatIds) { this.seatIds = seatIds; }
}
