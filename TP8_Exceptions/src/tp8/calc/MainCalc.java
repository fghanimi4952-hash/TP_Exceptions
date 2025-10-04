package tp8.calc;

import tp8.util.LoggerUtil;

public class MainCalc {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        try {
            System.out.println("10 / 2 = " + calc.div(10, 2));
            System.out.println("10 / 0 = " + calc.div(10, 0));
        } 
        catch (ArithmeticException e) {
            System.err.println("Erreur de calcul : " + e.getMessage());
            LoggerUtil.logError("Erreur dans MainCalc", e);
        } 
        finally {
            System.out.println("Fin du calcul.");
        }
    }
}
