import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String vermelho = "\u001B[31m";
        String verde = "\u001B[32m";
        String amarelo = "\u001B[33m";
        String azul = "\u001B[34m";
        String magenta = "\u001B[35m";
        String ciano = "\u001B[36m";
        String branco = "\u001B[37m";
        String marrom = "\u001B[38;2;139;69;19m";
        String reset = "\u001B[0m";

        System.out.println(vermelho + "===================================" + reset);
        System.out.println(verde + "        CHRISTMAS TERMINAL" + reset);
        System.out.println(vermelho + "===================================" + reset);

        System.out.println();
        digitar("Bem-vinda(o) ao Christmas Terminal! 🎅", 40);
        digitar("Preparando a magia do Natal...", 50);

        System.out.println();
        System.out.println("🎄 Preparando a sua árvore de Natal...");

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println();
        System.out.println("📏 Qual tamanho deseja para sua árvore?");
        System.out.println("Digite um número: ");

        int altura = scanner.nextInt();

        while (altura < 3) {
            System.out.println("Tamanho inválido! Escolha pelo menos 3.");
            System.out.println("Digite novamente:");

            altura = scanner.nextInt();
        }

        // Escolha da estrela
        System.out.println();
        System.out.println("🌟 Escolha sua estrela:");
        System.out.println("1 - ★");
        System.out.println("2 - ☆");
        System.out.println("3 - ✦");
        System.out.println("4 - ✧");

        int escolhaEstrela = scanner.nextInt();

        while (escolhaEstrela < 1 || escolhaEstrela > 4) {
            System.out.println("Opção inválida! Escolha de 1 a 4:");
            escolhaEstrela = scanner.nextInt();
        }

        String estrela;

        if (escolhaEstrela == 1) {
            estrela = "★";
        } else if (escolhaEstrela == 2) {
            estrela = "☆";
        } else if (escolhaEstrela == 3) {
            estrela = "✦";
        } else {
            estrela = "✧";
        }

        // Escolha da cor da estrela (teste):
        System.out.println();
        System.out.println("🔴 Escolha a cor da sua estrela:");
        System.out.println("1 - Amarelo");
        System.out.println("2 - Vermelho");
        System.out.println("3 - Azul");
        System.out.println("4 - Magenta");
        System.out.println("5 - Ciano");
        System.out.println("6 - Branco");

        int escolhaCor = scanner.nextInt();

        while (escolhaCor < 1 || escolhaCor > 6) {
            System.out.println("Opção inválida! Escolha de 1 a 6:");
            escolhaCor = scanner.nextInt();
        }

        String corEstrela;

        if (escolhaCor == 1) {
            corEstrela = amarelo;
        } else if (escolhaCor == 2) {
            corEstrela = vermelho;
        } else if (escolhaCor == 3) {
            corEstrela = azul;
        } else if (escolhaCor == 4) {
            corEstrela = magenta;
        } else if (escolhaCor == 5) {
            corEstrela = ciano;
        } else {
            corEstrela = branco;
        }

        for (int j = 0; j < altura - 1; j++) {
            System.out.print(" ");
        }

        System.out.println(corEstrela + estrela + reset);

        for (int i = 1; i < altura; i++) {
            for (int j = 0; j < altura - i - 1; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < (2 * i + 1); j++) {
                int tipo = random.nextInt(5);

                if (tipo == 0) {
                    System.out.print(vermelho + "o" + reset);
                } else if (tipo == 1) {
                    System.out.print(amarelo + "+" + reset);
                } else {
                    System.out.print(verde + "*" + reset);
                }
            }

            System.out.println();
            try {
                Thread.sleep(190);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        for (int j = 0; j < altura - 2; j++) {
            System.out.print(" ");
        }

        System.out.println(marrom + "|||" + reset);

        for (int j = 0; j < altura - 2; j++) {
            System.out.print(" ");
        }

        System.out.println(marrom + "|||" + reset);

        String[] mensagens = {
                "🎄 Feliz Natal!",
                "✨ Que a magia do Natal esteja com você",
                "🎉 Boas festas e muita alegria",
                "🎄 Que seu Natal seja especial",
                "😄 Que não faltem motivos para sorrir neste Natal",
                "💖 Um Natal cheio de amor e esperança!",
                "✨ Que seu Natal seja repleto de bons momentos",
                "🎄 Que a magia do Natal nunca desapareça",
                "🌟 Que seus sonhos brilhem como estrelas de Natal",
                "🤌 Uma pitada de magia natalina e muito carinho!",
                "📽️ O espírito natalino está no ar!",
                "🤨 O Papai Noel está de olho em você... espero que não esteja na lista negra..",
                "🎁 Ho Ho Ho! Alguém pediu presentes?",
                "🙄 Não adianta pedir Pix de presente no Natal, viu?",
                "⚠️ Alerta: excesso de espírito natalino!",
                "🤨 Espero que você tenha sido bonzinho este ano...",
                "O Grinch roubou os presentes, sinto muito :(",
                "O Grinch tentou roubar a sua árvore! Cuidado...",
                "😠 Este terminal não é compatível com o mau humor do Grinch! (Isso vale para quem não gosta do Natal)",
                "🤔 Ho Ho Ho! Cadê o décimo terceiro?",
                "😭 Querido Papai Noel, quero terapia de presente...",
                "Árvore montada, agora só falta a estabilidade financeira.. hehe.. heh :(",
                "🍪 Não esqueça de deixar os cookies na mesa. É uma ameaça. 🤨",
                "Compilando o espírito natalino...",
                "⚠️ Erro 404: presente não encontrado!",
                "Grinch detectado. Executando defesa natalina...",
                "System.out.println(\"Ho Ho Ho!\");",
                "while (presentes == 0) { reclamar(); }",
                "Árvore compilada com sucesso!",
                "Falha ao carregar o espírito natalino. Tente novamente!",
                "👀 Cuidado com o Grinch..."
        };

        int sorteio = random.nextInt(mensagens.length);

        System.out.println();
        System.out.println(vermelho + "==================================" + reset);
        System.out.println(amarelo + "        MENSAGEM ESPECIAL" + reset);
        System.out.println(vermelho + "==================================" + reset);
        System.out.println();
        digitar(ciano + mensagens[sorteio] + reset, 45);

        System.out.println();
        System.out.println("Deseja receber outra mensagem?");
        System.out.println("1 - Sim");
        System.out.println("2 - Não");

        int opcao = scanner.nextInt();

        while (opcao != 1 && opcao != 2) {
            System.out.println("Opção inválida! Tente novamente.");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");

            opcao = scanner.nextInt();
        }

        while (opcao == 1) {

            int novoSorteio = random.nextInt(mensagens.length);

            System.out.println();
            System.out.println(amarelo + "🎄 Sua nova mensagem natalina:" + reset);
            digitar(ciano + mensagens[novoSorteio] + reset, 45);

            System.out.println();
            System.out.println("Deseja receber outra mensagem?");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");

            opcao = scanner.nextInt();

            while (opcao != 1 && opcao != 2) {
                System.out.println("Opção inválida! Encerrando...");
                System.out.println("1 - Sim");
                System.out.println("2 - Não");

                opcao = scanner.nextInt();
            }
        }

        System.out.println(vermelho + "Até a próxima! Feliz Natal e Feliz Ano Novo!" + reset);

        scanner.close();
    }

    public static void digitar(String texto, int velocidade) {
        for (int i = 0; i < texto.length(); i++) {
            System.out.print(texto.charAt(i));

            try {
                Thread.sleep(velocidade);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println();
    }
}