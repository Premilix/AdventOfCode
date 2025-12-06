import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day3 {
    public static void printResult() {
        try (Scanner scanner = new Scanner(new File("resources/input3.txt"))) {
            List<String> lines = new ArrayList<>();
            while (scanner.hasNextLine()) {
                lines.add(scanner.nextLine());
            }

            System.out.println("Part 1: " + totalJoltage(lines));
            System.out.println("Part 2: " + totalJoltageSupercharged(lines));
        } catch (IOException e) {
            System.out.println("File not found!");
        }
    }


    private static int totalJoltage(List<String> lines) {
        int joltage = 0;

        for (String line : lines) {
            joltage += bankJoltage(line);
        }

        return joltage;
    }

    private static int bankJoltage(String line) {
        int firstMaximum = findMaximum(line);
        int firstOccurence = line.indexOf(firstMaximum + "");
        line = line.replaceFirst(firstMaximum + "", "0");

        int maximumBefore = Integer.MIN_VALUE / 10;
        for (int i = 0; i < firstOccurence; i++) {
            char c = line.charAt(i);
            if (c - '0' > maximumBefore) {
                maximumBefore = c - '0';
            }
        }

        int maximumAfter = Integer.MIN_VALUE / 10;
        for (int i = firstOccurence + 1; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c - '0' > maximumAfter) {
                maximumAfter = c - '0';
            }
        }

        int option1 = maximumBefore * 10 + firstMaximum;
        int option2 = firstMaximum * 10 + maximumAfter;

        return Math.max(option1, option2);
    }

    private static long totalJoltageSupercharged(List<String> lines) {
        long joltage = 0;

        for (String line : lines) {
            joltage += bankJoltageSupercharged(line);
        }

        return joltage;
    }

    private static long bankJoltageSupercharged(String line) {
        return findSequence(line);
    }

    private static long findSequence(String line) {
        while (line.length() > 12) {
            boolean changed = false;
            for (int i = 0; i < line.length(); i++) {
                int current = line.charAt(i) - '0';
                int firstBigger = findFirstBigger(line.substring(i), current);
                if (firstBigger != -1) {
                    int firstBiggerIndex = line.indexOf(firstBigger + "", i);
                    if (line.substring(0, i).length() + line.substring(firstBiggerIndex).length() >= 12) {
                        line = line.substring(0, i) + line.substring(firstBiggerIndex);
                        changed = true;
                        i--;
                    }
                }
            }
            if (!changed) break;
        }
        while (line.length() > 12) {
            int minimum = findMinimum(line);
            line = line.replaceFirst(minimum + "", "");
        }

        return Long.parseLong(line);
    }

    private static int findMinimum(String line) {
        int minimum = Integer.MAX_VALUE;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c - '0' < minimum) {
                minimum = c - '0';
            }
        }
        return minimum;
    }

    private static int findFirstBigger(String line, int threshold) {
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c - '0' > threshold) {
                return c - '0';
            }
        }
        return -1;
    }

    private static int findMaximum(String line) {
        int maximum = Integer.MIN_VALUE;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c - '0' > maximum) {
                maximum = c - '0';
            }
        }
        return maximum;
    }
}
