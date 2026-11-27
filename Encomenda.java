package padroescomportamentais.interpreter;

public class Encomenda {
    private double peso;
    private double distancia;

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public double calcularFrete() {
        return Transportadora.calcularFrete(this.peso, this.distancia);
    }
}
