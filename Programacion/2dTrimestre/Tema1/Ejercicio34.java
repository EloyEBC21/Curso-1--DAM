public class Ejercicio34 {

    public static void main(String[] args) {

        boolean tRue = true;
        boolean fAlse = false;

        System.out.println(
                "== Operation: AND (&&) ==\n" +
                        "Op1\tOp2\tResult\n" +
                        tRue + "\t" + tRue + "\t" + (tRue && tRue) + "\n" +
                        tRue + "\t" + fAlse + "\t" + (tRue && fAlse) + "\n" +
                        fAlse + "\t" + tRue + "\t" + (fAlse && tRue) + "\n" +
                        fAlse + "\t" + fAlse + "\t" + (fAlse && fAlse) + "\n\n" +

                        "== Operation: OR (||) ==\n" +
                        "Op1\tOp2\tResult\n" +
                        tRue + "\t" + tRue + "\t" + (tRue || tRue) + "\n" +
                        tRue + "\t" + fAlse + "\t" + (tRue || fAlse) + "\n" +
                        fAlse + "\t" + tRue + "\t" + (fAlse || tRue) + "\n" +
                        fAlse + "\t" + fAlse + "\t" + (fAlse || fAlse) + "\n\n" +

                        "== Operation: NOT (!) ==\n" +
                        "Op\tResult\n" +
                        tRue + "\t" + (!tRue) + "\n" +
                        fAlse + "\t" + (!fAlse));
    }
}