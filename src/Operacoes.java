public class Operacoes{
    Double n1;
    Double n2;
    static Double ValorFinal;

    public static Double Adicao(Double n1, Double n2) {
        ValorFinal = n1 + n2;
        return ValorFinal;
    }
    public static Double Subtracao(Double n1, Double n2){
        ValorFinal = n1 - n2;
        return ValorFinal;
    }
    public static Double Muntiplicacao(Double n1, Double n2) {
        ValorFinal = n1 * n2;
        return ValorFinal;
    }
    public static Double Divisao(Double n1, Double n2) {
        ValorFinal = n1 / n2;
        return ValorFinal;
    }
}
