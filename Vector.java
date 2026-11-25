// Creates a object for a vector in n space , where n is the number of dimensions.

public class Vector {
    
    private int n ;
    private int [] components;


    public Vector(int n) {
        this.n = n;
        components = new int[n];
    }

    public void setComponent(int index, int value) {
        if (index >= 0 && index < n) {
            components[index] = value;
        } else {
            throw new IndexOutOfBoundsException("Index out of bounds for vector of dimension " + n);
        }
    }

    public int getComponent(int index) {
        if (index >= 0 && index < n) {
            return components[index];
        } else {
            throw new IndexOutOfBoundsException("Index out of bounds for vector of dimension " + n);
        }
    }

    public int getDimension() {
        return n;
    }

    public double length() {
        double sumOfSquares = 0;
        for (int i = 0; i < n; i++) {
            sumOfSquares += components[i] * components[i];
        }
        return Math.sqrt(sumOfSquares);
    }
    
}
