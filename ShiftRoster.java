import java.util.Arrays;
import java.util.List;

public class ShiftRoster {

    public static void resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);
    }

    public static void main(String[] args) {

        String[] roster = {"Morning", "Night", "Evening"};

        resetShiftRoster(roster, "OPEN");

        List<String> list = Arrays.asList(roster);

        System.out.println(list);

        list.set(1, "Morning");

        System.out.println(Arrays.toString(roster));

        try {
            list.add("Night");
        } catch (UnsupportedOperationException e) {
            System.out.println("Add operation not allowed");
        }
    }
}