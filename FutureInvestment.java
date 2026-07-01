public class FutureInvestment {

    static double futureValue(double amount, double rate, int years) {
        return amount * Math.pow(1 + rate / 100, years);
    }

    public static void main(String[] args) {

        double amount = 1000;
        double rate = 10;
        int years = 5;

        double result = futureValue(amount, rate, years);

        System.out.println("Future Investment Value = " + result);
    }
}
