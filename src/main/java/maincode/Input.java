package maincode;

import java.util.ArrayList;
import java.util.Scanner;

public class Input {

    public Input() {
    }

    /**
     * removes all spaces from a string
     * 
     * @return the spaceless string
     */
    private String removeSpaces(String input) {
        String[] split = input.split(" ");
        return String.join("", split);
    }

    /**
     * @return whatever the user types in to the terminal
     */
    public String getRawInput() {
        Scanner scanner = new Scanner(System.in);
        while (!scanner.hasNextLine()) {
        }
        String input = scanner.nextLine();
        // scanner.close(); this shut the scanner down for the rest of the program,
        // which is bad if the user types an unusable input
        return input;
    }

    /**
     * gets the reply someone gave to a question you asked in a terminal
     * 
     * @return the reply in a string, with no spaces and all lower case
     */
    public String getModifiedReply() {
        String in = getRawInput();
        in = removeSpaces(in);
        in = in.toLowerCase();
        return in;
    }

    /**
     * gets either a yes or a no answer, or a null is neither
     * 
     * @return "y", "n", or null.
     *         Will return "y" or "n" even if the input onlly starts with y or n
     */
    public String getYesNo() {
        return getAllowed(new String[] { "y", "n" });
    }

    /**
     * @param allowed a string of all the options that are allowed, as one character
     *                for each option
     * @return the input if it as one of the allowed options
     */
    public String getAllowed(String[] allowed) {
        boolean isDone = false;
        while (!isDone) {
            String input = getRawInput();
            input = input.toLowerCase();
            input = removeSpaces(input);
            for (int i = 0; i < allowed.length - 1; i++) {
                String s = allowed[i];
                s = s.toLowerCase();
                s = removeSpaces(s);
                allowed[i] = s;
            }
            for (String option : allowed) {
                if (input.equals(option)) {
                    return option;
                }
            }
            System.out.println("This is not an option. please try again.");
        }
        return null;
    }

    /**
     * gets a whole number, and wont accept anything else as an answer
     * 
     * @param s-f the start and finish of the range of acceptable numbers; both
     *            start and finish included
     */
    public int getNumber(int s, int f) {
        ArrayList<String> o = makeStartAndEndIntoRange(s, f);
        String[] p = o.toArray(new String[0]);
        return Integer.parseInt(getAllowed(p));
    }

    private ArrayList<String> makeStartAndEndIntoRange(int s, int f) {
        ArrayList<String> output = new ArrayList<>();

        if (s == f) {
            output.add(s + "");
            return output;
        }

        Boolean done = false;
        int i = 0;

        while (!done) {
            output.add(s + i + "");
            if ((s + i) == f) {
                done = true;
            }
            i += 1;
        }
        return output;
    }
}