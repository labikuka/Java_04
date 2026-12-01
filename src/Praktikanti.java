public class Praktikanti extends Punonjesi {
    public Praktikanti(String emri, double pagaBaze, int vitetEPunes) {
        super(emri, pagaBaze, vitetEPunes);
    }

    @Override
    public double llogaritPagen() {
        return super.llogaritPagen() * 0.60;
    }

    @Override
    public String toString() {
        return "Praktikanti: " + emri + " | Paga (60%): " + llogaritPagen() + " €";
    }
}