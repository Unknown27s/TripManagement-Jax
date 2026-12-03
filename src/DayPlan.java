import java.util.*;
import java.math.BigDecimal;
public class DayPlan {
    private final List<Activity> activities = new ArrayList<>();
    public void add(Activity a) { activities.add(a); }
    public List<Activity> getActivities() { return Collections.unmodifiableList(activities); }
    public BigDecimal totalCost(int people) {
        BigDecimal total = BigDecimal.ZERO;
        for (Activity a : activities) total = total.add(a.totalCost(people));
        return total;
    }
}
