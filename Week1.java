import java.util.Scanner;

/**
 * Week1 - sub-menu for Week 1 (Lecture 1: Complex Numbers).
 * This class only handles the MENU and the INPUT.
 * All calculations (and the step-by-step working) live in ComplexNumbers.java.
 */
public class Week1 {

    /** Called from the main menu. Pass in the SAME Scanner the main menu uses. */
    public static void run(Scanner sc) {
        int choice;

        do {
            printMenu();
            choice = readInt(sc);
            System.out.println();

            switch (choice) {
                case 1:  addSubtractOption(sc);   break;
                case 2:  scalarOption(sc);        break;
                case 3:  multiplyOption(sc);      break;
                case 4:  conjugateOption(sc);     break;
                case 5:  divideOption(sc);        break;
                case 6:  plotOption(sc);          break;
                case 7:  modulusOption(sc);       break;
                case 8:  argumentOption(sc);      break;
                case 9:  toPolarOption(sc);       break;
                case 10: toCartesianOption(sc);   break;
                case 11: discRegionOption(sc);    break;
                case 12: halfPlaneOption(sc);     break;
                case 13: ringRegionOption(sc);    break;
                case 0:
                    System.out.println("Returning to the main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Enter a number from 0 to 13.");
            }
        } while (choice != 0);
    }

    // ---------------------------------------------------------------
    //  Menu
    // ---------------------------------------------------------------
    private static void printMenu() {
        System.out.println("\n=========================================");
        System.out.println("   WEEK 1 - COMPLEX NUMBERS");
        System.out.println("=========================================");
        System.out.println("  1.  Addition / Subtraction");
        System.out.println("  2.  Scalar Multiplication");
        System.out.println("  3.  Multiplication");
        System.out.println("  4.  Conjugate");
        System.out.println("  5.  Division (Rationalization)");
        System.out.println("  6.  Plot on the Argand Plane");
        System.out.println("  7.  Modulus |z|");
        System.out.println("  8.  Argument Arg(z)");
        System.out.println("  9.  Cartesian -> Polar form");
        System.out.println(" 10.  Polar -> Cartesian form");
        System.out.println(" 11.  Regions: circles / discs  |z - z0|");
        System.out.println(" 12.  Regions: half-planes  Re(z), Im(z)");
        System.out.println(" 13.  Regions: rings  a < |z - z0| < b");
        System.out.println("  0.  Back to main menu");
        System.out.println("=========================================");
        System.out.print("Enter your choice: ");
    }

    // ---------------------------------------------------------------
    //  One method per menu option: read inputs -> call ComplexNumbers
    // ---------------------------------------------------------------
    private static void addSubtractOption(Scanner sc) {
        double[] z1 = readComplex(sc, "z1");
        double[] z2 = readComplex(sc, "z2");
        System.out.print("Operation  (1 = add, 2 = subtract): ");
        int op = readInt(sc);
        if (op != 1 && op != 2) {
            System.out.println("Invalid operation.");
            return;
        }
        System.out.println();
        ComplexNumbers.addSubtract(z1[0], z1[1], z2[0], z2[1], op == 1);
    }

    private static void scalarOption(Scanner sc) {
        double c = readDouble(sc, "Enter the real scalar c: ");
        double[] z = readComplex(sc, "z");
        System.out.println();
        ComplexNumbers.scalarMultiply(c, z[0], z[1]);
    }

    private static void multiplyOption(Scanner sc) {
        double[] z1 = readComplex(sc, "z1");
        double[] z2 = readComplex(sc, "z2");
        System.out.println();
        ComplexNumbers.multiply(z1[0], z1[1], z2[0], z2[1]);
    }

    private static void conjugateOption(Scanner sc) {
        double[] z = readComplex(sc, "z");
        System.out.println();
        ComplexNumbers.conjugate(z[0], z[1]);
    }

    private static void divideOption(Scanner sc) {
        System.out.println("Calculating z1 / z2");
        double[] z1 = readComplex(sc, "z1 (numerator)");
        double[] z2 = readComplex(sc, "z2 (denominator)");
        System.out.println();
        ComplexNumbers.divide(z1[0], z1[1], z2[0], z2[1]);
    }

    private static void plotOption(Scanner sc) {
        System.out.print("How many complex numbers do you want to plot (1-9)? ");
        int n = readInt(sc);
        if (n < 1 || n > 9) {
            System.out.println("Please choose between 1 and 9.");
            return;
        }
        double[][] pts = new double[n][];
        for (int k = 0; k < n; k++) {
            pts[k] = readComplex(sc, "number " + (k + 1));
        }
        System.out.println();
        ComplexNumbers.plotPoints(pts);
    }

    private static void modulusOption(Scanner sc) {
        double[] z = readComplex(sc, "z");
        System.out.println();
        ComplexNumbers.modulus(z[0], z[1]);
    }

    private static void argumentOption(Scanner sc) {
        double[] z = readComplex(sc, "z");
        System.out.println();
        ComplexNumbers.argument(z[0], z[1]);
    }

    private static void toPolarOption(Scanner sc) {
        double[] z = readComplex(sc, "z");
        System.out.println();
        ComplexNumbers.cartesianToPolar(z[0], z[1]);
    }

    private static void toCartesianOption(Scanner sc) {
        System.out.println("Enter z = r cis(theta)");
        double r = readDouble(sc, "  Modulus r (>= 0): ");
        double theta = readDouble(sc, "  Angle theta in DEGREES: ");
        System.out.println();
        ComplexNumbers.polarToCartesian(r, theta);
    }

    private static void discRegionOption(Scanner sc) {
        System.out.println("Region of the form  |z - z0|  (<, <=, >, >=)  r");
        System.out.println("Tip: |z - 1 + 3i| means |z - (1 - 3i)|, so z0 = 1 - 3i.");
        double[] z0 = readComplex(sc, "the centre z0");
        double r = readPositive(sc, "Enter the radius r (> 0): ");
        String op = readOperator(sc);
        if (op == null) return;
        System.out.println();
        ComplexNumbers.regionDisc(z0[0], z0[1], r, op);
    }

    private static void halfPlaneOption(Scanner sc) {
        System.out.print("Which part?  (1 = Re(z),  2 = Im(z)): ");
        int which = readInt(sc);
        if (which != 1 && which != 2) {
            System.out.println("Invalid choice.");
            return;
        }
        double c = readDouble(sc, "Enter the number c: ");
        String op = readOperator(sc);
        if (op == null) return;
        System.out.println();
        ComplexNumbers.regionHalfPlane(which == 1, c, op);
    }

    private static void ringRegionOption(Scanner sc) {
        System.out.println("Region of the form  r1 < |z - z0| < r2");
        double[] z0 = readComplex(sc, "the centre z0");
        double r1 = readPositive(sc, "Enter the INNER radius r1 (> 0): ");
        double r2 = readPositive(sc, "Enter the OUTER radius r2 (> r1): ");
        if (r2 <= r1) {
            System.out.println("The outer radius must be bigger than the inner radius.");
            return;
        }
        boolean incInner = readYesNo(sc, "Is the inner circle included (<=)?  (y/n): ");
        boolean incOuter = readYesNo(sc, "Is the outer circle included (<=)?  (y/n): ");
        System.out.println();
        ComplexNumbers.regionRing(z0[0], z0[1], r1, r2, incInner, incOuter);
    }

    // ---------------------------------------------------------------
    //  Input helpers (every read uses the shared Scanner)
    // ---------------------------------------------------------------

    /** Reads x and y for z = x + iy. Returns {x, y}. */
    private static double[] readComplex(Scanner sc, String name) {
        System.out.println("Enter " + name + " = x + iy");
        double x = readDouble(sc, "  Real part x      : ");
        double y = readDouble(sc, "  Imaginary part y : ");
        return new double[]{x, y};
    }

    /** Keeps asking until a valid number is typed. Accepts 3, -2.5, 1/2 and sqrt(3). */
    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.next().trim().toLowerCase();
            try {
                double v = parseNumber(s);
                if (Double.isNaN(v) || Double.isInfinite(v)) throw new NumberFormatException();
                return v;
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number (e.g. 3, -2.5, 1/2 or sqrt(3)).");
            }
        }
    }

    /** Turns text such as "-2.5", "1/2", "sqrt(3)", "-sqrt(3)" or "sqrt(3)/2" into a number. */
    private static double parseNumber(String s) {
        if (s.contains("/")) {
            String[] p = s.split("/");
            if (p.length != 2) throw new NumberFormatException();
            return parseNumber(p[0]) / parseNumber(p[1]);
        }
        boolean neg = s.startsWith("-");
        String t = neg ? s.substring(1) : s;
        double v;
        if (t.startsWith("sqrt(") && t.endsWith(")")) {
            v = Math.sqrt(Double.parseDouble(t.substring(5, t.length() - 1)));
        } else {
            v = Double.parseDouble(t);
        }
        return neg ? -v : v;
    }

    private static double readPositive(Scanner sc, String prompt) {
        while (true) {
            double v = readDouble(sc, prompt);
            if (v > 0) return v;
            System.out.println("  The value must be greater than 0.");
        }
    }

    /** Returns -1 when the input is not a whole number. */
    private static int readInt(Scanner sc) {
        String s = sc.next().trim();
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static boolean readYesNo(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.next().trim().toLowerCase();
            if (s.equals("y") || s.equals("yes")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("  Please type y or n.");
        }
    }

    /** Returns "<", "<=", ">" or ">=" (null if the choice is invalid). */
    private static String readOperator(Scanner sc) {
        System.out.println("Choose the inequality:  1 = <    2 = <=    3 = >    4 = >=");
        System.out.print("Enter 1-4: ");
        switch (readInt(sc)) {
            case 1:  return "<";
            case 2:  return "<=";
            case 3:  return ">";
            case 4:  return ">=";
            default:
                System.out.println("Invalid choice.");
                return null;
        }
    }
}