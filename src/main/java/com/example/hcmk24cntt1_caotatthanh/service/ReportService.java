package com.example.hcmk24cntt1_caotatthanh.service;

import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ReportService {
    private final EntityManager entityManager;

    public ReportService(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public BigDecimal totalRevenue() {
        BigDecimal total = entityManager.createQuery("""
                select coalesce(sum(b.totalAmount), 0)
                from Booking b
                where b.bookingStatus = 'CONFIRMED' and b.paymentStatus = 'PAID'
                """, BigDecimal.class).getSingleResult();
        return total;
    }

    public List<Object[]> topMovies() {
        return entityManager.createQuery("""
                select m.title, coalesce(sum(b.totalAmount), 0)
                from Booking b join b.showtime s join s.movie m
                where b.bookingStatus = 'CONFIRMED' and b.paymentStatus = 'PAID'
                group by m.id, m.title
                order by sum(b.totalAmount) desc
                """, Object[].class).setMaxResults(5).getResultList();
    }
}
