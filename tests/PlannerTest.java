import java.math.BigDecimal;
public class PlannerTest {
    static void check(boolean condition) { if(!condition) throw new AssertionError(); }
    public static void main(String[] args) {
        Trip t=new Trip("Ooty",4,2);
        check(t.totalCost().signum()==0);
        t.day(1).add(new SharedActivity("Taxi",new BigDecimal("2000")));
        t.day(2).add(new IndividualActivity("Entry",new BigDecimal("150")));
        check(t.totalCost().compareTo(new BigDecimal("2600"))==0);
        check(t.perPerson().equals(new BigDecimal("650.00")));
        Trip r=new Trip("Test",3,1); r.day(1).add(new SharedActivity("Taxi",BigDecimal.ONE));
        check(r.perPerson().equals(new BigDecimal("0.33")));
        try { new Trip("Test",0,1); throw new AssertionError(); } catch(IllegalArgumentException expected) {}
        try { new SharedActivity("Test",new BigDecimal("-1")); throw new AssertionError(); } catch(IllegalArgumentException expected) {}
        System.out.println("All 6 checks passed.");
    }
}
