public class Punonjesi {
    protected String emri;
    protected double pagaBaze;
    protected int vitetEPunes;

    public Punonjesi(String emri, double pagaBaze, int vitetEPunes) {
        this.emri = emri;
        this.pagaBaze = pagaBaze;
        this.vitetEPunes = vitetEPunes;
    }

    public double llogaritPagen() {
        return pagaBaze + vitetEPunes * 10.0;
    }

    @Override
    public String toString() {
        return "Punonjesi: " + emri + " | Paga: " + llogaritPagen() + " €";
    }
}