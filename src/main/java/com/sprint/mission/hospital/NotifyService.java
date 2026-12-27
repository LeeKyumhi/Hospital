package com.sprint.mission.hospital;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotifyService {

    private final NotifyLogRepository notifyLogRepository;
    private final ReservationRepository reservationRepository;
    @Transactional()
    public void record(Long reservationId, String message){
        Reservation reservation = reservationRepository.getReferenceById(reservationId);
        notifyLogRepository.save(new NotifyLog(reservation, message));
    }
}
