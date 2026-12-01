import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Week2 {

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
                    regionBetweenTwoPoints();
                    break;
                case 2:
                    cartesianToExponential();
                    break;
                case 3:
                    exponentialToCartesian();
                    break;
                case 4:
                    multiplyInPolarForm();
                    break;
                case 5:
                    divideInPolarForm();
                    break;
                case 6:
                    deMoivreTheorem();
                    break;
                case 7:
                    nthRootsOfComplexNumber();
                    break;
                case 8:
                    solveQuadratic();
                    break;
                case 9:
                    solveQuadraticInPowerOfZ();
                    break;

                case 0:
                    System.out.println("Returning to the main menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number from 0 to 9.");
            }

        } while (choice != 0);
    }

    // ---------------------------------------------------------------
    // Menu
    // ---------------------------------------------------------------
    private static void printMenu() {
        System.out.println("\n================================================");
        System.out.println("   WEEK 2 - Complex Numbers (Polar Form, Powers & Roots)");
        System.out.println("================================================");
        System.out.println("  1.  Region  |z - z1| < |z - z2|");
        System.out.println("  2.  Cartesian Form -> Exponential Form");
        System.out.println("  3.  Exponential Form -> Cartesian Form");
        System.out.println("  4.  Multiplication in Polar Form");
        System.out.println("  5.  Division in Polar Form");
        System.out.println("  6.  De Moivre's Theorem (powers of z)");
        System.out.println("  7.  n-th Roots of a Complex Number");
        System.out.println("  8.  Solve a Quadratic Equation (complex roots)");
        System.out.println("  9.  Solve  a z^(2m) + b z^m + c = 0");
        System.out.println("  0.  Return to Main Menu");
        System.out.println("================================================");
        System.out.print("Enter your choice: ");
    }

    // ---------------------------------------------------------------
    // 1. Region |z - z1| (op) |z - z2|
    // ---------------------------------------------------------------
    private static void regionBetweenTwoPoints() {
        System.out.println("Region of the form  |z - z1|  (<, <=, >, >=)  |z - z2|");
        System.out.println("Example: |z - i| < |z + 1|  means  z1 = i  and  z2 = -1.");
        double[] z1 = readComplex("z1");
        double[] z2 = readComplex("z2");
        String op = readOperator();
        if (op == null) {
            return;
        }

        double x1 = z1[0], y1 = z1[1], x2 = z2[0], y2 = z2[1];

        System.out.println();
        title("REGION:  |z - (" + cx(z1) + ")| " + op + " |z - (" + cx(z2) + ")|");

        if (isZero(x1 - x2) && isZero(y1 - y2)) {
            System.out.println("z1 and z2 are the same point, so both distances are always equal.");
            if (op.contains("=")) {
                answer("Every point z satisfies it (the whole plane).");
            } else {
                answer("No point z satisfies it (empty region).");
            }
            return;
        }

        step("Step 1: Let z = x + iy. Each modulus is a distance:");
        System.out.println("   |z - z1| = sqrt((x - x1)^2 + (y - y1)^2)");
        System.out.println("   |z - z2| = sqrt((x - x2)^2 + (y - y2)^2)");

        step("Step 2: Square both sides (distances are never negative, so the inequality stays the same)");
        System.out.println("   (x - " + p(x1) + ")^2 + (y - " + p(y1) + ")^2  " + op
                + "  (x - " + p(x2) + ")^2 + (y - " + p(y2) + ")^2");

        step("Step 3: Expand the brackets. The x^2 and y^2 terms appear on both sides, so they cancel:");
        double a = 2 * (x2 - x1);
        double b = 2 * (y2 - y1);
        double c = (x2 * x2 + y2 * y2) - (x1 * x1 + y1 * y1);
        System.out.println("   A x + B y  " + op + "  C     where");
        System.out.println("   A = 2(x2 - x1) = 2(" + fmt(x2) + " - " + p(x1) + ") = " + fmt(a));
        System.out.println("   B = 2(y2 - y1) = 2(" + fmt(y2) + " - " + p(y1) + ") = " + fmt(b));
        System.out.println("   C = (x2^2 + y2^2) - (x1^2 + y1^2) = (" + fmt(x2 * x2) + " + " + fmt(y2 * y2) + ") - ("
                + fmt(x1 * x1) + " + " + fmt(y1 * y1) + ") = " + fmt(c));
        System.out.println("   So the inequality is:  " + linear(a, b) + " " + op + " " + fmt(c));

        step("Step 4: Solve for the boundary line and decide which side we want");
        String answerText;
        if (!isZero(b)) {
            // divide by B (flip the inequality sign if B is negative)
            String newOp = b > 0 ? op : flip(op);
            double slope = -a / b;
            double intercept = c / b;
            if (b < 0) {
                System.out.println("   Divide by B = " + fmt(b) + " (negative, so the inequality sign FLIPS).");
            } else {
                System.out.println("   Divide by B = " + fmt(b) + " (positive, so the inequality sign stays).");
            }
            String line = lineText(slope, intercept);
            System.out.println("   y " + newOp + " " + line);
            String side = newOp.startsWith(">") ? "ABOVE" : "BELOW";
            answerText = "y " + newOp + " " + line + "   (the region " + side + " the line y = " + line + ")";
        } else {
            String newOp = a > 0 ? op : flip(op);
            double value = c / a;
            System.out.println("   B = 0, so only x is left. Divide by A = " + fmt(a) + (a < 0 ? " (negative, so the sign FLIPS)." : "."));
            System.out.println("   x " + newOp + " " + fmt(value));
            String side = newOp.startsWith(">") ? "to the RIGHT of" : "to the LEFT of";
            answerText = "x " + newOp + " " + fmt(value) + "   (the region " + side + " the vertical line x = " + fmt(value) + ")";
        }

        step("Step 5: Meaning");
        System.out.println("   The boundary is the perpendicular bisector of the segment joining z1 and z2.");
        if (op.startsWith("<")) {
            System.out.println("   '<' means z is closer to z1 than to z2.");
        } else {
            System.out.println("   '>' means z is closer to z2 than to z1.");
        }
        System.out.println("   The line is " + (op.contains("=") ? "INCLUDED (solid line)." : "NOT included (dashed line)."));

        answer(answerText);
    }

    // ---------------------------------------------------------------
    // 2. Cartesian -> Exponential
    // ---------------------------------------------------------------
    private static void cartesianToExponential() {
        double[] z = readNonZeroComplex("z");

        System.out.println();
        title("CARTESIAN -> EXPONENTIAL FORM:  z = " + cx(z));
        System.out.println("Rule: z = x + iy = r cis(theta) = r e^(i theta)");

        step("Step 1: Find r and theta (the polar form)");
        double[] polar = polarSteps("z", z[0], z[1]);

        step("Step 2: Write the exponential form");
        double radians = Math.toRadians(polar[1]);
        System.out.println("   z = " + fmt(polar[0]) + " e^(i " + fmt(polar[1]) + " deg)");
        System.out.println("   In radians:  theta = " + fmt(polar[1]) + " x pi/180 = " + fmt(radians) + " rad");
        answer("z = " + fmt(polar[0]) + " e^(i " + fmt(radians) + ")");
    }

    // ---------------------------------------------------------------
    // 3. Exponential -> Cartesian
    // ---------------------------------------------------------------
    private static void exponentialToCartesian() {
        System.out.println("Enter z = r e^(i theta)");
        System.out.print("  Modulus r (>= 0): ");
        double r = readDouble();
        if (r < 0) {
            System.out.println("r must not be negative.");
            return;
        }
        System.out.print("  Is theta in  1 = degrees  or  2 = radians?  ");
        int unit = readInt();
        System.out.print("  Argument theta: ");
        double theta = readDouble();

        System.out.println();
        title("EXPONENTIAL -> CARTESIAN FORM");
        System.out.println("Rule: r e^(i theta) = r(cos(theta) + i sin(theta))");

        step("Step 1: Make sure theta is in degrees");
        if (unit == 2) {
            double degrees = Math.toDegrees(theta);
            System.out.println("   theta = " + fmt(theta) + " rad x 180/pi = " + fmt(degrees) + " deg");
            theta = degrees;
        } else {
            System.out.println("   theta = " + fmt(theta) + " deg (already in degrees)");
        }
        System.out.println("   z = " + fmt(r) + " e^(i " + fmt(theta) + " deg)");

        step("Step 2: Use Euler's formula to find x and y");
        double[] xy = polarToCartesian(r, theta);
        answer(cx(xy));
    }

    // ---------------------------------------------------------------
    // 4. Multiplication in polar form
    // ---------------------------------------------------------------
    private static void multiplyInPolarForm() {
        double[] z1 = readNonZeroComplex("z1");
        double[] z2 = readNonZeroComplex("z2");

        System.out.println();
        title("MULTIPLICATION IN POLAR FORM:  (" + cx(z1) + ") x (" + cx(z2) + ")");
        System.out.println("Rule: z1 z2 = r1 r2 cis(theta1 + theta2)   (multiply the moduli, ADD the arguments)");

        step("Step 1: Write z1 in polar form");
        double[] p1 = polarSteps("z1", z1[0], z1[1]);
        step("Step 2: Write z2 in polar form");
        double[] p2 = polarSteps("z2", z2[0], z2[1]);

        step("Step 3: Multiply the moduli and add the arguments");
        double r = p1[0] * p2[0];
        double theta = p1[1] + p2[1];
        System.out.println("   r = r1 x r2 = " + fmt(p1[0]) + " x " + fmt(p2[0]) + " = " + fmt(r));
        System.out.println("   theta = theta1 + theta2 = " + fmt(p1[1]) + " + " + p(p2[1]) + " = " + fmt(theta) + " deg");
        double principal = reduceAngle(theta);
        if (!isZero(principal - theta)) {
            System.out.println("   Principal argument: " + fmt(theta) + " deg is the same direction as " + fmt(principal) + " deg (add or subtract 360)");
        }

        step("Step 4: Polar form of the product");
        System.out.println("   z1 z2 = " + fmt(r) + " cis(" + fmt(principal) + " deg)");

        step("Step 5: Convert to Cartesian form");
        double[] xy = polarToCartesian(r, principal);

        answer(fmt(r) + " cis(" + fmt(principal) + " deg) = " + cx(xy));
    }

    // ---------------------------------------------------------------
    // 5. Division in polar form
    // ---------------------------------------------------------------
    private static void divideInPolarForm() {
        double[] z1 = readNonZeroComplex("z1 (numerator)");
        double[] z2 = readNonZeroComplex("z2 (denominator)");

        System.out.println();
        title("DIVISION IN POLAR FORM:  (" + cx(z1) + ") / (" + cx(z2) + ")");
        System.out.println("Rule: z1 / z2 = (r1 / r2) cis(theta1 - theta2)   (divide the moduli, SUBTRACT the arguments)");

        step("Step 1: Write z1 in polar form");
        double[] p1 = polarSteps("z1", z1[0], z1[1]);
        step("Step 2: Write z2 in polar form");
        double[] p2 = polarSteps("z2", z2[0], z2[1]);

        step("Step 3: Divide the moduli and subtract the arguments");
        double r = p1[0] / p2[0];
        double theta = p1[1] - p2[1];
        System.out.println("   r = r1 / r2 = " + fmt(p1[0]) + " / " + fmt(p2[0]) + " = " + fmt(r));
        System.out.println("   theta = theta1 - theta2 = " + fmt(p1[1]) + " - " + p(p2[1]) + " = " + fmt(theta) + " deg");
        double principal = reduceAngle(theta);
        if (!isZero(principal - theta)) {
            System.out.println("   Principal argument: " + fmt(theta) + " deg is the same direction as " + fmt(principal) + " deg (add or subtract 360)");
        }

        step("Step 4: Polar form of the quotient");
        System.out.println("   z1 / z2 = " + fmt(r) + " cis(" + fmt(principal) + " deg)");

        step("Step 5: Convert to Cartesian form");
        double[] xy = polarToCartesian(r, principal);

        answer(fmt(r) + " cis(" + fmt(principal) + " deg) = " + cx(xy));
    }

    // ---------------------------------------------------------------
    // 6. De Moivre's Theorem
    // ---------------------------------------------------------------
    private static void deMoivreTheorem() {
        double[] z = readNonZeroComplex("z");
        System.out.print("Enter the integer power n (it can be negative): ");
        int n = readInt();

        System.out.println();
        title("DE MOIVRE'S THEOREM:  (" + cx(z) + ")^" + n);
        System.out.println("Rule: if z = r cis(theta) then z^n = r^n cis(n x theta)");

        step("Step 1: Write z in polar form");
        double[] polar = polarSteps("z", z[0], z[1]);

        step("Step 2: Apply De Moivre's Theorem");
        double r = Math.pow(polar[0], n);
        double angle = n * polar[1];
        System.out.println("   r^n = " + fmt(polar[0]) + "^" + n + " = " + fmt(r));
        System.out.println("   n x theta = " + n + " x " + p(polar[1]) + " = " + fmt(angle) + " deg");
        System.out.println("   z^" + n + " = " + fmt(r) + " cis(" + fmt(angle) + " deg)");

        step("Step 3: Reduce the angle to the principal argument (add or subtract multiples of 360)");
        double principal = reduceAngle(angle);
        System.out.println("   " + fmt(angle) + " deg  is the same direction as  " + fmt(principal) + " deg");

        step("Step 4: Convert to Cartesian form");
        double[] xy = polarToCartesian(r, principal);

        answer("(" + cx(z) + ")^" + n + " = " + cx(xy));
    }

    // ---------------------------------------------------------------
    // 7. n-th roots of a complex number
    // ---------------------------------------------------------------
    private static void nthRootsOfComplexNumber() {
        double[] z = readNonZeroComplex("z");
        System.out.print("Enter n (for example 2 = square roots, 3 = cube roots): ");
        int n = readPositiveInt();

        System.out.println();
        title("THE " + n + " ROOTS OF  z = " + cx(z));
        System.out.println("Rule: if z = r cis(theta), the n-th roots are");
        System.out.println("      w_k = r^(1/n) cis((theta + k x 360) / n),   k = 0, 1, ..., n-1");

        step("Step 1: Write z in polar form");
        double[] polar = polarSteps("z", z[0], z[1]);

        step("Step 2: Find the modulus and the angle of each root");
        printRoots(polar[0], polar[1], n, "w", 0);

        step("Step 3: Check");
        System.out.println("   The " + n + " roots are equally spaced " + fmt(360.0 / n) + " deg apart on a circle of radius " + fmt(Math.pow(polar[0], 1.0 / n)) + ".");
        System.out.println("   (Each root satisfies w^" + n + " = z.)");
    }

    // ---------------------------------------------------------------
    // 8. Quadratic equation
    // ---------------------------------------------------------------
    private static void solveQuadratic() {
        System.out.println("Solve  a z^2 + b z + c = 0  (real coefficients)");
        double[] abc = readQuadraticCoefficients();

        System.out.println();
        title("QUADRATIC EQUATION:  " + quadraticText(abc[0], abc[1], abc[2], "z", 2) + " = 0");
        double[][] roots = quadraticSteps(abc[0], abc[1], abc[2], "z");

        double d = abc[1] * abc[1] - 4 * abc[0] * abc[2];
        if (d < -1e-9) {
            System.out.println();
            System.out.println("   The coefficients are real, so the complex roots form a conjugate pair.");
        }
        answer("z1 = " + cx(roots[0]) + "     z2 = " + cx(roots[1]));
    }

    // ---------------------------------------------------------------
    // 9. a z^(2m) + b z^m + c = 0
    // ---------------------------------------------------------------
    private static void solveQuadraticInPowerOfZ() {
        System.out.println("Solve  a z^(2m) + b z^m + c = 0   (for example z^6 - 2z^3 + 4 = 0 has m = 3)");
        double[] abc = readQuadraticCoefficients();
        System.out.print("Enter m (a positive whole number): ");
        int m = readPositiveInt();

        System.out.println();
        title("EQUATION:  " + quadraticText(abc[0], abc[1], abc[2], "z", 2 * m) + " = 0   (with m = " + m + ")");

        step("Step 1: Substitute u = z^" + m + ". The equation becomes a quadratic in u:");
        System.out.println("   " + quadraticText(abc[0], abc[1], abc[2], "u", 2) + " = 0");

        step("Step 2: Solve the quadratic for u");
        double[][] u = quadraticSteps(abc[0], abc[1], abc[2], "u");

        double d = abc[1] * abc[1] - 4 * abc[0] * abc[2];
        int count = 2;
        if (isZero(d)) {
            count = 1; // both u values are the same
        }

        step("Step 3: For each u, find the " + m + "-th roots of u (because z^" + m + " = u)");
        int start = 0;
        for (int j = 0; j < count; j++) {
            System.out.println();
            System.out.println("   --- u" + (j + 1) + " = " + cx(u[j]) + " ---");
            if (isZero(u[j][0]) && isZero(u[j][1])) {
                System.out.println("   u = 0, so z = 0 (this root is repeated " + m + " times).");
            } else {
                double[] polar = polarSteps("u" + (j + 1), u[j][0], u[j][1]);
                printRoots(polar[0], polar[1], m, "z", start);
            }
            start = start + m;
        }

        step("Step 4: Count the roots");
        System.out.println("   The equation has degree " + (2 * m) + ", so by the Fundamental Theorem of Algebra it has exactly "
                + (2 * m) + " roots (repeated roots counted).");
        if (count == 1) {
            System.out.println("   Here the quadratic in u had a repeated root, so every z above counts twice.");
        }
    }

    // ---------------------------------------------------------------
    // Shared calculation helpers
    // ---------------------------------------------------------------

    // Prints the working for converting x + iy into polar form. Returns {r, theta in degrees}.
    private static double[] polarSteps(String name, double x, double y) {
        double r = Math.sqrt(x * x + y * y);
        System.out.println("   " + name + " = " + cx(x, y) + "   (x = " + fmt(x) + ", y = " + fmt(y) + ")");
        System.out.println("   r = sqrt(x^2 + y^2) = sqrt(" + fmt(x * x) + " + " + fmt(y * y) + ") = " + fmt(r));

        double theta;
        if (isZero(x)) {
            theta = y > 0 ? 90 : -90;
            System.out.println("   " + name + " is on the " + (y > 0 ? "positive" : "negative") + " imaginary axis, so theta = " + fmt(theta) + " deg");
        } else {
            double ref = Math.toDegrees(Math.atan(y / x));
            System.out.println("   tan^-1(y/x) = tan^-1(" + fmt(y / x) + ") = " + fmt(ref) + " deg   (calculator value)");
            if (x > 0) {
                theta = ref;
                System.out.println("   x > 0 (quadrant I or IV): no change needed");
            } else if (y >= 0) {
                theta = ref + 180;
                System.out.println("   x < 0, y >= 0 (quadrant II): add 180 deg");
            } else {
                theta = ref - 180;
                System.out.println("   x < 0, y < 0 (quadrant III): subtract 180 deg");
            }
            System.out.println("   theta = " + fmt(theta) + " deg");
        }
        System.out.println("   " + name + " = " + fmt(r) + " cis(" + fmt(theta) + " deg)");
        return new double[]{r, theta};
    }

    // Prints x and y from r and theta (degrees). Returns {x, y}.
    private static double[] polarToCartesian(double r, double theta) {
        double c = Math.cos(Math.toRadians(theta));
        double s = Math.sin(Math.toRadians(theta));
        double x = r * c;
        double y = r * s;
        System.out.println("   cos(" + fmt(theta) + " deg) = " + fmt(c) + ",   sin(" + fmt(theta) + " deg) = " + fmt(s));
        System.out.println("   x = r cos(theta) = " + fmt(r) + " x " + p(c) + " = " + fmt(x));
        System.out.println("   y = r sin(theta) = " + fmt(r) + " x " + p(s) + " = " + fmt(y));
        System.out.println("   z = " + cx(x, y));
        return new double[]{x, y};
    }

    // Prints all n roots of r cis(theta). Roots are named label + (startNumber + k).
    private static void printRoots(double r, double theta, int n, String label, int startNumber) {
        double rho = Math.pow(r, 1.0 / n);
        System.out.println("   Modulus of every root: r^(1/n) = " + fmt(r) + "^(1/" + n + ") = " + fmt(rho));
        for (int k = 0; k < n; k++) {
            double raw = (theta + k * 360.0) / n;
            double angle = reduceAngle(raw);
            double x = rho * Math.cos(Math.toRadians(angle));
            double y = rho * Math.sin(Math.toRadians(angle));
            System.out.println("   k = " + k + ":  angle = (" + fmt(theta) + " + " + k + " x 360) / " + n + " = " + fmt(raw) + " deg");
            System.out.println("          " + label + (startNumber + k) + " = " + fmt(rho) + " cis(" + fmt(angle) + " deg) = " + cx(x, y));
        }
    }

    // Solves a v^2 + b v + c = 0 and prints every step. Returns the two roots as {re, im}.
    private static double[][] quadraticSteps(double a, double b, double c, String v) {
        double d = b * b - 4 * a * c;
        System.out.println();
        System.out.println(BOLD + "Quadratic formula:  " + v + " = (-b +- sqrt(b^2 - 4ac)) / 2a" + RESET);
        System.out.println("   a = " + fmt(a) + ",  b = " + fmt(b) + ",  c = " + fmt(c));
        System.out.println("   Discriminant  D = b^2 - 4ac = " + p(b) + "^2 - 4(" + fmt(a) + ")(" + fmt(c) + ") = "
                + fmt(b * b) + " - " + p(4 * a * c) + " = " + fmt(d));

        double[][] roots = new double[2][2];
        if (isZero(d)) {
            double root = -b / (2 * a);
            System.out.println("   D = 0: one repeated real root.");
            System.out.println("   " + v + " = -b / 2a = " + fmt(-b) + " / " + fmt(2 * a) + " = " + fmt(root));
            roots[0][0] = root;
            roots[1][0] = root;
        } else if (d > 0) {
            double sq = Math.sqrt(d);
            System.out.println("   D > 0: two different real roots.");
            System.out.println("   sqrt(D) = sqrt(" + fmt(d) + ") = " + fmt(sq));
            roots[0][0] = (-b + sq) / (2 * a);
            roots[1][0] = (-b - sq) / (2 * a);
            System.out.println("   " + v + "1 = (" + fmt(-b) + " + " + fmt(sq) + ") / " + fmt(2 * a) + " = " + fmt(roots[0][0]));
            System.out.println("   " + v + "2 = (" + fmt(-b) + " - " + fmt(sq) + ") / " + fmt(2 * a) + " = " + fmt(roots[1][0]));
        } else {
            double sq = Math.sqrt(-d);
            System.out.println("   D < 0: the roots are complex.   sqrt(D) = sqrt(-" + fmt(-d) + ") = i sqrt(" + fmt(-d) + ") = " + fmt(sq) + "i");
            double re = -b / (2 * a);
            double im = sq / (2 * Math.abs(a));
            System.out.println("   Real part      = -b / 2a = " + fmt(-b) + " / " + fmt(2 * a) + " = " + fmt(re));
            System.out.println("   Imaginary part = sqrt(-D) / 2a = " + fmt(sq) + " / " + fmt(2 * Math.abs(a)) + " = " + fmt(im));
            roots[0][0] = re;
            roots[0][1] = im;
            roots[1][0] = re;
            roots[1][1] = -im;
            System.out.println("   " + v + "1 = " + cx(roots[0]) + "     " + v + "2 = " + cx(roots[1]));
        }
        return roots;
    }

    // Brings an angle into the range (-180, 180]
    private static double reduceAngle(double degrees) {
        double angle = degrees % 360;
        if (angle > 180 + 1e-9) {
            angle = angle - 360;
        }
        if (angle <= -180 + 1e-9) {
            angle = angle + 360;
        }
        return angle;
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

    // Puts brackets around negative numbers: 5 - (-3)
    private static String p(double v) {
        if (v < 0 && !fmt(v).equals("0")) {
            return "(" + fmt(v) + ")";
        }
        return fmt(v);
    }

    // Complex number to text: 3 - 4i, 2i, -i, 5
    private static String cx(double x, double y) {
        if (fmt(y).equals("0")) {
            return fmt(x);
        }
        String imag = fmt(Math.abs(y)).equals("1") ? "i" : fmt(Math.abs(y)) + "i";
        if (fmt(x).equals("0")) {
            return (y < 0 ? "-" : "") + imag;
        }
        return fmt(x) + (y < 0 ? " - " : " + ") + imag;
    }

    private static String cx(double[] z) {
        return cx(z[0], z[1]);
    }

    // Text for  A x + B y  such as  -2x - 2y
    private static String linear(double a, double b) {
        String text = "";
        if (!isZero(a)) {
            text = fmt(a).equals("1") ? "x" : fmt(a).equals("-1") ? "-x" : fmt(a) + "x";
        }
        if (!isZero(b)) {
            String yPart = fmt(Math.abs(b)).equals("1") ? "y" : fmt(Math.abs(b)) + "y";
            if (text.equals("")) {
                text = (b < 0 ? "-" : "") + yPart;
            } else {
                text = text + (b < 0 ? " - " : " + ") + yPart;
            }
        }
        return text.equals("") ? "0" : text;
    }

    // Text for  m x + k  such as  -x  or  2x + 3
    private static String lineText(double m, double k) {
        String text;
        if (isZero(m)) {
            return fmt(k);
        }
        text = fmt(m).equals("1") ? "x" : fmt(m).equals("-1") ? "-x" : fmt(m) + "x";
        if (!isZero(k)) {
            text = text + (k < 0 ? " - " : " + ") + fmt(Math.abs(k));
        }
        return text;
    }

    // Text for a v^power + b v^(power/2) + c, for example  1 z^6 - 2 z^3 + 4
    private static String quadraticText(double a, double b, double c, String v, int power) {
        String half = (power / 2 == 1) ? v : v + "^" + (power / 2);
        String text = fmt(a) + " " + v + "^" + power;
        text = text + (b < 0 ? " - " : " + ") + fmt(Math.abs(b)) + " " + half;
        text = text + (c < 0 ? " - " : " + ") + fmt(Math.abs(c));
        return text;
    }

    private static String flip(String op) {
        if (op.equals("<")) {
            return ">";
        }
        if (op.equals("<=")) {
            return ">=";
        }
        if (op.equals(">")) {
            return "<";
        }
        return "<=";
    }

    private static boolean isZero(double v) {
        return Math.abs(v) < 1e-9;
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
                System.out.print("Invalid input. Enter a number: ");
                sc.nextLine(); // clear invalid input
            }
        }
    }

    // Sizes and powers must be at least 1
    private static int readPositiveInt() {
        int value = readInt();
        while (value <= 0) {
            System.out.print("Enter a number greater than 0: ");
            value = readInt();
        }
        return value;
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

    // Reads x and y of z = x + iy. Returns {x, y}.
    private static double[] readComplex(String name) {
        System.out.println("Enter " + name + " = x + iy");
        System.out.print("  Real part x      : ");
        double x = readDouble();
        System.out.print("  Imaginary part y : ");
        double y = readDouble();
        return new double[]{x, y};
    }

    // Same as readComplex but z = 0 is not allowed (its argument is undefined)
    private static double[] readNonZeroComplex(String name) {
        double[] z = readComplex(name);
        while (isZero(z[0]) && isZero(z[1])) {
            System.out.println("z = 0 has no argument. Please enter a non-zero number.");
            z = readComplex(name);
        }
        return z;
    }

    private static double[] readQuadraticCoefficients() {
        System.out.print("  Enter a (not 0): ");
        double a = readDouble();
        while (isZero(a)) {
            System.out.print("  a cannot be 0. Enter a: ");
            a = readDouble();
        }
        System.out.print("  Enter b: ");
        double b = readDouble();
        System.out.print("  Enter c: ");
        double c = readDouble();
        return new double[]{a, b, c};
    }

    // Returns "<", "<=", ">" or ">=" (null if the choice is invalid)
    private static String readOperator() {
        System.out.println("Choose the inequality:  1 = <    2 = <=    3 = >    4 = >=");
        System.out.print("Enter 1-4: ");
        int choice = readInt();
        if (choice == 1) {
            return "<";
        } else if (choice == 2) {
            return "<=";
        } else if (choice == 3) {
            return ">";
        } else if (choice == 4) {
            return ">=";
        }
        System.out.println("Invalid choice.");
        return null;
    }
}