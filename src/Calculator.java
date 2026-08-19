public class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    double add(double a, double b) {   // different parameter types

        return a + b;
    }
    int add(int a, int b, int c) {     // different number of parameters
        return a + b + c;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3));
        System.out.println(calc.add(2.5, 3.5));
        System.out.println(calc.add(1, 2, 3));
    }

    public int subtract(int i, int i1) {
        return i;
    }
}


