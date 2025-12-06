import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day2 {
    public static void printResult() {
        String line = "";
        try (Scanner scanner = new Scanner(new File("resources/input2.txt"))) {
            if (scanner.hasNextLine()) {
                line = scanner.nextLine();
            }
        } catch (Exception e) {
            System.out.println("File not found!");
            return;
        }

        System.out.println(result(line));
    }

    public static long result(String line) {
        List<String> ids = new ArrayList<>();

        String[] parts = line.split(",");

        for (String part : parts) {
            String[] bounds = part.split("-");
            long min = Long.parseLong(bounds[0]);
            long max = Long.parseLong(bounds[1]);

            ids.addAll(getIds(min, max));
        }
        // System.out.println("Ids" + ids);
        long count = 0;
        for (String id : ids) {
            count += Long.parseLong(id);
        }
        return count;
    }

    public static List<String> getIds(long min, long max) {
        List<String> ids = new ArrayList<>();

        for (long i = min; i <= max; i++) {
            String id = String.valueOf(i);
            int length = id.length();
            for (int j = 2; j <= length; j++) {
                if (length % j == 0) {
                    String firstPattern = id.substring(0, length / j);
                    StringBuilder expected = new StringBuilder();
                    expected.append(firstPattern.repeat(Math.max(0, j)));
                    if (id.contentEquals(expected)) {
                        ids.add(id);
                        break;
                    }
                }
            }
        }
        return ids;
    }
}
