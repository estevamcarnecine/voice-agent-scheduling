package com.estevamcarnecine.sebastian.booking;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface ScheduleRepository extends JpaRepository<ClassSchedule, Long> {

    // PESSIMISTIC_WRITE makes PostgreSQL run "SELECT ... FOR UPDATE".
    // The row stays locked until the transaction ends, so a second booking for the same slot must wait.
    // It finds the slot whatever its status, so the service can tell "not found" from "already booked".
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM ClassSchedule s WHERE s.classDateTime = :dateTime")
    Optional<ClassSchedule> findAndLockByDateTime(@Param("dateTime") LocalDateTime dateTime);
}