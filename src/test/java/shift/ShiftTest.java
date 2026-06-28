package shift;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class ShiftTest {

    @Test
    @DisplayName("shift is created successfully when end time is after start time")
    void validShiftIsConstructed() {
        Shift shift = new Shift("Morning",
                LocalTime.parse("07:00"), LocalTime.parse("15:00"));
        assertEquals(LocalTime.parse("07:00"), shift.getStartTime());
        assertEquals(LocalTime.parse("15:00"), shift.getEndTime());
    }

    @Test
    @DisplayName("constructing a shift throws exception when end time is before start time")
    void endTimeBeforeStartTime_throws() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shift("Evening", LocalTime.parse("15:00"),
                        LocalTime.parse("07:00")));
    }

    @Test
    @DisplayName("constructing a shift throws when end time equals start time")
    void endTimeEqualsStartTime_throws() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shift("ZeroLength", LocalTime.parse("09:00"),
                        LocalTime.parse("09:00")));
    }
}