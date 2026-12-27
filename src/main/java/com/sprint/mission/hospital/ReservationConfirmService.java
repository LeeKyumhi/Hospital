package com.sprint.mission.hospital;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservationConfirmService {

    private final PatientService patientService ;
    private final ReservationRepository reservationRepository;
    private final  NotifyService notifyService;

    @Transactional
    public void confirm(Long reservationId, int amount,boolean check){
        Reservation reservation = reservationRepository.getReferenceById(reservationId);
        //예약 번호로 결제 기록을 남김
        if(check){
            throw new RuntimeException("장애");
        }
        Reservation reservation2 = reservationRepository.findById(reservationId).orElseThrow();
        // 예약 상태를 확정을 변경
        reservation2.confirm();
        reservationRepository.save(reservation);

        //알람 기록을 남기도록
        notifyService.record(reservationId,"예약확정");

    }

}
