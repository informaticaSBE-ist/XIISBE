package pt.ulisboa.tecnico.sbe.activity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pt.ulisboa.tecnico.sbe.activity.domain.Activity;

import java.time.DayOfWeek;
import java.util.List;

// Database access. JpaRepository already gives findAll, findById, save, delete, ...
@Repository
@Transactional
public interface ActivityRepository extends JpaRepository<Activity, Integer> {
    List<Activity> findByDayOfWeek(DayOfWeek dayOfWeek);
}