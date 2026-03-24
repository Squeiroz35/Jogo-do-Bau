package model;

import java.util.Random;

public class BauReal implements Bau {

    private int numeroBauSecreto;
    private int tentativas;

    public BauReal() {
        this.numeroBauSecreto = new Random().nextInt(100) + 1; // 1 a 100
        this.tentativas = 0;
    }

    @Override
    public boolean tentarAbrir(int numeroBau) {
        tentativas++;
        return numeroBau == numeroBauSecreto;
    }

    @Override
    public int getTentativas() {
        return tentativas;
    }

    public int getNumeroBauSecreto() {
        return numeroBauSecreto;
    }
}
