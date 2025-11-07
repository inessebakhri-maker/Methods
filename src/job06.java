public class job06 {
    public static void main(String[] args) {
        String x = leetSpeak("inesse");
        System.out.println(x);
    }

    public static String leetSpeak(String str) {
char [] arr = str.toCharArray();
String x = "";
for(char c : arr ) {
    if (c == 'e') {
        x += '3';
    }
    else if (c == 's') {
        x += '5';
    }
    else {
        x += c;
    }

}
        return x;
    }
}