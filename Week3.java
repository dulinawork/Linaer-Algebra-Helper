import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Week3 {

    private static Scanner sc = new Scanner(System.in);

    private static final String BOLD = "\u001B[1m";   // use to make the following text bold
    private static final String RESET = "\u001B[0m"; // use to reset the text style to normal in terminal

    public static void run() {
        int choice;

        do {
            printMenu();
            choice = readInt();
            System.out.println();

            switch (choice) {
                case 1:
                    vectorBetweenTwoPoints();
                    break;
                case 2:
                    addOrSubtractVectors();
                    break;
                case 3:
                    scalarMultiplication();
                    break;
                case 4:
                    lengthAndUnitVector();
                    break;
                case 5:
                    ijkNotation();
                    break;
                case 6:
                    dotProductComponents();
                    break;
                case 7:
                    dotProductWithAngle();
                    break;
                case 8:
                    angleBetweenVectors();
                    break;
                case 9:
                    orthogonalOrParallel();
                    break;
                case 10:
                    projections();
                    break;
                case 11:
                    directionCosines();
                    break;
                case 12:
                    workDone();
                    break;

                case 0:
                    System.out.println("Returning to the main menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number from 0 to 12.");
            }

        } while (choice != 0);
    }

    // ---------------------------------------------------------------
    // Menu
    // ---------------------------------------------------------------
    private static void printMenu() {
        System.out.println("\n================================================");
        System.out.println("   WEEK 3 - Vectors (2D and 3D)");
        System.out.println("================================================");
        System.out.println("  1.  Vector Between Two Points (AB)");
        System.out.println("  2.  Vector Addition / Subtraction");
        System.out.println("  3.  Scalar Multiplication");
        System.out.println("  4.  Length of a Vector and Unit Vector");
        System.out.println("  5.  Write a Vector Using i, j, k");
        System.out.println("  6.  Dot Product (from components)");
        System.out.println("  7.  Dot Product (from lengths and angle)");
        System.out.println("  8.  Angle Between Two Vectors");
        System.out.println("  9.  Orthogonal or Parallel Test");
        System.out.println(" 10.  Scalar and Vector Projection");
        System.out.println(" 11.  Direction Cosines and Direction Angles");
        System.out.println(" 12.  Work Done by a Force");
        System.out.println("  0.  Return to Main Menu");
        System.out.println("================================================");
        System.out.print("Enter your choice: ");
    }

    // ---------------------------------------------------------------
    // 1. Vector between two points
    // ---------------------------------------------------------------
    private static void vectorBetweenTwoPoints() {
        int n = readDimension();
        Vector pointA = readVector("point A", n);
        Vector pointB = readVector("point B", n);

        System.out.println();
        title("VECTOR FROM A" + pointText(pointA) + " TO B" + pointText(pointB));
        System.out.println("Rule: AB = B - A   (terminal point minus initial point)");

        step("Step 1: Subtract the coordinates of A from the coordinates of B");
        Vector ab = new Vector(n);
        for (int i = 0; i < n; i++) {
            ab.setComponent(i, pointB.getComponent(i) - pointA.getComponent(i));
        }
        System.out.println("   AB = " + minusText(pointB, pointA) + " = " + vecText(ab));

        step("Step 2: The vector going the other way is the negative");
        Vector ba = new Vector(n);
        for (int i = 0; i < n; i++) {
            ba.setComponent(i, -ab.getComponent(i));
        }
        System.out.println("   BA = -AB = " + vecText(ba));

        answer("AB = " + vecText(ab) + "    (the same vector drawn from the origin ends at the point " + pointText(ab) + ")");
    }

    // ---------------------------------------------------------------
    // 2. Addition / subtraction
    // ---------------------------------------------------------------
    private static void addOrSubtractVectors() {
        int n = readDimension();
        Vector a = readVector("a", n);
        Vector b = readVector("b", n);
        System.out.print("Operation  (1 = a + b, 2 = a - b): ");
        int op = readInt();
        if (op != 1 && op != 2) {
            System.out.println("Invalid operation.");
            return;
        }
        String sign = (op == 1) ? "+" : "-";

        System.out.println();
        title("a " + sign + " b   with  a = " + vecText(a) + ",  b = " + vecText(b));
        System.out.println("Rule: add (or subtract) the matching components.");

        step("Step 1: Work component by component");
        Vector result = new Vector(n);
        StringBuilder working = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int x = a.getComponent(i);
            int y = b.getComponent(i);
            result.setComponent(i, (op == 1) ? x + y : x - y);
            if (i > 0) {
                working.append(", ");
            }
            working.append(x).append(" ").append(sign).append(" ").append(p(y));
        }
        System.out.println("   a " + sign + " b = [" + working + "]");

        step("Step 2: Simplify");
        System.out.println("   a " + sign + " b = " + vecText(result));

        answer(vecText(result));
    }

    // ---------------------------------------------------------------
    // 3. Scalar multiplication
    // ---------------------------------------------------------------
    private static void scalarMultiplication() {
        int n = readDimension();
        System.out.print("Enter the scalar c (it can be a decimal or a fraction like -1/2): ");
        double c = readDouble();
        Vector a = readVector("a", n);

        System.out.println();
        title("SCALAR MULTIPLICATION:  " + fmt(c) + " x " + vecText(a));
        System.out.println("Rule: c a = [c a1, c a2, ...]   (multiply every component by c)");

        step("Step 1: Multiply each component by c");
        // c can be a fraction, so the answer is stored in a double array (a Vector only holds whole numbers)
        double[] result = new double[n];
        StringBuilder working = new StringBuilder();
        for (int i = 0; i < n; i++) {
            result[i] = c * a.getComponent(i);
            if (i > 0) {
                working.append(", ");
            }
            working.append(p(c)).append("(").append(a.getComponent(i)).append(")");
        }
        System.out.println("   c a = [" + working + "] = " + vecText(result));

        step("Step 2: Check the length rule  ||c a|| = |c| ||a||");
        double lengthA = a.length();
        System.out.println("   |c| x ||a|| = " + fmt(Math.abs(c)) + " x " + fmt(lengthA) + " = " + fmt(Math.abs(c) * lengthA));
        System.out.println("   ||c a||     = " + fmt(lengthOf(result)));
        if (c > 0) {
            System.out.println("   c > 0, so c a points in the SAME direction as a.");
        } else if (c < 0) {
            System.out.println("   c < 0, so c a points in the OPPOSITE direction to a.");
        } else {
            System.out.println("   c = 0, so the answer is the zero vector.");
        }

        answer(vecText(result));
    }

    // ---------------------------------------------------------------
    // 4. Length and unit vector
    // ---------------------------------------------------------------
    private static void lengthAndUnitVector() {
        int n = readDimension();
        Vector a = readVector("a", n);

        System.out.println();
        title("LENGTH AND UNIT VECTOR of a = " + vecText(a));

        step("Step 1: Length (norm)   ||a|| = sqrt(a1^2 + a2^2 + ...)");
        double len = lengthSteps("a", a);

        step("Step 2: Unit vector   a-hat = a / ||a||");
        if (isZero(len)) {
            System.out.println("   a is the zero vector, so it has no direction and no unit vector.");
            answer("||a|| = 0 (no unit vector)");
            return;
        }
        // the unit vector has decimal components, so it is stored in a double array
        double[] unit = new double[n];
        StringBuilder working = new StringBuilder();
        for (int i = 0; i < n; i++) {
            unit[i] = a.getComponent(i) / len;
            if (i > 0) {
                working.append(", ");
            }
            working.append(a.getComponent(i)).append("/").append(fmt(len));
        }
        System.out.println("   a-hat = [" + working + "] = " + vecText(unit));

        step("Step 3: Check that its length is 1");
        System.out.println("   ||a-hat|| = " + fmt(lengthOf(unit)));

        answer("||a|| = " + fmt(len) + "     unit vector = " + vecText(unit));
    }

    // ---------------------------------------------------------------
    // 5. i, j, k notation
    // ---------------------------------------------------------------
    private static void ijkNotation() {
        int n = readDimension();
        Vector a = readVector("a", n);

        System.out.println();
        title("i, j, k NOTATION");
        System.out.println("Rule: i = [1, 0, 0], j = [0, 1, 0], k = [0, 0, 1]   so   [a1, a2, a3] = a1 i + a2 j + a3 k");

        step("Step 1: Put each component in front of its unit vector");
        String[] names = {"i", "j", "k"};
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int value = a.getComponent(i);
            if (value == 0) {
                continue;
            }
            String coefficient = (Math.abs(value) == 1) ? "" : String.valueOf(Math.abs(value));
            if (text.length() == 0) {
                text.append(value < 0 ? "-" : "");
            } else {
                text.append(value < 0 ? " - " : " + ");
            }
            text.append(coefficient).append(names[i]);
        }
        if (text.length() == 0) {
            text.append("0");
        }
        System.out.println("   " + vecText(a) + " = " + text);

        answer(vecText(a) + " = " + text);
    }

    // ---------------------------------------------------------------
    // 6. Dot product from components
    // ---------------------------------------------------------------
    private static void dotProductComponents() {
        int n = readDimension();
        Vector a = readVector("a", n);
        Vector b = readVector("b", n);

        System.out.println();
        title("DOT PRODUCT:  " + vecText(a) + " . " + vecText(b));
        System.out.println("Rule: a.b = a1 b1 + a2 b2 + a3 b3   (the answer is a SCALAR, not a vector)");

        step("Step 1: Multiply matching components and add");
        double dot = dotSteps(a, b);

        answer("a.b = " + fmt(dot));
    }

    // ---------------------------------------------------------------
    // 7. Dot product from lengths and angle
    // ---------------------------------------------------------------
    private static void dotProductWithAngle() {
        System.out.print("Enter ||a||: ");
        double lengthA = readDouble();
        System.out.print("Enter ||b||: ");
        double lengthB = readDouble();
        System.out.print("Enter the angle between a and b in degrees (0 to 180): ");
        double angle = readDouble();
        if (lengthA < 0 || lengthB < 0 || angle < 0 || angle > 180) {
            System.out.println("Lengths must be >= 0 and the angle must be between 0 and 180 degrees.");
            return;
        }

        System.out.println();
        title("DOT PRODUCT FROM LENGTHS AND ANGLE");
        System.out.println("Rule: a.b = ||a|| ||b|| cos(theta)");

        step("Step 1: Find cos(theta)");
        double cosine = Math.cos(Math.toRadians(angle));
        System.out.println("   cos(" + fmt(angle) + " deg) = " + fmt(cosine));

        step("Step 2: Multiply");
        double dot = lengthA * lengthB * cosine;
        System.out.println("   a.b = " + fmt(lengthA) + " x " + fmt(lengthB) + " x " + p(cosine) + " = " + fmt(dot));

        step("Step 3: Meaning of the sign");
        if (isZero(dot)) {
            System.out.println("   a.b = 0, so the vectors are orthogonal (perpendicular).");
        } else if (dot > 0) {
            System.out.println("   a.b > 0, so the angle between the vectors is acute (less than 90 deg).");
        } else {
            System.out.println("   a.b < 0, so the angle between the vectors is obtuse (more than 90 deg).");
        }

        answer("a.b = " + fmt(dot));
    }

    // ---------------------------------------------------------------
    // 8. Angle between two vectors
    // ---------------------------------------------------------------
    private static void angleBetweenVectors() {
        int n = readDimension();
        Vector a = readVector("a", n);
        Vector b = readVector("b", n);

        System.out.println();
        title("ANGLE BETWEEN  " + vecText(a) + "  AND  " + vecText(b));
        System.out.println("Rule: cos(theta) = (a.b) / (||a|| ||b||)");

        step("Step 1: Dot product a.b");
        double dot = dotSteps(a, b);

        step("Step 2: Lengths");
        double lengthA = lengthSteps("a", a);
        double lengthB = lengthSteps("b", b);
        if (isZero(lengthA) || isZero(lengthB)) {
            System.out.println("   One of the vectors is the zero vector, so the angle is not defined.");
            return;
        }

        step("Step 3: Find cos(theta), then theta");
        double cosine = dot / (lengthA * lengthB);
        System.out.println("   cos(theta) = " + fmt(dot) + " / (" + fmt(lengthA) + " x " + fmt(lengthB) + ") = " + fmt(cosine));
        double angle = acosDegrees(cosine);
        System.out.println("   theta = cos^-1(" + fmt(cosine) + ") = " + fmt(angle) + " deg");

        answer("theta = " + fmt(angle) + " deg");
    }

    // ---------------------------------------------------------------
    // 9. Orthogonal or parallel
    // ---------------------------------------------------------------
    private static void orthogonalOrParallel() {
        int n = readDimension();
        Vector a = readVector("a", n);
        Vector b = readVector("b", n);

        System.out.println();
        title("ORTHOGONAL OR PARALLEL?   a = " + vecText(a) + ",  b = " + vecText(b));

        step("Step 1: Orthogonal test.  a and b are orthogonal if a.b = 0");
        double dot = dotSteps(a, b);
        boolean orthogonal = isZero(dot);
        System.out.println(orthogonal ? "   a.b = 0, so a and b are ORTHOGONAL." : "   a.b is not 0, so they are NOT orthogonal.");

        step("Step 2: Parallel test.  a and b are parallel if a = c b for some number c");
        boolean parallel = false;
        // find c using the first component of b that is not zero
        int pos = -1;
        for (int i = 0; i < n; i++) {
            if (b.getComponent(i) != 0) {
                pos = i;
                break;
            }
        }
        if (pos == -1) {
            System.out.println("   b is the zero vector, so this test cannot be used.");
        } else {
            double c = (double) a.getComponent(pos) / b.getComponent(pos);
            System.out.println("   Find c from component " + (pos + 1) + ":  c = " + a.getComponent(pos) + " / " + p(b.getComponent(pos)) + " = " + fmt(c));
            parallel = true;
            for (int i = 0; i < n; i++) {
                double expected = c * b.getComponent(i);
                boolean same = isZero(a.getComponent(i) - expected);
                System.out.println("   Component " + (i + 1) + ":  c x b" + (i + 1) + " = " + fmt(c) + " x " + p(b.getComponent(i)) + " = "
                        + fmt(expected) + "   compared with a" + (i + 1) + " = " + a.getComponent(i) + (same ? "   OK" : "   NOT equal"));
                if (!same) {
                    parallel = false;
                }
            }
            System.out.println(parallel ? "   Every component matches, so a = " + fmt(c) + " b and the vectors are PARALLEL."
                    : "   The components do not all match, so they are NOT parallel.");
        }

        if (orthogonal) {
            answer("ORTHOGONAL");
        } else if (parallel) {
            answer("PARALLEL");
        } else {
            answer("NEITHER orthogonal nor parallel");
        }
    }

    // ---------------------------------------------------------------
    // 10. Scalar and vector projection of a on b
    // ---------------------------------------------------------------
    private static void projections() {
        int n = readDimension();
        Vector a = readVector("a", n);
        Vector b = readVector("b", n);

        System.out.println();
        title("PROJECTION OF a = " + vecText(a) + " ON b = " + vecText(b));
        System.out.println("Rule: scalar projection p = a . b-hat       vector projection = p b-hat");
        System.out.println("      (b-hat is the unit vector in the direction of b)");

        step("Step 1: Unit vector b-hat = b / ||b||");
        double lengthB = lengthSteps("b", b);
        if (isZero(lengthB)) {
            System.out.println("   b is the zero vector, so we cannot project onto it.");
            return;
        }
        // b-hat has decimal components, so it is stored in a double array
        double[] bHat = new double[n];
        for (int i = 0; i < n; i++) {
            bHat[i] = b.getComponent(i) / lengthB;
        }
        System.out.println("   b-hat = " + vecText(bHat));

        step("Step 2: Scalar projection  p = a . b-hat");
        double p = dotSteps(toArray(a), bHat);
        System.out.println("   p = " + fmt(p));

        step("Step 3: Vector projection  = p b-hat");
        double[] vector = new double[n];
        for (int i = 0; i < n; i++) {
            vector[i] = p * bHat[i];
        }
        System.out.println("   p b-hat = " + fmt(p) + " x " + vecText(bHat) + " = " + vecText(vector));

        answer("scalar projection = " + fmt(p) + "     vector projection = " + vecText(vector));
    }

    // ---------------------------------------------------------------
    // 11. Direction cosines (3D only)
    // ---------------------------------------------------------------
    private static void directionCosines() {
        System.out.println("Direction cosines are used for vectors in 3 space.");
        Vector a = readVector("a", 3);

        System.out.println();
        title("DIRECTION COSINES OF a = " + vecText(a));
        System.out.println("Rule: cos(alpha) = a1/||a||,  cos(beta) = a2/||a||,  cos(gamma) = a3/||a||");
        System.out.println("      alpha, beta, gamma are the angles a makes with i, j and k.");

        step("Step 1: Length of a");
        double len = lengthSteps("a", a);
        if (isZero(len)) {
            System.out.println("   a is the zero vector, so it has no direction.");
            return;
        }

        step("Step 2: Direction cosines");
        double cosA = a.getComponent(0) / len;
        double cosB = a.getComponent(1) / len;
        double cosG = a.getComponent(2) / len;
        System.out.println("   cos(alpha) = " + a.getComponent(0) + " / " + fmt(len) + " = " + fmt(cosA));
        System.out.println("   cos(beta)  = " + a.getComponent(1) + " / " + fmt(len) + " = " + fmt(cosB));
        System.out.println("   cos(gamma) = " + a.getComponent(2) + " / " + fmt(len) + " = " + fmt(cosG));

        step("Step 3: Direction angles");
        System.out.println("   alpha = cos^-1(" + fmt(cosA) + ") = " + fmt(acosDegrees(cosA)) + " deg");
        System.out.println("   beta  = cos^-1(" + fmt(cosB) + ") = " + fmt(acosDegrees(cosB)) + " deg");
        System.out.println("   gamma = cos^-1(" + fmt(cosG) + ") = " + fmt(acosDegrees(cosG)) + " deg");

        step("Step 4: Check");
        System.out.println("   cos^2(alpha) + cos^2(beta) + cos^2(gamma) = " + fmt(cosA * cosA) + " + " + fmt(cosB * cosB) + " + "
                + fmt(cosG * cosG) + " = " + fmt(cosA * cosA + cosB * cosB + cosG * cosG) + "   (should be 1)");
        System.out.println("   Also, the direction cosines are the components of the unit vector " + vecText(new double[]{cosA, cosB, cosG}) + ".");

        answer("[cos(alpha), cos(beta), cos(gamma)] = " + vecText(new double[]{cosA, cosB, cosG}));
    }

    // ---------------------------------------------------------------
    // 12. Work done by a force
    // ---------------------------------------------------------------
    private static void workDone() {
        System.out.println("How is the force given?");
        System.out.println("  1 = force vector F and displacement vector s");
        System.out.println("  2 = size of the force, distance moved and the angle between them");
        System.out.print("Enter 1 or 2: ");
        int mode = readInt();

        if (mode == 1) {
            int n = readDimension();
            Vector force = readVector("force F", n);
            Vector s = readVector("displacement s", n);

            System.out.println();
            title("WORK DONE:  F = " + vecText(force) + ",  s = " + vecText(s));
            System.out.println("Rule: Work = F . s");
            step("Step 1: Dot product");
            double work = dotSteps(force, s);
            answer("Work = " + fmt(work) + "   (joules, if F is in newtons and s is in metres)");

        } else if (mode == 2) {
            System.out.print("Enter the size of the force ||F|| (newtons): ");
            double f = readDouble();
            System.out.print("Enter the distance moved ||s|| (metres - convert km to m first): ");
            double d = readDouble();
            System.out.print("Enter the angle between the force and the movement (degrees): ");
            double angle = readDouble();

            System.out.println();
            title("WORK DONE:  ||F|| = " + fmt(f) + " N,  ||s|| = " + fmt(d) + " m,  angle = " + fmt(angle) + " deg");
            System.out.println("Rule: Work = F . s = ||F|| ||s|| cos(theta)");
            step("Step 1: Find cos(theta)");
            double cosine = Math.cos(Math.toRadians(angle));
            System.out.println("   cos(" + fmt(angle) + " deg) = " + fmt(cosine));
            step("Step 2: Multiply");
            double work = f * d * cosine;
            System.out.println("   Work = " + fmt(f) + " x " + fmt(d) + " x " + p(cosine) + " = " + fmt(work));
            answer("Work = " + fmt(work) + " joules");

        } else {
            System.out.println("Invalid choice.");
        }
    }

    // ---------------------------------------------------------------
    // Shared calculation helpers
    // ---------------------------------------------------------------

    // Length of a double array (used for answers that are not whole numbers)
    private static double lengthOf(double[] v) {
        double sum = 0;
        for (int i = 0; i < v.length; i++) {
            sum = sum + v[i] * v[i];
        }
        return Math.sqrt(sum);
    }

    // Copies a Vector into a double array
    private static double[] toArray(Vector v) {
        double[] array = new double[v.getDimension()];
        for (int i = 0; i < array.length; i++) {
            array[i] = v.getComponent(i);
        }
        return array;
    }

    // Prints the working for ||v|| (uses the length() method of Vector) and returns it
    private static double lengthSteps(String name, Vector v) {
        StringBuilder squares = new StringBuilder();
        StringBuilder values = new StringBuilder();
        int sum = 0;
        for (int i = 0; i < v.getDimension(); i++) {
            int value = v.getComponent(i);
            if (i > 0) {
                squares.append(" + ");
                values.append(" + ");
            }
            squares.append(p(value)).append("^2");
            values.append(value * value);
            sum = sum + value * value;
        }
        double len = v.length();
        System.out.println("   ||" + name + "|| = sqrt(" + squares + ") = sqrt(" + values + ") = sqrt(" + sum + ") = " + fmt(len));
        return len;
    }

    // Prints the working for a.b of two Vectors and returns it
    private static double dotSteps(Vector a, Vector b) {
        return dotSteps(toArray(a), toArray(b));
    }

    // Prints the working for a.b and returns it (arrays are used so that b-hat can be used too)
    private static double dotSteps(double[] a, double[] b) {
        StringBuilder products = new StringBuilder();
        StringBuilder values = new StringBuilder();
        double dot = 0;
        for (int i = 0; i < a.length; i++) {
            if (i > 0) {
                products.append(" + ");
                values.append(" + ");
            }
            products.append("(").append(fmt(a[i])).append(")(").append(fmt(b[i])).append(")");
            values.append(p(a[i] * b[i]));
            dot = dot + a[i] * b[i];
        }
        System.out.println("   a.b = " + products);
        System.out.println("       = " + values);
        System.out.println("       = " + fmt(dot));
        return dot;
    }

    // cos^-1 in degrees (protects against tiny rounding errors such as 1.0000000002)
    private static double acosDegrees(double cosine) {
        if (cosine > 1) {
            cosine = 1;
        }
        if (cosine < -1) {
            cosine = -1;
        }
        return Math.toDegrees(Math.acos(cosine));
    }

    private static boolean isZero(double v) {
        return Math.abs(v) < 1e-9;
    }

    // ---------------------------------------------------------------
    // Text helpers
    // ---------------------------------------------------------------

    // Number to text: whole numbers have no decimals, others are rounded to 4 decimal places
    private static String fmt(double v) {
        if (Math.abs(v) < 0.00005) {
            return "0";
        }
        if (Math.abs(v - Math.rint(v)) < 0.00005 && Math.abs(v) < 1e15) {
            return String.valueOf((long) Math.rint(v));
        }
        String s = String.format(Locale.US, "%.4f", v);
        s = s.replaceAll("0+$", "").replaceAll("\\.$", "");
        return s;
    }

    // Puts brackets around negative numbers
    private static String p(double v) {
        if (v < 0 && !fmt(v).equals("0")) {
            return "(" + fmt(v) + ")";
        }
        return fmt(v);
    }

    // Vector to text with square brackets: [1, 2, 3]
    private static String vecText(Vector v) {
        return vecText(toArray(v));
    }

    private static String vecText(double[] v) {
        StringBuilder text = new StringBuilder("[");
        for (int i = 0; i < v.length; i++) {
            if (i > 0) {
                text.append(", ");
            }
            text.append(fmt(v[i]));
        }
        return text.append("]").toString();
    }

    // Point to text with round brackets: (1, 2, 3)
    private static String pointText(Vector v) {
        String text = vecText(v);
        return "(" + text.substring(1, text.length() - 1) + ")";
    }

    // [4 - 1, 4 - 3] style text for B - A
    private static String minusText(Vector b, Vector a) {
        StringBuilder text = new StringBuilder("[");
        for (int i = 0; i < b.getDimension(); i++) {
            if (i > 0) {
                text.append(", ");
            }
            text.append(b.getComponent(i)).append(" - ").append(p(a.getComponent(i)));
        }
        return text.append("]").toString();
    }

    private static void title(String text) {
        System.out.println(BOLD + "==================================================" + RESET);
        System.out.println(BOLD + " " + text + RESET);
        System.out.println(BOLD + "==================================================" + RESET);
    }

    private static void step(String text) {
        System.out.println();
        System.out.println(BOLD + text + RESET);
    }

    private static void answer(String text) {
        System.out.println();
        System.out.println(BOLD + ">>> ANSWER:  " + text + RESET);
    }

    // ---------------------------------------------------------------
    // Input helpers
    // ---------------------------------------------------------------

    // Safe integer input
    private static int readInt() {
        while (true) {
            try {
                int value = sc.nextInt();
                sc.nextLine(); // consume newline
                return value;
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Enter a whole number: ");
                sc.nextLine(); // clear invalid input
            }
        }
    }

    // Reads a number. Also accepts fractions (1/2) and square roots (sqrt(3), -sqrt(3))
    private static double readDouble() {
        while (true) {
            String text = sc.nextLine().trim().toLowerCase();
            try {
                return parseNumber(text);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number (e.g. 3, -2.5, 1/2 or sqrt(3)): ");
            }
        }
    }

    private static double parseNumber(String text) {
        if (text.contains("/")) {
            String[] parts = text.split("/");
            if (parts.length != 2) {
                throw new NumberFormatException();
            }
            double result = parseNumber(parts[0]) / parseNumber(parts[1]);
            if (Double.isInfinite(result) || Double.isNaN(result)) {
                throw new NumberFormatException();
            }
            return result;
        }
        boolean negative = text.startsWith("-");
        String body = negative ? text.substring(1) : text;
        double value;
        if (body.startsWith("sqrt(") && body.endsWith(")")) {
            value = Math.sqrt(Double.parseDouble(body.substring(5, body.length() - 1)));
        } else {
            value = Double.parseDouble(body);
        }
        if (Double.isInfinite(value) || Double.isNaN(value)) {
            throw new NumberFormatException();
        }
        return negative ? -value : value;
    }

    // Asks whether the vectors are in 2 space or 3 space
    private static int readDimension() {
        System.out.print("Are the vectors in 2D or 3D? (enter 2 or 3): ");
        int n = readInt();
        while (n != 2 && n != 3) {
            System.out.print("Please enter 2 or 3: ");
            n = readInt();
        }
        return n;
    }

    // Reads the components of a vector (or the coordinates of a point) into a Vector object
    private static Vector readVector(String name, int n) {
        String[] labels = {"x", "y", "z"};
        Vector v = new Vector(n);
        System.out.println("Enter " + name + " (whole numbers):");
        for (int i = 0; i < n; i++) {
            System.out.print("  " + labels[i] + " component: ");
            v.setComponent(i, readInt());
        }
        return v;
    }
}