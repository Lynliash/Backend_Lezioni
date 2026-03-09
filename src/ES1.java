import java.util.Arrays;

public class ES1 {
    static void main(String[] args) {

        int risultato = moltiplicazione(47, 10);
        String result = concatenazione("Mario", 20);
        String[] nomi = {"Anna", "Luca", "Marco", "Giulia", "Paolo"};
        String[] nomiDiPersone = inserisciInArray(nomi, "Sandro");

    }

    static int moltiplicazione(int num1, int num2) {
        int risultato = num1 * num2;
        System.out.println("il risultato della moltiplicazione è: " + risultato);
        return risultato;

    }

    static String concatenazione(String primo, int secondo) {
        String result = primo + secondo;
        System.out.println("la tua concatenazione è: " + result);
        return result;
    }

    static String[] inserisciInArray(String[] array, String nuovo) {
        String[] nuovoArray = new String[6];
        nuovoArray[0] = array[0];
        nuovoArray[1] = array[1];
        nuovoArray[2] = nuovo;
        nuovoArray[3] = array[2];
        nuovoArray[4] = array[3];
        nuovoArray[5] = array[4];
        System.out.println("Questo è il nuovo array: " + Arrays.toString(nuovoArray));
        return nuovoArray;

    }

}


/*implementare i seguenti metodi
 * 1) moltiplica: accetta due interi e ritorna il loro prodotto
 * 2) concatena: accetta una stringa e un intero e restituisce una stringa che concatena gli elementi
 * 3) inserisciInArray: accetta un array di stringhe di cinque elementi ed una stringa e restiutisca un array di sei elementi in cui la stringa passata sia al terzo posto e le stringhe precedentemente in quarta e quinta posizione siano rispettivamente
 * in quinta e sesta*/

