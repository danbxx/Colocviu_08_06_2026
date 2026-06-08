import java.util.List;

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

    public void setCodIso(String codIso)
    {
        if (codIso.isEmpty()){
            throw new IllegalArgumentException("Nu are cod");
        }
        this.codIso = codIso;
    }

    public void setNumeJudet(String numeJudet)
    {
        if (numeJudet.isEmpty()){
            throw new IllegalArgumentException("Nu are nume");
        }
        this.numeJudet = numeJudet;
    }

    public void setRegiuneDezv(String regiuneDezv)
    {
        if (regiuneDezv.isEmpty()){
            throw new IllegalArgumentException("Nu are regiune");
        }
        this.regiuneDezv = regiuneDezv;
    }

    public void setNrLoc(int nrLoc)
    {
        if (nrLoc <= 0){
            throw new IllegalArgumentException("Nu sunt locuitori");
        }
        this.nrLoc = nrLoc;
    }

    public void setSuprafata(int suprafata)
    {
        if (suprafata <= 0){
            throw new IllegalArgumentException("Nu exista spatiu");
        }
        this.suprafata = suprafata;
    }

    static double densitate(List<Judete> judet){
        double Densitate = 0;
        Judete j = null;
            if (j.nrLoc <= 0 || j.suprafata <= 0) {
                throw new IllegalArgumentException("Date invalide pentru calcularea densitatii");
            }
            Densitate = j.nrLoc / j.suprafata;
            ///test
            System.out.println(Densitate);
            return Densitate;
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