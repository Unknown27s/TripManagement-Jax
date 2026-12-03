import java.math.BigDecimal;
public class IndividualActivity extends Activity {
    public IndividualActivity(String name, BigDecimal cost) { super(name, cost); }
    @Override public BigDecimal totalCost(int people) { return getCost().multiply(BigDecimal.valueOf(people)); }
}
