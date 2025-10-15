import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        String nome = "Calebe Lourenço";
        String tipoConta = "Corrente";
        double saldoConta = 2500.00;

        int sair = 0;
        int opcao;
        String mensagemInicial = String.format("""
                ************************************************
                Dados iniciais do Cliente:
                
                Nome:          %s
                Tipo de conta: %s
                Saldo inicial: %.2f
                ************************************************
                """,nome,tipoConta,saldoConta);
        String mensagemMenu = String.format("""
                Menu: 
                [1]Consultar saldo
                [2]Receber valor
                [3]Transferir valor
                [4]Sair
                
                Digite a opção desejada: 
                """);
        System.out.println(mensagemInicial);
        while (sair != 1){

            System.out.println(mensagemMenu);
            opcao = leitura.nextInt();
            switch (opcao){
                case 1:
                    String mensagemConsultaSaldo = String.format("""
                            O saldo atual é: %.2f
                            """,saldoConta);
                    System.out.println(mensagemConsultaSaldo);
                    break;
                case 2:
                    System.out.println("Informe o valor a receber: ");
                    double valorRecebido = leitura.nextDouble();
                    double novoSaldo = saldoConta + valorRecebido;
                    saldoConta = novoSaldo;
                    String mensagemRecebeValor = String.format("""
                        O saldo atualizado é: %.2f
                        """,saldoConta);
                    System.out.println(mensagemRecebeValor);
                    break;
                case 3:
                    System.out.println("Informe o valor a ser trasnferido: ");
                    double valorTransferido = leitura.nextDouble();
                    double saldoAtualizado = saldoConta - valorTransferido;
                    saldoConta = saldoAtualizado;
                    String mensagemTransferirValor = String.format("""
                        O saldo atualizado é: %.2f
                        """,saldoAtualizado);
                    System.out.println(mensagemTransferirValor);
                    break;
                case 4:
                    System.out.println("Obrigado, volte sempre!");
                    sair = 1;
                    break;
                default:
                    System.out.println("Valor Inválido, digite um número correto!");
                    break;
            }

        }
    }
}
