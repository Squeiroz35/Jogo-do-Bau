package model;

public class BauProxy implements Bau {

    private BauReal bauReal;

    public BauProxy() {
        this.bauReal = new BauReal();
    }

    @Override
    public boolean tentarAbrir(int numeroBau) {
        // Lógica extra antes de delegar ao BauReal
        if (numeroBau < 1 || numeroBau > 100) {
            throw new IllegalArgumentException("Número do baú deve ser entre 1 e 100!");
        }
        return bauReal.tentarAbrir(numeroBau);
    }

    @Override
    public int getTentativas() {
        return bauReal.getTentativas();
    }

    public int getNumeroBauSecreto() {
        return bauReal.getNumeroBauSecreto();
    }
}
