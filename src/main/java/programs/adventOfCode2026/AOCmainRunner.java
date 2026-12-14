package programs.adventOfCode2026;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import maincode.Input;

public class AOCmainRunner {

    Input input = new Input();
    String[] whatToRun = new String[] { "", "" };

    String textStartTemplate = "src/main/java/programs/adventOfCode2026/AOC_txt_files/Day";

    // #region private
    public AOCmainRunner() {
    }

    public void runAOC() {
        Boolean loop = true;
        String a;
        System.out.println("Which day do you want? (1-12)");
        whatToRun[0] = String.valueOf(input.getNumber(1, 12));
        while (loop) {
            System.out.println("Do you want the actual, or the test? (a/t)");
            a = input.getModifiedReply();
            if (a.startsWith("a") || a.startsWith("t")) {
                whatToRun[1] = a;
                loop = false;
            } else {
                System.out.println("Sorry, that is not a valid answer.");
            }
        }
        runThatDay();
    }

    // #region private
    public void runThatDay() {
        // FORMAT THE FILES SO THAT THIS READ IT!!!
        textStartTemplate = (textStartTemplate + whatToRun[0] + whatToRun[1] + ".txt");

        File Tfile = new File(textStartTemplate);

        ArrayList<ArrayList<String>> lines = new ArrayList<>() {
        };

        try (Scanner scanner = new Scanner(Tfile)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                String[] parts = line.split("");

                ArrayList<String> lineList = new ArrayList<>(Arrays.asList(parts));
                lines.add(lineList);
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }

        Runnable day = getDay(Integer.parseInt(whatToRun[0]), lines);
        day.run();
    }

    private Runnable getDay(int day, ArrayList<ArrayList<String>> lines) {
        if (day == 1) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day1().run(lines);
        }
        if (day == 2) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day2().run(lines);
        }
        if (day == 3) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day3().run(lines);
        }
        if (day == 4) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day4().run(lines);
        }
        if (day == 5) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day5().run(lines);
        }
        if (day == 6) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day6().run(lines);
        }
        if (day == 7) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day7().run(lines);
        }
        if (day == 8) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day8().run(lines);
        }
        if (day == 9) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day9().run(lines);
        }
        if (day == 10) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day10().run(lines);
        }
        if (day == 11) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day11().run(lines);
        }
        if (day == 12) {
            return () -> new programs.adventOfCode2026.AOC_Programs.Day12().run(lines);
        }
        return null;
    }
}