package pt.ulisboa.tecnico.sbe.activity.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import pt.ulisboa.tecnico.sbe.activity.domain.Activity;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

// Data Transfer Object: what is sent to and received from the frontend.
public class ActivityDto {
    private Integer id;
    private String titleEn;
    private String titlePt;
    private String descriptionEn;
    private String descriptionPt;
    private DayOfWeek dayOfWeek;

    @JsonFormat(pattern = "HH:mm")
    private LocalTime startTime;

    @JsonFormat(pattern = "HH:mm")
    private LocalTime endTime;

    private String room;
    private String moderator;
    private List<String> speakers = new ArrayList<>();

    public ActivityDto() {
    }

    public ActivityDto(Activity activity) {
        setId(activity.getId());
        setTitleEn(activity.getTitleEn());
        setTitlePt(activity.getTitlePt());
        setDescriptionEn(activity.getDescriptionEn());
        setDescriptionPt(activity.getDescriptionPt());
        setDayOfWeek(activity.getDayOfWeek());
        setStartTime(activity.getStartTime());
        setEndTime(activity.getEndTime());
        setRoom(activity.getRoom());
        setModerator(activity.getModerator());
        setSpeakers(new ArrayList<>(activity.getSpeakers()));
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitleEn() {
        return titleEn;
    }

    public void setTitleEn(String titleEn) {
        this.titleEn = titleEn;
    }

    public String getTitlePt() {
        return titlePt;
    }

    public void setTitlePt(String titlePt) {
        this.titlePt = titlePt;
    }

    public String getDescriptionEn() {
        return descriptionEn;
    }

    public void setDescriptionEn(String descriptionEn) {
        this.descriptionEn = descriptionEn;
    }

    public String getDescriptionPt() {
        return descriptionPt;
    }

    public void setDescriptionPt(String descriptionPt) {
        this.descriptionPt = descriptionPt;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(DayOfWeek dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getModerator() {
        return moderator;
    }

    public void setModerator(String moderator) {
        this.moderator = moderator;
    }

    public List<String> getSpeakers() {
        return speakers;
    }

    public void setSpeakers(List<String> speakers) {
        this.speakers = speakers;
    }

    
}