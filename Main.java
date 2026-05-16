import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {

        ArrayList<Notification> list = new ArrayList<>();

        list.add(new Notification(
                "101",
                "Result",
                "Mid sem marks published",
                LocalDateTime.of(2024, 5, 1, 10, 10)));

        list.add(new Notification(
                "102",
                "Placement",
                "TCS hiring drive",
                LocalDateTime.of(2024, 5, 1, 10, 30)));

        list.add(new Notification(
                "103",
                "Event",
                "Tech fest tomorrow",
                LocalDateTime.of(2024, 5, 1, 9, 45)));

        list.add(new Notification(
                "104",
                "Placement",
                "Infosys virtual interview",
                LocalDateTime.of(2024, 5, 1, 11, 0)));

        list.add(new Notification(
                "105",
                "Result",
                "Project review completed",
                LocalDateTime.of(2024, 5, 1, 10, 50)));

        Collections.sort(list, new Comparator<Notification>() {

            @Override
            public int compare(Notification n1, Notification n2) {

                if (n1.calculatePriority() != n2.calculatePriority()) {

                    return n2.calculatePriority() - n1.calculatePriority();
                }

                return n2.getTime().compareTo(n1.getTime());
            }
        });

        System.out.println("Priority Notifications\n");

        for (Notification n : list) {
            System.out.println(n);
        }
    }
}