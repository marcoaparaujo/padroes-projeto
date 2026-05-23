package padroescomportamentais.interpreter;

public interface Operacao {
    double visitar(Visitor visitor);
    void setElementosOperacao(double elementoEsquerda, double elementoDireita);
}
