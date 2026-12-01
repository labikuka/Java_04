public class Menaxheri extends Punonjesi {
    private double bonusi;

    public Menaxheri(String emri, double pagaBaze, int vitetEPunes, double bonusi) {
        super(emri, pagaBaze, vitetEPunes);
        this.bonusi = bonusi;
    }

    @Override
    public double llogaritPagen() {
        return super.llogaritPagen() + bonusi;
    }

    @Override
    public String toString() {
        return "Menaxheri: " + emri + " | Paga: " + llogaritPagen() + " € (Bonus: " + bonusi + " €)";
    }
}