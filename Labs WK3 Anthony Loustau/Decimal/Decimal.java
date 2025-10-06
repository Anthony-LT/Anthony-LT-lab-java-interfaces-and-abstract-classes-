package Decimal;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Decimal {
    public static void main(String[] args) {
        demoRoundToHundredth();
        demoReverseSignAndRoundTenth();
    }

    private static void demoRoundToHundredth() {
        System.out.println("\n---- Round to Hundredth ----");

        BigDecimal n = new BigDecimal("4.2545");
        BigDecimal arrondi = n.setScale(2, RoundingMode.HALF_UP);

        System.out.println("Original : " + n);
        System.out.println("Arrondi au centième : " + arrondi);
        System.out.println("En double : " + arrondi.doubleValue());
    }

    private static void demoReverseSignAndRoundTenth() {
        System.out.println("\n---- Reverse Sign & Round to Tenth ----");

        BigDecimal n = new BigDecimal("1.2345");
        BigDecimal signeInverse = n.negate();
        BigDecimal arrondi = signeInverse.setScale(1, RoundingMode.HALF_UP);

        System.out.println("Original : " + n);
        System.out.println("Signe inversé : " + signeInverse);
        System.out.println("Arrondi au dixième : " + arrondi);
    }
}
