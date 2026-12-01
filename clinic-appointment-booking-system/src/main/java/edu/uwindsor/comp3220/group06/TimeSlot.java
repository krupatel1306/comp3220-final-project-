package edu.uwindsor.comp3220.group06;
import java.time.LocalDateTime;

class TimeSlot {
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;

    // constructor
    public TimeSlot (LocalDate date, Localtime startTime){
        this.date = date;
        this.startTime = startTime;
        this.endTime = startTime.plusMinutes(30);
    }

    // getters
    public getDate(){ return date; }
    public getStartTime() { return startTime; }
}