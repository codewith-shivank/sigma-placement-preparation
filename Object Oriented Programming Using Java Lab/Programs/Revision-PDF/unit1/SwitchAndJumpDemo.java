package unit1;
public class SwitchAndJumpDemo {
    public static void main(String[] args) {
        int[] choices = {1, -1, 2, 0, 3};
        for (int choice : choices) {
            if (choice == 0) break;      // Exit the menu loop.
            if (choice < 0) continue;    // Skip this input, not the whole loop.
            switch (choice) {
                case 1:
                    System.out.println("Add");
                    break;               // Exit only the switch.
                case 2:
                    System.out.println("View");
                    break;
                default:
                    System.out.println("Unknown choice");
            }
        }
    }
}
