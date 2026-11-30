package it.uniroma3.siw.model;
import java.time.LocalDateTime;

public interface TimeSlot {
    LocalDateTime getStartTime();   // chi firma deve saper dire quando inizia
    LocalDateTime getEndTime();     // ...e quando finisce

    // controllo già pronto per tutti quelli che firmano il contratto
    default boolean overlaps(TimeSlot other) {
        return this.getStartTime().isBefore(other.getEndTime())
                && other.getStartTime().isBefore(this.getEndTime());
    }

}
