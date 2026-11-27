package padroescomportamentais.interpreter;

public class Transportadora {

    public static String formula = "peso * 2 + distancia";

    public static double calcularFrete(double peso, double distancia) {
        String expressao;
        expressao = formula.replace("peso", Double.toString(peso));
        expressao = expressao.replace("distancia", Double.toString(distancia));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
