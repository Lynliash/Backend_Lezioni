public class ES3 {
    static void main() {

        System.out.println(perimetroRettangolo(20.4, 17.83));
        System.out.println(pariDispari(6));
        System.out.println(areaTriangolo(11.56, 9.01, 8.14));

    }

    static double perimetroRettangolo(double base, double altezza) {
        return 2 * (base + altezza);
    }

    static int pariDispari(int param) {
        if (param % 2 == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    static double areaTriangolo(double lato1, double lato2, double lato3) {
        double semiPerimetro = (lato1 + lato2 + lato3) / 2;

        return Math.sqrt(semiPerimetro * (semiPerimetro - lato1) * (semiPerimetro - lato2) * (semiPerimetro - lato3));
    }
}

