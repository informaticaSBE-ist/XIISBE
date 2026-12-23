package pt.ulisboa.tecnico.sbe.activity.domain;

import jakarta.persistence.*;
import pt.ulisboa.tecnico.sbe.exceptions.SBEException;
import pt.ulisboa.tecnico.sbe.activity.dto.ActivityDto;

import static pt.ulisboa.tecnico.sbe.exceptions.ErrorMessage.*;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "activities")
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String titleEn;

    @Column(nullable = false)
    private String titlePt;

    @Column(length = 2000)
    private String descriptionEn;

    @Column(length = 2000)
    private String descriptionPt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DayOfWeek dayOfWeek;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    private String room;
    private String moderator;

    @ElementCollection
    @CollectionTable(name = "activity_speakers", joinColumns = @JoinColumn(name = "activity_id"))
    @Column(name = "speaker")
    private List<String> speakers = new ArrayList<>();

    public Activity() {
    }

    public Activity(ActivityDto activityDto) {
        update(activityDto);
    }

    public void update(ActivityDto activityDto) {
        setTitleEn(activityDto.getTitleEn());
        setTitlePt(activityDto.getTitlePt());
        setDayOfWeek(activityDto.getDayOfWeek());
        setStartTime(activityDto.getStartTime());
        setEndTime(activityDto.getEndTime());
        setRoom(activityDto.getRoom());
        setModerator(activityDto.getModerator());
        setSpeakers(activityDto.getSpeakers());
        setDescriptionEn(activityDto.getDescriptionEn());
        setDescriptionPt(activityDto.getDescriptionPt());

        verifyInvariants();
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
        this.speakers.clear();
        if (speakers != null) {
            this.speakers.addAll(speakers);
        }
    }

    private void verifyInvariants() {
        titleEnIsRequired();
        titlePtIsRequired();
        dayOfWeekIsRequired();
        timesAreRequired();
        endTimeIsAfterStartTime();
    }

    private void titleEnIsRequired() {
        if (this.titleEn == null || this.titleEn.trim().isEmpty()) {
            throw new SBEException(ACTIVITY_TITLE_EN_NOT_VALID);
        }
    }

    private void titlePtIsRequired() {
        if (this.titlePt == null || this.titlePt.trim().isEmpty()) {
            throw new SBEException(ACTIVITY_TITLE_PT_NOT_VALID);
        }
    }

    private void dayOfWeekIsRequired() {
        if (this.dayOfWeek == null) {
            throw new SBEException(ACTIVITY_DAY_NOT_VALID);
        }
    }

    private void timesAreRequired() {
        if (this.startTime == null || this.endTime == null) {
            throw new SBEException(ACTIVITY_TIME_NOT_VALID);
        }
    }

    private void endTimeIsAfterStartTime() {
        if (!this.endTime.isAfter(this.startTime)) {
            throw new SBEException(ACTIVITY_END_BEFORE_START);
        }
    }


}