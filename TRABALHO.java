import java.util.Scanner;

// As partes que contém nota com A na frente foram feitas pelo Arthur, as com P foram feitas pelo Piske
// As partes marcadas com ADICIONADO ou CORRIGIDO foram complementadas depois (com explicação ao lado de cada uma)
// O programa deverá obrigatoriamente utilizar subprogramas para:
// 	gerar os valores estimados das relíquias(FEITO);
// 	gerar os lances do computador(FEITO);
// 	inicializar a rodada de leilão(FEITO);
// 	realizar uma disputa(FEITO);
// 	atualizar os créditos disponíveis(FEITO);
// 	verificar se a rodada terminou(FEITO);
// 	outros a critério do programador.

public class TrabalhoProjetoFinal {

    private static Scanner tec = new Scanner(System.in);

    // ===================== DEFINIÇÕES (Constantes e Estatísticas)
    // =====================

    // A: Abaixo seguem as constantes, esses valores não mudam no decorrer do
    // código, por isso já estão definidos aqui:
    static final int reliquias = 10;
    static final int creditosiniciais = 500;
    static final int limitecreditos = 500;
    static final int disputas = 5;
    static final int bonusporderrota = 50;

    // A: Aqui estão dados que são acumulados ao decorrer do jogo, e que também
    // farão parte da saída de texto ao fim do jogo:
    static int totalleiloes = 0;
    static int totalreliquiasadquiridas = 0;
    static int totalDisputas = 0;
    static int totalVitorias = 0;
    static int maiorpatrimonio = 0;
    static int leiloesencerradossemcreditos = 0;
    static int patrimonioleilao = 0;

    // ======================= SUBPROGRAMAS =======================

    // P: Subprograma usado pra gerar um valor estimativo pra relíquia da rodada,
    // seguindo a fórmula do enúnciado (int valor = (int)(Math.random() * 121) + 80)
    private static void gerarValoresEstimados(int[] valores) {
        for (int i = 0; i < reliquias; i++) {
            int valor = (int) (Math.random() * 121) + 80;
            valores[i] = valor;
        }
    }

    // P: Subprograma usado pra gerar um lance aleatório pelo computador, seguindo a
    // fórmula do enúnciado (int lance = (int)(Math.random() * 131) + 20)
    private static void gerarLancesComputador(int[] lances) {
        for (int i = 0; i < reliquias; i++) {
            int lance = (int) (Math.random() * 131) + 20;
            lances[i] = lance;
        }
    }

    // A: Subprograma pra começar um novo leilão, os créditos serão
    // disponibilizados, os valores também serão gerados=e todas as relíquias
    // começam disponíveis
    private static int inicializacao(int[] valores, int[] lances, boolean[] situacaoReliquia) {
        gerarValoresEstimados(valores);
        gerarLancesComputador(lances);

        for (int i = 0; i < reliquias; i++) {
            situacaoReliquia[i] = false;
        }

        return creditosiniciais;
    }

    // A: Subprograma pra verificar se a relíquia ainda está disponível, além de
    // estipular o valor estimado
    static int escolherReliquia(int[] valores, boolean[] situacaoReliquia) {
        int posicao;
        boolean jaDisputada;

        do {
            System.out.print("Informe a posição da relíquia que deseja disputar (0 a 9): ");
            posicao = tec.nextInt();

            jaDisputada = situacaoReliquia[posicao];
            if (jaDisputada == true) {
                System.out.println("Essa relíquia já foi disputada! Escolha outra posição.");
            }

        } while (jaDisputada);

        return posicao;
    }

    // A: subprograma que verifica se o leilão terminou (5 disputas feitas OU
    // créditos zerados).
    private static boolean rodadaTerminou(int rodadas, int creditos) {
        return rodadas >= disputas || creditos == 0;
    }

    // P:
    private static void iniciarleilao(int[] valores, int[] lanceComputador, boolean[] situacaoReliquia) {

        int creditos = inicializacao(valores, lanceComputador, situacaoReliquia);

        int rodadas = 0;

        patrimonioleilao = 0;

        System.out.println("creditos: " + creditos);

        do {
            int posicao = escolherReliquia(valores, situacaoReliquia);

            creditos = disputa(posicao, valores, lanceComputador, situacaoReliquia, creditos);

            rodadas++;
            System.out.println("Patrimônio acumulado: " + patrimonioleilao);
            System.out.println();

        } while (!rodadaTerminou(rodadas, creditos));

        if (creditos == 0) {
            System.out.println("O leilão terminou! Você ficou sem créditos.");
        }
        if (rodadas == disputas) {
            System.out.println("O leilão terminou! Foram realizadas as " + disputas + " disputas.");
        }

        totalleiloes++;

        if (patrimonioleilao > maiorpatrimonio) {
            maiorpatrimonio = patrimonioleilao;
        }

        if (creditos == 0 && rodadas < disputas) {
            leiloesencerradossemcreditos++;
        }
    }

    // P:
    private static int creditosQuandoGanha(int creditos, int lance) {
        creditos = creditos - lance;
        System.out.println("Créditos restantes: " + creditos);
        return creditos;
    }

    // P:
    private static int creditosQuandoPerde(int creditos, int lance) {
        creditos = creditos + bonusporderrota;

        if (creditos > limitecreditos) {
            creditos = limitecreditos;
        }

        System.out.println("Créditos restantes: " + creditos);
        return creditos;
    }

    // P:
    private static void mostrarDiferenca(int valorPago, int valorEstimado) {
        int diferenca = valorPago - valorEstimado;

        if (diferenca < 0) {
            System.out.println("Foram pagos " + (-diferenca) + " créditos a menos pela relíquia.");
        } else if (diferenca > 0) {
            System.out.println("Foram pagos " + diferenca + " créditos a mais pela relíquia.");
        } else {
            System.out.println("Foi pago exatamente o valor estimado da relíquia.");
        }
    }

    // P:
    private static int disputa(int posicao, int[] valores, int[] lanceComputador, boolean[] situacaoReliquia,
            int creditos) {

        System.out.println("Você escolheu a relíquia " + posicao);
        System.out.println("Valor estimado: " + valores[posicao]);
        System.out.println("Créditos " + creditos);

        int meuLance;
        do {
            System.out.println("Qual é o seu lance?");
            meuLance = tec.nextInt();

            if (meuLance <= 0 || meuLance > creditos) {
                System.out.println("Lance inválido! Informe um valor maior que 0 e no máximo " + creditos + ".");
            }
        } while (meuLance <= 0 || meuLance > creditos);

        totalDisputas++;
        situacaoReliquia[posicao] = true;

        if (meuLance <= lanceComputador[posicao]) {
            System.out.println("O computador venceu a disputa com um lance de " + lanceComputador[posicao]);

            mostrarDiferenca(lanceComputador[posicao], valores[posicao]);
            creditos = creditosQuandoPerde(creditos, meuLance);

        } else {
            System.out.println("Você venceu a disputa com um lance de " + meuLance);
            System.out.println("O computador fez um lance de " + lanceComputador[posicao]);

            mostrarDiferenca(meuLance, valores[posicao]);
            creditos = creditosQuandoGanha(creditos, meuLance);

            totalVitorias++;
            totalreliquiasadquiridas++;

            patrimonioleilao = patrimonioleilao + valores[posicao];
        }

        return creditos;
    }

    // ESBOÇO DA TELA DE SAÍDA DO LEILÃO

    static void exibirResumoFinal() {
        double percentualVitorias = 0;

        if (totalDisputas > 0) {
            percentualVitorias = (double) totalVitorias / totalDisputas * 100;
            percentualVitorias = Math.round(percentualVitorias * 100) / 100.0; // 2 casas decimais
        }

        System.out.println();
        System.out.println("===== RESUMO DO JOGO =====");
        System.out.println("Leilões realizados: " + totalleiloes);
        System.out.println("Relíquias adquiridas pelo participante: " + totalreliquiasadquiridas);
        System.out.println("Percentual de disputas vencidas: " + percentualVitorias + "%");
        System.out.println("Maior patrimônio em um leilão: " + maiorpatrimonio);
        System.out.println("Leilões encerrados antes das " + disputas
                + " disputas por falta de créditos: " + leiloesencerradossemcreditos);
        System.out.println("Jogo encerrado. Obrigado por participar!");
    }

    public static void main(String[] args) {
        int opcao = 0;
        int valores[] = new int[reliquias];
        int lanceComputador[] = new int[reliquias];
        boolean situacaoReliquia[] = new boolean[reliquias];

        // A: Tela de início do jogo, aqui você escolhe se quer começar a jogar ou não
        do {
            System.out.println("\n");
            System.out.println("BEM VINDO AO JOGO DO LEILÃO");
            System.out.println("------------------");
            System.out.println("1- Iniciar leilão");
            System.out.println("2- Encerrar jogo");
            System.out.println("Escolha sua opção:");
            opcao = tec.nextInt();

            // P: chamada dos subprogramas que podem ser usados a depender do numero que o
            // jogador digitar acima
            switch (opcao) {
                case 1:
                    iniciarleilao(valores, lanceComputador, situacaoReliquia);
                    break;

                case 2:
                    exibirResumoFinal();
                    break;
            }

        } while (opcao != 2);
    }
}