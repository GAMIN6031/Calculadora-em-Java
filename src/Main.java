import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int NumeroOperacao;
        Double n1, n2;
        Scanner scanner = new Scanner(System.in);
        Boolean Condicao= true;
        String resposta;
        Operacoes operacoes = new Operacoes();
        System.out.println("---------------------------");
        System.out.println("Olá Bem vinda a calculadora");
        System.out.println("---------------------------");
        while (Condicao == true) {
            System.out.println(
                    " [1]Soma \n " +
                    "[2]Subtração \n " +
                    "[3]Muntiplicação \n " +
                    "[4]Divisão");
            System.out.println("---------------------------");
            System.out.print("Escolha Uma Operação De 1 a 4:");
            NumeroOperacao = scanner.nextInt();

            if (NumeroOperacao < 1 || NumeroOperacao > 4) {
                System.out.println("Operação inválida");
                break;
            }
            System.out.print("Escolha O Primeiro Valor:");
            n1 = scanner.nextDouble();
            System.out.print("Escolha O Segundo Valor:");
            n2 = scanner.nextDouble();

            switch (NumeroOperacao) {
                case 1:
                    System.out.println(operacoes.Adicao(n1, n2));
                    break;
                case 2:
                    System.out.println(operacoes.Subtracao(n1, n2));
                    break;
                case 3:
                    System.out.println(operacoes.Muntiplicacao(n1, n2));
                    break;
                case 4:
                    System.out.println(operacoes.Divisao(n1, n2));
                    break;
                default:
                    System.out.println("erro");
                    break;
            }
            System.out.print("Gostaria de fazer um novo cálculo? [true/false] ");
            Condicao = scanner.nextBoolean();
            System.out.print("Obrigado por testar! codigo feito por Gamin6031(Github)] ");
            //codigo feito por Gamin6031(Github)
        }
            scanner.close();
    }
}
