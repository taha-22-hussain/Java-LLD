package fan;
import java.util.Scanner;
import java.util.ArrayList;
public class FanDemo {

    public static void main(String[] args) {
        ArrayList<Fan> fanArrayList = new ArrayList<>();
        int i = 1;
        while (i <= 180) {
            Fan f = new Fan();
            fanArrayList.add(f);
            System.out.println("Total fans: " + fanArrayList.size());
            i++;
        }

            Scanner sc = new Scanner(System.in);
            boolean run = true;
            while (run == true) {
                System.out.println("Select the fan");
                int fanSelected = sc.nextInt();
                Fan f1 = fanArrayList.get(fanSelected);


                System.out.println(fanArrayList.size());
                Scanner sc2 = new Scanner(System.in);
                boolean running = true;
                while (running == true) {
                    System.out.println("---Fan Controls---");
                    System.out.println("1. Switch on the fan ");
                    System.out.println("2.Switch off the fan");
                    System.out.println("3. Increase the speed");
                    System.out.println("4. Decrease the speed");
                    System.out.println("5.Boolean update");
                    int choice = sc2.nextInt();
                    switch (choice) {
                        case 1 -> {
                            if (f1.isSwitcheON() == false) {
                                System.out.println("Starting the fan");
                                f1.switchOnTheFan();
                            } else {
                                System.out.println("Fan is already running");
                            }
                        }
                        case 2 -> {
                            f1.switchOfTheFan();
                            System.out.println("Fan is switched");
                        }
                        case 3 -> {
                            f1.increase();
                            System.out.println("Fan speed is: " + f1.getSpeed());
                        }
                        case 4 -> {
                            f1.decrease();
                            System.out.println("Fan speed is: " + f1.getSpeed());
                        }
                        case 5 -> {
                            running = false;
                            System.out.println("Shutting down the application.");
                        }
                    }
                }


        }
    }
}