package pt.ulisboa.tecnico.sbe.activity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pt.ulisboa.tecnico.sbe.activity.dto.ActivityDto;

import java.time.DayOfWeek;
import java.util.List;

// Web service: the HTTP endpoints. Only translates requests into service calls.
@RestController
public class ActivityController {
    @Autowired
    private ActivityService activityService;

    @GetMapping("/activities")
    public List<ActivityDto> getActivities() {
        return activityService.getActivities();
    }

    @GetMapping("/activities/day/{dayOfWeek}")
    public List<ActivityDto> getActivitiesByDay(@PathVariable DayOfWeek dayOfWeek) {
        return activityService.getActivitiesByDay(dayOfWeek);
    }

    @GetMapping("/activities/{activityId}")
    public ActivityDto getActivity(@PathVariable Integer activityId) {
        return activityService.getActivity(activityId);
    }

    @PostMapping("/activities")
    public ActivityDto createActivity(@RequestBody ActivityDto activityDto) {
        return activityService.createActivity(activityDto);
    }

    @PutMapping("/activities/{activityId}")
    public ActivityDto updateActivity(@PathVariable Integer activityId, @RequestBody ActivityDto activityDto) {
        return activityService.updateActivity(activityId, activityDto);
    }

    @DeleteMapping("/activities/{activityId}")
    public void deleteActivity(@PathVariable Integer activityId) {
        activityService.deleteActivity(activityId);
    }
}