import java.util.Scanner;
import java.util.Random;

public class RandomC {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            int numeroSecreto = random.nextInt(101); // 0 a 100
            int tentativasMaximas = 5;
            int tentativa = 0;
            boolean acertou = false;

            System.out.println("🎯 Jogo de Adivinhação!");
            System.out.println("Tente adivinhar um número entre 0 e 100.");
            System.out.println("Você tem " + tentativasMaximas + " tentativas.\n");

            while (tentativa < tentativasMaximas) {
                System.out.print("Tentativa " + (tentativa + 1) + ": Digite seu palpite: ");

                int palpite = scanner.nextInt();
                tentativa++;

                if (palpite == numeroSecreto) {
                    System.out.println("✅ Parabéns! Você acertou o número!");
                    acertou = true;
                    break; // encerra o loop
                } else if (palpite < numeroSecreto) {
                    System.out.println("🔼 O número secreto é MAIOR.");
                } else {
                    System.out.println("🔽 O número secreto é MENOR.");
                }
            }

            if (!acertou) {
                System.out.println("\n❌ Você perdeu! O número era: " + numeroSecreto);
            }

            scanner.close();
        }
    }
