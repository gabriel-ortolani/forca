import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        System.out.println("🎯 Jogo da Forca");
        System.out.println("-----------------");

        String palavra = "java"; // palavra secreta
        char[] progresso = {'_', '_', '_', '_'}; // o que o jogador vê

        int tentativas = 6; // número de tentativas

        // loop principal do jogo
        while (tentativas > 0) {

            // mostrar progresso atual
            System.out.print("Palavra: ");
            for (char c : progresso) {
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.println("Tentativas restantes: " + tentativas);
            System.out.print("Digite uma letra: ");
            String chute = ler.nextLine();

            // pegar só a primeira letra digitada
            char letra = chute.charAt(0);

            boolean acertou = false;

            // verificar se a letra está na palavra
            for (int i = 0; i < palavra.length(); i++) {
                if (palavra.charAt(i) == letra) {
                    progresso[i] = letra; // atualiza o progresso
                    acertou = true;
                }
            }

            // se não acertou nenhuma letra
            if (!acertou) {
                tentativas--;
                System.out.println("Letra errada!");
            } else {
                System.out.println("Letra correta!");
            }

            // verificar se ganhou
            boolean ganhou = true;

            for (char c : progresso) {
                if (c == '_') {
                    ganhou = false;
                    break;
                }
            }

            if (ganhou) {
                System.out.println("\n🎉 Você venceu!");
                System.out.println("A palavra era: " + palavra);
                break;
            }

            System.out.println("-----------------");
        }

        // se acabou as tentativas
        if (tentativas == 0) {
            System.out.println("\nVocê perdeu!");
            System.out.println("A palavra era: " + palavra);
        }

        ler.close();
    }
}