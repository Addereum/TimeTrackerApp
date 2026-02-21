package dev.addereum.timetracker.repository;

import dev.addereum.timetracker.model.TimeEntry;
import dev.addereum.timetracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository for TimeEntry entity operations.
 */
@Repository
public interface TimeEntryRepository extends JpaRepository<TimeEntry, Long> {

    /**
     * Find all time entries for a specific user.
     */
    List<TimeEntry> findByUser(User user);

    /**
     * Find active time entries (where end_time is null) for a user.
     */
    List<TimeEntry> findByUserAndEndTimeIsNull(User user);

    /**
     * Find time entries within a date range for a user.
     */
    List<TimeEntry> findByUserAndStartTimeBetween(User user, LocalDateTime start, LocalDateTime end);

    /**
     * Find all time entries created after a specific date.
     */
    List<TimeEntry> findByCreatedAtAfter(LocalDateTime date);
}