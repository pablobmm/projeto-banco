import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        String nome = "Pablo Barros Machado";
        String tipoConta = "Corrente";
        double saldoConta = 2000;

        // Um único println com blocos de texto
        System.out.println("""
                Bem vindo! %s               
                Tipo conta: %s
                Saldo inicial: R$ %.2f
                ---------------
                """.formatted(nome, tipoConta, saldoConta));


        System.out.println("""
                Digite a opção desejada
                
                1- Consultar saldos
                2- Receber valor
                3- Transferir valor
                4- Sair 
               
                """);

        int escolha = 0;
        double  valor = 0;

        while (escolha!=4) {
            escolha = leitura.nextInt();
            if (escolha == 1) {
                System.out.println("O Saldo da sua conta é de: " + saldoConta);
            } else if (escolha == 2) {
                System.out.println("Informe o valor a receber: ");
                valor = leitura.nextDouble();
                saldoConta += valor;
                System.out.println("Saldo atualizado R$ %.2f".formatted(saldoConta));
            } else if (escolha==3) {
                System.out.println("Informe o valor que deseja transferir: ");
                valor = leitura.nextDouble();
                if (valor <= saldoConta) {
                    saldoConta -= valor;
                    System.out.println("Saldo Atualizado R$ %.2f".formatted(saldoConta));
                }else{
                    System.out.println("Saldo insuficiente para transferir");
                }
            } else {
                System.out.println("Volte Sempre");
            }


        }
    }


}
