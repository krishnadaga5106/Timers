import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final ArrayList<Timer> timers = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        String input = "";

        while(!input.equalsIgnoreCase("exit") && !input.equalsIgnoreCase("e")) {
            printMenu();
            input = sc.nextLine();
            switch(input) {
                case "1":
                    printTimers();
                    break;
                case "2":
                    addTimer();
                    break;
                case "3":
                     removeTimer();
                    break;
                case "4":
                     renameTimer();
                    break;
                case "5":
                     pauseTimer();
                    break;
                case "6":
                     resumeTimer();
                    break;
                case "7":
                    System.out.println("Exiting...");
                    input = "exit";
                    break;
            }
        }
    }

    private static void resumeTimer() {
        space();
        System.out.print("Please enter the name of the timer to resume: ");
        String name = sc.nextLine();
        space();
        for (Timer timer : timers) {
            if (timer.getName().equals(name)) {
                timer.resume();
                System.out.println("Timer \"" + name + "\" resumed!");
                clear();
                return;
            }
        }
        System.out.println("Timer \"" + name + "\" not found!");
        clear();
    }

    private static void pauseTimer() {
        space();
        System.out.print("Please enter the name of the timer to pause: ");
        String name = sc.nextLine();

        space();
        for (Timer timer : timers) {
            if (timer.getName().equals(name)) {
                timer.pause();
                System.out.println("Timer \"" + name + "\" paused!");
                clear();
                return;
            }
        }
        System.out.println("Timer \"" + name + "\" not found!");
        clear();
    }

    private static void renameTimer() {
        space();
        System.out.print("Please enter the name of the timer to rename: ");
        String name = sc.nextLine();
        System.out.print("Please enter the new name: ");
        String newName = sc.nextLine();

        space();
        for (Timer timer : timers) {
            if (timer.getName().equals(name)) {
                timer.rename(newName);
                System.out.println("Timer \"" + name + "\" renamed to \"" + newName + "\"!");
                clear();
                return;
            }
        }
        System.out.println("Timer \"" + name + "\" not found!");
        clear();
    }

    private static void removeTimer() {
        space();
        System.out.print("Please enter the name of the timer to remove: ");
        String name = sc.nextLine();
        for (Timer timer : timers) {
            if (timer.getName().equals(name)) {
                timers.remove(timer);
                space();
                System.out.println("Timer \"" + name + "\" removed!");
                return;
            }
        }
        space();
        System.out.println("Timer \"" + name + "\" not found!");
        clear();
    }

    static void printMenu() {
        System.out.println("=== Timer Menu ===");
        System.out.println("1. Print Timers");
        System.out.println("2. Add Timer");
        System.out.println("3. Remove Timer");
        System.out.println("4. Rename Timer");
        System.out.println("5. Pause Timer");
        System.out.println("6. Resume Timer");
        System.out.println("7. Exit");
        System.out.print("Please enter your choice: ");
    }

    static void printTimers() {
        space();
        for (Timer timer : timers) {
            System.out.println(timer);
        }
        clear();
    }

    static void addTimer() {
        space();
        System.out.print("Please enter a name for the new timer: ");
        String name = sc.nextLine();

        Timer timer = new Timer(name);
        timers.add(timer);
        timer.start();

        space();
        System.out.println("Timer \"" + name + "\" added!");
        clear();
    }

    static void space(){
        System.out.println("\n");
    }

    static void clear(){
        System.out.println("\n\n");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
//            e.printStackTrace();
        }
    }
}
