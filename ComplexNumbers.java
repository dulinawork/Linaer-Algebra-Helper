import java.util.Arrays;
import java.util.Locale;

/**
 * ComplexNumbers - calculation methods for Week 1 (Lecture 1: Complex Numbers).
 *
 * Every public method PRINTS its working step by step and also returns the
 * final answer, so the sub-menu (Week1.java) only has to read the inputs.
 * Only plain ASCII characters are printed so it works on any terminal.
 */
public class ComplexNumbers {

    private static final double EPS = 1e-10;

    // =====================================================================
    //  1. ADDITION / SUBTRACTION
    // =====================================================================
    public static double[] addSubtract(double x1, double y1, double x2, double y2, boolean add) {
        String op = add ? "+" : "-";
        header((add ? "ADDITION" : "SUBTRACTION") + ":  (" + cx(x1, y1) + ") " + op + " (" + cx(x2, y2) + ")");
        System.out.println("Rule: z1 " + op + " z2 = (x1 " + op + " x2) + i(y1 " + op + " y2)");

        double re = add ? x1 + x2 : x1 - x2;
        double im = add ? y1 + y2 : y1 - y2;

        step(1, "Identify the real and imaginary parts");
        System.out.println("   z1 = " + cx(x1, y1) + "   ->  x1 = " + fmt(x1) + ",  y1 = " + fmt(y1));
        System.out.println("   z2 = " + cx(x2, y2) + "   ->  x2 = " + fmt(x2) + ",  y2 = " + fmt(y2));

        step(2, (add ? "Add" : "Subtract") + " the REAL parts");
        System.out.println("   x1 " + op + " x2 = " + fmt(x1) + " " + op + " " + paren(x2) + " = " + fmt(re));

        step(3, (add ? "Add" : "Subtract") + " the IMAGINARY parts");
        System.out.println("   y1 " + op + " y2 = " + fmt(y1) + " " + op + " " + paren(y2) + " = " + fmt(im));

        step(4, "Combine into one complex number");
        System.out.println("   (" + fmt(re) + ") + i(" + fmt(im) + ")  =  " + cx(re, im));

        answer(cx(re, im));
        return new double[]{re, im};
    }

    // =====================================================================
    //  2. SCALAR MULTIPLICATION
    // =====================================================================
    public static double[] scalarMultiply(double c, double x, double y) {
        header("SCALAR MULTIPLICATION:  " + fmt(c) + " x (" + cx(x, y) + ")");
        System.out.println("Rule: c(x + iy) = cx + i(cy)   for a real number c");

        double re = c * x, im = c * y;

        step(1, "Identify c and the parts of z");
        System.out.println("   c = " + fmt(c) + ",   x = " + fmt(x) + ",  y = " + fmt(y));

        step(2, "Multiply the real part by c");
        System.out.println("   c x " + "x = " + paren(c) + " x " + paren(x) + " = " + fmt(re));

        step(3, "Multiply the imaginary part by c");
        System.out.println("   c x " + "y = " + paren(c) + " x " + paren(y) + " = " + fmt(im));

        step(4, "Combine");
        System.out.println("   (" + fmt(re) + ") + i(" + fmt(im) + ")  =  " + cx(re, im));

        answer(cx(re, im));
        return new double[]{re, im};
    }

    // =====================================================================
    //  3. MULTIPLICATION
    // =====================================================================
    public static double[] multiply(double x1, double y1, double x2, double y2) {
        header("MULTIPLICATION:  (" + cx(x1, y1) + ")(" + cx(x2, y2) + ")");
        System.out.println("Rule: expand like normal brackets and use i^2 = -1.");
        System.out.println("      (Formula, no need to memorise: (x1x2 - y1y2) + i(x1y2 + x2y1) )");

        step(1, "Identify the real and imaginary parts");
        System.out.println("   z1 = " + cx(x1, y1) + "   ->  x1 = " + fmt(x1) + ",  y1 = " + fmt(y1));
        System.out.println("   z2 = " + cx(x2, y2) + "   ->  x2 = " + fmt(x2) + ",  y2 = " + fmt(y2));

        step(2, "Multiply out the brackets");
        double[] r = expandProduct(x1, y1, x2, y2, "   ");

        step(3, "Final answer in Cartesian form");
        System.out.println("   " + fmt(r[0]) + " + i(" + fmt(r[1]) + ")  =  " + cx(r[0], r[1]));

        answer(cx(r[0], r[1]));
        return r;
    }

    // =====================================================================
    //  4. CONJUGATE
    // =====================================================================
    public static double[] conjugate(double x, double y) {
        header("CONJUGATE of z = " + cx(x, y));
        System.out.println("Rule: if z = x + iy then conj(z) = x - iy   (flip the sign of the imaginary part)");

        step(1, "Identify the real and imaginary parts");
        System.out.println("   x = " + fmt(x) + ",  y = " + fmt(y));

        step(2, "Change the sign of the imaginary part");
        System.out.println("   conj(z) = " + fmt(x) + " - i(" + fmt(y) + ")  =  " + cx(x, -y));

        step(3, "Check the standard properties");
        System.out.println("   z + conj(z) = 2Re(z)   ->  (" + cx(x, y) + ") + (" + cx(x, -y) + ") = 2(" + fmt(x) + ") = " + fmt(2 * x));
        System.out.println("   z - conj(z) = 2i Im(z) ->  (" + cx(x, y) + ") - (" + cx(x, -y) + ") = 2i(" + fmt(y) + ") = " + cx(0, 2 * y));
        System.out.println("   z x conj(z) = x^2 + y^2 -> " + paren(x) + "^2 + " + paren(y) + "^2 = "
                + fmt(x * x) + " + " + fmt(y * y) + " = " + fmt(x * x + y * y) + "   (always a real number >= 0)");

        answer("conj(z) = " + cx(x, -y));
        return new double[]{x, -y};
    }

    // =====================================================================
    //  5. DIVISION (RATIONALIZATION)
    // =====================================================================
    public static double[] divide(double x1, double y1, double x2, double y2) {
        header("DIVISION:  (" + cx(x1, y1) + ") / (" + cx(x2, y2) + ")");
        if (isZero(x2) && isZero(y2)) {
            System.out.println("Division by zero is undefined (z2 = 0). Please try a non-zero z2.");
            return null;
        }
        System.out.println("Rule: multiply the top AND bottom by the conjugate of the denominator");
        System.out.println("      (this is called rationalization - it removes i from the denominator).");

        step(1, "Write the division as a fraction");
        System.out.println("      " + cx(x1, y1));
        System.out.println("      " + line(cx(x1, y1).length()));
        System.out.println("      " + cx(x2, y2));

        step(2, "Find the conjugate of the denominator");
        System.out.println("   denominator = " + cx(x2, y2) + "   ->   conjugate = " + cx(x2, -y2));

        step(3, "Multiply top and bottom by that conjugate");
        System.out.println("      (" + cx(x1, y1) + ")(" + cx(x2, -y2) + ")");
        System.out.println("      " + line(cx(x1, y1).length() + cx(x2, -y2).length() + 4));
        System.out.println("      (" + cx(x2, y2) + ")(" + cx(x2, -y2) + ")");

        step(4, "NUMERATOR: multiply out");
        double[] num = expandProduct(x1, y1, x2, -y2, "   ");

        step(5, "DENOMINATOR: z2 x conj(z2) = x2^2 + y2^2   (the i terms cancel)");
        double den = x2 * x2 + y2 * y2;
        System.out.println("   " + paren(x2) + "^2 + " + paren(y2) + "^2 = " + fmt(x2 * x2) + " + " + fmt(y2 * y2) + " = " + fmt(den));

        step(6, "Divide the real and imaginary parts of the numerator by the denominator");
        System.out.println("   (" + cx(num[0], num[1]) + ") / " + fmt(den));
        System.out.println("   = " + fmt(num[0]) + "/" + fmt(den) + "  +  (" + fmt(num[1]) + "/" + fmt(den) + ") i");

        double re = num[0] / den, im = num[1] / den;
        step(7, "Simplify");
        if (isInt(num[0]) && isInt(num[1]) && isInt(den)) {
            System.out.println("   = " + fracComplex(num[0], num[1], den));
            System.out.println("   = " + cx(re, im) + "   (decimal form, 4 d.p.)");
            answer(fracComplex(num[0], num[1], den) + "   =   " + cx(re, im));
        } else {
            System.out.println("   = " + cx(re, im));
            answer(cx(re, im));
        }
        return new double[]{re, im};
    }

    // =====================================================================
    //  6. ARGAND DIAGRAM (PLOTTING)
    // =====================================================================
    public static void plotPoints(double[][] pts) {
        header("ARGAND DIAGRAM  (the complex plane)");
        System.out.println("Rule: z = x + iy is plotted as the point (x, y).");
        System.out.println("      x = Re(z) goes on the horizontal (real) axis,  y = Im(z) on the vertical (imaginary) axis.");

        step(1, "Write each number as a point (Re, Im)");
        for (int k = 0; k < pts.length; k++) {
            double x = pts[k][0], y = pts[k][1];
            System.out.println("   " + (k + 1) + ")  z = " + cx(x, y) + "   ->   (" + fmt(x) + ", " + fmt(y) + ")    " + locate(x, y));
        }

        step(2, "Plot the points  (each digit marks that numbered point)");
        drawGrid(pts);

        step(3, "Conjugates are reflections in the real axis (y changes sign)");
        for (int k = 0; k < pts.length; k++) {
            double x = pts[k][0], y = pts[k][1];
            System.out.println("   " + (k + 1) + ")  conj(" + cx(x, y) + ") = " + cx(x, -y) + "   ->   (" + fmt(x) + ", " + fmt(-y) + ")");
        }
        System.out.println();
    }

    private static void drawGrid(double[][] pts) {
        double maxAbs = 0;
        for (double[] p : pts) maxAbs = Math.max(maxAbs, Math.max(Math.abs(p[0]), Math.abs(p[1])));
        int unit = maxAbs <= 10 ? 1 : (int) Math.ceil(maxAbs / 10.0);
        int R = Math.max(3, (int) Math.ceil(maxAbs / unit));
        int cell = 4, size = 2 * R + 1, mid = R;

        char[][] g = new char[size][size * cell];
        for (char[] row : g) Arrays.fill(row, ' ');
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int col = c * cell + (cell - 1);
                if (r == mid) Arrays.fill(g[r], c * cell, c * cell + cell, '-');
                if (c == mid && r != mid) g[r][col] = '|';
            }
        }
        g[mid][mid * cell + cell - 1] = '+';

        boolean overlap = false, rounded = false;
        for (int k = 0; k < pts.length; k++) {
            double gx = pts[k][0] / unit, gy = pts[k][1] / unit;
            if (Math.abs(gx - Math.rint(gx)) > EPS || Math.abs(gy - Math.rint(gy)) > EPS) rounded = true;
            int col = mid + (int) Math.round(gx);
            int row = mid - (int) Math.round(gy);
            int idx = col * cell + cell - 1;
            if (g[row][idx] >= '1' && g[row][idx] <= '9' || g[row][idx] == '*') {
                g[row][idx] = '*';
                overlap = true;
            } else {
                g[row][idx] = (char) ('1' + k);
            }
        }

        System.out.println();
        System.out.println("     Im");
        for (int r = 0; r < size; r++) {
            System.out.println(String.format("%4d ", (mid - r) * unit) + new String(g[r]));
        }
        StringBuilder axis = new StringBuilder("     ");
        for (int c = 0; c < size; c++) axis.append(String.format("%4d", (c - mid) * unit));
        System.out.println(axis + "  Re");
        System.out.println();
        if (unit > 1) System.out.println("   (1 grid step = " + unit + " units)");
        if (rounded) System.out.println("   (points that are not on a grid step are drawn at the nearest one)");
        if (overlap) System.out.println("   (* = two or more points share this position)");
    }

    private static String locate(double x, double y) {
        if (isZero(x) && isZero(y)) return "[the origin]";
        if (isZero(y)) return "[on the real axis]";
        if (isZero(x)) return "[on the imaginary axis]";
        if (x > 0 && y > 0) return "[Quadrant I]";
        if (x < 0 && y > 0) return "[Quadrant II]";
        if (x < 0) return "[Quadrant III]";
        return "[Quadrant IV]";
    }

    // =====================================================================
    //  7. MODULUS
    // =====================================================================
    public static double modulus(double x, double y) {
        header("MODULUS of z = " + cx(x, y));
        System.out.println("Rule: |z| = sqrt(x^2 + y^2)   (the distance from the origin to the point (x, y))");
        double r = modulusWork(x, y);
        answer("|z| = " + exactSqrt(x * x + y * y) + (exactSqrt(x * x + y * y).contains("sqrt") ? " = " + fmt(r) : ""));
        return r;
    }

    private static double modulusWork(double x, double y) {
        double sum = x * x + y * y, r = Math.sqrt(sum);

        step(1, "Identify the real and imaginary parts");
        System.out.println("   x = " + fmt(x) + ",  y = " + fmt(y));

        step(2, "Square each part");
        System.out.println("   x^2 = (" + fmt(x) + ")^2 = " + fmt(x * x));
        System.out.println("   y^2 = (" + fmt(y) + ")^2 = " + fmt(y * y));

        step(3, "Add the squares");
        System.out.println("   x^2 + y^2 = " + fmt(x * x) + " + " + fmt(y * y) + " = " + fmt(sum));

        step(4, "Take the square root");
        String exact = exactSqrt(sum);
        System.out.println("   |z| = sqrt(" + fmt(sum) + ") = " + exact + (exact.contains("sqrt") ? " = " + fmt(r) : ""));
        System.out.println("   (Check: |z|^2 = z x conj(z) = " + fmt(sum) + ")");
        return r;
    }

    // =====================================================================
    //  8. ARGUMENT
    // =====================================================================
    public static double argument(double x, double y) {
        header("PRINCIPAL ARGUMENT of z = " + cx(x, y));
        if (isZero(x) && isZero(y)) {
            System.out.println("z = 0 has no argument (the angle of the origin is undefined).");
            return Double.NaN;
        }
        System.out.println("Rule: Arg(z) is the angle from the positive real axis, measured in (-180, 180] degrees.");
        System.out.println("      tan(theta) = y/x, but the calculator answer must be adjusted for the quadrant.");
        double th = argumentWork(x, y);
        answer("Arg(z) = " + fmt(th) + " deg");
        return th;
    }

    private static double argumentWork(double x, double y) {
        boolean xz = isZero(x), yz = isZero(y);
        double theta;
        int n;

        step(1, "Identify the real and imaginary parts");
        System.out.println("   x = " + fmt(x) + ",  y = " + fmt(y));

        step(2, "Locate z in the complex plane");
        if (xz || yz) {
            String where = yz ? (x > 0 ? "POSITIVE real axis" : "NEGATIVE real axis")
                              : (y > 0 ? "POSITIVE imaginary axis" : "NEGATIVE imaginary axis");
            theta = yz ? (x > 0 ? 0 : 180) : (y > 0 ? 90 : -90);
            System.out.println("   z lies on the " + where + ", so the angle can be read straight off the diagram.");
            n = 3;
        } else {
            System.out.println("   x " + (x > 0 ? ">" : "<") + " 0  and  y " + (y > 0 ? ">" : "<") + " 0   ->   " + locate(x, y));

            step(3, "Calculator value:  theta_ref = tan^-1(y/x)");
            double ref = Math.toDegrees(Math.atan(y / x));
            System.out.println("   theta_ref = tan^-1(" + fmt(y) + "/" + paren(x) + ") = tan^-1(" + fmt(y / x) + ") = " + fmt(ref) + " deg");
            System.out.println("   (A calculator only gives angles between -90 and 90 deg, so it is only correct in Quadrants I and IV.)");

            step(4, "Adjust for the quadrant");
            if (x > 0) {
                theta = ref;
                System.out.println("   Quadrant I or IV: no adjustment needed.   theta = " + fmt(theta) + " deg");
            } else if (y > 0) {
                theta = ref + 180;
                System.out.println("   Quadrant II: ADD 180 deg.        theta = " + fmt(ref) + " + 180 = " + fmt(theta) + " deg");
            } else {
                theta = ref - 180;
                System.out.println("   Quadrant III: SUBTRACT 180 deg.  theta = " + fmt(ref) + " - 180 = " + fmt(theta) + " deg");
            }
            n = 5;
        }

        step(n, "State the principal argument");
        System.out.println("   Arg(z) = " + fmt(theta) + " deg   (= " + fmt(Math.toRadians(theta)) + " radians)");
        System.out.println("   Other arguments: arg(z) = " + fmt(theta) + " + k(360) deg,  k = 0, +-1, +-2, ...");
        return theta;
    }

    // =====================================================================
    //  9. CARTESIAN -> POLAR
    // =====================================================================
    public static double[] cartesianToPolar(double x, double y) {
        header("CARTESIAN -> POLAR:  z = " + cx(x, y));
        if (isZero(x) && isZero(y)) {
            System.out.println("z = 0: r = 0 and the argument is undefined, so the polar form is simply 0.");
            return new double[]{0, Double.NaN};
        }
        System.out.println("Rule: z = x + iy = r cis(theta) = r(cos(theta) + i sin(theta))");
        System.out.println("      r = |z| = sqrt(x^2 + y^2)      theta = Arg(z)");

        System.out.println("\n>>> PART A: find r (the modulus)");
        double r = modulusWork(x, y);

        System.out.println("\n>>> PART B: find theta (the argument)");
        double th = argumentWork(x, y);

        System.out.println("\n>>> PART C: write the polar form");
        String rs = exactSqrt(x * x + y * y);
        System.out.println("   z = r cis(theta) = " + rs + " cis(" + fmt(th) + " deg)");
        System.out.println("     = " + rs + "(cos(" + fmt(th) + " deg) + i sin(" + fmt(th) + " deg))");

        answer(rs + " cis(" + fmt(th) + " deg)" + (rs.contains("sqrt") ? "     [r = " + fmt(r) + "]" : ""));
        return new double[]{r, th};
    }

    // =====================================================================
    //  10. POLAR -> CARTESIAN
    // =====================================================================
    public static double[] polarToCartesian(double r, double thetaDeg) {
        header("POLAR -> CARTESIAN:  z = " + fmt(r) + " cis(" + fmt(thetaDeg) + " deg)");
        if (r < 0) {
            System.out.println("The modulus r must be >= 0. Please try again with r >= 0.");
            return null;
        }
        System.out.println("Rule: r cis(theta) = r cos(theta) + i r sin(theta)   ->   x = r cos(theta),  y = r sin(theta)");

        double c = Math.cos(Math.toRadians(thetaDeg)), s = Math.sin(Math.toRadians(thetaDeg));
        double x = r * c, y = r * s;

        step(1, "Identify r and theta");
        System.out.println("   r = " + fmt(r) + ",   theta = " + fmt(thetaDeg) + " deg");

        step(2, "Find cos(theta) and sin(theta)   (calculator in DEGREE mode, 4 d.p.)");
        System.out.println("   cos(" + fmt(thetaDeg) + " deg) = " + fmt(c));
        System.out.println("   sin(" + fmt(thetaDeg) + " deg) = " + fmt(s));

        step(3, "Real part:  x = r cos(theta)");
        System.out.println("   x = " + fmt(r) + " x " + paren(c) + " = " + fmt(x));

        step(4, "Imaginary part:  y = r sin(theta)");
        System.out.println("   y = " + fmt(r) + " x " + paren(s) + " = " + fmt(y));

        step(5, "Write in Cartesian form  x + iy");
        System.out.println("   z = " + cx(x, y));

        answer(cx(x, y));
        return new double[]{x, y};
    }

    // =====================================================================
    //  11. REGIONS: DISC / CIRCLE  |z - z0| (op) r
    // =====================================================================
    public static void regionDisc(double x0, double y0, double r, String op) {
        String zt = distText(x0, y0);
        header("REGION:  " + zt + " " + op + " " + fmt(r));
        System.out.println("Rule: |z - z0| is the DISTANCE from z to the fixed point z0.");
        System.out.println("      |z - z0| = r is a circle with centre z0 and radius r.");

        step(1, "Read off the centre z0 and the radius r");
        System.out.println("   " + zt + " has the form |z - z0|   ->   z0 = " + cx(x0, y0) + "   i.e. the point (" + fmt(x0) + ", " + fmt(y0) + ")");
        System.out.println("   radius r = " + fmt(r));

        step(2, "Write it with z = x + iy   (|z - z0| = sqrt((x - x0)^2 + (y - y0)^2), then square both sides)");
        System.out.println("   (x - " + paren(x0) + ")^2 + (y - " + paren(y0) + ")^2 " + op + " " + fmt(r) + "^2");
        System.out.println("   " + shift("x", x0) + "^2 + " + shift("y", y0) + "^2 " + op + " " + fmt(r * r));

        step(3, "Describe the region");
        System.out.println("   " + discMeaning(op, x0, y0, r));

        step(4, "How to sketch it");
        System.out.println("   a) Plot the centre (" + fmt(x0) + ", " + fmt(y0) + ").");
        System.out.println("   b) Mark 4 points a distance r = " + fmt(r) + " from it: (" + fmt(x0 + r) + ", " + fmt(y0) + "), ("
                + fmt(x0 - r) + ", " + fmt(y0) + "), (" + fmt(x0) + ", " + fmt(y0 + r) + "), (" + fmt(x0) + ", " + fmt(y0 - r) + ").");
        System.out.println("   c) Draw the circle through them: " + (op.contains("=") ? "SOLID line (boundary included)." : "DASHED line (boundary NOT included)."));
        System.out.println("   d) Shade the " + (op.startsWith("<") ? "INSIDE." : "OUTSIDE."));
        System.out.println();
    }

    // =====================================================================
    //  12. REGIONS: HALF-PLANE  Re(z) (op) c   or   Im(z) (op) c
    // =====================================================================
    public static void regionHalfPlane(boolean real, double c, String op) {
        String part = real ? "Re(z)" : "Im(z)";
        String var = real ? "x" : "y";
        header("REGION:  " + part + " " + op + " " + fmt(c));
        System.out.println("Rule: for z = x + iy,  Re(z) = x  and  Im(z) = y.");

        step(1, "Rewrite using x and y");
        System.out.println("   " + part + " " + op + " " + fmt(c) + "   becomes   " + var + " " + op + " " + fmt(c));

        step(2, "Find the boundary line");
        System.out.println("   Boundary: " + var + " = " + fmt(c) + "   ->   a " + (real ? "VERTICAL" : "HORIZONTAL")
                + " line through (" + (real ? fmt(c) + ", 0" : "0, " + fmt(c)) + ")");

        step(3, "Decide which side to shade");
        boolean greater = op.startsWith(">");
        String side = real ? "to the " + (greater ? "RIGHT" : "LEFT") + " of the line"
                           : (greater ? "ABOVE" : "BELOW") + " the line";
        System.out.println("   " + var + " is " + (greater ? "larger" : "smaller") + " than " + fmt(c) + "  ->  shade the half-plane " + side + " " + var + " = " + fmt(c));
        System.out.println("   The line itself is " + (op.contains("=") ? "INCLUDED (draw it SOLID)." : "NOT included (draw it DASHED)."));

        answer("All z with " + part + " " + op + " " + fmt(c) + "  =  the half-plane " + side + " " + var + " = " + fmt(c));
    }

    // =====================================================================
    //  13. REGIONS: RING (ANNULUS)  r1 (op) |z - z0| (op) r2
    // =====================================================================
    public static void regionRing(double x0, double y0, double r1, double r2, boolean incInner, boolean incOuter) {
        String zt = distText(x0, y0);
        String lo = incInner ? " <= " : " < ", hi = incOuter ? " <= " : " < ";
        header("REGION:  " + fmt(r1) + lo + zt + hi + fmt(r2));
        System.out.println("Rule: split the double inequality into two separate conditions and combine them.");

        step(1, "Read off the centre and the two radii");
        System.out.println("   z0 = " + cx(x0, y0) + "  ->  centre (" + fmt(x0) + ", " + fmt(y0) + ")");
        System.out.println("   inner radius = " + fmt(r1) + ",   outer radius = " + fmt(r2));

        step(2, "Split into two inequalities");
        System.out.println("   (i)  " + zt + (incInner ? " >= " : " > ") + fmt(r1) + "   ->  " + (incInner ? "ON or OUTSIDE" : "strictly OUTSIDE") + " the circle of radius " + fmt(r1));
        System.out.println("   (ii) " + zt + (incOuter ? " <= " : " < ") + fmt(r2) + "   ->  " + (incOuter ? "ON or INSIDE" : "strictly INSIDE") + " the circle of radius " + fmt(r2));

        step(3, "Combine: points that satisfy BOTH");
        System.out.println("   The region is the ring (annulus) between the two circles.");
        System.out.println("   Inner circle (radius " + fmt(r1) + "): " + (incInner ? "SOLID (included)." : "DASHED (not included)."));
        System.out.println("   Outer circle (radius " + fmt(r2) + "): " + (incOuter ? "SOLID (included)." : "DASHED (not included)."));

        step(4, "Cartesian form");
        System.out.println("   " + fmt(r1 * r1) + lo + shift("x", x0) + "^2 + " + shift("y", y0) + "^2" + hi + fmt(r2 * r2));

        step(5, "How to sketch it");
        System.out.println("   Draw both circles centred at (" + fmt(x0) + ", " + fmt(y0) + ") and shade ONLY the band between them.");
        System.out.println();
    }

    // =====================================================================
    //  SHARED STEP: FOIL expansion of (a + bi)(c + di)
    // =====================================================================
    private static double[] expandProduct(double a, double b, double c, double d, String ind) {
        double first = a * c, outer = a * d, inner = b * c, last = b * d;

        System.out.println(ind + "(" + cx(a, b) + ")(" + cx(c, d) + ")");
        System.out.println(ind + "Use FOIL (First, Outer, Inner, Last):");
        System.out.println(ind + "   First : " + pad(paren(a) + " x " + paren(c)) + "= " + fmt(first));
        System.out.println(ind + "   Outer : " + pad(paren(a) + " x " + paren(d) + "i") + "= " + fmt(outer) + "i");
        System.out.println(ind + "   Inner : " + pad(paren(b) + "i x " + paren(c)) + "= " + fmt(inner) + "i");
        System.out.println(ind + "   Last  : " + pad(paren(b) + "i x " + paren(d) + "i") + "= " + fmt(last) + " i^2");
        System.out.println(ind + "Replace i^2 with -1:");
        System.out.println(ind + "   " + fmt(last) + " i^2 = " + fmt(last) + " x (-1) = " + fmt(-last));
        System.out.println(ind + "Collect like terms:");
        System.out.println(ind + "   Real part      = " + fmt(first) + " + " + paren(-last) + " = " + fmt(first - last));
        System.out.println(ind + "   Imaginary part = " + fmt(outer) + " + " + paren(inner) + " = " + fmt(outer + inner));
        return new double[]{first - last, outer + inner};
    }

    // =====================================================================
    //  FORMATTING HELPERS
    // =====================================================================
    private static void header(String title) {
        String bar = "=".repeat(Math.max(50, title.length() + 2));
        System.out.println(bar);
        System.out.println(" " + title);
        System.out.println(bar);
    }

    private static void step(int n, String text) {
        System.out.println("\nStep " + n + ": " + text);
    }

    private static void answer(String s) {
        System.out.println("\n>>> ANSWER:  " + s + "\n");
    }

    private static String pad(String t) {
        return String.format("%-22s", t);
    }

    private static String line(int len) {
        return "-".repeat(Math.max(3, len));
    }

    private static boolean isZero(double v) {
        return Math.abs(v) < EPS;
    }

    private static boolean isInt(double v) {
        return Math.abs(v - Math.rint(v)) < EPS;
    }

    /** Number to text: whole numbers have no decimals, others use up to 4 d.p. */
    private static String fmt(double v) {
        if (Math.abs(v) < 5e-5) return "0";
        if (isInt(v)) return String.valueOf((long) Math.rint(v));
        String s = String.format(Locale.US, "%.4f", v);
        s = s.replaceAll("0+$", "").replaceAll("\\.$", "");
        return s;
    }

    /** Wrap negatives in brackets so signs are never confusing: 5 + (-3). */
    private static String paren(double v) {
        return v < 0 && !fmt(v).equals("0") ? "(" + fmt(v) + ")" : fmt(v);
    }

    /** Complex number to text, e.g. 3 - 4i, 2i, -i, 5. */
    private static String cx(double x, double y) {
        if (isZero(y) || fmt(y).equals("0")) return fmt(x);
        double ay = Math.abs(y);
        String imag = fmt(ay).equals("1") ? "i" : fmt(ay) + "i";
        if (isZero(x) || fmt(x).equals("0")) return (y < 0 ? "-" : "") + imag;
        return fmt(x) + (y < 0 ? " - " : " + ") + imag;
    }

    /** sqrt(n) in simplest exact form when n is a whole number: sqrt(18) -> 3 sqrt(2). */
    private static String exactSqrt(double n) {
        if (!isInt(n) || n <= 0) return fmt(Math.sqrt(n));
        long inside = Math.round(n), outside = 1;
        for (long f = 2; f * f <= inside; f++) {
            while (inside % (f * f) == 0) {
                inside /= f * f;
                outside *= f;
            }
        }
        if (inside == 1) return String.valueOf(outside);
        return (outside == 1 ? "" : outside + " ") + "sqrt(" + inside + ")";
    }

    private static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    /** num/den reduced, e.g. 22/50 -> 11/25. */
    private static String fracStr(double num, double den) {
        long n = Math.round(num), d = Math.round(den);
        long g = gcd(n, d);
        if (g > 1) {
            n /= g;
            d /= g;
        }
        return d == 1 ? String.valueOf(n) : n + "/" + d;
    }

    /** (re + im i)/den as reduced fractions, e.g. 11/25 - (23/25)i. */
    private static String fracComplex(double re, double im, double den) {
        boolean reZero = isZero(re), imZero = isZero(im);
        if (imZero) return fracStr(re, den);
        String f = fracStr(Math.abs(im), den);
        String imag = f.equals("1") ? "i" : (f.contains("/") ? "(" + f + ")i" : f + "i");
        if (reZero) return (im < 0 ? "-" : "") + imag;
        return fracStr(re, den) + (im < 0 ? " - " : " + ") + imag;
    }

    /** |z - z0| as text, e.g. |z - (1 - 3i)|, or |z| when z0 = 0. */
    private static String distText(double x0, double y0) {
        if (isZero(x0) && isZero(y0)) return "|z|";
        String c = cx(x0, y0);
        return (c.contains(" ") || c.startsWith("-")) ? "|z - (" + c + ")|" : "|z - " + c + "|";
    }

    /** (x - 3) or (x + 3) or x. */
    private static String shift(String v, double c) {
        if (isZero(c)) return v;
        return "(" + v + (c > 0 ? " - " : " + ") + fmt(Math.abs(c)) + ")";
    }

    private static String discMeaning(String op, double x0, double y0, double r) {
        String centre = "(" + fmt(x0) + ", " + fmt(y0) + ")";
        switch (op) {
            case "<":  return "All points STRICTLY INSIDE the circle (centre " + centre + ", radius " + fmt(r) + "). An open disc - the circle itself is not included.";
            case "<=": return "All points INSIDE or ON the circle (centre " + centre + ", radius " + fmt(r) + "). A closed disc.";
            case ">":  return "All points STRICTLY OUTSIDE the circle (centre " + centre + ", radius " + fmt(r) + "). The circle itself is not included.";
            default:   return "All points ON or OUTSIDE the circle (centre " + centre + ", radius " + fmt(r) + ").";
        }
    }
}