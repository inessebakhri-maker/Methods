public class Exemple {

    public static void main(String[] args) {
    affiche("esteban");
    affiche("inesse");

    affiche2();

    int z = sustraction(6, 3);
    System.out.println("resultat = " + z);

    System.out.println(sustraction(8, 4));

        System.out.println(estMajeur(20));
}

    public static int sustraction(int a, int b) {
        int resultat = a - b;
        return resultat;
    }

    public static String estMajeur(int age) {
        // 20
        if (age < 18) {
            return "Mineur";
        } else {
            return "Majeur";
        }
    }



    public static void affiche(String prenom) {

        System.out.println("Hello " + prenom);

    }

    public static void affiche2(){
        System.out.println("Hello World");
    }


}

