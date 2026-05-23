package padroescomportamentais.interpreter;

public class Visitor implements IVisitor {

    public double aceitar(Operacao expressao)
    {
        return expressao.visitar(this);
    }

    public double operar(Adicao operacao)
    {
        return operacao.getX() + operacao.getY();
    }

    public double operar(Subtracao operacao)
    {
        return operacao.getX() - operacao.getY();
    }

    public double operar(Multiplicacao operacao)
    {
        return operacao.getX() * operacao.getY();
    }

    public double operar(Divisao operacao)
    {
        return operacao.getX() / operacao.getY();
    }
}
