package padroescomportamentais.interpreter;

public class Subtracao implements InterpretadorExpressao, Operacao {
    private double x;
    private double y;

    public void setElementos(double elementoEsquerda, double elementoDireita) {
        this.x = elementoEsquerda;
        this.y = elementoDireita;
    }

    public double interpretar() {
        return x - y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public double visitar(Visitor visitor) {
        return visitor.operar(this);
    }

    @Override
    public void setElementosOperacao(double elementoEsquerda, double elementoDireita) {
        this.x = elementoEsquerda;
        this.y = elementoDireita;
    }
}
