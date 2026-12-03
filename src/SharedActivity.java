import java.math.BigDecimal;
public class SharedActivity extends Activity {
    public SharedActivity(String name, BigDecimal cost) { super(name, cost); }
    @Override public BigDecimal totalCost(int people) { return getCost(); }
}
