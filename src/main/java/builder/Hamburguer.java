package builder;

public class Hamburguer {
    private String pao;
    private int carne;
    private String queijo;
    private boolean bacon;
    private boolean alface;
    private boolean tomate;
    private String molho;

    public Hamburguer() {
        this.carne = 0;
        this.pao = "";
    }

    public String getPao() { return pao; }
    public void setPao(String pao) { this.pao = pao; }

    public int getCarne() { return carne; }
    public void setCarne(int carne) { this.carne = carne; }

    public String getQueijo() { return queijo; }
    public void setQueijo(String queijo) { this.queijo = queijo; }

    public boolean isBacon() { return bacon; }
    public void setBacon(boolean bacon) { this.bacon = bacon; }

    public boolean isAlface() { return alface; }
    public void setAlface(boolean alface) { this.alface = alface; }

    public boolean isTomate() { return tomate; }
    public void setTomate(boolean tomate) { this.tomate = tomate; }

    public String getMolho() { return molho; }
    public void setMolho(String molho) { this.molho = molho; }
}