package shift;

import java.time.LocalTime;

public class Shift {
    private final String shiftName;
    private final LocalTime startTime;
    private final LocalTime endTime;

    public Shift(String shiftName, LocalTime startTime, LocalTime endTime) {
        isValidTime(startTime, endTime);
        this.shiftName = shiftName;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    private void isValidTime(LocalTime startTime, LocalTime endTime) {
        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException(
                    "End time (" + endTime + ") must be after start time (" + startTime + ")"
            );
        }
    }

    public String getShiftName() {
        return shiftName;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }
}
