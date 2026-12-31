public class Main {
    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("  7-STEP UP FITNESS TRACKER");
        System.out.println("================================");

        System.out.println("Welcome to Fitness Tracker Coach!");
        System.out.println("Track your daily fitness activities.");

        int steps = 5000;
        int goal = 10000;

        System.out.println("Steps completed: " + steps);
        System.out.println("Daily step goal: " + goal);

        if (steps >= goal) {
            System.out.println("Congratulations! Goal achieved.");
        } else {
            System.out.println("Keep walking! You can do it.");
            System.out.println("Remaining steps: " + (goal - steps));
        }

       
        System.out.println("Feature Branch: Fitness Tracker");
    }
}