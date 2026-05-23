package padroescomportamentais.interpreter;

public interface IVisitor {
    double operar(Adicao operacao);
    double operar(Subtracao operacao);
    double operar(Multiplicacao operacao);
    double operar(Divisao operacao);
}
