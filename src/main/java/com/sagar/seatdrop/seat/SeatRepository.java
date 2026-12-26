package com.sagar.seatdrop.seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;



public interface SeatRepository  extends JpaRepository<Seat,Long> {
    List<Seat> findByEventIdOrderByIdAsc(Long eventId);

    Optional<Seat> findByEventIdAndCode(Long eventId, String code);
}
