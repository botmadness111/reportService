package org.example.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ReportService reportService;

    @Scheduled(fixedRate = 15000)
    public void process() {
        reportService.process();
    }

}
