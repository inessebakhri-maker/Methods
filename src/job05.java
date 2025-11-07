public class job05 {
    // "Toulon a la carte" 'l'

    public static void main(String[] args) {
        int i = occurrences("Toulon à la carte",'l');
        System.out.println("nombre de 'l' dans la phrase : " + i);
    }
    public static int occurrences(String a, char c) {
        int count = 0;
        char[] arr = a.toCharArray();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == c) {
                count++;
            }

        }

return count ;

    }
}

