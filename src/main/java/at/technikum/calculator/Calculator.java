package at.technikum.calculator;

public class Calculator {


    public int add(int a, int b) {
        return a + b;
    }

    public double div(double a, double b) {

        if (b == 0.0) {
            throw new IllegalArgumentException("b cant be 0");
        }

        return a / b;
    }

}
