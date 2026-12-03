import java.util.*;
import java.math.*;
public class Trip {
    private final String destination;
    private final int people;
    private final List<DayPlan> days = new ArrayList<>();
    public Trip(String destination, int people, int duration) {
        if (destination.trim().isEmpty() || people < 1 || duration < 1) throw new IllegalArgumentException("Invalid trip");
        this.destination = destination; this.people = people;
        for (int i=0; i<duration; i++) days.add(new DayPlan());
    }
    public String getDestination() { return destination; }
    public int getPeople() { return people; }
    public int getDuration() { return days.size(); }
    public DayPlan day(int number) { return days.get(number-1); }
    public BigDecimal totalCost() {
        BigDecimal total = BigDecimal.ZERO;
        for (DayPlan d : days) total = total.add(d.totalCost(people));
        return total;
    }
    public BigDecimal perPerson() { return totalCost().divide(BigDecimal.valueOf(people), 2, RoundingMode.HALF_UP); }
}
