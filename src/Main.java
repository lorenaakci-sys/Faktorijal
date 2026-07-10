public class Main {
    static void main (String[] args) {
        int broj = 7;
        int faktorijal = 1;

        for ( int i = 1; i <= broj; i++) {
            faktorijal = faktorijal * i;
        }

        System.out.println( broj + "! = " + faktorijal );
    }
}
