package edu.uwindsor.comp3220.group06;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

class TimeSlot {
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;

    // constructor
    public TimeSlot (LocalDate date, LocalTime startTime){
        this.date = date;
        this.startTime = startTime;
        this.endTime = startTime.plusMinutes(30);
    }

    // getters
    public LocalDate getDate(){ return date; }
    public LocalTime getStartTime() { return startTime; }

    // for comparing 2 time slots to avoid double booking
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TimeSlot other)) return false;
        return date.equals(other.date) && startTime.equals(other.startTime);
    }

    // creates num from data + start timel equal slots get same hash code
    @Override
    public int hashCode() {
        return Objects.hash(date, startTime);
    }
}