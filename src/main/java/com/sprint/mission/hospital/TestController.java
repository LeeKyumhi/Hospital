package com.sprint.mission.hospital;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TestController {
    private final ReservationConfirmService reservationConfirmService;
    @GetMapping("/test/1")
    public void test(){
        reservationConfirmService.confirm(2L,1000, true);

    }
}
