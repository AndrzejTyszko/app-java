public class Main {
    public static void main(String[] args) {
        int[] oceny = {5, 4, 3, 2, 4};
        int suma = 0;
        for (int i = 0; i < oceny.length; i++) {
            suma += oceny[i];
        }
        double srednia = (double) suma / oceny.length;
        System.out.println("Srednia ocen: " + srednia);
        if (srednia >= 3.0) {
            System.out.println("Zaliczone");
        } else {
            System.out.println("Niezaliczone");
        }
    }
}
