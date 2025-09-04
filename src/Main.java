import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4) { // enquanto não escolher "Sair"
            System.out.println("==== MENU ====");
            System.out.println("1 - Somar dois números");
            System.out.println("2 - Mostrar mensagem");
            System.out.println("3 - Verificar número par/ímpar");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.print("Digite o primeiro número: ");
                int a = sc.nextInt();
                System.out.print("Digite o segundo número: ");
                int b = sc.nextInt();
                System.out.println("Resultado da soma: " + (a + b));
            }
            else if (opcao == 2) {
                System.out.println("Olá! Bem-vindo ao menu em Java 🚀");
            }
            else if (opcao == 3) {
                System.out.print("Digite um número: ");
                int n = sc.nextInt();
                if (n % 2 == 0) {
                    System.out.println(n + " é par.");
                } else {
                    System.out.println(n + " é ímpar.");
                }
            }
            else if (opcao == 4) {
                System.out.println("Saindo... até logo!");
            }
            else {
                System.out.println("Opção inválida! Tente novamente.");
            }

            System.out.println(); // só para dar uma linha de espaço
        }

        sc.close();
    }
    }
