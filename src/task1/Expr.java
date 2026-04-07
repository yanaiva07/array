package task1;

public sealed interface Expr {

    double evaluate();

    record Constant(double value) implements Expr {
        public double evaluate() {
            return value;
        }
        public String toString() {
            return String.valueOf(value); //valueOf метод который превращает все в строку

        }
    }
    record Negate(Expr expr) implements Expr {
        public double evaluate() {
            return -expr.evaluate();
        }
        public String toString() {
            return "(-" + expr + ")";
        }
    }
    record Exponent(Expr num, int power) implements Expr {
        public double evaluate() {
            return Math.pow(num.evaluate(), power);
        }
        public String toString() {
            return "(" + num + "^" + power + ")";
        }

    }
    record Addition(Expr expr1, Expr expr2) implements Expr {
        public double evaluate() {
            return expr1.evaluate() + expr2.evaluate();
        }
        public String toString() {
            return "(" + expr1 + " + " + expr2 + ")";
        }
    }

    record Multiplication(Expr expr1, Expr expr2) implements Expr {
        public double evaluate() {
            return expr1.evaluate() * expr2.evaluate();
        }
        public String toString() {
            return "(" + expr1 + " * " + expr2 + ")";
        }
    }

    static void main() {
        var two = new Constant(2);
        var four = new Constant(4);
        var negOne = new Negate(new Constant(1));
        var sumTwoFour = new Addition(two, four);
        var mult = new Multiplication(sumTwoFour, negOne);
        var exp = new Exponent(mult, 2);
        var res = new Addition(exp, new Constant(1));

        System.out.println(res + " = " + res.evaluate());
    }
}