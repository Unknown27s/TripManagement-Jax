import java.util.Scanner;
import java.math.BigDecimal;
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    static String text(String prompt) {
        while (true) { System.out.print(prompt); String s=sc.nextLine().trim(); if (!s.isEmpty()) return s; System.out.println("Enter a value."); }
    }
    static int number(String prompt, int min, int max) {
        while (true) { try { int n=Integer.parseInt(text(prompt)); if(n>=min && n<=max) return n; } catch(NumberFormatException e) {} System.out.println("Enter a number from "+min+" to "+max); }
    }
    static BigDecimal money() {
        while(true) { try { BigDecimal n=new BigDecimal(text("Cost (INR): ")); if(n.signum()>=0 && n.scale()<=2 && n.compareTo(new BigDecimal("1000000000"))<=0) return n; } catch(NumberFormatException e) {} System.out.println("Enter a nonnegative cost with up to two decimal places."); }
    }
    static void display(Trip t) {
        System.out.println("\nTrip: "+t.getDestination()+" | Travellers: "+t.getPeople());
        for(int i=1;i<=t.getDuration();i++) {
            System.out.println("Day "+i);
            for(Activity a:t.day(i).getActivities()) System.out.printf("  %s (%s): INR %.2f%n",a.getName(),a instanceof SharedActivity?"shared":"per person",a.totalCost(t.getPeople()));
            System.out.printf("  Day total: INR %.2f%n",t.day(i).totalCost(t.getPeople()));
        }
        System.out.printf("Total: INR %.2f%nEstimated per person: INR %.2f%n",t.totalCost(),t.perPerson());
    }
    public static void main(String[] args) {
        Trip t=null;
        try {
            while(true) {
                System.out.println("\n1. Create trip (replaces current)\n2. Add activity\n3. View itinerary and budget\n4. Exit");
                int choice=number("Choice: ",1,4);
                if(choice==4) break;
                if(choice==1) t=new Trip(text("Destination: "),number("Travellers: ",1,1000),number("Days: ",1,365));
                else if(t==null) System.out.println("Create a trip first.");
                else if(choice==2) {
                    int day=number("Day: ",1,t.getDuration()); String name=text("Activity: ");
                    int type=number("1. Shared cost  2. Cost per person: ",1,2); BigDecimal cost=money();
                    t.day(day).add(type==1?new SharedActivity(name,cost):new IndividualActivity(name,cost));
                } else display(t);
            }
        } catch(java.util.NoSuchElementException e) { System.out.println("Input ended."); }
    }
}
