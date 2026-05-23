package padroescomportamentais.interpreter;

import java.util.*;

public class InterpretadorExpressoesAritmeticas implements InterpretadorExpressao {

    private InterpretadorExpressao interpretadorInicial;
    private final Map<String, Operacao> interpretadores;
    Stack<InterpretadorExpressao> pilhaInterpretadores = new Stack<>();

    private InterpretadorExpressoesAritmeticas() {
        interpretadores = Map.of(
                "+", new Adicao(),
                "-", new Subtracao(),
                "*", new Multiplicacao(),
                "/", new Divisao()
        );
    }

    public InterpretadorExpressoesAritmeticas(String contexto) {
        this();
        List<String> elementos = Arrays.asList(contexto.split(" "));
        Iterator<String> iterator = elementos.iterator();

        while (iterator.hasNext()) {
            String elemento = iterator.next();
            if (elemento.matches("\\d+(\\.\\d*)?")) {
                pilhaInterpretadores.push(new Numero(Double.parseDouble(elemento)));
                continue;
            }
            if (!iterator.hasNext()) {
                throw new IllegalArgumentException("Expressão inválida");
            }
            this.addPilhaOPeracao(iterator, elemento);
        }
        interpretadorInicial = pilhaInterpretadores.pop();
    }

    private void addPilhaOPeracao(Iterator<String> iterator, String elemento) {
        if (!this.interpretadores.containsKey(elemento)) {
            throw new IllegalArgumentException("Expressão com elemento inválido");
        }
        Visitor visitor = new Visitor();
        Numero elementoEsquerda = (Numero) pilhaInterpretadores.pop();
        Numero elementoDireita = new Numero(Double.parseDouble(iterator.next()));
        Operacao interpretador = this.interpretadores.get(elemento);
        interpretador.setElementosOperacao(elementoEsquerda.getNumero(), elementoDireita.getNumero());
        pilhaInterpretadores.push(new Numero(visitor.aceitar(interpretador)));
    }

    public double interpretar() {
        return interpretadorInicial.interpretar();
    }
}
