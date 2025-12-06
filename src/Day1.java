import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day1 {
    public static void printResult() {
        try (Scanner scanner = new Scanner(new File("resources/input1.txt"))) {
            List<String> lines = new ArrayList<>();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lines.add(line);
            }

            System.out.println(result(lines));
        } catch (IOException e) {
            System.out.println("File not found.");
        }
    }

    public static int result(List<String> lines) {
        int start = 50;
        int count = 0;
        for (String line : lines) {
            int[] extra = new int[1];
            start = modify(start, line, extra);
            // System.out.println(start);
            // try {
            //   Thread.sleep(1000);
            // } catch (InterruptedException e) {
            //   System.out.println("Interrupted");
            // }
            count += extra[0];
        }
        return count;
    }

    public static int modify(int start, String line, int[] extra) {
        String direction = line.substring(0, 1);
        try {
            int change = Integer.parseInt(line.substring(1));
            if (direction.equals("R")) {
                int added = 0;
                while (added < change) {
                    start += 1;
                    if (start == 100) {
                        start = 0;
                        extra[0] += 1;
                    }
                    added += 1;
                }
            } else if (direction.equals("L")) {
                int taken = 0;
                while (taken < change) {
                    if (start == 0) {
                        start = 100;
                    }
                    start -= 1;
                    if (start == 0) {
                        extra[0] += 1;
                    }
                    taken += 1;
                }
            } else {
                System.out.println("Not a direction");
            }
        } catch (NumberFormatException e) {
            System.out.println("Not a number");
        }
        return start;
    }
}
