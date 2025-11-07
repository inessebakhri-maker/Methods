public class job04 {
    public static void main(String[] args) {

        int result = calcule(45, '+', 5);
        System.out.println("resultat : " + result);
    }

    public static int calcule(int a, char x, int b) {
        int result = 0;
        if (x == '+') ;
        result = a + b;
        if (x == '-') {
            result = a - b;
        }
        if (x == '*') {
            result = a * b;
        }
        if (x == '/') {
            result = a / b;
        }
        if (x == '%') {
            result = a % b;
        }
        return result;
    }

}
