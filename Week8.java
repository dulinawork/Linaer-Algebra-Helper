import java.util.InputMismatchException;
import java.util.Scanner;

public class Week8 {
    
    private static final String BOLD = "\u001B[1m";   // use to make the following text bold
    private static final String RESET = "\u001B[0m"; // use to reset the text style to normal in terminal

    private static Scanner sc = new Scanner(System.in);
    private static int x1, y1, z1, x2, y2, z2;

    public static void run() {
        int choice;

        do {
            printMenu();
            choice = readInt();
            System.out.println();

            switch (choice) {
                case 1: 
                    Vector P = new Vector(3);
                    System.out.println("Enter the coordinates of point P (x1, y1, z1):");
                    x1 = sc.nextInt();
                    y1 = sc.nextInt();
                    z1 = sc.nextInt();
                    P.setComponent(0, x1);
                    P.setComponent(1, y1);
                    P.setComponent(2, z1);
                    Vector Q = new Vector(3);
                    System.out.println("Enter the coordinates of point Q (x2, y2, z2):");
                    x2 = sc.nextInt();
                    y2 = sc.nextInt();
                    z2 = sc.nextInt();
                    Q.setComponent(0, x2);
                    Q.setComponent(1, y2);
                    Q.setComponent(2, z2);
                    getEquationOfLine(P, Q);
                    break;

                case 2:
                    P = new Vector(3);
                    System.out.println("Enter the coordinates of point P (x1, y1, z1):");
                    x1 = sc.nextInt();
                    y1 = sc.nextInt();
                    z1 = sc.nextInt();
                    P.setComponent(0, x1);
                    P.setComponent(1, y1);
                    P.setComponent(2, z1);
                    Q = new Vector(3);
                    System.out.println("Enter the coordinates of point Q (x2, y2, z2):");
                    x2 = sc.nextInt();
                    y2 = sc.nextInt();
                    z2 = sc.nextInt();
                    Q.setComponent(0, x2);
                    Q.setComponent(1, y2);
                    Q.setComponent(2, z2);
                    getEquationOfLine(P, Q); // printed the normal way as welll just to make the output more sunderstandabl =e 
                    EquationINParametricForm(P, Q);
                    break;

                case 3:
                    P = new Vector(3);
                    System.out.println("Enter the coordinates of point P (x1, y1, z1):");
                    x1 = sc.nextInt();
                    y1 = sc.nextInt();
                    z1 = sc.nextInt();
                    P.setComponent(0, x1);
                    P.setComponent(1, y1);
                    P.setComponent(2, z1);
                    Q = new Vector(3);
                    System.out.println("Enter the coordinates of point Q (x2, y2, z2):");
                    x2 = sc.nextInt();
                    y2 = sc.nextInt();
                    z2 = sc.nextInt();
                    Q.setComponent(0, x2);
                    Q.setComponent(1, y2);
                    Q.setComponent(2, z2);
                    getEquationOfLine(P, Q); // printed the normal way as welll just to make the output more sunderstandabl =e 
                    EquationINCartesianForm(P, Q);
                    break;

                case 4:
                    case4();
                    break;

                case 5:
                    inputAndCheckLines(); //  skew or parallel or intersecting
                    break;

                case 6:
                    // Calculate the closest distance between two lines
                    Vector r0 = readVector("Line 1: point r0 on the line (x y z): ");
                    Vector a  = readVector("Line 1: direction vector a (x y z): ");
                    Vector s0 = readVector("Line 2: point s0 on the line (x y z): ");
                    Vector b  = readVector("Line 2: direction vector b (x y z): ");
                    double distance =   closestDistanceBetweenLines(r0, a, s0, b);
                    System.out.println("The closest distance between the two lines is: " + distance);
                    
                    break;

                case 7:
                    Vector p = readVector("Enter a point on the plane (x y z): ");
                    Vector q = readVector("Enter another point on the plane (x y z): ");
                    Vector n = calculateNormalVector(p, q);
                    System.out.println(BOLD + "Equation of the plane: " + RESET);
                    EquationOfaPlane( n,  p,  q);
                    break;

                case 8:
                    Vector normal = readVector("Enter the normal vector of the plane (x y z): ");
                    Vector pointOnPlane = readVector("Enter a point on the plane (x y z): ");
                    Vector pointToMeasure = readVector("Enter the point to measure the distance from (x y z): ");
                    double distanceToPlane = distanceFromPointToPlane(normal, pointOnPlane, pointToMeasure);
                    System.out.println("Distance from the point to the plane: " + distanceToPlane); 
                    break;

                case 9:
                    Vector normal1 = readVector("Enter the normal vector of the first plane (x y z): ");
                    Vector pointOnPlane1 = readVector("Enter a point on the first plane (x y z): ");
                    Vector normal2 = readVector("Enter the normal vector of the second plane (x y z): ");
                    Vector pointOnPlane2 = readVector("Enter a point on the second plane (x y z): ");
                    double distanceBetweenPlanes = distanceBetweenPlanes(normal1, pointOnPlane1, normal2, pointOnPlane2);
                    System.out.println("Distance between the two planes: " + distanceBetweenPlanes);
                    break;

                case 10:
                    // Calculate the distance between a plane and a line
                    Vector normald = readVector("Enter the normal vector of the plane (x y z): ");
                    Vector pointOnPlaned = readVector("Enter a point on the plane (x y z): ");
                    Vector pointOnLine = readVector("Enter a point on the line (x y z): ");
                    Vector direction = readVector("Enter the direction vector of the line (x y z): ");
                    double distanceBetweenPlaneAndLine = distanceBetweenPlaneAndLine(normald, pointOnPlaned, pointOnLine, direction);
                    System.out.println("Distance between the plane and the line: " + distanceBetweenPlaneAndLine);
                    break;

                case 0:
                    System.out.println("Returning to the main menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number from 0 to 10.");
            }

        } while (choice != 0);
    }

    // ---------------------------------------------------------------
    // Menu
    // ---------------------------------------------------------------
    private static void printMenu() {
        System.out.println("\n==============================================");
        System.out.println("   WEEK 4 - Vectors & Introduction to Matrices");
        System.out.println("================================================");
        System.out.println("  1.  Equation of a Line");
        System.out.println("  2.  Equation of a Line in Parametric Form ");
        System.out.println("  3.  Equation of a Plane in cartesian form");
        System.out.println("  4.  Distance from a point to a line ");
        System.out.println("  5.  Check if 2 lines are Skew, Parallel or Intersecting");
        System.out.println("  6.  Calculate the closest distance between L1 and L2");
        System.out.println("  7.  Calculate the equation of a plane");
        System.out.println("  8.  Calculate the distance from a point to a plane");
        System.out.println("  9.  Calculate the distance between two planes");
        System.out.println(" 10.  Calculate the distance between a planes and a line");
        System.out.println("  0.  Return to Main Menu");
        System.out.println("================================================");
        System.out.print("Enter your choice: ");
    }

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


    //=================================================================//
    //     calculations for week 8                                   //
    //=================================================================//

    public static void getEquationOfLine(Vector P, Vector Q) {
        System.out.println("Equation : r=r0 + ta");
        System.out.println("Where r0 is a point on the line and a is the direction vector.");

        Vector a = new Vector(3);
        a.setComponent(0, Q.getComponent(0) - P.getComponent(0));
        a.setComponent(1, Q.getComponent(1) - P.getComponent(1));
        a.setComponent(2, Q.getComponent(2) - P.getComponent(2));   

        System.out.println("The direction vector is: " + a);
        System.out.println("The equation of the line is: r = " + P + " + t(" + a + ")");


    }

    public static void EquationINParametricForm(Vector P, Vector Q) {
        System.out.println("Equation : x=x0 + ta, y=y0 + tb, z=z0 + tc");
        System.out.println("Where (x0, y0, z0) is a point on the line and (a, b, c) is the direction vector.");

        Vector a = new Vector(3);
        a.setComponent(0, Q.getComponent(0) - P.getComponent(0));
        a.setComponent(1, Q.getComponent(1) - P.getComponent(1));
        a.setComponent(2, Q.getComponent(2) - P.getComponent(2));   

        System.out.println("The direction vector is: " + a);
        System.out.println("The equation of the line in parametric form is: ");
        System.out.println("x = " + P.getComponent(0) + " + t(" + a.getComponent(0) + ")");
        System.out.println("y = " + P.getComponent(1) + " + t(" + a.getComponent(1) + ")");
        System.out.println("z = " + P.getComponent(2) + " + t(" + a.getComponent(2) + ")");
    }

    private static void EquationINCartesianForm(Vector P, Vector Q) {
        System.out.println("Equation : (x-x0)/a = (y-y0)/b = (z-z0)/c");
        System.out.println("Where (x0, y0, z0) is a point on the line and (a, b, c) is the direction vector.");

        Vector a = new Vector(3);
        a.setComponent(0, Q.getComponent(0) - P.getComponent(0));
        a.setComponent(1, Q.getComponent(1) - P.getComponent(1));
        a.setComponent(2, Q.getComponent(2) - P.getComponent(2));   

        System.out.println("The direction vector is: " + a);
        System.out.println("The equation of the line in cartesian form is: ");
        System.out.println("(x - " + P.getComponent(0) + ")/" + a.getComponent(0) + " = (y - " + P.getComponent(1) + ")/" + a.getComponent(1) + " = (z - " + P.getComponent(2) + ")/" + a.getComponent(2));
    }

    public static double distanceFromPointToLine(Vector r0, Vector a, Vector P) {
        double ax = a.getComponent(0);
        double ay = a.getComponent(1);
        double az = a.getComponent(2);

        double vx = P.getComponent(0) - r0.getComponent(0);
        double vy = P.getComponent(1) - r0.getComponent(1);
        double vz = P.getComponent(2) - r0.getComponent(2);

        double crossX = vy * az - vz * ay;
        double crossY = vz * ax - vx * az;
        double crossZ = vx * ay - vy * ax;

        double crossLength = Math.sqrt(
                crossX * crossX + crossY * crossY + crossZ * crossZ);
        double directionLength = Math.sqrt(ax * ax + ay * ay + az * az);

        if (directionLength == 0) {
            throw new IllegalArgumentException("The direction vector cannot be zero.");
        }

        double distance = crossLength / directionLength;
        System.out.println("Distance from the point to the line: " + distance);
        return distance;
    }



    private static String classifyLines(Vector r0, Vector a, Vector s0, Vector b) {
        double ax = a.getComponent(0), ay = a.getComponent(1), az = a.getComponent(2);
        double bx = b.getComponent(0), by = b.getComponent(1), bz = b.getComponent(2);

        if ((ax == 0 && ay == 0 && az == 0) ||
            (bx == 0 && by == 0 && bz == 0)) {
            throw new IllegalArgumentException("A direction vector cannot be zero.");
        }

        // a × b
        double cx = ay * bz - az * by;
        double cy = az * bx - ax * bz;
        double cz = ax * by - ay * bx;

        // Parallel when a × b is the zero vector.
        if (cx == 0 && cy == 0 && cz == 0) {
            return "The lines are parallel (or they are the same line).";
        }

        // (s0 - r0) · (a × b)
        double dx = s0.getComponent(0) - r0.getComponent(0);
        double dy = s0.getComponent(1) - r0.getComponent(1);
        double dz = s0.getComponent(2) - r0.getComponent(2);

        double tripleProduct = dx * cx + dy * cy + dz * cz;

        if (tripleProduct == 0) {
            return "The lines intersect.";
        } else {
            return "The lines are skew.";
        }
    }
    public static double closestDistanceBetweenLines(Vector r0, Vector a, Vector s0, Vector b) {

        System.out.println("Calculating the closest distance between two lines...");

        System.out.println("Line 1: r = " + r0 + " + t(" + a + ")");
        System.out.println("Line 2: s = " + s0 + " + u(" + b + ")");
        System.out.println("Equatoin is d =|PQ->.n^ |"); 
        double ax = a.getComponent(0), ay = a.getComponent(1), az = a.getComponent(2);
        double bx = b.getComponent(0), by = b.getComponent(1), bz = b.getComponent(2);

        // a × b
        double cx = ay * bz - az * by;
        double cy = az * bx - ax * bz;
        double cz = ax * by - ay * bx;

        // (s0 - r0) · (a × b)
        double dx = s0.getComponent(0) - r0.getComponent(0);
        double dy = s0.getComponent(1) - r0.getComponent(1);
        double dz = s0.getComponent(2) - r0.getComponent(2);

        double tripleProduct = dx * cx + dy * cy + dz * cz;

        // Length of the cross product |a × b|
        double crossLength = Math.sqrt(cx * cx + cy * cy + cz * cz);

        if (crossLength == 0) {
            throw new IllegalArgumentException("The lines are parallel; closest distance is undefined.");
        }

        return Math.abs(tripleProduct) / crossLength;
    }



    public static double EquationOfaPlane(Vector n, Vector p, Vector q){
        // n is the normal vector to the plane , p and q are points on the plane

        System.out.println("Calculating the equation of a plane...");
        System.out.println("Equation is n.(r-r0) = 0");

        // Calculate the equation of the plane


        System.out.println("The equation of the plane is: " + n.getComponent(0) + "(x - " + p.getComponent(0) + ") + " +
                n.getComponent(1) + "(y - " + p.getComponent(1) + ") + " +
                n.getComponent(2) + "(z - " + p.getComponent(2) + ") = 0");

        
        //re aramge 
        System.out.println(BOLD + "Rearranging the equation: aX + bY + cZ = d" + RESET );
        System.out.println(n.getComponent(0) + "x + " + n.getComponent(1) + "y + " + n.getComponent(2) + "z = " +
                (n.getComponent(0) * p.getComponent(0) + n.getComponent(1) * p.getComponent(1) + n.getComponent(2) * p.getComponent(2)));

        return 0;
    }


    private static Vector calculateNormalVector(Vector p, Vector q) {
        // Calculate the direction vector from p to q
        Vector direction = new Vector(3);
        direction.setComponent(0, q.getComponent(0) - p.getComponent(0));
        direction.setComponent(1, q.getComponent(1) - p.getComponent(1));
        direction.setComponent(2, q.getComponent(2) - p.getComponent(2));

        // The normal vector can be any vector that is not parallel to the direction vector.
        // For simplicity, we can choose a vector that is perpendicular to the direction vector.
        // One way to find such a vector is to swap two components and negate one of them.
        Vector normal = new Vector(3);
        normal.setComponent(0, -direction.getComponent(1)); // Negate y component
        normal.setComponent(1, direction.getComponent(0));  // Swap x and y components
        normal.setComponent(2, 0); // Set z component to 0 for simplicity

        return normal;
    }

    public static double distanceFromPointToPlane(Vector n, Vector p, Vector P) {
        // n is the normal vector to the plane, p is a point on the plane, and P is the point from which we want to measure the distance.

        // Calculate the vector from point p to point P
        Vector pToP = new Vector(3);
        pToP.setComponent(0, P.getComponent(0) - p.getComponent(0));
        pToP.setComponent(1, P.getComponent(1) - p.getComponent(1));
        pToP.setComponent(2, P.getComponent(2) - p.getComponent(2));

        // Calculate the dot product of n and pToP
        double dotProduct = n.getComponent(0) * pToP.getComponent(0) +
                            n.getComponent(1) * pToP.getComponent(1) +
                            n.getComponent(2) * pToP.getComponent(2);

        // Calculate the length of the normal vector n
        double normalLength = Math.sqrt(n.getComponent(0) * n.getComponent(0) +
                                        n.getComponent(1) * n.getComponent(1) +
                                        n.getComponent(2) * n.getComponent(2));

        // The distance from point P to the plane is given by |dotProduct| / |n|
        double distance = Math.abs(dotProduct) / normalLength;

        System.out.println("Distance from point to plane: " + distance);
        return distance;
    }

    public static double distanceBetweenPlanes(Vector n1, Vector p1, Vector n2, Vector p2) {
        // n1 and n2 are the normal vectors of the two planes, p1 and p2 are points on the respective planes.

        // Check if the planes are parallel by comparing their normal vectors
        double crossX = n1.getComponent(1) * n2.getComponent(2) - n1.getComponent(2) * n2.getComponent(1);
        double crossY = n1.getComponent(2) * n2.getComponent(0) - n1.getComponent(0) * n2.getComponent(2);
        double crossZ = n1.getComponent(0) * n2.getComponent(1) - n1.getComponent(1) * n2.getComponent(0);

        if (crossX == 0 && crossY == 0 && crossZ == 0) {
            // The planes are parallel
            // Calculate the distance between the two planes using a point from one plane and the normal vector of the other plane
            return distanceFromPointToPlane(n1, p1, p2);
        } else {
            throw new IllegalArgumentException("The planes are not parallel; distance is undefined.");
        }
    }

    public static double distanceBetweenPlaneAndLine(Vector n, Vector p, Vector r0, Vector a) {
        // n is the normal vector of the plane, p is a point on the plane,
        // r0 is a point on the line, and a is the direction vector of the line.

        // Check if the line is parallel to the plane by checking if the dot product of n and a is zero
        double dotProduct = n.getComponent(0) * a.getComponent(0) +
                            n.getComponent(1) * a.getComponent(1) +
                            n.getComponent(2) * a.getComponent(2);

        if (dotProduct == 0) {
            // The line is parallel to the plane
            // Calculate the distance from point r0 on the line to the plane
            return distanceFromPointToPlane(n, p, r0);
        } else {
            throw new IllegalArgumentException("The line is not parallel to the plane; distance is undefined.");
        }
    }

    // --------------------Helper method to calculate the length of a vector--------------------

    private static void case4(){

        System.out.println("Distance from a point to a line");
        System.out.println("Enter two points on the line (x, y, z).");

        Vector r0 = new Vector(3);
        System.out.print("Enter the first line point r0 (x, y, z): ");
        r0.setComponent(0, sc.nextInt());
        r0.setComponent(1, sc.nextInt());
        r0.setComponent(2, sc.nextInt());

        Vector linePoint2 = new Vector(3);
        System.out.print("Enter the second line point (x, y, z): ");
        linePoint2.setComponent(0, sc.nextInt());
        linePoint2.setComponent(1, sc.nextInt());
        linePoint2.setComponent(2, sc.nextInt());

        // The direction vector a points from r0 to the second line point.
        Vector a = new Vector(3);
        a.setComponent(0, linePoint2.getComponent(0) - r0.getComponent(0));
        a.setComponent(1, linePoint2.getComponent(1) - r0.getComponent(1));
        a.setComponent(2, linePoint2.getComponent(2) - r0.getComponent(2));

        Vector point = new Vector(3);
        System.out.print("Enter the point P to measure the distance from (x, y, z): ");
        point.setComponent(0, sc.nextInt());
        point.setComponent(1, sc.nextInt());
        point.setComponent(2, sc.nextInt());

        double distance = distanceFromPointToLine(r0, a, point);
        System.out.println("Distance = " + distance);
    }

     private static void inputAndCheckLines() {
        System.out.println("Enter each vector's three coordinates, separated by spaces.");

        Vector r0 = readVector("Line 1: point r0 on the line (x y z): ");
        Vector a  = readVector("Line 1: direction vector a (x y z): ");
        Vector s0 = readVector("Line 2: point s0 on the line (x y z): ");
        Vector b  = readVector("Line 2: direction vector b (x y z): ");

        System.out.println(classifyLines(r0, a, s0, b));
    }

    private static Vector readVector(String prompt) {
        System.out.print(prompt);

        Vector v = new Vector(3);
        v.setComponent(0, sc.nextInt());
        v.setComponent(1, sc.nextInt());
        v.setComponent(2, sc.nextInt());

        return v;
    }


    

}
