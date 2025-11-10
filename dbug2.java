import java.util.*;
public class dbug2 {
      // 1️⃣ Even or Odd Checker (buggy)
    //   public static void evenOdd(int num){
    //     if(num % 2 = 0){   // ❌ should be ==
    //         System.out.println("Even");
    //     }else{
    //         System.out.println("Odd");
    //     }
    // }

    // public static void evenOdd(int num){
    //     if(num % 2 == 0){
    //         System.out.println("Even");
    //     }else{
    //         System.out.println("Odd");
    //     }
    // }

    //  // 1️⃣ Check Leap Year
    //  public static boolean isLeap(int year){
    //     if(year % 4 == 0 && year % 100 == 0 || year % 400 == 0){
    //         return true;
    //     }
    //     return false;
    // }

    // public static boolean isLeap(int year){
    //     if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)){
    //         return true;
    //     }
    //     return false;
    // }

    //   // 2️⃣ Count Vowels in a String
    //   public static int countVowels(String str){
    //     int count = 0;
    //     for(int i = 0; i <= str.length(); i++){
    //         char ch = str.charAt(i);
    //         if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
    //             count++;
    //         }
    //     }
    //     return count;
    // }

    // public static int countVowels(String str){
    //     int count = 0;
    //     for(int i = 0; i < str.length(); i++){
    //         char ch = str.charAt(i);
    //         if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
    //             count++;
    //         }
    //     }
    //     return count;
    // }


     // 3️⃣ Factorial using Loop
    //  public static int factorial(int n){
    //     int fact = 0;
    //     for(int i = 1; i < n; i++){
    //         fact = fact * i;
    //     }
    //     return fact;
    // }

    // public static int factorial(int n){
    //     int fact = 1;
    //     for(int i =1; i <=n; i++ ){
    //         fact = fact * i;
    //     }
    //     return fact;
    // }


      // 4️⃣ Check Prime Range
    //   public static void primeRange(int n){
    //     for(int i = 2; i <= n; i++){
    //         if(isPrime(i)){
    //             System.out.print(i);
    //         }
    //     }
    // }

    // public static void primeRange(int n){
    //     for(int i = 2; i <= n; i++){
    //         if(isPrime(i)){
    //             System.out.println(i);
    //         }
    //     }
    // }


     // 5️⃣ Find LCM of Two Numbers
    //  public static int lcm(int a, int b){
    //     int max = (a > b) ? b : a;
    //     while(true){
    //         if(max % a == 0 && max % b == 0){
    //             return max;
    //         }
    //         max++;
    //     }
    // }

    // public static int lcm(int a, int b){
    //     int max = (a > b) ? a : b;
    //     while(true){
    //         if(max % a == b && max % b == 0){
    //             return max;
    //         }
    //         max++;
    //     }
    // }

     // 6️⃣ Find Sum of Array Elements
    //  public static int sumArr(int arr[]){
    //     int sum = 0;
    //     for(int i = 1; i < arr.length; i++){
    //         sum += arr[i];
    //     }
    //     return sum;
    // }

    public static int sumArr(int arr[]){
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
        }
        return sum;
    }

    // // 7️⃣ Check if String is Palindrome
    // public static boolean strPalindrome(String s){
    //     String rev = "";
    //     for(int i = s.length(); i >= 0; i--){
    //         rev += s.charAt(i);
    //     }
    //     return s == rev;
    // }

    // public static boolean strPalindrome(String s){
    //     String rev = "";
    //     for(int i = s.length() - 1; i >= 0; i--){
    //         rev += s.charAt(i);
    //     }
    //     return s.equals(rev);
    // }

      // 8️⃣ Count Digits of a Number
    //   public static int countDigits(int n){
    //     int count = 1;
    //     while(n != 0){
    //         n = n / 10;
    //     }
    //     return count;
    // }

    // public static int countDigits(int n ){
    //     if(n == 0) return 1;
    //     int count = 0;
    //     while(n != 0){
    //         n = n / 10;
    //         count++;
    //     }
    //     return count;
    // }

     // 9️⃣ Calculate nCr (Combination)
    //  public static int nCr(int n, int r){
    //     return factorial(n) / factorial(r) * factorial(n - r);
    // }

    // public static int nCr(int n, int r){
    //     return factorial(n) / (factorial(r) * factorial(n-r));
    // }

    // 🔟 Check Perfect Number
//     public static boolean perfectNumber(int n){
//         int sum = 0;
//         for(int i = 1; i <= n; i++){
//             if(n % i == 0){
//                 sum += i;
//             }
//         }
//         if(sum == n){
//             return true;
//         }
//         return false;
//     }
// }

    // public static boolean perfectNumber(int n){
    //     int sum = 0;
    //     for(int i = 1; i < n; i++){
    //         if(n % i == 0){
    //             sum+=i;
    //         }
    //     }
    //     if(sum == n){
    //         return true;
    //     }
    //     return false;
    // }









    public static void main(String[] args){
        // System.out.println(countVowels("aieou"));
        // System.out.println(factorial(5));
        // System.out.println(strPalindrome("chetan"));
        // System.out.println(countDigits(123));

    }


}
