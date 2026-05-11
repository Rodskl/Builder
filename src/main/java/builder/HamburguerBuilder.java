package builder;

public class HamburguerBuilder {
    private Hamburguer hamburguer;

    public HamburguerBuilder() {
        hamburguer = new Hamburguer();
    }

    public Hamburguer build() {
        if (hamburguer.getPao().equals("")) {
            throw new IllegalArgumentException("Pão inválido");
        }
        if (hamburguer.getCarne() <= 0) {
            throw new IllegalArgumentException("Quantidade de carne inválida");
        }
        return hamburguer;
    }

    public HamburguerBuilder setPao(String pao) {
        hamburguer.setPao(pao);
        return this;
    }

    public HamburguerBuilder setCarne(int carne) {
        hamburguer.setCarne(carne);
        return this;
    }

    public HamburguerBuilder setQueijo(String queijo) {
        hamburguer.setQueijo(queijo);
        return this;
    }

    public HamburguerBuilder setBacon(boolean bacon) {
        hamburguer.setBacon(bacon);
        return this;
    }

    public HamburguerBuilder setAlface(boolean alface) {
        hamburguer.setAlface(alface);
        return this;
    }

    public HamburguerBuilder setTomate(boolean tomate) {
        hamburguer.setTomate(tomate);
        return this;
    }

    public HamburguerBuilder setMolho(String molho) {
        hamburguer.setMolho(molho);
        return this;
    }
}