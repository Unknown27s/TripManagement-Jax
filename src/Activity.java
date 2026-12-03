import java.math.BigDecimal;
public abstract class Activity {
    private final String name;
    private final BigDecimal cost;
    protected Activity(String name, BigDecimal cost) {
        if (name.trim().isEmpty() || cost.signum() < 0) throw new IllegalArgumentException("Invalid activity");
        this.name = name; this.cost = cost;
    }
    public String getName() { return name; }
    public BigDecimal getCost() { return cost; }
    public abstract BigDecimal totalCost(int people);
}
