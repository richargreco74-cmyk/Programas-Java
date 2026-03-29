public class Main {

    // ==================== 1. FIZZBUZZ ====================
    public static void fizzBuzz() {
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }

    // ==================== 2. REVERSE STRING + PALÍNDROMO ====================
    public static String reverse(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    public static String reverseManual(String str) {
        char[] chars = str.toCharArray();
        int left = 0, right = chars.length - 1;
        
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }

    public static boolean isPalindrome(String str) {
        String cleaned = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return cleaned.equals(reverse(cleaned));
    }

    // ==================== 3. SINGLE NUMBER (XOR) ====================
    public static int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }

    // ==================== MÉTODO MAIN ====================
    public static void main(String[] args) {
        System.out.println("=== EJERCICIOS DE ENTREVISTA JAVA ===\n");

        // 1. FizzBuzz
        System.out.println("1. FIZZBUZZ (primeros 20 números):");
        for (int i = 1; i <= 20; i++) {   // Mostramos solo 20 para no saturar la salida
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print("FizzBuzz ");
            } else if (i % 3 == 0) {
                System.out.print("Fizz ");
            } else if (i % 5 == 0) {
                System.out.print("Buzz ");
            } else {
                System.out.print(i + " ");
            }
        }
        System.out.println("\n");

        // 2. Reverse String y Palíndromo
        String texto = "Anita lava la tina";
        System.out.println("2. CADENA INVERTIDA:");
        System.out.println("Original   : " + texto);
        System.out.println("Invertida  : " + reverse(texto));
        System.out.println("Es palíndromo: " + isPalindrome(texto) + "\n");

        // 3. Single Number
        int[] arr = {4, 1, 2, 1, 2, 3, 3};
        System.out.println("3. SINGLE NUMBER:");
        System.out.println("Array: [4, 1, 2, 1, 2, 3, 3]");
        System.out.println("Número que aparece una sola vez: " + singleNumber(arr));
    }
}