import java.util.List;

public class Main {
    public static <T extends Number> void countNumbers(List<T> numbers){
        int evencount =0,oddCoount=0,palindrom=0,prime=0;
        for(T number:numbers){
            if(isEvenNumber(number)){
                evencount++;
            }
            else if(isOddNumber(number)){
                oddCoount++;
            }  if (isPrime(number)) {
                prime++;
            }  if (isPalindrome(number)) {
                palindrom++;
            }
        }

        System.out.println("Original list :"+numbers);
        System.out.println("even :"+evencount);
        System.out.println("Odd :"+oddCoount);
        System.out.println("prime :"+prime);
        System.out.println("Palindrome:"+palindrom);
    }
    private static <T extends Number>int reverse(T number){
        int reverse =0;
        int n = number.intValue();
        while(n>0){
            reverse = reverse*10 +n%10;
            n=n/10;
        }
        return reverse;
    }
    private static <T extends Number>boolean isPalindrome(T numbers){
        int reversnum= reverse(numbers);
        int n = numbers.intValue();
        if(reversnum == n){
            return true;
        }
        else
            return false;
    }

    public static void main(String[] args) {

    }
}