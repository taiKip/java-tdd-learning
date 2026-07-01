package shifts.domain;

import java.time.LocalDateTime;

public class Shift {
    private final LocalDateTime shiftStart;
    private final LocalDateTime shiftEnd;

    public Shift(LocalDateTime shiftStart, LocalDateTime shiftEnd) {
        this.shiftStart = shiftStart;
        this.shiftEnd = shiftEnd;
    }
}
