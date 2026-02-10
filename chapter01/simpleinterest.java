public class simpleinterest {
    public static void main(String[] args) {
        double principal = 1000.0; // Example principal amount
        double rate = 5.0; // Example annual interest rate in percentage
        double time = 3.5; // Example time in years
        
        double simpleInterest = (principal * rate * time) / 100; // Simple Interest formula: SI = (P * R * T) / 100
        System.out.println("The simple interest for the given principal, rate, and time is: " + simpleInterest);
    }
}
