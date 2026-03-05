import java.util.Scanner;

/**
 * 1. Wzorując się na przykładzie1, napisz program Delta, który poprosi użytkownika o
 * wpisanie kolejno parametrów równania kwadratowego a, b i c a następnie obliczy deltę
 * ze wzoru:
 * delta = b * b – 4 * a * c;
 * i jeżeli delta jest dodatnia wypisze "Istnieją pierwiastki równania kwadratowego", w
 * przeciwnym wypadku wypisze: "Brak pierwiastków równania kwadratowego". Za
 * pomocą komentarza wieloliniowego skomentuj działanie programu tuż przed nazwą
 * klasy określającą nazwę pliku. Za pomocą komentarza jednoliniowego opisz działanie
 * instrukcji warunkowej.
 */

public class Delta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Wpiś paramet \"a\" równania kwadratowego:");
        float aparam = scanner.nextFloat();
        System.out.printf("Wpiś paramet \"b\" równania kwadratowego:");
        float bparam = scanner.nextFloat();
        System.out.printf("Wpiś paramet \"c\" równania kwadratowego:");
        float cparam = scanner.nextFloat();
        float delta = bparam * bparam - 4 * aparam * cparam;
//        System.out.println("Delta jest: " + delta);
        if(delta > 0)
            System.out.printf("Delta jest dodatna: %.2f.\nIstnieją pierwiastki równania kwadratowego.", delta);
        else
            System.out.printf("Delta jest nie dodatna: %.2f.\nBrak pierwiastków równania kwadratowego.", delta);
    }
}
// package programy;
//import java.util.Scanner;
//public class Dzielenie {
// public static void main(String[] args) {
// Scanner wprowadzaneLiczby = new Scanner(System.in);
// System.out.print("Wprowadź dzielną: ");
// float dzielna = wprowadzaneLiczby.nextFloat();
// System.out.print("Wprowadź dzielnik: ");
// float dzielnik = wprowadzaneLiczby.nextFloat();
// if(dzielnik!=0){
// float iloraz = dzielna/dzielnik;
// System.out.print("Wynik dzielenia: ");
// System.out.print(dzielna + " / " + dzielnik + " = ");
// System.out.println(iloraz);
// }else{
// System.out.println("Nie można dzielić przez 0");
// }
// }
//}