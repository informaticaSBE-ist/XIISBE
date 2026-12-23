package pt.ulisboa.tecnico.sbe.activity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import pt.ulisboa.tecnico.sbe.activity.domain.Activity;
import pt.ulisboa.tecnico.sbe.activity.dto.ActivityDto;
import pt.ulisboa.tecnico.sbe.activity.repository.ActivityRepository;
import pt.ulisboa.tecnico.sbe.exceptions.SBEException;

import java.time.DayOfWeek;
import java.util.Comparator;
import java.util.List;

import static pt.ulisboa.tecnico.sbe.exceptions.ErrorMessage.*;

// Service: the use cases. Loads/saves domain objects through the repository
// and converts them to DTOs.
@Service
public class ActivityService {
    @Autowired
    private ActivityRepository activityRepository;

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public List<ActivityDto> getActivities() {
        return activityRepository.findAll().stream()
                .sorted(byDayAndStartTime())
                .map(ActivityDto::new)
                .toList();
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public List<ActivityDto> getActivitiesByDay(DayOfWeek dayOfWeek) {
        if (dayOfWeek == null) throw new SBEException(ACTIVITY_DAY_NOT_VALID);

        return activityRepository.findByDayOfWeek(dayOfWeek).stream()
                .sorted(byDayAndStartTime())
                .map(ActivityDto::new)
                .toList();
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public ActivityDto getActivity(Integer activityId) {
        return new ActivityDto(fetchActivityOrThrow(activityId));
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public ActivityDto createActivity(ActivityDto activityDto) {
        if (activityDto == null) throw new SBEException(ACTIVITY_NOT_VALID);

        Activity activity = new Activity(activityDto);
        activityRepository.save(activity);

        return new ActivityDto(activity);
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public ActivityDto updateActivity(Integer activityId, ActivityDto activityDto) {
        if (activityDto == null) throw new SBEException(ACTIVITY_NOT_VALID);

        Activity activity = fetchActivityOrThrow(activityId);
        activity.update(activityDto);

        return new ActivityDto(activity);
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void deleteActivity(Integer activityId) {
        Activity activity = fetchActivityOrThrow(activityId);

        activityRepository.delete(activity);
    }

    private Activity fetchActivityOrThrow(Integer activityId) {
        if (activityId == null) throw new SBEException(ACTIVITY_NOT_FOUND);

        return activityRepository.findById(activityId)
                .orElseThrow(() -> new SBEException(ACTIVITY_NOT_FOUND, activityId));
    }

    private Comparator<Activity> byDayAndStartTime() {
        return Comparator.comparing(Activity::getDayOfWeek)
                .thenComparing(Activity::getStartTime);
    }
}