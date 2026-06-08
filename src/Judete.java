public class Judete {
    protected String codIso;
    protected String numeJudet;
    protected String regiuneDezv;
    protected int nrLoc;
    protected int suprafata;

    public Judete(String codIso, String numeJudet, String regiuneDezv, int nrLoc, int suprafata) {
        this.codIso = codIso;
        this.numeJudet = numeJudet;
        this.regiuneDezv = regiuneDezv;
        this.nrLoc = nrLoc;
        this.suprafata = suprafata;
    }

    public String asCSVLine() {
        return codIso + " " + numeJudet + " " + regiuneDezv + " " + nrLoc + " " + suprafata;
    }

    public String toString() {
        return "Judet{" +
                "codIso=" + codIso +
                ", numeJudet='" + numeJudet + '\'' +
                ", regiuneDezv='" + regiuneDezv + '\'' +
                ", nrLoc=" + nrLoc + '\'' +
                ", suprafata=" + suprafata +
                '}';
    }
}