import java.util.Scanner;

public class ES2 {
    static void main() {

        Scanner insert = new Scanner(System.in);

        System.out.println("Inserisci la prima stringa");
        String primaStringa = insert.nextLine();
        System.out.println("Inserisci la seconda stringa");
        String secondaStringa = insert.nextLine();
        System.out.println("Inserisci la terza stringa");
        String terzaStringa = insert.nextLine();

//        System.out.println(primaStringa + secondaStringa + terzaStringa);
//        System.out.println(terzaStringa + secondaStringa + primaStringa);

        String[] nomi = {primaStringa, secondaStringa, terzaStringa};
        String result = "";
        String reverse = "";

        for (int i = 0; i < nomi.length; i++) {
            result += nomi[i];
        }
        System.out.println("sium " + result);


        for (int i = nomi.length - 1; i >= 0; i--) {
            reverse += nomi[i];
        }
        System.out.println("siummete " + reverse);

    }


}
