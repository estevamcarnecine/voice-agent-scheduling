package com.estevamcarnecine.sebastian.booking;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    // The whole method is one transaction, so the row lock lasts until the booking is saved.
    @Transactional
    public ClassSchedule bookClass(LocalDateTime dateTime, String studentName) {
        ClassSchedule schedule = scheduleRepository.findAndLockByDateTime(dateTime)
                .orElseThrow(() -> new SlotNotFoundException(dateTime));

        if ("BOOKED".equals(schedule.getStatus())) {
            throw new SlotAlreadyBookedException(dateTime);
        }

        schedule.setStatus("BOOKED");
        schedule.setStudentName(studentName);
        return scheduleRepository.save(schedule);
    }
}