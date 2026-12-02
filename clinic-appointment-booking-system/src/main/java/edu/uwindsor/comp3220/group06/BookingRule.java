package edu.uwindsor.comp3220.group06;
import java.time.LocalDateTime;
import java.time.DayOfWeek;

// interface for making sure time slots are valid
interface BookingRule {
    void check(TimeSlot slot);
}

// class for enforcing weekday bookings
class WeekdayRule implements BookingRule {
    @Override
    public void check(TimeSlot slot) {
        DayOfWeek day = slot.getDate().getDayOfWeek();
        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            throw new IllegalArgumentException("Invalid: weekend booking");
        }
    }
}

// class for enforcing future bookings (aka can't book an appointment for date
//  that already passed)
class FutureSlotRule implements BookingRule {
    @Override
    public void check(TimeSlot slot) {
        LocalDateTime start = LocalDateTime.of(slot.getDate(), slot.getStartTime());
        if (!start.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Invalid: please pick a future date and time");
        }
    }
}
