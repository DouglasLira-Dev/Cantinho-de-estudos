package Java.alunos.programas;

import java.util.Scanner; 
import java.util.Locale;

public class MediaAluno {
    // método principal do programa
    public static void main(String[] args) {
        // scanner para ler a entrada do usuário
        // Locale.US é usado para garantir que o ponto seja usado como separador decimal aonde o programa for executado
        var scanner = new Scanner(System.in).useLocale(Locale.US);
        // loop para permitir que o usuário calcule a média de vários alunos
        do{
            String nome = lerNome(scanner); 
            double nota1 = lerNota(scanner, "Digite a primeira nota do aluno: ");
            double nota2 = lerNota(scanner, "Digite a segunda nota do aluno: ");
            double media = (nota1 + nota2) / 2;
            System.out.println("A média do aluno " + nome + " é: " + media);
            // verifica a situação do aluno com base na média calculada
            if (media >= 6) {
                System.out.println("O aluno está aprovado.");
            } else if (media >= 5) {
                System.out.println("O aluno está de recuperação.");
            } else {
                System.out.println("O aluno está reprovado.");
            }

            System.out.print("Deseja calcular a média de outro aluno? (s/n): ");

        } while (scanner.nextLine().trim().equalsIgnoreCase("s")); // continua o loop se o usuário digitar "s" ou "S"

        scanner.close();
    }

    // método para ler o nome do aluno, garantindo que contenha apenas letras e espaços
    public static String lerNome (Scanner scanner) {
        while (true) {
            System.out.print("Digite o nome do aluno: ");
            String nome = scanner.nextLine().trim();

            // Verifica se o nome contém apenas letras e espaços usando uma expressão regular
            if (nome.matches("^[a-zA-Z\\s]+$")) {
                return nome;
            } else {
                System.out.println("Nome inválido. Por favor, digite um nome válido.");
            }
        }
    }

    // método para ler uma nota do usuário, garantindo que seja um número entre 0 e 10
    public static double lerNota (Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            if (scanner.hasNextDouble()) {
                double nota = scanner.nextDouble();
                scanner.nextLine(); // Limpar o buffer do scanner
                if (nota >= 0 && nota <= 10) {
                    return nota;
                } else {
                    System.out.println("Nota inválida. Por favor, digite uma nota entre 0 e 10.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine(); // Limpar a entrada inválida
            }
        }
    }
}
