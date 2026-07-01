public class ArmstrongNumbers {
    public static void main(String[] args) {
        System.out.println("Armstrong numbers between 1 and 1000 are:");
        
        for (int i = 1; i <= 1000; i++) {
            if (isArmstrong(i)) {
                System.out.println(i);
            }
        }
    }

    
    public static boolean isArmstrong(int num) {
        int originalNum = num;
        int sum = 0;
        
        
        int digits = String.valueOf(num).length();
        
        int temp = num;
        while (temp > 0) {
            int lastDigit = temp % 10;
            
            sum += Math.pow(lastDigit, digits);
            temp /= 10;
        }
        
        return sum == originalNum;  
    }
}


  