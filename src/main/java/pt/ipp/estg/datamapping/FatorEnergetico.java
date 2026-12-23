package pt.ipp.estg.datamapping;

import pt.ipp.estg.enums.TipoCombustivel;

public class FatorEnergetico {
    private final TipoCombustivel tipoCombustivel;
    private final double ttw;
    private final double wtt;

    public FatorEnergetico(TipoCombustivel tipoCombustivel, double ttw, double wtt) {
        this.tipoCombustivel = tipoCombustivel;
        this.ttw = ttw;
        this.wtt = wtt;
    }

    public TipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    public double getTtw() {
        return ttw;
    }

    public double getWtt() {
        return wtt;
    }
}
