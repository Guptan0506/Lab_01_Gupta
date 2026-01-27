import java.util.Scanner;

public class SafeInputObject {
    Scanner pipe;

    public SafeInputObject() { this.pipe = new Scanner(System.in); }

    public SafeInputObject(Scanner in) { this.pipe = in; }

    public int getRangedInt(String prompt, int low, int high)
    {
        boolean done = false;
        int retValue = 0;
        String trash = "";

        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retValue = pipe.nextInt();
                pipe.nextLine(); // clear the buffer
                if (retValue >= low && retValue <= high) {
                    done = true;
                } else {
                    System.out.println("\n" + retValue + " is not in range [" + low + " - " + high + "] Try again!");
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("\n" + trash + " is not an integer! Try again!");
            }
        } while (!done);

        return retValue;
    }

    public int getInt(String prompt)
    {
        boolean done = false;
        int retValue = 0;
        String trash = "";

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retValue = pipe.nextInt();
                pipe.nextLine(); // clear the buffer
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("\n" + trash + " is not an integer! Try again!");
            }
        } while (!done);

        return retValue;
    }

    public double getRangedDouble(String prompt, double low, double high)
    {
        boolean done = false;
        double retValue = 0;
        String trash = "";

        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retValue = pipe.nextDouble();
                pipe.nextLine(); // clear the buffer
                if (retValue >= low && retValue <= high) {
                    done = true;
                } else {
                    System.out.println("\n" + retValue + " is not in range [" + low + " - " + high + "] Try again!");
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("\n" + trash + " is not a double! Try again!");
            }
        } while (!done);

        return retValue;
    }

    public double getDouble(String prompt)
    {
        boolean done = false;
        double retValue = 0;
        String trash = "";

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retValue = pipe.nextDouble();
                pipe.nextLine(); // clear the buffer
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("\n" + trash + " is not a double! Try again!");
            }
        } while (!done);

        return retValue;
    }

    public boolean getYNConfirm(String prompt)
    {
        boolean retValue = false;
        boolean done = false;
        String response = "";

        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();
            if (response.equalsIgnoreCase("Y")) {
                retValue = true;
                done = true;
            } else if (response.equalsIgnoreCase("N")) {
                retValue = false;
                done = true;
            } else {
                System.out.println("\nYou must enter Y or N! Try again!");
            }
        } while (!done);

        return retValue;
    }

    public String getNonZeroLenString(String prompt)
    {
        String retValue = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            retValue = pipe.nextLine();
            if (retValue.length() > 0) {
                done = true;
            } else {
                System.out.println("\nYou must enter a non-empty string! Try again!");
            }
        } while (!done);

        return retValue;
    }

    public String getRegExString(String prompt, String regEx)
    {
        String retValue = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            retValue = pipe.nextLine();
            if (retValue.matches(regEx)) {
                done = true;
            } else {
                System.out.println("\n" + retValue + " does not match the required format! Try again!");
            }
        } while (!done);

        return retValue;
    }
}
